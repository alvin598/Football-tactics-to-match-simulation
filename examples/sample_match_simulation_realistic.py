"""
Realistic variant of sample_match_simulation_simple.py.

Same rules, zones and modifiers, but one tick = one real pass attempt, so a match
has ~1000 ticks. The base values below are calibrated so the averages match real
football (top-league averages):

                     real football     this model (Vaxjo FC - Kalmar AIK, 4000 runs)
    passes / match   ~900-1100         ~1000
    pass completion  ~80 %             ~81 %
    shots / match    ~25               ~24
    goals / match    ~2.7              ~2.7
    shot conversion  ~10-12 %          ~11 %

The number of passes per match is not fixed: it is drawn from a normal
distribution (mean 1000, sd 100), as in real matches.
"""

import random
from collections import Counter
from enum import Enum
import json


class Zone(Enum):
    DEFENCE = 0
    MIDFIELD = 1
    ATTACK = 2


class Formation(Enum):
    F442 = 0
    F433 = 1
    F352 = 2


class Depth(Enum):
    LOW = 0
    MEDIUM = 1
    HIGH = 2


class PassingStyle(Enum):
    ONE_TOUCH = 0
    LONG_BALLS = 1
    TARGET_MAN = 2


# =============================================================================
# RULES - from rule-definitions.md
# =============================================================================

HOME_ADVANTAGE = 2 # +2 % to passes, shots and ball recovery for the home team

# --- Calibration (the only rule changes compared to the simple model) ---------
# With ~1000 pass attempts per match the simple model's values (base 50 %,
# threshold 6) give ~35 goals per match, so these are re-tuned:
SHOT_THRESHOLD = 17  # progression needed for a shot           (simple: 6)
PASS_BASE = 74       # base pass success %   -> ~80 % completed (simple: 50)
RECOVERY_BASE = 50   # base recovery % after a failed pass      (simple: 50)
GOAL_BASE = 8.5      # base goal % per shot  -> ~11 % converted (simple: 50)
GOAL_DIVISOR = 5     # (Shooting - Goalkeeping) / this          (simple: 2)

# Passes (ticks) per match ~ Normal(mean, sd)
TICKS_MEAN = 1000
TICKS_SD = 100

ZONE_PROGRESSION = {Zone.DEFENCE: 0, Zone.MIDFIELD: 1, Zone.ATTACK: 2}

FORMATION_MODIFIERS = {
    # attack = goal chance, midfield = advance to attack, defence = recovery
    Formation.F442: {"attack": 0, "midfield": 0,  "defence": 0},
    Formation.F433: {"attack": 3, "midfield": -3, "defence": 0},
    Formation.F352: {"attack": 0, "midfield": 3,  "defence": -3},
}

DEPTH_MODIFIERS = {
    Depth.LOW:    {"own_recovery": -5, "opponent_pass": 5,  "opponent_goal": -3},
    Depth.MEDIUM: {"own_recovery": 0,  "opponent_pass": 0,  "opponent_goal": 0},
    Depth.HIGH:   {"own_recovery": 5,  "opponent_pass": -5, "opponent_goal": 3},
}

STYLE_MODIFIERS = {
    PassingStyle.ONE_TOUCH:  {"pass": 0,   "progression": 0},
    PassingStyle.LONG_BALLS: {"pass": -10, "progression": 2},
    PassingStyle.TARGET_MAN: {"pass": 5,   "progression": 1}, # only passes to the target player
}

NORMAL_PASS = {"pass": 0, "progression": 0}

# After a recovery, teamA DEFENCE is the opponent's ATTACK + other way round.
MIRROR = {Zone.DEFENCE: Zone.ATTACK, Zone.MIDFIELD: Zone.MIDFIELD, Zone.ATTACK: Zone.DEFENCE}


def clamp(p):
    # All probabilities are limited to 1-99 %
    return max(1, min(99, p))


def style_for_pass(team, zone):
    # Passing style modifiers for one pass. Target man only counts for passes to the target player
    if team.style == PassingStyle.TARGET_MAN and zone == Zone.DEFENCE:
        return NORMAL_PASS
    return STYLE_MODIFIERS[team.style]


# =============================================================================
# SIMULATION
# =============================================================================

class Team:
    def __init__(self, name, passing, recovery, shooting, goalkeeping, formation, depth, style,
                 home_team=False):
        self.name = name
        self.home_team = home_team      # True -> gets HOME_ADVANTAGE
        self.passing = passing          # average passing of outfield players
        self.recovery = recovery        # average defending of outfield players
        self.shooting = shooting        # average shooting of attackers
        self.goalkeeping = goalkeeping  # goalkeeper's defending
        self.formation = formation
        self.depth = depth
        self.style = style


class MatchSimulation:
    def __init__(self, home, away, ticks_mean, ticks_sd, seed=None):
        self.home = home
        self.away = away
        self.rng = random.Random(seed)
        # number of pass attempts in this match, drawn around the mean
        self.ticks = max(1, round(self.rng.gauss(ticks_mean, ticks_sd)))
        if home.home_team and away.home_team:
            raise ValueError("Only one team can have home_team=True")

    def home_bonus(self, team):
        return HOME_ADVANTAGE if team.home_team else 0

    def happens(self, probability):
        return self.rng.random() * 100 < clamp(probability)

    # Event 1: passing
    def pass_chance(self, attacking, defending, style):
        return (PASS_BASE + (attacking.passing - defending.recovery) / 2
                + style["pass"]
                + DEPTH_MODIFIERS[defending.depth]["opponent_pass"]
                + self.home_bonus(attacking))

    # Event 2: ball recovery
    def recovery_chance(self, attacking, defending):
        return (RECOVERY_BASE + (defending.recovery - attacking.passing) / 2
                + DEPTH_MODIFIERS[defending.depth]["own_recovery"]
                + FORMATION_MODIFIERS[defending.formation]["defence"]
                + self.home_bonus(defending))

    # Event 3: shooting
    def goal_chance(self, attacking, defending):
        return (GOAL_BASE + (attacking.shooting - defending.goalkeeping) / GOAL_DIVISOR
                + FORMATION_MODIFIERS[attacking.formation]["attack"]
                + DEPTH_MODIFIERS[defending.depth]["opponent_goal"]
                + self.home_bonus(attacking))

    # Zone transition after a successful pass
    def move_ball(self, team, zone, progression):
        # Returns the new (zone, progression)
        roll = self.rng.random() * 100

        if zone == Zone.DEFENCE:
            if roll < 40:
                return Zone.MIDFIELD, progression

        elif zone == Zone.MIDFIELD:
            to_attack = 25 + FORMATION_MODIFIERS[team.formation]["midfield"]
            if roll < to_attack:
                return Zone.ATTACK, progression
            if roll < to_attack + 15:
                return Zone.DEFENCE, 0 # backwards: reset progression

        elif zone == Zone.ATTACK:
            if roll < 25:
                return Zone.MIDFIELD, max(0, progression - 2)  # backwards: -2

        return zone, progression  # ball stays in the same zone

    def run(self):
        stats = {}
        for team in (self.home, self.away):
            stats[team] = {"passes": 0, "completed": 0, "recoveries": 0, "shots": 0, "goals": 0, "possession": 0}
        events = []  # (minute, kind of event, text)

        attacking, defending = self.home, self.away
        zone = Zone.MIDFIELD # kick-off
        progression = 0

        for tick in range(self.ticks):
            minute = tick * 90 // self.ticks + 1
            stats[attacking]["possession"] += 1
            stats[attacking]["passes"] += 1
            style = style_for_pass(attacking, zone)

            if self.happens(self.pass_chance(attacking, defending, style)):
                # Successful pass: progression grows
                stats[attacking]["completed"] += 1
                progression += ZONE_PROGRESSION[zone] + style["progression"]
                events.append((minute, "pass", f"{attacking.name} pass in {zone.name}"))

                if progression >= SHOT_THRESHOLD:
                    # Shooting opportunity
                    stats[attacking]["shots"] += 1
                    if self.happens(self.goal_chance(attacking, defending)):
                        stats[attacking]["goals"] += 1
                        events.append((minute, "shot", f"GOAL {attacking.name}"))
                        zone = Zone.MIDFIELD   # kick-off for the other team
                    else:
                        events.append((minute, "shot", f"{attacking.name} shot missed"))
                        zone = Zone.DEFENCE    # goal kick for the other team
                    attacking, defending = defending, attacking
                    progression = 0
                else:
                    zone, progression = self.move_ball(attacking, zone, progression)

            else:
                # Failed pass: the defending team tries to recover the ball
                events.append((minute, "pass", f"{attacking.name} pass failed"))
                if self.happens(self.recovery_chance(attacking, defending)):
                    stats[defending]["recoveries"] += 1
                    events.append((minute, "recovery", f"{defending.name} recovers the ball"))
                    attacking, defending = defending, attacking
                    zone = MIRROR[zone]
                    progression = 0

        return stats, events


def predicted_score(scores, home_wins, draws, away_wins):
    # Step 1: the outcome (home win / draw / away win) that happened most often
    outcome = max((home_wins, "home"), (draws, "draw"), (away_wins, "away"))[1]
    # Step 2: the most common score among the runs with that outcome
    matching = Counter({(h, a): c for (h, a), c in scores.items()
                        if (outcome == "home" and h > a)
                        or (outcome == "draw" and h == a)
                        or (outcome == "away" and h < a)})
    return matching.most_common(1)[0]  # ((home goals, away goals), count)


def run_many(home, away, ticks_mean, ticks_sd, n):
    # Play the same match n times, print a summary and return the result
    home_wins = 0
    draws = 0
    away_wins = 0
    scores = Counter()
    totals = {}
    for team in (home, away):
        totals[team] = {"goals": 0, "shots": 0, "passes": 0, "possession": 0.0}

    for i in range(n):
        stats, _ = MatchSimulation(home, away, ticks_mean, ticks_sd, seed=i).run()
        h, a = stats[home]["goals"], stats[away]["goals"]
        scores[(h, a)] += 1
        ticks_played = stats[home]["possession"] + stats[away]["possession"]
        for team in (home, away):
            totals[team]["goals"] += stats[team]["goals"]
            totals[team]["shots"] += stats[team]["shots"]
            totals[team]["passes"] += stats[team]["passes"]
            totals[team]["possession"] += stats[team]["possession"] / ticks_played  # share of this match
        if h > a:
            home_wins += 1
        elif h == a:
            draws += 1
        else:
            away_wins += 1

    # Averages per team: totals / n
    teams = {}
    for side, team in (("home", home), ("away", away)):
        teams[side] = {
            "name": team.name,
            "avgGoals": totals[team]["goals"] / n,
            "avgShots": totals[team]["shots"] / n,
            "avgPasses": totals[team]["passes"] / n,
            "possession": totals[team]["possession"] / n,
        }

    (score_h, score_a), score_count = predicted_score(scores, home_wins, draws, away_wins)

    result = {
        "numOfRuns": n,
        "homeWinRate": home_wins / n,
        "drawRate": draws / n,
        "awayWinRate": away_wins / n,
        # Match averages: home + away
        "avgGoals": teams["home"]["avgGoals"] + teams["away"]["avgGoals"],
        "avgShots": teams["home"]["avgShots"] + teams["away"]["avgShots"],
        "avgPasses": teams["home"]["avgPasses"] + teams["away"]["avgPasses"],
        "home": teams["home"],
        "away": teams["away"],
        "predictedScore": {"homeGoals": score_h, "awayGoals": score_a, "frequency": score_count / n},
    }

    print(f"\n--- {n} simulations: {home.name} vs {away.name} ---")
    print(f"Home win {result['homeWinRate']:6.1%}   Draw {result['drawRate']:6.1%}   "
          f"Away win {result['awayWinRate']:6.1%}")
    print(f"{'':<20}{home.name:>12}{away.name:>12}{'Match':>12}")
    for label, key in (("Avg goals", "avgGoals"), ("Avg shots", "avgShots"), ("Avg passes", "avgPasses")):
        print(f"{label:<20}{teams['home'][key]:>12.2f}{teams['away'][key]:>12.2f}{result[key]:>12.2f}")
    print(f"{'Possession':<20}{teams['home']['possession']:>12.0%}{teams['away']['possession']:>12.0%}")
    print(f"Predicted score: {home.name} {score_h} - {score_a} {away.name} "
          f"(happened in {score_count / n:.1%} of the runs)")

    return result


# =============================================================================
# GENERATED PART - written by the M2T transformation from the model
# (the averages are computed from the players by the M2M transformation)
# =============================================================================

RUNS = 1000

HOME = Team("Vaxjo FC", home_team = True,
            passing=72.6, recovery=56.3, shooting=79.7, goalkeeping=78,
            formation=Formation.F433, depth=Depth.HIGH, style=PassingStyle.ONE_TOUCH)

AWAY = Team("Kalmar AIK", home_team = False,
            passing=72.6, recovery=56.3, shooting=79.7, goalkeeping=78,
            formation=Formation.F433, depth=Depth.HIGH, style=PassingStyle.ONE_TOUCH)


if __name__ == "__main__":
    stats, events = MatchSimulation(HOME, AWAY, TICKS_MEAN, TICKS_SD, seed=42).run()

    result =run_many(HOME, AWAY, TICKS_MEAN, TICKS_SD, RUNS)

    with open("match_simulation_realistic_results.json", "w") as f:
        json.dump(result, f, indent=4, ensure_ascii=False)
