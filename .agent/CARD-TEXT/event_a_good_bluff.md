---
document:
  title: "Printed text of event_a_good_bluff read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\A Good Bluff.jpg.gif"
  pool_record: {id: "event_a_good_bluff", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# A Good Bluff

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: A Good Bluff
Type line: Event
Printed numbers: 1 (in bottom-right corner circle)
Printed traits: none printed as traits
Rules text:
All players may use Diplomacy
to support or oppose
a target Intrigue conflict.

Flavour text:
The abilities of an ambassador should not be underestimated.
They are far more than just diplomats.
Many have prior military experience,
and a diplomatic mission also
engages in intelligence gathering as well.

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "All players may use Diplomacy to support or oppose a target Intrigue conflict.", pool empty.
2. flavour: printed flavour text present; pool empty.
3. structured: pool empty; printed card has cost "1" in corner circle.

Checked and not a difference:

- title: printed "A Good Bluff", pool id event_a_good_bluff — agrees.
- type: printed "Event"; pool type EVENT — agrees.

## Proposed corrected record

```json
{
  "id": "event_a_good_bluff",
  "title": "A Good Bluff",
  "type": "EVENT",
  "cost": 1,
  "text": "All players may use Diplomacy to support or oppose a target Intrigue conflict.",
  "flavour": "The abilities of an ambassador should not be underestimated. They are far more than just diplomats. Many have prior military experience, and a diplomatic mission also engages in intelligence gathering as well.",
  "structured": {},
  "traits": [],
  "printedNumbers": ["1"]
}
```
