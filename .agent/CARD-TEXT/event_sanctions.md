---
document:
  title: "Printed text of event_sanctions read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Sanctions.jpg.gif"
  pool_record: {id: "event_sanctions", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Sanctions

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Sanctions
Type line: Event
Printed numbers: 1 (in bottom-right corner circle)
Printed traits: none printed as traits
Rules text:
All players may use Diplomacy
to support or oppose
a target Military conflict.

Flavour text:
The Babylon 5 advisory council may vote collectively
to impose sanctions, or may choose to act individually
if no consensus can be reached.
These greater star powers have the military and political
might to force lesser powers to comply with the law.

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "All players may use Diplomacy to support or oppose a target Military conflict.", pool empty.
2. flavour: printed flavour text present; pool empty.
3. structured: pool empty; printed card has cost "1" in corner circle.

Checked and not a difference:

- title: printed "Sanctions", pool id event_sanctions — agrees.
- type: printed "Event"; pool type EVENT — agrees.

## Proposed corrected record

```json
{
  "id": "event_sanctions",
  "title": "Sanctions",
  "type": "EVENT",
  "cost": 1,
  "text": "All players may use Diplomacy to support or oppose a target Military conflict.",
  "flavour": "The Babylon 5 advisory council may vote collectively to impose sanctions, or may choose to act individually if no consensus can be reached. These greater star powers have the military and political might to force lesser powers to comply with the law.",
  "structured": {},
  "traits": [],
  "printedNumbers": ["1"]
}
```
