---
document:
  title: "Printed text of event_universe_today_feature read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Universe Today Feature.jpg.gif"
  pool_record: {id: "event_universe_today_feature", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Universe Today Feature

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Universe Today Feature
Type line: Event
Printed numbers: 1 (in bottom-right corner circle)
Printed traits: none printed as traits
Rules text:
Increase or decrease one other race's
tension toward one any race by 1.

Flavour text:
Universe Today is a major daily newspaper.
It is dispensed from kiosks capable
of customizing the paper's contents for the reader.
The paper is recyclable at the same kiosk.

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "Increase or decrease one other race's tension toward one any race by 1.", pool empty.
2. flavour: printed flavour text present; pool empty.
3. structured: pool empty; printed card has cost "1" in corner circle.

Checked and not a difference:

- title: printed "Universe Today Feature", pool id event_universe_today_feature — agrees.
- type: printed "Event"; pool type EVENT — agrees.

## Proposed corrected record

```json
{
  "id": "event_universe_today_feature",
  "title": "Universe Today Feature",
  "type": "EVENT",
  "cost": 1,
  "text": "Increase or decrease one other race's tension toward one any race by 1.",
  "flavour": "Universe Today is a major daily newspaper. It is dispensed from kiosks capable of customizing the paper's contents for the reader. The paper is recyclable at the same kiosk.",
  "structured": {},
  "traits": [],
  "printedNumbers": ["1", "1"]
}
```
