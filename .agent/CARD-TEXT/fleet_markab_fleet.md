---
document:
  title: "Printed text of fleet_markab_fleet read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL)", version: "nemotron-3.5-super-vl-free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Markab Fleet.jpg.gif"
  pool_record: {id: "fleet_markab_fleet", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-25"
---

# Markab Fleet

## Printed text (transcribed verbatim)

Reading method: read natively at full resolution; no cropping or upscaling needed - all print is legible.

Title: Markab Fleet
Type line: Non-Aligned Fleet
Printed numbers: cost=4; military=3
Printed traits: (none visible)
Rules text:
Any player may sponsor this fleet at double normal influence cost.
This fleet ignores 2 points of damage from each attack.

Flavour text:
The Non-Aligned Worlds have many conflicting interests.
To bring them into a military campaign as an ally is a significant achievement.

## Illegible regions

(none - all print legible)

## Pool record text (current, quoted)

--- fleet_markab_fleet  [premiere]  type=FLEET  cost=4 ---
  text: Markab warships. May be played by any faction. +1 Military for each other Non-Aligned fleet in play.
  structured: military=3; fleetClass=MARKAB

## Verdict

CHANGED - printed rules text differs substantially from the pool record text; military and cost match.

Differences (printed versus pool):

1. rules text: printed "Any player may sponsor this fleet at double normal influence cost. This fleet ignores 2 points of damage from each attack.", pool "Markab warships. May be played by any faction. +1 Military for each other Non-Aligned fleet in play."

Checked and not a difference:

- title: printed "Markab Fleet" agrees with pool id fleet_markab_fleet.
- type: printed "Non-Aligned Fleet" type line agrees with pool type=FLEET (fleetClass=MARKAB in pool matches Non-Aligned).
- cost: printed 4 agrees with pool cost=4.
- military: printed 3 agrees with pool military=3.
- traits: printed has no visible traits; pool has no traits field - agree.

## Proposed corrected record

```json
{
  "id": "fleet_markab_fleet",
  "file": "b5ccg/resources/cards/premiere.json",
  "title": "Markab Fleet",
  "type": "FLEET",
  "cost": 4,
  "military": 3,
  "text": "Any player may sponsor this fleet at double normal influence cost. This fleet ignores 2 points of damage from each attack.",
  "fleetClass": "MARKAB",
  "flavour": "The Non-Aligned Worlds have many conflicting interests. To bring them into a military campaign as an ally is a significant achievement."
}
```
