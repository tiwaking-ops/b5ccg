---
document:
  title: "Printed text of event_political_realignment read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Political Realignment.jpg.gif"
  pool_record: {id: "event_political_realignment", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Political Realignment

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Political Realignment
Type line: Event
Printed numbers: 1 (unrest), 5 (in bottom-right corner circle)
Printed traits: none printed as traits
Rules text:
Increase or decrease
one race's unrest by 1.

Flavour text:
In politics, those vying for power may
conspire against their allies for personal gain.
An ancient Earth president once advised,
"Trust but verify."

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "Increase or decrease one race's unrest by 1.", pool empty.
2. flavour: printed flavour text present; pool empty.
3. structured: pool empty; printed card has cost "5" in corner circle.

Checked and not a difference:

- title: printed "Political Realignment", pool id event_political_realignment — agrees.
- type: printed "Event"; pool type EVENT — agrees.

## Proposed corrected record

```json
{
  "id": "event_political_realignment",
  "title": "Political Realignment",
  "type": "EVENT",
  "cost": 5,
  "text": "Increase or decrease one race's unrest by 1.",
  "flavour": "In politics, those vying for power may conspire against their allies for personal gain. An ancient Earth president once advised, \"Trust but verify.\"",
  "structured": {},
  "traits": [],
  "printedNumbers": ["1", "5"]
}
```
