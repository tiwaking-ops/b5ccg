---
document:
  title: "Printed text of fleet_expeditionary_human read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-08)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Expenditionary Fleet (Human).jpg.gif"
  pool_record: {id: "fleet_expeditionary_human", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Expeditionary Fleet (Human)

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Expeditionary Fleet
Type line: Human Fleet
Printed numbers: 5 (in bottom-right corner circle)
Printed traits: none printed as traits

Rules text:
If you have tension toward another race at 5, you may rotate this fleet
to attack any fleet from that race.
Fleets from that race may attack this fleet in return.

Flavour text:
The Earthforce chain of command requires that military officers obey
only orders that come from the President or a superior military officer.
A civilian bureaucrat or a member of the Earth Alliance Senate may not give
a direct order to a military officer.

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "If you have tension toward another race at 5, you may rotate this fleet to attack any fleet from that race. Fleets from that race may attack this fleet in return.", pool empty.
2. flavour: printed flavour text present; pool empty.

Checked and not a difference:

- title: printed "Expeditionary Fleet", pool id fleet_expeditionary_human — agrees.
- type: printed "Human Fleet"; pool type FLEET — agrees.

## Proposed corrected record

```json
{
  "id": "fleet_expeditionary_human",
  "title": "Expeditionary Fleet",
  "type": "FLEET",
  "cost": null,
  "text": "If you have tension toward another race at 5, you may rotate this fleet to attack any fleet from that race. Fleets from that race may attack this fleet in return.",
  "flavour": "The Earthforce chain of command requires that military officers obey only orders that come from the President or a superior military officer. A civilian bureaucrat or a member of the Earth Alliance Senate may not give a direct order to a military officer.",
  "structured": {},
  "traits": [],
  "printedNumbers": ["5"]
}
```