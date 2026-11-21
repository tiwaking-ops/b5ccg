import json

with open("C:/temp/projects/b5ccg/docs/proposals/card-pool-corrected-premiere-v1.json", encoding="latin-1") as f:
    cards = json.load(f)

# Fix type values to match CardType enum (same fixes applied earlier)
replacements = {
    "HUMAN_CHARACTER": "CHARACTER",
    "NARN_CHARACTER": "CHARACTER",
    "CENTAURI_CHARACTER": "CHARACTER",
    "MINBARI_CHARACTER": "CHARACTER",
    "NEUTRAL_CHARACTER": "CHARACTER",
    "HUMAN_FLEET": "FLEET",
    "NARN_FLEET": "FLEET",
    "CENTAURI_FLEET": "FLEET",
    "MINBARI_FLEET": "FLEET",
    "NON-ALIGNED_FLEET": "FLEET",
    "ENHANCEMENT_CHARACTER": "ENHANCEMENT",
    "ENHANCEMENT_FACTION": "ENHANCEMENT",
    "ENHANCEMENT_FLEET": "ENHANCEMENT",
    "ENHANCEMENT_LOCATION": "ENHANCEMENT",
    "INTRIGUE CONFLICT": "CONFLICT",
    "INTRIGUE_CONFLICT": "CONFLICT",
    "MILITARY CONFLICT": "CONFLICT",
    "MILITARY_CONFLICT": "CONFLICT",
    "PSI_CONFLICT": "CONFLICT",
    "LOST_AFTERMATH": "AFTERMATH",
    "WON_AFTERMATH": "AFTERMATH",
    "WON_DIPLOMACY_AFTERMATH": "AFTERMATH",
    "LOST_DIPLOMACY_AFTERMATH": "AFTERMATH",
    "LOST_INTRIGUE_AFTERMATH": "AFTERMATH",
    "WON_INTRIGUE_AFTERMATH": "AFTERMATH",
    "LOST_INTRIGUE_OR_MILITARY_AFTERMATH": "AFTERMATH",
    "WON_MILITARY_AFTERMATH": "AFTERMATH",
    "MINBARI_WON_AFTERMATH": "AFTERMATH",
    "PARTICIPANT_AFTERMATH": "AFTERMATH",
    "MILITARY_PARTICIPANT_AFTERMATH": "AFTERMATH",
    "INTRIGUE_PARTICIPANT_AFTERMATH": "AFTERMATH",
}

for card in cards:
    t = card.get("type")
    if t in replacements:
        card["type"] = replacements[t]

with open("C:/temp/projects/b5ccg/b5ccg/resources/cards/premiere.json", "w", encoding="utf-8") as f:
    json.dump(cards, f, indent=4)

# Verify Earth location stat
for c in cards:
    if c.get("id") == "loc_earth":
        print("Earth (loc_earth) stats from authoritative source:")
        print("  influencePerRound:", c.get("influencePerRound"))
        print("  cost:", c.get("cost"))
        print("  type:", c.get("type"))
