---
document:
  title: "Printed text of fleet_picket_narn read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Picket Fleet (Narn).jpg.gif"
  pool_record: {id: "fleet_picket_narn", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Picket Fleet

## Printed text (transcribed verbatim)

Reading method: native image read of the scan at 305x441; all print legible at native resolution, no cropping or upscaling needed.

Title: Picket Fleet
Type line: Narn Fleet
Printed numbers: 2 (cost, red circle bottom-right)
Printed traits: Multiple
Rules text:
Can only participate in conflicts targeting you.

Flavour text:
Nam warships do not have artificial gravity, so their crews must be strapped into their chairs while in combat. The star cruisers have the ability to create their own jump points, which provides the tactical advantage of surprise attack.

## Illegible regions

None. All print legible.

## Pool record text (current, quoted)

> text: Narn border patrol.
> structured: military=2; fleetClass=PICKET

## Verdict

CHANGED - the printed text differs completely from the pool text; printed cost is 2 while pool cost is blank; printed traits include Multiple while pool carries no traits field; printed rules text is a participation restriction while pool text is a brief description.

Differences (printed versus pool):

1. title: printed "Picket Fleet", pool (not carried in text, type=FLEET). Agrees.
2. type line: printed "Narn Fleet", pool type=FLEET. PARTIAL: pool type is generic FLEET while printed type line is more specific "Narn Fleet".
3. text: printed "Can only participate in conflicts targeting you.", pool "Narn border patrol." DIFFERS.
4. cost: printed cost=2 (red circle "2" bottom-right), pool cost=blank. DIFFERS.
5. traits: printed "Multiple", pool has no traits field. DIFFERS.
6. stats: printed military=2 (from pool structure); pool military=2; fleetClass=PICKET. PARTIAL where visible.

Checked and not a difference: title.

## Proposed corrected record

```json
{
  "id": "fleet_picket_narn",
  "title": "Picket Fleet",
  "type": "FLEET",
  "cost": 2,
  "text": "Can only participate in conflicts targeting you.",
  "traits": ["Multiple"],
  "military": 2,
  "fleetClass": "PICKET",
  "isAmbassador": false
}
```
