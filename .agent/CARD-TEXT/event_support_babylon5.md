---
document:
  title: "Printed text of event_support_babylon5 read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Support Babylon 5.jpg.gif"
  pool_record: {id: "event_support_babylon5", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Support Babylon 5

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Support Babylon 5
Type line: Event
Printed numbers: +1 influence, +1 additional influence
Printed traits: none printed as traits
Rules text:
Rotate your ambassador.
Hold a Babylon 5 vote.
Babylon 5 gains +1 influence for each yes vote.
If the vote passes,
Babylon 5 gains +1 additional influence.

Flavour text:
While a few ambassadors may cast a vote out of conscience,
most will cast their votes out of self-interest.
The inability of some ambassadors to sacrifice for the common good
is a major impediment to galactic peace.

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "Rotate your ambassador. Hold a Babylon 5 vote. Babylon 5 gains +1 influence for each yes vote. If the vote passes, Babylon 5 gains +1 additional influence.", pool empty.
2. flavour: printed flavour text present; pool empty.

Checked and not a difference:

- title: printed "Support Babylon 5", pool id event_support_babylon5 — agrees.
- type: printed "Event"; pool type EVENT — agrees.

## Proposed corrected record

```json
{
  "id": "event_support_babylon5",
  "title": "Support Babylon 5",
  "type": "EVENT",
  "cost": null,
  "text": "Rotate your ambassador. Hold a Babylon 5 vote. Babylon 5 gains +1 influence for each yes vote. If the vote passes, Babylon 5 gains +1 additional influence.",
  "flavour": "While a few ambassadors may cast a vote out of conscience, most will cast their votes out of self-interest. The inability of some ambassadors to sacrifice for the common good is a major impediment to galactic peace.",
  "structured": {},
  "traits": [],
  "printedNumbers": ["+1", "+1"]
}
```
