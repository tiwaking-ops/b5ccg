---
document:
  title: "Printed text of event_you_are_not_ready read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\You Are Not Ready.jpg.gif"
  pool_record: {id: "event_you_are_not_ready", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# You Are Not Ready

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: You Are Not Ready
Type line: Event
Printed numbers: 3 Vorlon Marks, 2 influence, 1 (in bottom-right corner circle)
Printed traits: none printed as traits
Rules text:
Requires 3 Vorlon Marks to play.
Discard 1 conflict in play.
It does not resolve.
The Vorlons gain 2 influence.

Flavour text:
"You are not ready for immortality."
—Kosh

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "Requires 3 Vorlon Marks to play. Discard 1 conflict in play. It does not resolve. The Vorlons gain 2 influence.", pool empty.
2. flavour: printed flavour text present; pool empty.
3. structured: pool empty; printed card has cost "1" in corner circle.

Checked and not a difference:

- title: printed "You Are Not Ready", pool id event_you_are_not_ready — agrees.
- type: printed "Event"; pool type EVENT — agrees.

## Proposed corrected record

```json
{
  "id": "event_you_are_not_ready",
  "title": "You Are Not Ready",
  "type": "EVENT",
  "cost": 1,
  "text": "Requires 3 Vorlon Marks to play. Discard 1 conflict in play. It does not resolve. The Vorlons gain 2 influence.",
  "flavour": "\"You are not ready for immortality.\" —Kosh",
  "structured": {},
  "traits": [],
  "printedNumbers": ["3", "2", "1"]
}
```
