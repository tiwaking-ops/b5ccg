---
document:
  title: "Printed text of fleet_homeworld_human read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL)", version: "nemotron-3.5-super-vl-free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Homeworld Fleet (Human).jpg.gif"
  pool_record: {id: "fleet_homeworld_human", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-25"
---

# Homeworld Fleet (Human)

## Printed text (transcribed verbatim)

Reading method: read natively at full resolution; no cropping or upscaling needed - all print is legible.

Title: Homeworld Fleet
Type line: Human Fleet
Printed numbers: cost=6; military=6
Printed traits: (none visible)
Rules text:
Can only participate in conflicts targeting you.

Flavour text:
The Chief of Operations of Earth Force is Admiral Jason Ashwin Singh, stationed at EarthDome.

## Illegible regions

(none - all print legible)

## Pool record text (current, quoted)

--- fleet_homeworld_human  [premiere]  type=FLEET  cost=6 ---
  text: Earth defense fleet.
  structured: military=6; fleetClass=HOMEWORLD

## Verdict

CHANGED - printed rules text differs from the pool record text; military and cost match.

Differences (printed versus pool):

1. rules text: printed "Can only participate in conflicts targeting you.", pool "Earth defense fleet."

Checked and not a difference:

- title: printed "Homeworld Fleet" agrees with pool id fleet_homeworld_human.
- type: printed "Human Fleet" type line agrees with pool type=FLEET.
- cost: printed 6 agrees with pool cost=6.
- military: printed 6 agrees with pool military=6.
- traits: printed has no visible traits; pool has no traits field - agree.

## Proposed corrected record

```json
{
  "id": "fleet_homeworld_human",
  "file": "b5ccg/resources/cards/premiere.json",
  "title": "Homeworld Fleet",
  "type": "FLEET",
  "cost": 6,
  "military": 6,
  "text": "Can only participate in conflicts targeting you.",
  "fleetClass": "HOMEWORLD",
  "flavour": "The Chief of Operations of Earth Force is Admiral Jason Ashwin Singh, stationed at EarthDome."
}
```
