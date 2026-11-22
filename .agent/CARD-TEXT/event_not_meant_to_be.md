---
document:
  title: "Printed text of event_not_meant_to_be read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Not Meant to Be.jpg.gif"
  pool_record: {id: "event_not_meant_to_be", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Not Meant to Be

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Not Meant to Be
Type line: Event
Printed numbers: 2 influence per mark required
Printed traits: none printed as traits
Rules text:
Reverse the printed effect text of an event
played since your last chance to act.
You must apply influence equal to that applied
by the event's player, plus 2 influence per
mark required to play the event.

Flavour text:
"There's only one truth about war. People die."
—John Sheridan

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "Reverse the printed effect text of an event played since your last chance to act. You must apply influence equal to that applied by the event's player, plus 2 influence per mark required to play the event.", pool empty.
2. flavour: printed flavour text present; pool empty.

Checked and not a difference:

- title: printed "Not Meant to Be", pool id event_not_meant_to_be — agrees.
- type: printed "Event"; pool type EVENT — agrees.

## Proposed corrected record

```json
{
  "id": "event_not_meant_to_be",
  "title": "Not Meant to Be",
  "type": "EVENT",
  "cost": null,
  "text": "Reverse the printed effect text of an event played since your last chance to act. You must apply influence equal to that applied by the event's player, plus 2 influence per mark required to play the event.",
  "flavour": "\"There's only one truth about war. People die.\" —John Sheridan",
  "structured": {},
  "traits": [],
  "printedNumbers": ["2"]
}
```
