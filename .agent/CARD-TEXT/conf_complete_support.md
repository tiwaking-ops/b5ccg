---
document:
  title: "Printed text of conf_complete_support read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Complete Support.jpg.gif"
  pool_record: {id: "conf_complete_support", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Complete Support

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Complete Support
Type line: Diplomacy Conflict
Printed numbers: +1 Diplomacy, 5 (unrest threshold)
Printed traits: none printed as traits
Rules text:
Each character of your race gains +1
Diplomacy while this conflict is being resolved.
If this conflict succeeds by at least
five times your unrest, alter one of
your tensions to any level you desire.

Flavour text:
Babylon 5's population can reach 250,000.
Their cooperation can mean success or failure for any leader.
An ambassador can whip up popular support for a cause
that may oppose the goals of the station's commanding officer.

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "Each character of your race gains +1 Diplomacy while this conflict is being resolved. If this conflict succeeds by at least five times your unrest, alter one of your tensions to any level you desire.", pool empty.
2. flavour: printed flavour text present; pool empty.

Checked and not a difference:

- title: printed "Complete Support", pool id conf_complete_support — agrees.
- type: printed "Diplomacy Conflict"; pool type CONFLICT — agrees.

## Proposed corrected record

```json
{
  "id": "conf_complete_support",
  "title": "Complete Support",
  "type": "CONFLICT",
  "cost": null,
  "text": "Each character of your race gains +1 Diplomacy while this conflict is being resolved. If this conflict succeeds by at least five times your unrest, alter one of your tensions to any level you desire.",
  "flavour": "Babylon 5's population can reach 250,000. Their cooperation can mean success or failure for any leader. An ambassador can whip up popular support for a cause that may oppose the goals of the station's commanding officer.",
  "structured": {},
  "traits": [],
  "printedNumbers": ["+1", "5"]
}
```
