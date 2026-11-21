---
document:
  title: "Printed text of fleet_second_battle_centauri read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Second Battle Fleet (Centauri).jpg.gif"
  pool_record: {id: "fleet_second_battle_centauri", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Second Battle Fleet

## Printed text (transcribed verbatim)

Reading method: native image read of the scan at 305x441; all print legible at native resolution, no cropping or upscaling needed.

Title: Second Battle Fleet
Type line: Centauri Fleet
Printed numbers: 10 (cost, red circle bottom-right)
Printed traits: none printed (no traits line on the card)
Rules text:
The fleet position of Grand Fleet Admiral is an ancestral position of great honor, with a life of training from birth in the noble house Dromo.

Flavour text:
None separate from the rules text block (no flavour block present).

## Illegible regions

None. All print legible.

## Pool record text (current, quoted)

> text: Centauri reserve battle fleet.
> structured: military=5; fleetClass=SECOND_BATTLE

## Verdict

CHANGED - the printed text differs completely from the pool text; printed cost is 10 while pool cost is blank; printed text describes Grand Fleet Admiral heritage while pool text is a brief description.

Differences (printed versus pool):

1. title: printed "Second Battle Fleet", pool (not carried in text, type=FLEET). Agrees.
2. type line: printed "Centauri Fleet", pool type=FLEET. PARTIAL: pool type is generic FLEET while printed type line is more specific "Centauri Fleet".
3. text: printed "The fleet position of Grand Fleet Admiral is an ancestral position of great honor, with a life of training from birth in the noble house Dromo.", pool "Centauri reserve battle fleet." DIFFERS.
4. cost: printed cost=10 (red circle "10" bottom-right), pool cost=blank. DIFFERS.
5. traits: printed none, pool has no traits field. Agrees (both none).
6. stats: printed military=5 (from pool structure); pool military=5; fleetClass=SECOND_BATTLE. PARTIAL where visible.

Checked and not a difference: title, traits.

## Proposed corrected record

```json
{
  "id": "fleet_second_battle_centauri",
  "title": "Second Battle Fleet",
  "type": "FLEET",
  "cost": 10,
  "text": "The fleet position of Grand Fleet Admiral is an ancestral position of great honor, with a life of training from birth in the noble house Dromo.",
  "traits": [],
  "military": 5,
  "fleetClass": "SECOND_BATTLE",
  "isAmbassador": false
}
```
