---
document:
  title: "Printed text of event_accident read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Accident.jpg.gif"
  pool_record: {id: "event_accident", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Accident

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Accident
Type line: Event
Printed numbers: 1 point of damage; 3 (in bottom-right corner circle)
Printed traits: none printed as traits
Rules text:
Target one character or fleet.
Target suffers 1 point of damage.

Flavour text:
Although highly advanced technology is required to fly the spacesways,
equipment is still subject to the fundamental laws of physics.
Parts do break down, sometimes unexpectedly.
The wrong part malfunctioning at the wrong time
can have disastrous consequences.

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "Target one character or fleet. Target suffers 1 point of damage.", pool empty.
2. flavour: printed flavour text present; pool empty.
3. structured: pool empty; printed card has cost "3" in corner circle.

Checked and not a difference:

- title: printed "Accident", pool id event_accident — agrees.
- type: printed "Event"; pool type EVENT — agrees.

## Proposed corrected record

```json
{
  "id": "event_accident",
  "title": "Accident",
  "type": "EVENT",
  "cost": 3,
  "text": "Target one character or fleet. Target suffers 1 point of damage.",
  "flavour": "Although highly advanced technology is required to fly the spacesways, equipment is still subject to the fundamental laws of physics. Parts do break down, sometimes unexpectedly. The wrong part malfunctioning at the wrong time can have disastrous consequences.",
  "structured": {},
  "traits": [],
  "printedNumbers": ["1", "3"]
}
```
