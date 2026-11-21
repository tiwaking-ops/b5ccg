---
document:
  title: "Printed text of fleet_picket_human read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL)", version: "nemotron-3.5-super-vl-free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Picket Fleet (Human).jpg.gif"
  pool_record: {id: "fleet_picket_human", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-25"
---

# Picket Fleet (Human)

## Printed text (transcribed verbatim)

Reading method: read natively at full resolution; no cropping or upscaling needed - all print is legible.

Title: Picket Fleet
Type line: Human Fleet
Printed numbers: cost=3; military=2
Printed traits: Multiple.
Rules text:
Can only participate in conflicts targeting you.

Flavour text:
Officers of EarthForce's different divisions can be distinguished by the colors of their uniforms.
Command staff wear blue,
marines or ground troops wear an olive / brown color,
and the security and police forces wear gray.

## Illegible regions

(none - all print legible)

## Pool record text (current, quoted)

--- fleet_picket_human  [premiere]  type=FLEET  cost=3 ---
  text: Basic Human border patrol.
  structured: military=2; fleetClass=PICKET

## Verdict

CHANGED - printed rules text differs from the pool record text; printed trait "Multiple." is absent from the pool (pool has no traits field at all).

Differences (printed versus pool):

1. rules text: printed "Can only participate in conflicts targeting you.", pool "Basic Human border patrol."
2. traits: printed "Multiple.", pool has no traits field at all.

Checked and not a difference:

- title: printed "Picket Fleet" agrees with pool id fleet_picket_human.
- type: printed "Human Fleet" type line agrees with pool type=FLEET (fleetClass=PICKET in pool matches Picket Fleet).
- cost: printed 3 agrees with pool cost=3.
- military: printed 2 agrees with pool military=2.

## Proposed corrected record

```json
{
  "id": "fleet_picket_human",
  "file": "b5ccg/resources/cards/premiere.json",
  "title": "Picket Fleet",
  "type": "FLEET",
  "cost": 3,
  "military": 2,
  "text": "Can only participate in conflicts targeting you.",
  "traits": ["Multiple."],
  "fleetClass": "PICKET",
  "flavour": "Officers of EarthForce's different divisions can be distinguished by the colors of their uniforms. Command staff wear blue, marines or ground troops wear an olive / brown color, and the security and police forces wear gray."
}
```
