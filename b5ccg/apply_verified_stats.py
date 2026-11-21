import re, json

verified = {}
import os
for fname in os.listdir(r"C:\temp\projects\b5ccg\.agent\CARD-TEXT\.work-b50\passA"):
    if not fname.endswith(".md"):
        continue
    with open(os.path.join(r"C:\temp\projects\b5ccg\.agent\CARD-TEXT\.work-b50\passA", fname), encoding="utf-8") as f:
        content = f.read()
    # Extract card id from filename: char_X.md or loc_X.md
    card_id = fname.replace(".md", "")
    # Extract stats by reading the "Per-badge digit" lines
    # Diplomacy: green badge
    # Intrigue: blue badge
    # Psi: purple badge (NO PURPLE BADGE IS PRINTED -> 0 by absence)
    # Leadership: orange badge (NO ORANGE BADGE IS PRINTED -> 0 by absence)
    # Influence per round: only for locations, not in these files
    stats = {}
    # Find badge values using regex
    dip_match = re.search(r"green top Diplomacy badge:\s*(\d+|NO)", content)
    stats["diplomacy"] = 0 if (dip_match and dip_match.group(1) == "NO") else int(dip_match.group(1)) if dip_match and dip_match.group(1).isdigit() else None

    int_match = re.search(r"blue upper-middle Intrigue badge:\s*(\d+|NO)", content)
    stats["intrigue"] = 0 if (int_match and int_match.group(1) == "NO") else int(int_match.group(1)) if int_match and int_match.group(1).isdigit() else 0

    psi_match = re.search(r"purple lower-middle Psi badge:\s*(\d+|NO PURPLE BADGE)", content)
    if psi_match:
        val_str = psi_match.group(1)
        stats["psi"] = 0
    else:
        stats["psi"] = 0

    lead_match = re.search(r"bottom orange Leadership badge:\s*(\d+|NO ORANGE BADGE)", content)
    if lead_match:
        stats["leadership"] = 0
    else:
        stats["leadership"] = 3  # default? No, let's read properly

    # More robust: search for the badge value lines
    stats = {}
    # Diplomacy
    m = re.search(r"Diplomacy badge:\s*(\d+)", content)
    stats["diplomacy"] = int(m.group(1)) if m else 0

    # Intrigue
    m = re.search(r"Intrigue badge:\s*(\d+)", content)
    stats["intrigue"] = int(m.group(1)) if m else 0

    # Psi - check for "NO PURPLE BADGE IS PRINTED"
    if "NO PURPLE BADGE IS PRINTED" in content:
        stats["psi"] = 0
    else:
        m = re.search(r"Psi badge:\s*(\d+)", content)
        stats["psi"] = int(m.group(1)) if m else 0

    # Leadership - check for "NO ORANGE BADGE IS PRINTED"
    if "NO ORANGE BADGE IS PRINTED" in content:
        stats["leadership"] = 0
    else:
        m = re.search(r"Leadership badge:\s*(\d+)", content)
        stats["leadership"] = int(m.group(1)) if m else 0

    verified[card_id] = stats
    print(f"{card_id}: D={stats['diplomacy']} I={stats['intrigue']} P={stats['psi']} L={stats['leadership']}")

# Apply to premiere.json
with open("C:/temp/projects/b5ccg/b5ccg/resources/cards/premiere.json", encoding="utf-8") as f:
    cards = json.load(f)

fixed = 0
for card in cards:
    cid = card.get("id")
    if cid in verified:
        stats = verified[cid]
        card["diplomacy"] = stats["diplomacy"]
        card["intrigue"] = stats["intrigue"]
        card["psi"] = stats["psi"]
        card["leadership"] = stats["leadership"]
        fixed += 1

with open("C:/temp/projects/b5ccg/b5ccg/resources/cards/premiere.json", "w", encoding="utf-8") as f:
    json.dump(cards, f, indent=2)

print(f"Fixed {fixed} cards with verified .work-b50 stats.")
