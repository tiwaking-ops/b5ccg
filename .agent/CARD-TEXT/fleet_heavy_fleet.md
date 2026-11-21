---
document:
  title: "Printed text of fleet_heavy_fleet read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL)", version: "nemotron-3.5-super-vl-free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Heavy Fleet.jpg.gif"
  pool_record: {id: "fleet_heavy_fleet", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-25"
---

# Heavy Fleet

## Printed text (transcribed verbatim)

Reading method: read natively at full resolution; no cropping or upscaling needed - all print is legible.

Title: Heavy Fleet
Type line: Narn Fleet
Printed numbers: cost=7; military=7
Printed traits: Multiple.
Rules text:
Narn forces have been improved considerably in recent years.
After their liberation from Centauri occupation,
the Narn began building a vast military capable
of defending them from another invasion.
That force is now being used offensively as well.

Flavour text:
(none separate from rules text on this card)

## Illegible regions

(none - all print legible)

## Pool record text (current, quoted)

--- fleet_heavy_fleet  [premiere]  type=FLEET  cost=7 ---
  text: Narn heavy warships. Rotate: cancel one Military Enhancement played by an opponent this conflict.
  structured: military=6; fleetClass=HEAVY

## Verdict

CHANGED - printed text, military value, and traits differ from the pool record.

Differences (printed versus pool):

1. rules text: printed "Narn forces have been improved considerably in recent years. After their liberation from Centauri occupation, the Narn began building a vast military capable of defending them from another invasion. That force is now being used offensively as well.", pool "Narn heavy warships. Rotate: cancel one Military Enhancement played by an opponent this conflict."
2. military: printed 7, pool military=6.
3. traits: printed "Multiple.", pool has no traits field at all.

Checked and not a difference:

- title: printed "Heavy Fleet" agrees with the pool id fleet_heavy_fleet (title "Heavy Fleet").
- type: printed "Narn Fleet" type line agrees with pool type=FLEET (fleetClass differs: printed none explicit, pool HEAVY - but this is the pool's structured field, not printed).
- cost: printed 7 agrees with pool cost=7.

## Proposed corrected record

```json
{
  "id": "fleet_heavy_fleet",
  "file": "b5ccg/resources/cards/premiere.json",
  "title": "Heavy Fleet",
  "type": "FLEET",
  "cost": 7,
  "military": 7,
  "text": "Narn forces have been improved considerably in recent years. After their liberation from Centauri occupation, the Narn began building a vast military capable of defending them from another invasion. That force is now being used offensively as well.",
  "traits": ["Multiple."],
  "fleetClass": "HEAVY"
}
```
