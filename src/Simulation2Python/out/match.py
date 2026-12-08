from sample_match_simulation_realistic import run_many, Team, Formation, Depth, PassingStyle, TICKS_MEAN, TICKS_SD
import json
from pathlib import Path


MATCH_ID = 1
RUNS = 1000

HOME = Team("Manchester United",
            home_team=True,
            passing=80.2,
            recovery=68.6,
            shooting=88.0,
            goalkeeping=46,
            formation=Formation.F433,
            depth=Depth.HIGH,
            style=PassingStyle.LONG_BALLS)

AWAY = Team("Chelsea",
            home_team=False,
            passing=81.9,
            recovery=70.5,
            shooting=88.66666666666667,
            goalkeeping=85,
            formation=Formation.F433,
            depth=Depth.HIGH,
            style=PassingStyle.TARGET_MAN)


if __name__ == "__main__":

    result = {"matchId": MATCH_ID, **run_many(HOME, AWAY, TICKS_MEAN, TICKS_SD, RUNS)}

    # results/ next to this script, no matter which folder it is run from
    out = Path(__file__).parent / "results" / f"match_results.json"
    out.parent.mkdir(exist_ok=True)
    with open(out, "w", encoding="utf-8") as f:
        json.dump(result, f, indent=4, ensure_ascii=False)
