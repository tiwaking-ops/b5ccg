---
document:
  title: "Printed text of event_changing_opinion read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\sorted\event_changing_opinion.jpg"
  pool_record: {id: "event_changing_opinion", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Changing Opinion

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; image is a high-resolution JPEG (378,951 bytes). Text box legible but smaller print required careful reading.

Title: Changing Opinion
Type line: Event
Printed numbers: none printed as numbers in rules text
Printed traits: none printed as traits
Rules text:
Target an opponent's character. That character
cannot support or oppose conflicts for the rest of
the turn.

Flavour text:
Sometimes the best way to win an argument
is to change your opponent's mind.

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "Target an opponent's character. That character cannot support or oppose conflicts for the rest of the turn.", pool empty.
2. flavour: printed flavour text present; pool empty.

Checked and not a difference:

- title: printed "Changing Opinion", pool id event_changing_opinion — agrees.
- type: printed "Event"; pool type EVENT — agrees.

## Proposed corrected record

```json
{
  "id": "event_changing_opinion",
  "title": "Changing Opinion",
  "type": "EVENT",
  "cost": null,
  "text": "Target an opponent's character. That character cannot support or oppose conflicts for the rest of the turn.",
  "flavour": "Sometimes the best way to win an argument is to change your opponent's mind.",
  "structured": {},
  "traits": [],
  "printedNumbers": []
}
```
