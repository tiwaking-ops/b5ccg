---
document:
  title: "Printed text of event_secret_strike read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Secret Strike.jpg.gif"
  pool_record: {id: "event_secret_strike", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Secret Strike

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Secret Strike
Type line: Event
Printed numbers: 5 (in bottom-right corner circle)
Printed traits: none printed as traits
Rules text:
If you did not initiate a conflict this turn,
rotate a character with Intrigue
to do so immediately.

Flavour text:
Undercover operatives may be hidden for months or even years.
They may even be in Babylon 5's command structure.
When ordered, they will suddenly strike without warning.

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "If you did not initiate a conflict this turn, rotate a character with Intrigue to do so immediately.", pool empty.
2. flavour: printed flavour text present; pool empty.
3. structured: pool empty; printed card has cost "5" in corner circle.

Checked and not a difference:

- title: printed "Secret Strike", pool id event_secret_strike — agrees.
- type: printed "Event"; pool type EVENT — agrees.

## Proposed corrected record

```json
{
  "id": "event_secret_strike",
  "title": "Secret Strike",
  "type": "EVENT",
  "cost": 5,
  "text": "If you did not initiate a conflict this turn, rotate a character with Intrigue to do so immediately.",
  "flavour": "Undercover operatives may be hidden for months or even years. They may even be in Babylon 5's command structure. When ordered, they will suddenly strike without warning.",
  "structured": {},
  "traits": [],
  "printedNumbers": ["5"]
}
```
