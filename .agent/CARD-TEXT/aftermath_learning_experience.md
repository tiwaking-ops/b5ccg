---
document:
  title: "Printed text of aftermath_learning_experience read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-08)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Learning Experience.jpg.gif"
  pool_record: {id: "aftermath_learning_experience", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Learning Experience

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Learning Experience
Type line: Intrigue Participant Aftermath
Printed numbers: +1 Intrigue
Printed traits: none printed as traits
Rules text:
Participant character gains +1 Intrigue.

Flavour text:
Some people go through elite training
to become accomplished in espionage.
Others have to learn the hard way.

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "Participant character gains +1 Intrigue.", pool empty.
2. flavour: printed flavour text present; pool empty.

Checked and not a difference:

- title: printed "Learning Experience", pool id aftermath_learning_experience — agrees.
- type: printed "Intrigue Participant Aftermath"; pool type AFTERMATH — agrees.

## Proposed corrected record

```json
{
  "id": "aftermath_learning_experience",
  "title": "Learning Experience",
  "type": "AFTERMATH",
  "cost": null,
  "text": "Participant character gains +1 Intrigue.",
  "flavour": "Some people go through elite training to become accomplished in espionage. Others have to learn the hard way.",
  "structured": {},
  "traits": [],
  "printedNumbers": ["+1"]
}
```
