from sample_match_simulation_realistic import run_many, Team, Formation, Depth, PassingStyle, TICKS_MEAN, TICKS_SD
import json
from pathlib import Path


MATCH_ID = 1
RUNS = 67

HOME = Team("Växjö FC",
            home_team=True,
            passing=68.7,
            recovery=61.7,
            shooting=80.66666666666667,
            goalkeeping=69,
            formation=Formation.F433,
            depth=Depth.HIGH,
            style=PassingStyle.LONG_BALLS)

AWAY = Team("Kalmar aik",
            home_team=False,
            passing=64.5,
            recovery=62.3,
            shooting=78.66666666666667,
            goalkeeping=65,
            formation=Formation.F433,
            depth=Depth.LOW,
            style=PassingStyle.LONG_BALLS)


if __name__ == "__main__":

    result = {"matchId": MATCH_ID, **run_many(HOME, AWAY, TICKS_MEAN, TICKS_SD, RUNS)}

    # results/ next to this script, no matter which folder it is run from
    out = Path(__file__).parent / "results" / f"match_{MATCH_ID}_results.json"
    out.parent.mkdir(exist_ok=True)
    with open(out, "w", encoding="utf-8") as f:
        json.dump(result, f, indent=4, ensure_ascii=False)
