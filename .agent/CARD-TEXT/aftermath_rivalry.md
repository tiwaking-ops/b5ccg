---
document:
  title: "Printed text of aftermath_rivalry read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-08)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Rivalry.jpg.gif"
  pool_record: {id: "aftermath_rivalry", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Rivalry

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Rivalry
Type line: Diplomacy Participant Aftermath
Printed numbers: none printed as numbers
Printed traits: none printed as traits
Rules text:
Choose two non-ambassador Inner Circle
characters you control, at least one of
whom must be a participant character.
The target must demote one of the two
characters to a supporting character.
(Discard this aftermath after play.)

Flavour text:
"Sometimes he thinks he's the Second Coming.
He has like a God complex.
You can't talk to him anymore, he doesn't listen."
—Garibaldi about Sheridan, ISN interview

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "Choose two non-ambassador Inner Circle characters you control, at least one of whom must be a participant character. The target must demote one of the two characters to a supporting character.", pool empty.
2. flavour: printed flavour text present; pool empty.

Checked and not a difference:

- title: printed "Rivalry", pool id aftermath_rivalry — agrees.
- type: printed "Diplomacy Participant Aftermath"; pool type AFTERMATH — agrees.

## Proposed corrected record

```json
{
  "id": "aftermath_rivalry",
  "title": "Rivalry",
  "type": "AFTERMATH",
  "cost": null,
  "text": "Choose two non-ambassador Inner Circle characters you control, at least one of whom must be a participant character. The target must demote one of the two characters to a supporting character.",
  "flavour": "\"Sometimes he thinks he's the Second Coming.\" \"He has like a God complex.\" \"You can't talk to him anymore, he doesn't listen.\" —Garibaldi about Sheridan, ISN interview",
  "structured": {},
  "traits": [],
  "printedNumbers": []
}
```
