from sample_match_simulation_realistic import run_many, Team, Formation, Depth, PassingStyle, TICKS_MEAN, TICKS_SD
import json
from pathlib import Path


MATCH_ID = 1
RUNS = 1000

HOME = Team("Växjö FC",
            home_team=True,
            passing=68.7,
            recovery=61.7,
            shooting=80.66666666666667,
            goalkeeping=69,
            formation=Formation.F433,
            depth=Depth.HIGH,
            style=PassingStyle.LONG_BALLS)

AWAY = Team("IFK Göteborg",
            home_team=False,
            passing=64.1,
            recovery=60.7,
            shooting=75.5,
            goalkeeping=66,
            formation=Formation.F352,
            depth=Depth.LOW,
            style=PassingStyle.TARGET_MAN)


if __name__ == "__main__":

    result = {"matchId": MATCH_ID, **run_many(HOME, AWAY, TICKS_MEAN, TICKS_SD, RUNS)}

    # results/ next to this script, no matter which folder it is run from
    out = Path(__file__).parent / "results" / f"match_{MATCH_ID}_results.json"
    out.parent.mkdir(exist_ok=True)
    with open(out, "w", encoding="utf-8") as f:
        json.dump(result, f, indent=4, ensure_ascii=False)
