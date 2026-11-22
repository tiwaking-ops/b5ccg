---
document:
  title: "Printed text of conf_court_the_rebellious read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Court the Rebellious.jpg.gif"
  pool_record: {id: "conf_court_the_rebellious", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Court the Rebellious

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Court the Rebellious
Type line: Intrigue Conflict
Printed numbers: 5 (succeeds by threshold)
Printed traits: none printed as traits
Rules text:
If you win the conflict by 5 or more,
this conflict becomes a faction enhancement
for you which, when you sponsor a character
loyal to a race besides your own, reduces
the character's cost by his race's unrest.

Flavour text:
Most ambassadors understand the concept of realpolitik.
Although the races may hate one another
or have conflicting goals, when minor objectives
coincide they may work together in mutual interest.

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "If you win the conflict by 5 or more, this conflict becomes a faction enhancement for you which, when you sponsor a character loyal to a race besides your own, reduces the character's cost by his race's unrest.", pool empty.
2. flavour: printed flavour text present; pool empty.

Checked and not a difference:

- title: printed "Court the Rebellious", pool id conf_court_the_rebellious — agrees.
- type: printed "Intrigue Conflict"; pool type CONFLICT — agrees.

## Proposed corrected record

```json
{
  "id": "conf_court_the_rebellious",
  "title": "Court the Rebellious",
  "type": "CONFLICT",
  "cost": null,
  "text": "If you win the conflict by 5 or more, this conflict becomes a faction enhancement for you which, when you sponsor a character loyal to a race besides your own, reduces the character's cost by his race's unrest.",
  "flavour": "Most ambassadors understand the concept of realpolitik. Although the races may hate one another or have conflicting goals, when minor objectives coincide they may work together in mutual interest.",
  "structured": {},
  "traits": [],
  "printedNumbers": ["5"]
}
```
