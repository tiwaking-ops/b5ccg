---
document:
  title: "Printed text of event_rally_to_the_cause read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Rally to the Cause.jpg.gif"
  pool_record: {id: "event_rally_to_the_cause", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Rally to the Cause

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Rally to the Cause
Type line: Event
Printed numbers: none printed as numbers in rules text
Printed traits: none printed as traits
Rules text:
Apply any amount of influence.
Remove that amount of severe damage
tokens from cards you control.

Flavour text:
Babylon 5 can be a powerful influence on resolving disputes,
if its commanding officer can be persuaded to take sides.

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "Apply any amount of influence. Remove that amount of severe damage tokens from cards you control.", pool empty.
2. flavour: printed flavour text present; pool empty.

Checked and not a difference:

- title: printed "Rally to the Cause", pool id event_rally_to_the_cause — agrees.
- type: printed "Event"; pool type EVENT — agrees.

## Proposed corrected record

```json
{
  "id": "event_rally_to_the_cause",
  "title": "Rally to the Cause",
  "type": "EVENT",
  "cost": null,
  "text": "Apply any amount of influence. Remove that amount of severe damage tokens from cards you control.",
  "flavour": "Babylon 5 can be a powerful influence on resolving disputes, if its commanding officer can be persuaded to take sides.",
  "structured": {},
  "traits": [],
  "printedNumbers": []
}
```
