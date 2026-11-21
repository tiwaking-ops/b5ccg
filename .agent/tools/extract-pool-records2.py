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
    for rec in data:
        if rec.get("id") in target_ids:
            print(f"\n[{rec['id']}] set={rec.get('set')} type={rec.get('type')}")
            print(json.dumps(rec, indent=2)[:3000])
            print("---")
    print()
