---
document:
  title: "Printed text of event_emergency_military_aid read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Emergency Military Aid.jpg.gif"
  pool_record: {id: "event_emergency_military_aid", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Emergency Military Aid

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Emergency Military Aid
Type line: Event
Printed numbers: 2 influence, 1 Military
Printed traits: none printed as traits
Rules text:
For every 2 influence you apply
when playing this card, apply 1 Military
to support or oppose target conflict.

Flavour text:
Military campaigns require the support of
not only one's own troops, but also allies as well.
Allied forces must work together as one if the campaign is to succeed.

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "For every 2 influence you apply when playing this card, apply 1 Military to support or oppose target conflict.", pool empty.
2. flavour: printed flavour text present; pool empty.

Checked and not a difference:

- title: printed "Emergency Military Aid", pool id event_emergency_military_aid — agrees.
- type: printed "Event"; pool type EVENT — agrees.

## Proposed corrected record

```json
{
  "id": "event_emergency_military_aid",
  "title": "Emergency Military Aid",
  "type": "EVENT",
  "cost": null,
  "text": "For every 2 influence you apply when playing this card, apply 1 Military to support or oppose target conflict.",
  "flavour": "Military campaigns require the support of not only one's own troops, but also allies as well. Allied forces must work together as one if the campaign is to succeed.",
  "structured": {},
  "traits": [],
  "printedNumbers": ["2", "1"]
}
```
