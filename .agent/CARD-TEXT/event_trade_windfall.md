---
document:
  title: "Printed text of event_trade_windfall read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Trade Windfall.jpg.gif"
  pool_record: {id: "event_trade_windfall", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Trade Windfall

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Trade Windfall
Type line: Event
Printed numbers: +1 influence, 7 (in bottom-right corner circle)
Printed traits: none printed as traits
Rules text:
Gain +1 influence if you are in
a state of Free Trade with another race.

Flavour text:
The rare mineral Quantum 40 is required
to build jump gates, and is thus one
of the most valuable resources in existence.

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "Gain +1 influence if you are in a state of Free Trade with another race.", pool empty.
2. flavour: printed flavour text present; pool empty.
3. structured: pool empty; printed card has cost "7" in corner circle.

Checked and not a difference:

- title: printed "Trade Windfall", pool id event_trade_windfall — agrees.
- type: printed "Event"; pool type EVENT — agrees.

## Proposed corrected record

```json
{
  "id": "event_trade_windfall",
  "title": "Trade Windfall",
  "type": "EVENT",
  "cost": 7,
  "text": "Gain +1 influence if you are in a state of Free Trade with another race.",
  "flavour": "The rare mineral Quantum 40 is required to build jump gates, and is thus one of the most valuable resources in existence.",
  "structured": {},
  "traits": [],
  "printedNumbers": ["+1", "7"]
}
```
