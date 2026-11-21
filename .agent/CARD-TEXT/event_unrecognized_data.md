---
document:
  title: "Printed text of event_unrecognized_data read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Unrecognition Data.jpg.gif"
  pool_record: {id: "event_unrecognized_data", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Unrecognized Data

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Unrecognized Data
Type line: Event
Printed numbers: 1 (in bottom-right corner circle)
Printed traits: none printed as traits
Rules text:
Target a fleet.
The target fleet cannot be attacked
for the rest of the turn.

Flavour text:
Although modern weapons are formidable, highly advanced
alien technology may confuse the targeting systems.
In fact, some ships may not even register
on scanners because of their stealth technology.

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "Target a fleet. The target fleet cannot be attacked for the rest of the turn.", pool empty.
2. flavour: printed flavour text present; pool empty.
3. structured: pool empty; printed card has cost "1" in corner circle.

Checked and not a difference:

- title: printed "Unrecognized Data", pool id event_unrecognized_data — agrees.
- type: printed "Event"; pool type EVENT — agrees.

## Proposed corrected record

```json
{
  "id": "event_unrecognized_data",
  "title": "Unrecognized Data",
  "type": "EVENT",
  "cost": 1,
  "text": "Target a fleet. The target fleet cannot be attacked for the rest of the turn.",
  "flavour": "Although modern weapons are formidable, highly advanced alien technology may confuse the targeting systems. In fact, some ships may not even register on scanners because of their stealth technology.",
  "structured": {},
  "traits": [],
  "printedNumbers": ["1"]
}
```
