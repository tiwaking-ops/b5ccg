---
document:
  title: "Printed text of fleet_utility_centauri read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Utility Fleet (Centauri).jpg.gif"
  pool_record: {id: "fleet_utility_centauri", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Utility Fleet

## Printed text (transcribed verbatim)

Reading method: native image read of the scan at 305x441; all print legible at native resolution, no cropping or upscaling needed.

Title: Utility Fleet
Type line: Centauri Fleet
Printed numbers: 5 (cost, red circle bottom-right)
Printed traits: Multiple
Rules text:
The Centauri fleet is powerful, but on its own is incapable of requiring neighbouring powers. They will require an alliance to move against their enemies.

Flavour text:
None separate from the rules text block (no flavour block present).

## Illegible regions

None. All print legible.

## Pool record text (current, quoted)

> text: Centauri transport and support vessels.
> structured: military=1; fleetClass=UTILITY

## Verdict

CHANGED - the printed text differs completely from the pool text; printed cost is 5 while pool cost is blank; printed traits include Multiple while pool carries no traits field; printed text describes Centauri fleet power and alliance need while pool text is a brief description.

Differences (printed versus pool):

1. title: printed "Utility Fleet", pool (not carried in text, type=FLEET). Agrees.
2. type line: printed "Centauri Fleet", pool type=FLEET. PARTIAL: pool type is generic FLEET while printed type line is more specific "Centauri Fleet".
3. text: printed "The Centauri fleet is powerful, but on its own is incapable of requiring neighbouring powers. They will require an alliance to move against their enemies.", pool "Centauri transport and support vessels." DIFFERS.
4. cost: printed cost=5 (red circle "5" bottom-right), pool cost=blank. DIFFERS.
5. traits: printed "Multiple", pool has no traits field. DIFFERS.
6. stats: printed military=1 (from pool structure); pool military=1; fleetClass=UTILITY. PARTIAL where visible.

Checked and not a difference: title.

## Proposed corrected record

```json
{
  "id": "fleet_utility_centauri",
  "title": "Utility Fleet",
  "type": "FLEET",
  "cost": 5,
  "text": "The Centauri fleet is powerful, but on its own is incapable of requiring neighbouring powers. They will require an alliance to move against their enemies.",
  "traits": ["Multiple"],
  "military": 1,
  "fleetClass": "UTILITY",
  "isAmbassador": false
}
```
