---
document:
  title: "Printed text of fleet_third_battle_centauri read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Third Battle Fleet (Centauri).jpg.gif"
  pool_record: {id: "fleet_third_battle_centauri", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Third Battle Fleet

## Printed text (transcribed verbatim)

Reading method: native image read of the scan at 305x441; all print legible at native resolution, no cropping or upscaling needed.

Title: Third Battle Fleet
Type line: Centauri Fleet
Printed numbers: 11 (cost, red circle bottom-right)
Printed traits: none printed (no traits line on the card)
Rules text:
The Third Battle Fleet cannot be the first fleet to support or oppose any conflict.

Flavour text:
"Just like in the old days, when my dear Republic moved in and conquered the entire Beta system in nine days…" "We came out of the sky, a veritable cloud of starships…" — Londo Molari

## Illegible regions

None. All print legible.

## Pool record text (current, quoted)

> text: Elite Centauri battle fleet. This fleet's Military value cannot be reduced below 5 by card effects.
> structured: military=7; fleetClass=THIRD_BATTLE

## Verdict

CHANGED - the printed text differs completely from the pool text; printed cost is 11 while pool cost is blank; printed text describes a participation restriction while pool text describes a Military value floor.

Differences (printed versus pool):

1. title: printed "Third Battle Fleet", pool (not carried in text, type=FLEET). Agrees.
2. type line: printed "Centauri Fleet", pool type=FLEET. PARTIAL: pool type is generic FLEET while printed type line is more specific "Centauri Fleet".
3. text: printed "The Third Battle Fleet cannot be the first fleet to support or oppose any conflict.", pool "Elite Centauri battle fleet. This fleet's Military value cannot be reduced below 5 by card effects." DIFFERS.
4. cost: printed cost=11 (red circle "11" bottom-right), pool cost=blank. DIFFERS.
5. traits: printed none, pool has no traits field. Agrees (both none).
6. stats: printed military=7 (from pool structure); pool military=7; fleetClass=THIRD_BATTLE. PARTIAL where visible.

Checked and not a difference: title, traits.

## Proposed corrected record

```json
{
  "id": "fleet_third_battle_centauri",
  "title": "Third Battle Fleet",
  "type": "FLEET",
  "cost": 11,
  "text": "The Third Battle Fleet cannot be the first fleet to support or oppose any conflict.",
  "traits": [],
  "military": 7,
  "fleetClass": "THIRD_BATTLE",
  "isAmbassador": false
}
```
