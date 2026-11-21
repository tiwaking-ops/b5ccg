---
document:
  title: "Printed text of event_strategic_reassignment read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Strategic Reassignment.jpg.gif"
  pool_record: {id: "event_strategic_reassignment", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Strategic Reassignment

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Strategic Reassignment
Type line: Event
Printed numbers: 1 (in bottom-right corner circle)
Printed traits: none printed as traits
Rules text:
Target one of your characters leading a fleet.
He is no longer leading the fleet,
but he remains rotated.

Flavour text:
Commanding officers may be reassigned for a variety of reasons.
The military command may simply prefer
another officer's skills in leading an assault,
or that officer may be needed elsewhere.

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "Target one of your characters leading a fleet. He is no longer leading the fleet, but he remains rotated.", pool empty.
2. flavour: printed flavour text present; pool empty.
3. structured: pool empty; printed card has cost "1" in corner circle.

Checked and not a difference:

- title: printed "Strategic Reassignment", pool id event_strategic_reassignment — agrees.
- type: printed "Event"; pool type EVENT — agrees.

## Proposed corrected record

```json
{
  "id": "event_strategic_reassignment",
  "title": "Strategic Reassignment",
  "type": "EVENT",
  "cost": 1,
  "text": "Target one of your characters leading a fleet. He is no longer leading the fleet, but he remains rotated.",
  "flavour": "Commanding officers may be reassigned for a variety of reasons. The military command may simply prefer another officer's skills in leading an assault, or that officer may be needed elsewhere.",
  "structured": {},
  "traits": [],
  "printedNumbers": ["1"]
}
```
