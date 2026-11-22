---
document:
  title: "Printed text of fleet_homeworld_centauri read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL)", version: "nemotron-3.5-super-vl-free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Homeworld Fleet (Centauri).jpg.gif"
  pool_record: {id: "fleet_homeworld_centauri", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-25"
---

# Homeworld Fleet (Centauri)

## Printed text (transcribed verbatim)

Reading method: read natively at full resolution; no cropping or upscaling needed - all print is legible.

Title: Homeworld Fleet
Type line: Centauri Fleet
Printed numbers: cost=7; military=6
Printed traits: (none visible)
Rules text:
Can only participate in conflicts targeting you.

Flavour text:
A Centauri battle cruiser is the official transport for the Emperor of the Centauri Republic.
In 2259, Emperor Turhan came to Babylon 5 aboard his ship, escorted by other ships in the fleet.

## Illegible regions

(none - all print legible)

## Pool record text (current, quoted)

--- fleet_homeworld_centauri  [premiere]  type=FLEET  cost=7 ---
  text: Centauri homeworld defense fleet.
  structured: military=6; fleetClass=HOMEWORLD

## Verdict

CHANGED - printed rules text differs from the pool record text; military and cost match.

Differences (printed versus pool):

1. rules text: printed "Can only participate in conflicts targeting you.", pool "Centauri homeworld defense fleet."

Checked and not a difference:

- title: printed "Homeworld Fleet" agrees with pool id fleet_homeworld_centauri.
- type: printed "Centauri Fleet" type line agrees with pool type=FLEET.
- cost: printed 7 agrees with pool cost=7.
- military: printed 6 agrees with pool military=6.
- traits: printed has no visible traits; pool has no traits field - agree.

## Proposed corrected record

```json
{
  "id": "fleet_homeworld_centauri",
  "file": "b5ccg/resources/cards/premiere.json",
  "title": "Homeworld Fleet",
  "type": "FLEET",
  "cost": 7,
  "military": 6,
  "text": "Can only participate in conflicts targeting you.",
  "fleetClass": "HOMEWORLD",
  "flavour": "A Centauri battle cruiser is the official transport for the Emperor of the Centauri Republic. In 2259, Emperor Turhan came to Babylon 5 aboard his ship, escorted by other ships in the fleet."
}
```
