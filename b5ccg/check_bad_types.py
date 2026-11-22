import json
with open("C:/temp/projects/b5ccg/b5ccg/out/cards/premiere.json") as f:
    cards = json.load(f)
valid = {"CHARACTER","FLEET","CONFLICT","AGENDA","AFTERMATH","EVENT","CONTINGENCY","ENHANCEMENT","GROUP","LOCATION"}
wrong = {}
for c in cards:
    t = c.get("type")
    if t not in valid:
        wrong[t] = wrong.get(t, 0) + 1
print("WRONG TYPE VALUES FOUND:")
for k, v in sorted(wrong.items()):
    print('  "{}"  (count: {})'.format(k, v))
print("Total wrong cards:", sum(wrong.values()))
