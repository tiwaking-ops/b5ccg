import json, os

base = os.path.normpath(os.path.join(os.getcwd(), "b5ccg/resources/cards"))
target_ids = ["fleet_colonial_centauri", "fleet_colonial_human", "fleet_colonial_minbari",
              "fleet_colonial_narn", "fleet_deep_space_centauri", "fleet_deep_space_human",
              "fleet_deep_space_minbari", "fleet_deep_space_narn", "fleet_drazi_sunhawk",
              "fleet_expeditionary_centauri"]

for name in ["premiere.json", "deluxe.json"]:
    path = os.path.join(base, name)
    print(f"=== {name} ({os.path.getsize(path)} bytes) ===")
    with open(path, "r", encoding="utf-8") as f:
        data = json.load(f)
    if isinstance(data, dict):
        print(f"  Top-level keys: {len(data)}")
        for tid in target_ids:
            if tid in data:
                print(f"\n[{tid}] FOUND as key")
                print(json.dumps(data[tid], indent=2)[:2500])
            else:
                found = False
                for k, v in data.items():
                    if isinstance(v, dict) and v.get("id") == tid:
                        print(f"\n[{tid}] FOUND as value under key [{k}]")
                        print(json.dumps(v, indent=2)[:2500])
                        found = True
                        break
                if not found:
                    print(f"\n[{tid}] NOT FOUND as key or as value")
    elif isinstance(data, list):
        print(f"  List length: {len(data)}")
    print()
