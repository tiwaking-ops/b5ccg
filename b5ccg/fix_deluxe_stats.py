import json

# Load authoritative premiere (already corrected with verified stats)
with open("C:/temp/projects/b5ccg/b5ccg/resources/cards/premiere.json", encoding="utf-8") as f:
    premiere = json.load(f)

# Load deluxe
with open("C:/temp/projects/b5ccg/b5ccg/resources/cards/deluxe.json", encoding="utf-8") as f:
    deluxe = json.load(f)

# Build title -> verified stats from premiere
verified = {}
for c in premiere:
    t = c.get("title")
    if t:
        verified[t] = {
            "diplomacy": c.get("diplomacy"),
            "intrigue": c.get("intrigue"),
            "psi": c.get("psi"),
            "leadership": c.get("leadership"),
            "isAmbassador": c.get("isAmbassador"),
        }

# Apply verified stats to deluxe cards by matching title
fixed = 0
for c in deluxe:
    t = c.get("title")
    if t in verified:
        v = verified[t]
        c["diplomacy"] = v["diplomacy"]
        c["intrigue"] = v["intrigue"]
        c["psi"] = v["psi"]
        c["leadership"] = v["leadership"]
        c["isAmbassador"] = v["isAmbassador"]
        fixed += 1

with open("C:/temp/projects/b5ccg/b5ccg/resources/cards/deluxe.json", "w", encoding="utf-8") as f:
    json.dump(deluxe, f, indent=4)

print("Fixed stats in deluxe.json for", fixed, "cards by title match.")
# Verify Sinclair
for c in deluxe:
    if c.get("id") == "de_char_jeffrey_sinclair":
        print("de_char_jeffrey_sinclair -> D:", c.get("diplomacy"), "I:", c.get("intrigue"), "P:", c.get("psi"), "L:", c.get("leadership"))
