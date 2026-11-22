---
document:
  title: "Printed text of event_victory_in_my_grasp read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Victory In My Grasp.jpg.gif"
  pool_record: {id: "event_victory_in_my_grasp", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Victory in My Grasp

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Victory in My Grasp
Type line: Event
Printed numbers: +1 Military per Destiny Mark
Printed traits: none printed as traits
Rules text:
Rotate your ambassador.
Increase all your fleets' Military ratings
by +1 for each Destiny Mark your ambassador
has for the rest of the turn.

Flavour text:
In battle, many elements are responsible for victory — numerical
superiority, the intelligence and cunning of a commanding officer,
the skills of an opponent, and sometimes just plain luck.

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "Rotate your ambassador. Increase all your fleets' Military ratings by +1 for each Destiny Mark your ambassador has for the rest of the turn.", pool empty.
2. flavour: printed flavour text present; pool empty.

Checked and not a difference:

- title: printed "Victory in My Grasp", pool id event_victory_in_my_grasp — agrees.
- type: printed "Event"; pool type EVENT — agrees.

## Proposed corrected record

```json
{
  "id": "event_victory_in_my_grasp",
  "title": "Victory in My Grasp",
  "type": "EVENT",
  "cost": null,
  "text": "Rotate your ambassador. Increase all your fleets' Military ratings by +1 for each Destiny Mark your ambassador has for the rest of the turn.",
  "flavour": "In battle, many elements are responsible for victory — numerical superiority, the intelligence and cunning of a commanding officer, the skills of an opponent, and sometimes just plain luck.",
  "structured": {},
  "traits": [],
  "printedNumbers": ["+1"]
}
```
