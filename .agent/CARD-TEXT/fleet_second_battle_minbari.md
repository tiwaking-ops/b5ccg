---
document:
  title: "Printed text of fleet_second_battle_minbari read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Second Battle Fleet.jpg.gif"
  pool_record: {id: "fleet_second_battle_minbari", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Second Battle Fleet

## Printed text (transcribed verbatim)

Reading method: native image read of the scan at 305x441; all print legible at native resolution, no cropping or upscaling needed.

Title: Second Battle Fleet
Type line: Minbari Fleet
Printed numbers: 11 (cost, red circle bottom-right)
Printed traits: none printed (no traits line on the card)
Rules text:
Because no other race has military technology superior to the Minbari, other means must be used to achieve victory. John Sheridan destroyed the cruiser Black Star by seeding an asteroid belt with mines that he could set off by remote control.

Flavour text:
None separate from the rules text block (no flavour block present).

## Illegible regions

None. All print legible.

## Pool record text (current, quoted)

> text: Minbari reserve battle fleet.
> structured: military=6; fleetClass=SECOND_BATTLE

## Verdict

CHANGED - the printed text differs completely from the pool text; printed cost is 11 while pool cost is blank; printed text describes Minbari military superiority and Sheridan's Black Star tactic while pool text is a brief description.

Differences (printed versus pool):

1. title: printed "Second Battle Fleet", pool (not carried in text, type=FLEET). Agrees.
2. type line: printed "Minbari Fleet", pool type=FLEET. PARTIAL: pool type is generic FLEET while printed type line is more specific "Minbari Fleet".
3. text: printed "Because no other race has military technology superior to the Minbari, other means must be used to achieve victory. John Sheridan destroyed the cruiser Black Star by seeding an asteroid belt with mines that he could set off by remote control.", pool "Minbari reserve battle fleet." DIFFERS.
4. cost: printed cost=11 (red circle "11" bottom-right), pool cost=blank. DIFFERS.
5. traits: printed none, pool has no traits field. Agrees (both none).
6. stats: printed military=6 (from pool structure); pool military=6; fleetClass=SECOND_BATTLE. PARTIAL where visible.

Checked and not a difference: title, traits.

## Proposed corrected record

```json
{
  "id": "fleet_second_battle_minbari",
  "title": "Second Battle Fleet",
  "type": "FLEET",
  "cost": 11,
  "text": "Because no other race has military technology superior to the Minbari, other means must be used to achieve victory. John Sheridan destroyed the cruiser Black Star by seeding an asteroid belt with mines that he could set off by remote control.",
  "traits": [],
  "military": 6,
  "fleetClass": "SECOND_BATTLE",
  "isAmbassador": false
}
```
