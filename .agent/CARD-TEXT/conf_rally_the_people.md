---
document:
  title: "Printed text of conf_rally_the_people read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Rally the People.jpg.gif"
  pool_record: {id: "conf_rally_the_people", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Rally the People

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Rally the People
Type line: Diplomacy Conflict
Printed numbers: 1 Destiny Mark, 1 per game, 15 points, +1 influence
Printed traits: none printed as traits
Rules text:
Requires a Destiny Mark for you to initiate
this conflict. Each player may only play
this conflict once per game. Only characters
of your race may participate in this conflict.
For each 15 points by which this conflict
succeeds, gain +1 influence.

Flavour text:
The Ka'Ri, the ruling circles in Nam society,
are both political rulers and religious leaders.

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "Requires a Destiny Mark for you to initiate this conflict. Each player may only play this conflict once per game. Only characters of your race may participate in this conflict. For each 15 points by which this conflict succeeds, gain +1 influence.", pool empty.
2. flavour: printed flavour text present; pool empty.

Checked and not a difference:

- title: printed "Rally the People", pool id conf_rally_the_people — agrees.
- type: printed "Diplomacy Conflict"; pool type CONFLICT — agrees.

## Proposed corrected record

```json
{
  "id": "conf_rally_the_people",
  "title": "Rally the People",
  "type": "CONFLICT",
  "cost": null,
  "text": "Requires a Destiny Mark for you to initiate this conflict. Each player may only play this conflict once per game. Only characters of your race may participate in this conflict. For each 15 points by which this conflict succeeds, gain +1 influence.",
  "flavour": "The Ka'Ri, the ruling circles in Nam society, are both political rulers and religious leaders.",
  "structured": {},
  "traits": [],
  "printedNumbers": ["1", "1", "15", "+1"]
}
```
