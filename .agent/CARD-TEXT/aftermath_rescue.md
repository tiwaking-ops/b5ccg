---
document:
  title: "Printed text of aftermath_rescue read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-08)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Rescue.jpg.gif"
  pool_record: {id: "aftermath_rescue", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Rescue

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Rescue
Type line: Military Participant Aftermath
Printed numbers: none printed as numbers
Printed traits: none printed as traits
Rules text:
The leader of a neutralized participant fleet is
returned to an undamaged, but still rotated,
condition. He gains a Doom Mark.
(Discard this aftermath after play.)

Flavour text:
When all seems lost, help may come from the most unexpected places.
Even those who may seem like enemies
will assist if it's in their own interest to do so.

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "The leader of a neutralized participant fleet is returned to an undamaged, but still rotated, condition. He gains a Doom Mark.", pool empty.
2. flavour: printed flavour text present; pool empty.

Checked and not a difference:

- title: printed "Rescue", pool id aftermath_rescue — agrees.
- type: printed "Military Participant Aftermath"; pool type AFTERMATH — agrees.

## Proposed corrected record

```json
{
  "id": "aftermath_rescue",
  "title": "Rescue",
  "type": "AFTERMATH",
  "cost": null,
  "text": "The leader of a neutralized participant fleet is returned to an undamaged, but still rotated, condition. He gains a Doom Mark.",
  "flavour": "When all seems lost, help may come from the most unexpected places. Even those who may seem like enemies will assist if it's in their own interest to do so.",
  "structured": {},
  "traits": [],
  "printedNumbers": []
}
```
