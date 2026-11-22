---
document:
  title: "Printed text of conf_terrorist_bombings read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Terrorist Bombings.jpg.gif"
  pool_record: {id: "conf_terrorist_bombings", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Terrorist Bombings

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Terrorist Bombings
Type line: Intrigue Conflict
Printed numbers: 2 lowest totals, 2 highest totals
Printed traits: none printed as traits
Rules text:
Any player may be supported in this conflict.
The ambassadors belonging to the players with
the two lowest generated totals take damage
equal to the difference between their individual
totals and the highest individual total.
If there is a tie for second lowest total,
all tied players' ambassadors also take damage.

Flavour text:
"It's nothing personal, it's just the times."
—Carson

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "Any player may be supported in this conflict. The ambassadors belonging to the players with the two lowest generated totals take damage equal to the difference between their individual totals and the highest individual total. If there is a tie for second lowest total, all tied players' ambassadors also take damage.", pool empty.
2. flavour: printed flavour text present; pool empty.

Checked and not a difference:

- title: printed "Terrorist Bombings", pool id conf_terrorist_bombings — agrees.
- type: printed "Intrigue Conflict"; pool type CONFLICT — agrees.

## Proposed corrected record

```json
{
  "id": "conf_terrorist_bombings",
  "title": "Terrorist Bombings",
  "type": "CONFLICT",
  "cost": null,
  "text": "Any player may be supported in this conflict. The ambassadors belonging to the players with the two lowest generated totals take damage equal to the difference between their individual totals and the highest individual total. If there is a tie for second lowest total, all tied players' ambassadors also take damage.",
  "flavour": "\"It's nothing personal, it's just the times.\" —Carson",
  "structured": {},
  "traits": [],
  "printedNumbers": []
}
```
