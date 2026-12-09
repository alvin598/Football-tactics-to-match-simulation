from sample_match_simulation_realistic import run_many, Team, Formation, Depth, PassingStyle, TICKS_MEAN, TICKS_SD
import json
from pathlib import Path


MATCH_ID = 3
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

AWAY = Team("Liverpool",
            home_team=False,
            passing=83.7,
            recovery=71.6,
            shooting=90.33333333333333,
            goalkeeping=86,
            formation=Formation.F433,
            depth=Depth.HIGH,
            style=PassingStyle.LONG_BALLS)


if __name__ == "__main__":

    result = {"matchId": MATCH_ID, **run_many(HOME, AWAY, TICKS_MEAN, TICKS_SD, RUNS)}

    # results/ next to this script, no matter which folder it is run from
    out = Path(__file__).parent / "results" / f"match_results.json"
    out.parent.mkdir(exist_ok=True)
    with open(out, "w", encoding="utf-8") as f:
        json.dump(result, f, indent=4, ensure_ascii=False)
