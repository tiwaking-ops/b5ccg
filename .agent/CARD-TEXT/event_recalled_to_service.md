---
document:
  title: "Printed text of event_recalled_to_service read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Recalled to Service.jpg.gif"
  pool_record: {id: "event_recalled_to_service", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Recalled to Service

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Recalled to Service
Type line: Event
Printed numbers: 5 (in bottom-right corner circle)
Printed traits: none printed as traits
Rules text:
Select a character in your discard pile.
Show that card to your opponents.
Put that character in your hand.

Flavour text:
"He is the closed circle. He is returning to the beginning."
—Ulkesh

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "Select a character in your discard pile. Show that card to your opponents. Put that character in your hand.", pool empty.
2. flavour: printed flavour text present; pool empty.
3. structured: pool empty; printed card has cost "5" in corner circle.

Checked and not a difference:

- title: printed "Recalled to Service", pool id event_recalled_to_service — agrees.
- type: printed "Event"; pool type EVENT — agrees.

## Proposed corrected record

```json
{
  "id": "event_recalled_to_service",
  "title": "Recalled to Service",
  "type": "EVENT",
  "cost": 5,
  "text": "Select a character in your discard pile. Show that card to your opponents. Put that character in your hand.",
  "flavour": "\"He is the closed circle. He is returning to the beginning.\" —Ulkesh",
  "structured": {},
  "traits": [],
  "printedNumbers": ["5"]
}
```
