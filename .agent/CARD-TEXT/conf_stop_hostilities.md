---
document:
  title: "Printed text of conf_stop_hostilities read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Stop Hostilities.jpg.gif"
  pool_record: {id: "conf_stop_hostilities", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Stop Hostilities

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Stop Hostilities
Type line: Diplomacy Conflict
Printed numbers: 5 influence, +1 tension drop
Printed traits: none printed as traits
Rules text:
Target two players at war. If this conflict
succeeds, hold a Babylon 5 vote. If the vote
passes, and if each player's influence is lower
than Babylon 5's influence, the war ends.
If the conflict succeeds by 10 or more,
the players' tensions toward each other drop by 1.

Flavour text:
Babylon 5 was founded to be a place where
the galaxy's races could agree upon an equitable peace.
The combined power of a majority of the star powers on the Babylon 5
Advisory Council may be enough to stop a war.

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "Target two players at war. If this conflict succeeds, hold a Babylon 5 vote. If the vote passes, and if each player's influence is lower than Babylon 5's influence, the war ends. If the conflict succeeds by 10 or more, the players' tensions toward each other drop by 1.", pool empty.
2. flavour: printed flavour text present; pool empty.

Checked and not a difference:

- title: printed "Stop Hostilities", pool id conf_stop_hostilities — agrees.
- type: printed "Diplomacy Conflict"; pool type CONFLICT — agrees.

## Proposed corrected record

```json
{
  "id": "conf_stop_hostilities",
  "title": "Stop Hostilities",
  "type": "CONFLICT",
  "cost": null,
  "text": "Target two players at war. If this conflict succeeds, hold a Babylon 5 vote. If the vote passes, and if each player's influence is lower than Babylon 5's influence, the war ends. If the conflict succeeds by 10 or more, the players' tensions toward each other drop by 1.",
  "flavour": "Babylon 5 was founded to be a place where the galaxy's races could agree upon an equitable peace. The combined power of a majority of the star powers on the Babylon 5 Advisory Council may be enough to stop a war.",
  "structured": {},
  "traits": [],
  "printedNumbers": ["5", "+1", "10", "1"]
}
```
