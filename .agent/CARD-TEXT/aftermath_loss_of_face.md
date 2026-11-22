---
document:
  title: "Printed text of aftermath_loss_of_face read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-08)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Loss of Face.jpg.gif"
  pool_record: {id: "aftermath_loss_of_face", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Loss of Face

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Loss of Face
Type line: Lost Aftermath
Printed numbers: 1 influence
Printed traits: none printed as traits
Rules text:
If the final strength supporting
the conflict was 0, the initiator
of the conflict loses 1 influence.
(Discard this aftermath after play.)

Flavour text:
Leaders must maintain an aura of invincibility to keep their followers.
A string of losses may cause some to question their ability to lead.

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "If the final strength supporting the conflict was 0, the initiator of the conflict loses 1 influence. (Discard this aftermath after play.)", pool empty.
2. flavour: printed flavour text present; pool empty.

Checked and not a difference:

- title: printed "Loss of Face", pool id aftermath_loss_of_face — agrees.
- type: printed "Lost Aftermath"; pool type AFTERMATH — agrees.

## Proposed corrected record

```json
{
  "id": "aftermath_loss_of_face",
  "title": "Loss of Face",
  "type": "AFTERMATH",
  "cost": null,
  "text": "If the final strength supporting the conflict was 0, the initiator of the conflict loses 1 influence. (Discard this aftermath after play.)",
  "flavour": "Leaders must maintain an aura of invincibility to keep their followers. A string of losses may cause some to question their ability to lead.",
  "structured": {},
  "traits": [],
  "printedNumbers": ["1"]
}
```
