---
document:
  title: "Printed text of event_who_are_you read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Who Are You.jpg.gif"
  pool_record: {id: "event_who_are_you", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Who Are You?

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Who Are You?
Type line: Event
Printed numbers: +1 influence per mark taken
Printed traits: none printed as traits
Rules text:
Any player who wishes rotates his ambassador.
Each ambassador who
rotates gains a Vorlon Mark.
The Vorlons gain +1 influence
for each mark taken.

Flavour text:
Those with a destiny must be sure of themselves and their purpose.
If their motivations are not pure, then they
may not be the right person to lead a cause.

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "Any player who wishes rotates his ambassador. Each ambassador who rotates gains a Vorlon Mark. The Vorlons gain +1 influence for each mark taken.", pool empty.
2. flavour: printed flavour text present; pool empty.

Checked and not a difference:

- title: printed "Who Are You?", pool id event_who_are_you — agrees.
- type: printed "Event"; pool type EVENT — agrees.

## Proposed corrected record

```json
{
  "id": "event_who_are_you",
  "title": "Who Are You?",
  "type": "EVENT",
  "cost": null,
  "text": "Any player who wishes rotates his ambassador. Each ambassador who rotates gains a Vorlon Mark. The Vorlons gain +1 influence for each mark taken.",
  "flavour": "Those with a destiny must be sure of themselves and their purpose. If their motivations are not pure, then they may not be the right person to lead a cause.",
  "structured": {},
  "traits": [],
  "printedNumbers": ["+1"]
}
```
