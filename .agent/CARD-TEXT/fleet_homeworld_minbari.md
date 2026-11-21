---
document:
  title: "Printed text of fleet_homeworld_minbari read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL)", version: "nemotron-3.5-super-vl-free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Homeworld Fleet.jpg.gif"
  pool_record: {id: "fleet_homeworld_minbari", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-25"
---

# Homeworld Fleet (Minbari)

## Printed text (transcribed verbatim)

Reading method: read natively at full resolution; no cropping or upscaling needed - all print is legible.

Title: Homeworld Fleet
Type line: Minbari Fleet
Printed numbers: cost=8; military=7
Printed traits: (none visible)
Rules text:
Can only participate in conflicts targeting you.

Flavour text:
A highly spiritual and disciplined people, the Minbari as a rule do not attack other races without cause.
In the last Great War, they led the fight to stop the Shadows.

## Illegible regions

(none - all print legible)

## Pool record text (current, quoted)

--- fleet_homeworld_minbari  [premiere]  type=FLEET  cost=8 ---
  text: Minbar defense fleet.
  structured: military=7; fleetClass=HOMEWORLD

## Verdict

CHANGED - printed rules text differs from the pool record text; military and cost match.

Differences (printed versus pool):

1. rules text: printed "Can only participate in conflicts targeting you.", pool "Minbar defense fleet."

Checked and not a difference:

- title: printed "Homeworld Fleet" agrees with pool id fleet_homeworld_minbari.
- type: printed "Minbari Fleet" type line agrees with pool type=FLEET.
- cost: printed 8 agrees with pool cost=8.
- military: printed 7 agrees with pool military=7.
- traits: printed has no visible traits; pool has no traits field - agree.

## Proposed corrected record

```json
{
  "id": "fleet_homeworld_minbari",
  "file": "b5ccg/resources/cards/premiere.json",
  "title": "Homeworld Fleet",
  "type": "FLEET",
  "cost": 8,
  "military": 7,
  "text": "Can only participate in conflicts targeting you.",
  "fleetClass": "HOMEWORLD",
  "flavour": "A highly spiritual and disciplined people, the Minbari as a rule do not attack other races without cause. In the last Great War, they led the fight to stop the Shadows."
}
```
