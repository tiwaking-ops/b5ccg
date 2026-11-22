---
document:
  title: "Printed text of enh_fleet_support_base read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Fleet Support Base.jpg.gif"
  pool_record: {id: "enh_fleet_support_base", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-25"
---

# Fleet Support Base

## Printed text (transcribed verbatim)

Reading method: read directly from the scan at native resolution; the rules text box is legible at 1x.

Title: Fleet Support Base
Type line: Location Enhancement
Printed numbers: cost 8 (bottom-right circle); "up to 4 total points of damage" in rules text
Printed traits: none printed as a separate trait line
Rules text:

Target one of your locations.
Rotate this enhancement to repair
up to 4 total points of damage
from any combination of fleets you control.

Flavour text:

Military fleets deploy support bases to act as supply depots,
listening posts and communications relays.
Although they don't pose a direct military threat,
they are important targets that an enemy
may destroy to disrupt a foe.

## Illegible regions

None.

## Pool record text (current, quoted)

--- enh_fleet_support_base [premiere] type=ENHANCEMENT cost=8 ---
  text: Attach to a Location card. One fleet associated with this Location gains +2 Military while this card is in play.
  structured: diplomacyBonus=0; intrigueBonus=0; psiBonus=0; militaryBonus=2; leadershipBonus=0

## Verdict

CHANGED - printed text and pool text differ; cost matches (8), type line matches (Location Enhancement), behaviour differs.

Differences (printed versus pool):

1. rules text: printed "Target one of your locations. Rotate this enhancement to repair up to 4 total points of damage from any combination of fleets you control.", pool "Attach to a Location card. One fleet associated with this Location gains +2 Military while this card is in play."
2. structured fields: pool carries militaryBonus=2; printed card has no military bonus on its face (the printed card repairs damage instead).

Checked and not a difference:
- cost: printed 8, pool cost=8. Agrees.
- type line: printed "Location Enhancement", pool type=ENHANCEMENT subtype Location Enhancement. Agrees.
- title: printed "Fleet Support Base", pool id enh_fleet_support_base / title Fleet Support Base. Agrees.

## Proposed corrected record

```json
{
  "id": "enh_fleet_support_base",
  "title": "Fleet Support Base",
  "type": "ENHANCEMENT",
  "subtype": "Location Enhancement",
  "cost": 8,
  "text": "Target one of your locations. Rotate this enhancement to repair up to 4 total points of damage from any combination of fleets you control.",
  "flavour": "Military fleets deploy support bases to act as supply depots, listening posts and communications relays. Although they don't pose a direct military threat, they are important targets that an enemy may destroy to disrupt a foe.",
  "traits": [],
  "diplomacyBonus": 0,
  "intrigueBonus": 0,
  "psiBonus": 0,
  "militaryBonus": 0,
  "leadershipBonus": 0
}
```
