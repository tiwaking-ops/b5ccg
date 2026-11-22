---
document:
  title: "Printed text of event_exploration read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\sorted\event_exploration.jpg"
  pool_record: {id: "event_exploration", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Exploration

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; image is a high-resolution JPEG (386,685 bytes). Text box legible.

Title: Exploration
Type line: Event
Printed numbers: none printed as numbers in rules text
Printed traits: none printed as traits
Rules text:
Target a location. Look at the top card
of any player's deck. You may put that card
on the bottom of that deck.

Flavour text:
The unknown is not something to be feared.
It is something to be explored.

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "Target a location. Look at the top card of any player's deck. You may put that card on the bottom of that deck.", pool empty.
2. flavour: printed flavour text present; pool empty.

Checked and not a difference:

- title: printed "Exploration", pool id event_exploration — agrees.
- type: printed "Event"; pool type EVENT — agrees.

## Proposed corrected record

```json
{
  "id": "event_exploration",
  "title": "Exploration",
  "type": "EVENT",
  "cost": null,
  "text": "Target a location. Look at the top card of any player's deck. You may put that card on the bottom of that deck.",
  "flavour": "The unknown is not something to be feared. It is something to be explored.",
  "structured": {},
  "traits": [],
  "printedNumbers": []
}
```
