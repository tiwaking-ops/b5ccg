---
document:
  title: "Printed text of fleet_third_battle_minbari read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Third Battle Fleet.jpg.gif"
  pool_record: {id: "fleet_third_battle_minbari", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Third Battle Fleet

## Printed text (transcribed verbatim)

Reading method: native image read of the scan at 305x441; all print legible at native resolution, no cropping or upscaling needed.

Title: Third Battle Fleet
Type line: Minbari Fleet
Printed numbers: 10 (cost, red circle bottom-right)
Printed traits: none printed (no traits line on the card)
Rules text:
The Minbari fleet has the most advanced military technology of any major star power (except for highly evolved races like the Vorlons and Shadows). In a straight-up fight, no other race possesses the technology to defeat them.

Flavour text:
None separate from the rules text block (no flavour block present).

## Illegible regions

None. All print legible.

## Pool record text (current, quoted)

> text: Minbari veteran battle fleet.
> structured: military=6; fleetClass=THIRD_BATTLE

## Verdict

CHANGED - the printed text differs completely from the pool text; printed cost is 10 while pool cost is blank; printed text describes Minbari military technology superiority while pool text is a brief description.

Differences (printed versus pool):

1. title: printed "Third Battle Fleet", pool (not carried in text, type=FLEET). Agrees.
2. type line: printed "Minbari Fleet", pool type=FLEET. PARTIAL: pool type is generic FLEET while printed type line is more specific "Minbari Fleet".
3. text: printed "The Minbari fleet has the most advanced military technology of any major star power (except for highly evolved races like the Vorlons and Shadows). In a straight-up fight, no other race possesses the technology to defeat them.", pool "Minbari veteran battle fleet." DIFFERS.
4. cost: printed cost=10 (red circle "10" bottom-right), pool cost=blank. DIFFERS.
5. traits: printed none, pool has no traits field. Agrees (both none).
6. stats: printed military=6 (from pool structure); pool military=6; fleetClass=THIRD_BATTLE. PARTIAL where visible.

Checked and not a difference: title, traits.

## Proposed corrected record

```json
{
  "id": "fleet_third_battle_minbari",
  "title": "Third Battle Fleet",
  "type": "FLEET",
  "cost": 10,
  "text": "The Minbari fleet has the most advanced military technology of any major star power (except for highly evolved races like the Vorlons and Shadows). In a straight-up fight, no other race possesses the technology to defeat them.",
  "traits": [],
  "military": 6,
  "fleetClass": "THIRD_BATTLE",
  "isAmbassador": false
}
```
