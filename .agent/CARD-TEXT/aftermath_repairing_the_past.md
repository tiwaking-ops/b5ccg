---
document:
  title: "Printed text of aftermath_repairing_the_past read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-08)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Repairing the Past.jpg.gif"
  pool_record: {id: "aftermath_repairing_the_past", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Repairing the Past

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Repairing the Past
Type line: Won Aftermath
Printed numbers: none printed as numbers
Printed traits: none printed as traits
Rules text:
Discard one aftermath
that targets a card in your faction,
or that targets your faction as a whole.
(Discard this aftermath after play.)

Flavour text:
"I believed your people capable only of murder and pain.
But apparently there is still a spark of decency in your genetic code...
I never thought I would be saying this, Mollari, but...
To the health of your Emperor!"
—G'Kar to Londo

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "Discard one aftermath that targets a card in your faction, or that targets your faction as a whole.", pool empty.
2. flavour: printed flavour text present; pool empty.

Checked and not a difference:

- title: printed "Repairing the Past", pool id aftermath_repairing_the_past — agrees.
- type: printed "Won Aftermath"; pool type AFTERMATH — agrees.

## Proposed corrected record

```json
{
  "id": "aftermath_repairing_the_past",
  "title": "Repairing the Past",
  "type": "AFTERMATH",
  "cost": null,
  "text": "Discard one aftermath that targets a card in your faction, or that targets your faction as a whole.",
  "flavour": "\"I believed your people capable only of murder and pain.\" \"But apparently there is still a spark of decency in your genetic code... I never thought I would be saying this, Mollari, but... To the health of your Emperor!\" —G'Kar to Londo",
  "structured": {},
  "traits": [],
  "printedNumbers": []
}
```
