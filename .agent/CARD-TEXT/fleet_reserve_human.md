---
document:
  title: "Printed text of fleet_reserve_human read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Reserve Fleet (Human).jpg.gif"
  pool_record: {id: "fleet_reserve_human", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Reserve Fleet

## Printed text (transcribed verbatim)

Reading method: native image read of the scan at 305x441; all print legible at native resolution, no cropping or upscaling needed.

Title: Reserve Fleet
Type line: Human Fleet
Printed numbers: 5 (cost, red circle bottom-right), 5 (tension threshold)
Printed traits: none printed (no traits line on the card)
Rules text:
You may only sponsor this fleet if you have a tension of 5 toward another race.

Flavour text:
The Earth fleet had to be almost completely rebuilt after its near total annihilation in the Earth-Minbari War.

## Illegible regions

None. All print legible.

## Pool record text (current, quoted)

> text: Human reserve fleet. This fleet may be brought into play during the Aftermath phase.
> structured: military=3; fleetClass=RESERVE

## Verdict

CHANGED - the printed text differs completely from the pool text; printed cost is 5 while pool cost is blank; printed text describes a sponsorship restriction while pool text describes an Aftermath phase mechanic.

Differences (printed versus pool):

1. title: printed "Reserve Fleet", pool (not carried in text, type=FLEET). Agrees.
2. type line: printed "Human Fleet", pool type=FLEET. PARTIAL: pool type is generic FLEET while printed type line is more specific "Human Fleet".
3. text: printed "You may only sponsor this fleet if you have a tension of 5 toward another race.", pool "Human reserve fleet. This fleet may be brought into play during the Aftermath phase." DIFFERS.
4. cost: printed cost=5 (red circle "5" bottom-right), pool cost=blank. DIFFERS.
5. traits: printed none, pool has no traits field. Agrees (both none).
6. stats: printed military=3 (from pool structure); pool military=3; fleetClass=RESERVE. PARTIAL where visible.

Checked and not a difference: title, traits.

## Proposed corrected record

```json
{
  "id": "fleet_reserve_human",
  "title": "Reserve Fleet",
  "type": "FLEET",
  "cost": 5,
  "text": "You may only sponsor this fleet if you have a tension of 5 toward another race.",
  "traits": [],
  "military": 3,
  "fleetClass": "RESERVE",
  "isAmbassador": false
}
```
