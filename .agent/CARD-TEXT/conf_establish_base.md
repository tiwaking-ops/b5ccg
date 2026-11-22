---
document:
  title: "Printed text of conf_establish_base read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Establish Base.jpg.gif"
  pool_record: {id: "conf_establish_base", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Establish Base

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Establish Base
Type line: Military Conflict
Printed numbers: 2 influence lost, +1 Military, +1 additional Military
Printed traits: none printed as traits
Rules text:
If any fleet attacks occur during this conflict,
Babylon 5 loses 2 influence.
If successful, this conflict becomes a faction
enhancement for you. While in play, your fleets
gain +1 Military, and gain an additional +1 Military
while you are the target of a Military conflict.

Flavour text:
Military powers deploy outposts and bases to help support their fleets.
Destruction of a base impedes the ability of ships
to replenish their supplies and effect repairs.

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "If any fleet attacks occur during this conflict, Babylon 5 loses 2 influence. If successful, this conflict becomes a faction enhancement for you. While in play, your fleets gain +1 Military, and gain an additional +1 Military while you are the target of a Military conflict.", pool empty.
2. flavour: printed flavour text present; pool empty.

Checked and not a difference:

- title: printed "Establish Base", pool id conf_establish_base — agrees.
- type: printed "Military Conflict"; pool type CONFLICT — agrees.

## Proposed corrected record

```json
{
  "id": "conf_establish_base",
  "title": "Establish Base",
  "type": "CONFLICT",
  "cost": null,
  "text": "If any fleet attacks occur during this conflict, Babylon 5 loses 2 influence. If successful, this conflict becomes a faction enhancement for you. While in play, your fleets gain +1 Military, and gain an additional +1 Military while you are the target of a Military conflict.",
  "flavour": "Military powers deploy outposts and bases to help support their fleets. Destruction of a base impedes the ability of ships to replenish their supplies and effect repairs.",
  "structured": {},
  "traits": [],
  "printedNumbers": ["2", "+1", "+1"]
}
```
