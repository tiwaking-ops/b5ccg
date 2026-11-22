---
document:
  title: "Printed text of aftermath_retribution read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-08)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Retribution.jpg.gif"
  pool_record: {id: "aftermath_retribution", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Retribution

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Retribution
Type line: Won Aftermath
Printed numbers: 1 damage
Printed traits: none printed as traits
Rules text:
Target participant character takes 1 damage
for each Inner Circle character you control
who is not neutralized.
(Discard this aftermath after play.)

Flavour text:
"It is Shon'Kar, the blood oath.
Now our vengeance is at hand."
—Na'Toth

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "Target participant character takes 1 damage for each Inner Circle character you control who is not neutralized.", pool empty.
2. flavour: printed flavour text present; pool empty.

Checked and not a difference:

- title: printed "Retribution", pool id aftermath_retribution — agrees.
- type: printed "Won Aftermath"; pool type AFTERMATH — agrees.

## Proposed corrected record

```json
{
  "id": "aftermath_retribution",
  "title": "Retribution",
  "type": "AFTERMATH",
  "cost": null,
  "text": "Target participant character takes 1 damage for each Inner Circle character you control who is not neutralized.",
  "flavour": "\"It is Shon'Kar, the blood oath.\" \"Now our vengeance is at hand.\" —Na'Toth",
  "structured": {},
  "traits": [],
  "printedNumbers": ["1"]
}
```
