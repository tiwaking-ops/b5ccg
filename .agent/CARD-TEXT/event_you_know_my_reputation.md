---
document:
  title: "Printed text of event_you_know_my_reputation read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\You Know My Reputation.jpg.gif"
  pool_record: {id: "event_you_know_my_reputation", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# You Know My Reputation

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: You Know My Reputation
Type line: Event
Printed numbers: 1 per fleet rotated
Printed traits: none printed as traits
Rules text:
For the rest of the turn, your ambassador
gains Diplomacy equal to his Destiny Marks,
Shadow Marks and Vorlon Marks, plus 1 per
fleet you rotate when playing this card.

Flavour text:
There are times when a reputation
for ruthlessness comes in handy.

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "For the rest of the turn, your ambassador gains Diplomacy equal to his Destiny Marks, Shadow Marks and Vorlon Marks, plus 1 per fleet you rotate when playing this card.", pool empty.
2. flavour: printed flavour text present; pool empty.

Checked and not a difference:

- title: printed "You Know My Reputation", pool id event_you_know_my_reputation — agrees.
- type: printed "Event"; pool type EVENT — agrees.

## Proposed corrected record

```json
{
  "id": "event_you_know_my_reputation",
  "title": "You Know My Reputation",
  "type": "EVENT",
  "cost": null,
  "text": "For the rest of the turn, your ambassador gains Diplomacy equal to his Destiny Marks, Shadow Marks and Vorlon Marks, plus 1 per fleet you rotate when playing this card.",
  "flavour": "There are times when a reputation for ruthlessness comes in handy.",
  "structured": {},
  "traits": [],
  "printedNumbers": ["1"]
}
```
