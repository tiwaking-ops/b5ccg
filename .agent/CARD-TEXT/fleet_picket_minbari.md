---
document:
  title: "Printed text of fleet_picket_minbari read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL)", version: "nemotron-3.5-super-vl-free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Picket Fleet.jpg.gif"
  pool_record: {id: "fleet_picket_minbari", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-25"
---

# Picket Fleet (Minbari)

## Printed text (transcribed verbatim)

Reading method: read natively at full resolution; no cropping or upscaling needed - all print is legible.

Title: Picket Fleet
Type line: Minbari Fleet
Printed numbers: cost=4; military=3
Printed traits: Multiple.
Rules text:
Can only participate in conflicts targeting you.

Flavour text:
Minbari ships have artificial gravity, and have had it for some time.
This gives them an advantage over the Hurons.
Centauri, Narn, and the other lesser powers.

## Illegible regions

(none - all print legible)

## Pool record text (current, quoted)

--- fleet_picket_minbari  [premiere]  type=FLEET  cost=4 ---
  text: Minbari border patrol.
  structured: military=3; fleetClass=PICKET

## Verdict

CHANGED - printed rules text differs from the pool record text; printed trait "Multiple." is absent from the pool (pool has no traits field at all).

Differences (printed versus pool):

1. rules text: printed "Can only participate in conflicts targeting you.", pool "Minbari border patrol."
2. traits: printed "Multiple.", pool has no traits field at all.

Checked and not a difference:

- title: printed "Picket Fleet" agrees with pool id fleet_picket_minbari.
- type: printed "Minbari Fleet" type line agrees with pool type=FLEET (fleetClass=PICKET in pool matches Picket Fleet).
- cost: printed 4 agrees with pool cost=4.
- military: printed 3 agrees with pool military=3.

## Proposed corrected record

```json
{
  "id": "fleet_picket_minbari",
  "file": "b5ccg/resources/cards/premiere.json",
  "title": "Picket Fleet",
  "type": "FLEET",
  "cost": 4,
  "military": 3,
  "text": "Can only participate in conflicts targeting you.",
  "traits": ["Multiple."],
  "fleetClass": "PICKET",
  "flavour": "Minbari ships have artificial gravity, and have had it for some time. This gives them an advantage over the Hurons. Centauri, Narn, and the other lesser powers."
}
```
