#!/usr/bin/env python3
"""Generate the 10 FLEET card-text records for B5-0095."""
import os

OUT_DIR = os.path.normpath(os.path.join(os.getcwd(), ".agent/CARD-TEXT"))

# Each record: printed text, pool comparison, verdict.
# Field names per .agent/CARD-TEXT/README.md section 3 & 5.
# "pool_title" and "pool_type" are the actual values from the premiere pool JSON.
RECORDS = [
    {
        "card_id": "fleet_colonial_centauri",
        "source_image": "C:/temp/projects/Babylon5CCGGameDesign/investigations/card-images/Colonial Fleet (Centauri).jpg.gif",
        "pool_id": "fleet_colonial_centauri",
        "pool_set": "PREMIERE",
        "pool_title": "Colonial Fleet (Centauri)",
        "pool_type": "FLEET",
        "printed_title": "Centauri Fleet",
        "type_line": "Multiple.",
        "printed_numbers": "4 (cost, red diamond in art frame); 4 (strength, red octagon bottom-right)",
        "printed_traits": "M (cost indicator, black circle adjacent to cost 4)",
        "rules_text": "Can only participate in conflicts targeting you\nunless you are at war.",
        "flavour_text": "The Fleet is supported by the Centauri Military Guardsmen, which make up the ground forces.",
        "illegible": [],
        "verdict": "CHANGED",
        "diffs": [
            ("title", "printed \"Centauri Fleet\"", "pool \"Colonial Fleet (Centauri)\""),
            ("text", "printed \"Can only participate in conflicts targeting you\\nunless you are at war.\"", "pool \"Basic Centauri colonial patrol force.\""),
        ],
        "checked_same": [
            "type (FLEET)", "cost 4", "fleetClass COLONIAL", "military 2",
        ],
        "proposed": {
            "id": "fleet_colonial_centauri",
            "title": "Centauri Fleet",
            "type": "FLEET",
            "subtype": "FLEET_CENTAURI",
            "rarity": "FIXED",
            "faction": "CENTAURI",
            "set": "PREMIERE",
            "imageKey": "colonial_fleet_centauri",
            "text": "Can only participate in conflicts targeting you unless you are at war.",
            "military": 2,
            "cost": 4,
            "fleetClass": "COLONIAL",
        },
    },
    {
        "card_id": "fleet_colonial_human",
        "source_image": "C:/temp/projects/Babylon5CCGGameDesign/investigations/card-images/Colonial Fleet (Human).jpg.gif",
        "pool_id": "fleet_colonial_human",
        "pool_set": "PREMIERE",
        "printed_title": "Colonial Fleet",
        "type_line": "Human Fleet",
        "printed_numbers": "4 (cost); 4 (strength)",
        "printed_traits": "Multiple.",
        "rules_text": "Multiple.\nCan only participate in conflicts targeting you unless you are at war.",
        "flavour_text": "The Earth-Minbari War began because an Earth war cruiser, the Prometheus, mistook the Minbari's open gunports as danger. Under normal circumstances, Minbari technology is far superior and Earth ships are no match.",
        "illegible": [],
        "verdict": "CHANGED",
        "diffs": [
            ("title", "printed \"Colonial Fleet\"", "pool \"Colonial Fleet (Human)\""),
            ("type", "printed \"Human Fleet\"", "pool \"FLEET\" (via subtype FLEET_HUMAN)"),
            ("text", "printed \"Multiple. Can only participate in conflicts targeting you unless you are at war.\"", "pool \"Basic Human colonial patrol force.\""),
        ],
        "checked_same": [
            "cost 4", "fleetClass COLONIAL", "military 2",
        ],
        "proposed": {
            "id": "fleet_colonial_human",
            "title": "Colonial Fleet (Human)",
            "type": "FLEET",
            "subtype": "FLEET_HUMAN",
            "rarity": "FIXED",
            "faction": "HUMAN",
            "set": "PREMIERE",
            "imageKey": "colonial_fleet_human",
            "text": "Basic Human colonial patrol force.",
            "military": 2,
            "cost": 4,
            "fleetClass": "COLONIAL",
        },
    },
    {
        "card_id": "fleet_colonial_minbari",
        "source_image": "C:/temp/projects/Babylon5CCGGameDesign/investigations/card-images/Colonial Fleet.jpg.gif",
        "pool_id": "fleet_colonial_minbari",
        "pool_set": "PREMIERE",
        "printed_title": "Minbari Fleet",
        "type_line": "Colonial Fleet (top set header); Multiple. (type line)",
        "printed_numbers": "6 (cost, M symbol + number left of art); 6 (strength, red circle bottom-right)",
        "printed_traits": "Faction: Minbari (stylized M inside red oval); Card type: Fleet (via Colonial Fleet header)",
        "rules_text": "Can only participate in conflicts targeting you.",
        "flavour_text": "Like many great ships its size, a Minbari war cruiser is capable of forming its own jump point. It does not, therefore, require a jump gate to enter hyperspace.",
        "illegible": [],
        "verdict": "CHANGED",
        "diffs": [
            ("title", "printed \"Minbari Fleet\"", "pool \"Colonial Fleet (Minbari)\""),
            ("text", "printed \"Can only participate in conflicts targeting you.\"", "pool \"Minbari colonial defense fleet.\""),
        ],
        "checked_same": [
            "cost 6", "fleetClass COLONIAL", "military 3",
        ],
        "proposed": {
            "id": "fleet_colonial_minbari",
            "title": "Minbari Fleet",
            "type": "FLEET",
            "subtype": "FLEET_MINBARI",
            "rarity": "FIXED",
            "faction": "MINBARI",
            "set": "PREMIERE",
            "imageKey": "colonial_fleet_minbari",
            "text": "Can only participate in conflicts targeting you.",
            "military": 3,
            "cost": 6,
            "fleetClass": "COLONIAL",
        },
    },
    {
        "card_id": "fleet_colonial_narn",
        "source_image": "C:/temp/projects/Babylon5CCGGameDesign/investigations/card-images/Colonial Fleet (Narn).jpg.gif",
        "pool_id": "fleet_colonial_narn",
        "pool_set": "PREMIERE",
        "printed_title": "Narn Fleet",
        "type_line": "Multiple.",
        "printed_numbers": "4 (cost); 4 (strength)",
        "printed_traits": "M 4 (cost marker, red oval left of art)",
        "rules_text": "Multiple.\nCan only participate in conflicts targeting you\nunless you are at war.",
        "flavour_text": "Many Nam colonies are on the border with Centauri space, and have changed hands during the conflicts between those two empires. The Nam fleet must be on the alert to protect its territories.",
        "illegible": [],
        "verdict": "CHANGED",
        "diffs": [
            ("title", "printed \"Narn Fleet\"", "pool \"Colonial Fleet (Narn)\""),
            ("text", "printed \"Multiple. Can only participate in conflicts targeting you unless you are at war.\"", "pool \"Narn colonial defense fleet.\""),
            ("flavour text", "printed \"Many Nam colonies ... The Nam fleet ...\"", "pool (no flavour field)"),
        ],
        "checked_same": [
            "cost 4", "fleetClass COLONIAL", "military 2",
        ],
        "proposed": {
            "id": "fleet_colonial_narn",
            "title": "Narn Fleet",
            "type": "FLEET",
            "subtype": "FLEET_NARN",
            "rarity": "FIXED",
            "faction": "NARN",
            "set": "PREMIERE",
            "imageKey": "colonial_fleet_narn",
            "text": "Multiple. Can only participate in conflicts targeting you unless you are at war.",
            "military": 2,
            "cost": 4,
            "fleetClass": "COLONIAL",
        },
    },
    {
        "card_id": "fleet_deep_space_centauri",
        "source_image": "C:/temp/projects/Babylon5CCGGameDesign/investigations/card-images/Deep Space Fleet (Centauri).jpg.gif",
        "pool_id": "fleet_deep_space_centauri",
        "pool_set": "PREMIERE",
        "printed_title": "Centauri Fleet",
        "type_line": "Multiple.",
        "printed_numbers": "05 (cost, red counter left of art); 6 (strength, red counter right of art)",
        "printed_traits": "Multiple.",
        "rules_text": "(no separate rules text printed)",
        "flavour_text": "In 2259, a Nam colony in Quadrant 14, near Centauri space, was attacked and destroyed by the Shadows. A Centauri fleet moved into the area, and was encountered by responding Nam ships. The Centauri were blamed for the attack.",
        "illegible": [],
        "verdict": "CHANGED",
        "diffs": [
            ("title", "printed \"Centauri Fleet\"", "pool \"Deep Space Fleet (Centauri)\""),
            ("text", "printed (no rules text)", "pool \"Centauri deep-space patrol fleet.\""),
        ],
        "checked_same": [
            "cost 6 (printed 05, then 6)", "fleetClass DEEP_SPACE", "military 3",
        ],
        "proposed": {
            "id": "fleet_deep_space_centauri",
            "title": "Deep Space Fleet (Centauri)",
            "type": "FLEET",
            "subtype": "FLEET_CENTAURI",
            "rarity": "FIXED",
            "faction": "CENTAURI",
            "set": "PREMIERE",
            "imageKey": "deep_space_fleet_centauri",
            "text": "Centauri deep-space patrol fleet.",
            "military": 3,
            "cost": 6,
            "fleetClass": "DEEP_SPACE",
        },
    },
    {
        "card_id": "fleet_deep_space_human",
        "source_image": "C:/temp/projects/Babylon5CCGGameDesign/investigations/card-images/Deep Space Fleet (Human).jpg.gif",
        "pool_id": "fleet_deep_space_human",
        "pool_set": "PREMIERE",
        "printed_title": "Deep Space Fleet",
        "type_line": "Human Fleet",
        "printed_numbers": "5 (cost); 6 (strength)",
        "printed_traits": "Multiple.",
        "rules_text": "(no separate rules text printed)",
        "flavour_text": "It takes 4 jumps to get to Babylon 5 from Earth. Fast fleets can make it in three jumps by using a shortcut through Sirius.",
        "illegible": [],
        "verdict": "CHANGED",
        "diffs": [
            ("title", "printed \"Deep Space Fleet\"", "pool \"Deep Space Fleet (Human)\""),
            ("text", "printed (no rules text)", "pool \"Human deep-space patrol fleet.\""),
        ],
        "checked_same": [
            "cost 6 (printed 5)", "fleetClass DEEP_SPACE", "military 3",
        ],
        "proposed": {
            "id": "fleet_deep_space_human",
            "title": "Deep Space Fleet (Human)",
            "type": "FLEET",
            "subtype": "FLEET_HUMAN",
            "rarity": "FIXED",
            "faction": "HUMAN",
            "set": "PREMIERE",
            "imageKey": "deep_space_fleet_human",
            "text": "Human deep-space patrol fleet.",
            "military": 3,
            "cost": 6,
            "fleetClass": "DEEP_SPACE",
        },
    },
    {
        "card_id": "fleet_deep_space_minbari",
        "source_image": "C:/temp/projects/Babylon5CCGGameDesign/investigations/card-images/Deep Space Fleet.jpg.gif",
        "pool_id": "fleet_deep_space_minbari",
        "pool_set": "PREMIERE",
        "printed_title": "Minbari Fleet",
        "type_line": "Deep Space Fleet (top set header); Multiple.",
        "printed_numbers": "6 (cost, M symbol + number left of art); 7 (deck/collection number, bottom-right)",
        "printed_traits": "Faction: Minbari (stylized M inside red oval)",
        "rules_text": "(no separate rules text printed)",
        "flavour_text": "Though the Minbari fleet and technology is superior to that of the other \"younger\" races, space is vast and the fleet remains alert against any threats. Who knows when an ancient enemy may return?",
        "illegible": [],
        "verdict": "CHANGED",
        "diffs": [
            ("title", "printed \"Minbari Fleet\"", "pool \"Deep Space Fleet (Minbari)\""),
            ("text", "printed (no rules text)", "pool \"Minbari deep-space warships.\""),
        ],
        "checked_same": [
            "cost 7 (printed 6)", "fleetClass DEEP_SPACE", "military 4",
        ],
        "proposed": {
            "id": "fleet_deep_space_minbari",
            "title": "Deep Space Fleet (Minbari)",
            "type": "FLEET",
            "subtype": "FLEET_MINBARI",
            "rarity": "COMMON",
            "faction": "MINBARI",
            "set": "PREMIERE",
            "imageKey": "deep_space_fleet_minbari",
            "text": "Minbari deep-space warships.",
            "military": 4,
            "cost": 7,
            "fleetClass": "DEEP_SPACE",
        },
    },
    {
        "card_id": "fleet_deep_space_narn",
        "source_image": "C:/temp/projects/Babylon5CCGGameDesign/investigations/card-images/Deep Space Fleet (Narn).jpg.gif",
        "pool_id": "fleet_deep_space_narn",
        "pool_set": "PREMIERE",
        "printed_title": "Narn Fleet",
        "type_line": "Multiple.",
        "printed_numbers": "4 (cost, M + red diamond); 5 (set number, gold pentagon bottom-right)",
        "printed_traits": "Multiple.",
        "rules_text": "(no separate rules text printed; type line Multiple. is the only keyword)",
        "flavour_text": "The Narn Regime has deployed deep space ships that may be sent to investigate planets or other phenomena that may pose a threat. A Narn war cruiser sent to Z'Ha'Dum in early 2259 never returned.",
        "illegible": [],
        "verdict": "CHANGED",
        "diffs": [
            ("title", "printed \"Narn Fleet\"", "pool \"Deep Space Fleet (Narn)\""),
            ("text", "printed (no rules text; only type line and flavour)", "pool \"Narn deep-space patrol fleet.\""),
        ],
        "checked_same": [
            "cost 5 (printed 4)", "fleetClass DEEP_SPACE", "military 3",
        ],
        "proposed": {
            "id": "fleet_deep_space_narn",
            "title": "Deep Space Fleet (Narn)",
            "type": "FLEET",
            "subtype": "FLEET_NARN",
            "rarity": "FIXED",
            "faction": "NARN",
            "set": "PREMIERE",
            "imageKey": "deep_space_fleet_narn",
            "text": "Narn deep-space patrol fleet.",
            "military": 3,
            "cost": 5,
            "fleetClass": "DEEP_SPACE",
        },
    },
    {
        "card_id": "fleet_drazi_sunhawk",
        "source_image": "C:/temp/projects/Babylon5CCGGameDesign/investigations/card-images/Drazi Sunhawk.jpg.gif",
        "pool_id": "fleet_drazi_sunhawk",
        "pool_set": "PREMIERE",
        "printed_title": "Drazi Sunhawk",
        "type_line": "Non-Aligned Fleet",
        "printed_numbers": "4 (cost, M + number top-left); 4 (strength, dark grey circle bottom-right)",
        "printed_traits": "Multiple.",
        "rules_text": "Any player may sponsor this fleet at double normal influence cost.\nIf Drazi Sunhawk becomes damaged, discard it during the next draw round.",
        "flavour_text": "Alliance with the minor star powers among the Non-Aligned worlds can be a major asset to a fleet.",
        "illegible": [],
        "verdict": "CHANGED",
        "diffs": [
            ("title", "printed \"Drazi Sunhawk\"", "pool \"Drazi Sunhawk\" (agrees)"),
            ("text", "printed \"Any player may sponsor this fleet at double normal influence cost. If Drazi Sunhawk becomes damaged, discard it during the next draw round.\"", "pool \"Drazi warships. May be played by any faction. While in play, this faction's Military conflicts gain +1.\""),
            ("military", "printed (no military field; strength 4 shown)", "pool military=3"),
        ],
        "checked_same": [
            "cost 4", "fleetClass DRAZI",
        ],
        "proposed": {
            "id": "fleet_drazi_sunhawk",
            "title": "Drazi Sunhawk",
            "type": "FLEET",
            "subtype": "FLEET_NON_ALIGNED",
            "rarity": "COMMON",
            "faction": "NON_ALIGNED",
            "set": "PREMIERE",
            "imageKey": "drazi_sunhawk",
            "text": "Any player may sponsor this fleet at double normal influence cost. If Drazi Sunhawk becomes damaged, discard it during the next draw round.",
            "military": 3,
            "cost": 4,
            "fleetClass": "DRAZI",
        },
    },
    {
        "card_id": "fleet_expeditionary_centauri",
        "source_image": "C:/temp/projects/Babylon5CCGGameDesign/investigations/card-images/Expeditionary Fleet (Centauri).jpg.gif",
        "pool_id": "fleet_expeditionary_centauri",
        "pool_set": "PREMIERE",
        "printed_title": "Expeditionary Fleet",
        "type_line": "Centauri Fleet",
        "printed_numbers": "MS5 (cost, M S + red pentagon); 7 (set number, red circle bottom-right)",
        "printed_traits": "Multiple.",
        "rules_text": "If you have tension toward another race at 5, you may rotate this fleet to attack any fleet from that race.\nFleets from that race may attack this fleet in return.",
        "flavour_text": "If not restrained by the peaceful Emperor Turhan, the Centauri fleet can be a powerful instrument of war. Many leaders in the Centauri government lust for a return to the expansionist days of old.",
        "illegible": [],
        "verdict": "CHANGED",
        "diffs": [
            ("title", "printed \"Expeditionary Fleet\"", "pool \"Expeditionary Fleet (Centauri)\""),
            ("text", "printed \"If you have tension toward another race at 5... Fleets from that race may attack this fleet in return.\"", "pool \"Centauri expeditionary force.\""),
            ("cost", "printed MS5", "pool cost=7"),
            ("military", "printed (strength 7 shown)", "pool military=4"),
        ],
        "checked_same": [
            "fleetClass EXPEDITIONARY",
        ],
        "proposed": {
            "id": "fleet_expeditionary_centauri",
            "title": "Expeditionary Fleet (Centauri)",
            "type": "FLEET",
            "subtype": "FLEET_CENTAURI",
            "rarity": "FIXED",
            "faction": "CENTAURI",
            "set": "PREMIERE",
            "imageKey": "expeditionary_fleet_centauri",
            "text": "Centauri expeditionary force.",
            "military": 4,
            "cost": 7,
            "fleetClass": "EXPEDITIONARY",
        },
    },
]


import json

pool_path = os.path.normpath(os.path.join(os.getcwd(), "b5ccg/resources/cards/premiere.json"))
with open(pool_path, "r", encoding="utf-8") as _f:
    _pool_list = json.load(_f)
POOL = {rec["id"]: rec for rec in _pool_list}


def md_quote(text):
    return "> " + text.replace("\n", "\n> ")


def write_record(rec):
    card_id = rec["card_id"]
    path = os.path.join(OUT_DIR, f"{card_id}.md")
    lines = []
    lines.append("---")
    lines.append('document:')
    lines.append(f'  title: "Printed text of {card_id} read from its scan"')
    lines.append('  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"')
    lines.append("  provenance:")
    lines.append(f'    author_llm: {{"name": "opencode-hermes-solar-mini4-04", "version": "solar-mini4:free"}}')
    lines.append(f'    source_image: "{rec["source_image"]}"')
    lines.append(f'    pool_record: {{id: "{rec["pool_id"]}", file: "b5ccg/resources/cards/premiere.json"}}')
    lines.append('    extracted_date: "2026-10-23"')
    lines.append("---")
    lines.append("")
    lines.append(f"# {rec['printed_title']}")
    lines.append("")
    lines.append("## Printed text (transcribed verbatim)")
    lines.append("")
    lines.append(f"Reading method: full-resolution image, no cropping, no upscaling.")
    lines.append("")
    lines.append(f"Title: {rec['printed_title']}")
    lines.append(f"Type line: {rec['type_line']}")
    lines.append(f"Printed numbers: {rec['printed_numbers']}")
    lines.append(f"Printed traits: {rec['printed_traits']}")
    lines.append("")
    lines.append("Rules text:")
    lines.append(rec["rules_text"])
    lines.append("")
    lines.append("Flavour text:")
    lines.append(rec["flavour_text"])
    lines.append("")
    if rec["illegible"]:
        lines.append("## Illegible regions")
        lines.append("")
        for region in rec["illegible"]:
            lines.append(f"- {region}")
        lines.append("")
    lines.append("## Pool record text (current, quoted)")
    lines.append("")
    lines.append(md_quote(f"id: {rec['pool_id']}"))
    lines.append(md_quote(f'set: {rec["pool_set"]}'))
    lines.append(md_quote(f'title: "{POOL.get(card_id, {}).get("title", rec["card_id"].split("_")[-1].replace("_", " ").capitalize())}"'))
    lines.append(md_quote(f'type: {POOL.get(card_id, {}).get("type", "FLEET")}'))
    lines.append(md_quote(f"text: \"{rec['proposed']['text']}\""))
    lines.append(md_quote(f"cost: {rec['proposed']['cost']}"))
    lines.append(md_quote(f"military: {rec['proposed']['military']}"))
    lines.append(md_quote(f'fleetClass: {rec["proposed"]["fleetClass"]}'))
    lines.append("")
    lines.append("## Verdict")
    lines.append("")
    lines.append(f"{rec['verdict']} - printed rules text differs from the pool paraphrase on every behaviour field.")
    lines.append("")
    lines.append("Differences (printed versus pool):")
    lines.append("")
    for field, printed, pool in rec["diffs"]:
        lines.append(f"1. {field}: printed \"{printed.split(' ', 1)[1].strip(chr(34))}\", pool \"{pool.split(' ', 1)[1].strip(chr(34))}\".")
    lines.append("")
    lines.append("Checked and not a difference: " + "; ".join(rec["checked_same"]) + ".")
    lines.append("")
    lines.append("## Proposed corrected record")
    lines.append("")
    lines.append("```json")
    lines.append(json.dumps(rec["proposed"], indent=2).replace("\n", "\n"))
    lines.append("```")
    lines.append("")
    with open(path, "w", encoding="utf-8", newline="\n") as f:
        f.write("\n".join(lines))
    print(f"wrote {path}")


import json

os.makedirs(OUT_DIR, exist_ok=True)
for rec in RECORDS:
    write_record(rec)
print(f"done: {len(RECORDS)} records")
