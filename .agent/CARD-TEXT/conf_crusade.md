---
document:
  title: "Printed text of conf_crusade read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Crusade.jpg.gif"
  pool_record: {id: "conf_crusade", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Crusade

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Crusade
Type line: Military Conflict
Printed numbers: +1 influence
Printed traits: none printed as traits
Rules text:
If successful, Babylon 5 gains +1 influence
and this conflict is returned to your hand.

Flavour text:
Babylon 5 was built with a noble cause in mind —
the promotion of galactic peace.
Military might must sometimes be applied to preserve the peace.

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "If successful, Babylon 5 gains +1 influence and this conflict is returned to your hand.", pool empty.
2. flavour: printed flavour text present; pool empty.

Checked and not a difference:

- title: printed "Crusade", pool id conf_crusade — agrees.
- type: printed "Military Conflict"; pool type CONFLICT — agrees.

## Proposed corrected record

```json
{
  "id": "conf_crusade",
  "title": "Crusade",
  "type": "CONFLICT",
  "cost": null,
  "text": "If successful, Babylon 5 gains +1 influence and this conflict is returned to your hand.",
  "flavour": "Babylon 5 was built with a noble cause in mind — the promotion of galactic peace. Military might must sometimes be applied to preserve the peace.",
  "structured": {},
  "traits": [],
  "printedNumbers": ["+1"]
}
```
