import json
with open("C:/temp/projects/b5ccg/b5ccg/resources/cards/premiere.json") as f:
    text = f.read()
replacements = [
    ("\"CENTAURI_CHARACTER\"", "\"CHARACTER\""),
    ("\"HUMAN_CHARACTER\"", "\"CHARACTER\""),
    ("\"MINBARI_CHARACTER\"", "\"CHARACTER\""),
    ("\"NARN_CHARACTER\"", "\"CHARACTER\""),
    ("\"NEUTRAL_CHARACTER\"", "\"CHARACTER\""),
    ("\"CENTAURI_FLEET\"", "\"FLEET\""),
    ("\"HUMAN_FLEET\"", "\"FLEET\""),
    ("\"MINBARI_FLEET\"", "\"FLEET\""),
    ("\"NARN_FLEET\"", "\"FLEET\""),
    ("\"NON-ALIGNED_FLEET\"", "\"FLEET\""),
    ("\"ENHANCEMENT_CHARACTER\"", "\"ENHANCEMENT\""),
    ("\"ENHANCEMENT_FACTION\"", "\"ENHANCEMENT\""),
    ("\"ENHANCEMENT_FLEET\"", "\"ENHANCEMENT\""),
    ("\"ENHANCEMENT_LOCATION\"", "\"ENHANCEMENT\""),
    ("\"INTRIGUE CONFLICT\"", "\"CONFLICT\""),
    ("\"INTRIGUE_CONFLICT\"", "\"CONFLICT\""),
    ("\"MILITARY CONFLICT\"", "\"CONFLICT\""),
    ("\"MILITARY_CONFLICT\"", "\"CONFLICT\""),
    ("\"PSI_CONFLICT\"", "\"CONFLICT\""),
    ("\"LOST_AFTERMATH\"", "\"AFTERMATH\""),
    ("\"WON_AFTERMATH\"", "\"AFTERMATH\""),
    ("\"WON_DIPLOMACY_AFTERMATH\"", "\"AFTERMATH\""),
    ("\"LOST_DIPLOMACY_AFTERMATH\"", "\"AFTERMATH\""),
    ("\"LOST_INTRIGUE_AFTERMATH\"", "\"AFTERMATH\""),
    ("\"WON_INTRIGUE_AFTERMATH\"", "\"AFTERMATH\""),
    ("\"LOST_INTRIGUE_OR_MILITARY_AFTERMATH\"", "\"AFTERMATH\""),
    ("\"WON_MILITARY_AFTERMATH\"", "\"AFTERMATH\""),
    ("\"MINBARI_WON_AFTERMATH\"", "\"AFTERMATH\""),
    ("\"PARTICIPANT_AFTERMATH\"", "\"AFTERMATH\""),
    ("\"MILITARY_PARTICIPANT_AFTERMATH\"", "\"AFTERMATH\""),
    ("\"INTRIGUE_PARTICIPANT_AFTERMATH\"", "\"AFTERMATH\""),
]
for old, new in replacements:
    text = text.replace(old, new)
with open("C:/temp/projects/b5ccg/b5ccg/resources/cards/premiere.json", "w") as f:
    f.write(text)
with open("C:/temp/projects/b5ccg/b5ccg/resources/cards/premiere.json") as f:
    cards = json.load(f)
valid = {"CHARACTER","FLEET","CONFLICT","AGENDA","AFTERMATH","EVENT","CONTINGENCY","ENHANCEMENT","GROUP","LOCATION"}
wrong = {}
for c in cards:
    t = c.get("type")
    if t not in valid:
        wrong[t] = wrong.get(t, 0) + 1
print("Remaining wrong cards:", sum(wrong.values()))
for k, v in sorted(wrong.items()):
    print('  "{}" count={}'.format(k, v))
