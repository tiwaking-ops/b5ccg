---
document:
  title: "Printed text of fleet_second_battle_human read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Second Battle Fleet (Human).jpg.gif"
  pool_record: {id: "fleet_second_battle_human", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Second Battle Fleet

## Printed text (transcribed verbatim)

Reading method: native image read of the scan at 305x441; all print legible at native resolution, no cropping or upscaling needed.

Title: Second Battle Fleet
Type line: Human Fleet
Printed numbers: 10 (cost, red circle bottom-right)
Printed traits: none printed (no traits line on the card)
Rules text:
EarthForce ships not only patrol to keep the peace, but also engage in deep space exploration. The ships have to be heavily supplied as they may not return to known space for years.

Flavour text:
None separate from the rules text block (no flavour block present).

## Illegible regions

None. All print legible.

## Pool record text (current, quoted)

> text: Human reserve battle fleet.
> structured: military=5; fleetClass=SECOND_BATTLE

## Verdict

CHANGED - the printed text differs completely from the pool text; printed cost is 10 while pool cost is blank; printed text describes EarthForce patrol and exploration while pool text is a brief description.

Differences (printed versus pool):

1. title: printed "Second Battle Fleet", pool (not carried in text, type=FLEET). Agrees.
2. type line: printed "Human Fleet", pool type=FLEET. PARTIAL: pool type is generic FLEET while printed type line is more specific "Human Fleet".
3. text: printed "EarthForce ships not only patrol to keep the peace, but also engage in deep space exploration. The ships have to be heavily supplied as they may not return to known space for years.", pool "Human reserve battle fleet." DIFFERS.
4. cost: printed cost=10 (red circle "10" bottom-right), pool cost=blank. DIFFERS.
5. traits: printed none, pool has no traits field. Agrees (both none).
6. stats: printed military=5 (from pool structure); pool military=5; fleetClass=SECOND_BATTLE. PARTIAL where visible.

Checked and not a difference: title, traits.

## Proposed corrected record

```json
{
  "id": "fleet_second_battle_human",
  "title": "Second Battle Fleet",
  "type": "FLEET",
  "cost": 10,
  "text": "EarthForce ships not only patrol to keep the peace, but also engage in deep space exploration. The ships have to be heavily supplied as they may not return to known space for years.",
  "traits": [],
  "military": 5,
  "fleetClass": "SECOND_BATTLE",
  "isAmbassador": false
}
```
