---
document:
  title: "Printed text of event_early_warning read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Early Warning.jpg.gif"
  pool_record: {id: "event_early_warning", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Early Warning

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Early Warning
Type line: Event
Printed numbers: 2 (Vorlon Marks threshold), +1 influence
Printed traits: none printed as traits
Rules text:
Rotate a character with
2 or more Vorlon Marks.
Apply the Vorlon's influence
as opposition to a target Intrigue conflict.
The Vorlons then gain +1 influence.

Flavour text:
"A human imprisons one of us? Intolerable."
—Ulkesh

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "Rotate a character with 2 or more Vorlon Marks. Apply the Vorlon's influence as opposition to a target Intrigue conflict. The Vorlons then gain +1 influence.", pool empty.
2. flavour: printed flavour text present; pool empty.

Checked and not a difference:

- title: printed "Early Warning", pool id event_early_warning — agrees.
- type: printed "Event"; pool type EVENT — agrees.

## Proposed corrected record

```json
{
  "id": "event_early_warning",
  "title": "Early Warning",
  "type": "EVENT",
  "cost": null,
  "text": "Rotate a character with 2 or more Vorlon Marks. Apply the Vorlon's influence as opposition to a target Intrigue conflict. The Vorlons then gain +1 influence.",
  "flavour": "\"A human imprisons one of us? Intolerable.\" —Ulkesh",
  "structured": {},
  "traits": [],
  "printedNumbers": ["2", "+1"]
}
```
