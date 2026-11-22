---
document:
  title: "Printed text of event_diplomatic_immunity read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Diplomatic Immunity.jpg.gif"
  pool_record: {id: "event_diplomatic_immunity", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Diplomatic Immunity

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Diplomatic Immunity
Type line: Event
Printed numbers: 1 (in bottom-right corner circle)
Printed traits: none printed as traits
Rules text:
Target player's ambassador
and ambassador's assistant
cannot be attacked this turn.

Flavour text:
Ever since ancient times, ambassadorial quarters have been
considered sovereign territory for the represented nation.
These dwellings therefore become
a center for plotting and intrigue.

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "Target player's ambassador and ambassador's assistant cannot be attacked this turn.", pool empty.
2. flavour: printed flavour text present; pool empty.
3. structured: pool empty; printed card has cost "1" in corner circle.

Checked and not a difference:

- title: printed "Diplomatic Immunity", pool id event_diplomatic_immunity — agrees.
- type: printed "Event"; pool type EVENT — agrees.

## Proposed corrected record

```json
{
  "id": "event_diplomatic_immunity",
  "title": "Diplomatic Immunity",
  "type": "EVENT",
  "cost": 1,
  "text": "Target player's ambassador and ambassador's assistant cannot be attacked this turn.",
  "flavour": "Ever since ancient times, ambassadorial quarters have been considered sovereign territory for the represented nation. These dwellings therefore become a center for plotting and intrigue.",
  "structured": {},
  "traits": [],
  "printedNumbers": ["1"]
}
```
