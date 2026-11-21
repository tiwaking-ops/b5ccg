---
document:
  title: "Printed text of aftermath_renowned_victory read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-08)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Renowned Victory.jpg.gif"
  pool_record: {id: "aftermath_renowned_victory", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Renowned Victory

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Renowned Victory
Type line: Won Military Aftermath
Printed numbers: 5 strength, 5 Military strength, +1 Diplomacy, +2 Leadership
Printed traits: none printed as traits
Rules text:
The initiator must have won the conflict by
at least 5 strength and must have neutralized
at least 5 Military strength of fleets with attacks.
Target ambassador gains +1 Diplomacy,
+2 Leadership and a Destiny Mark.

Flavour text:
"I say fight."
—Susan Ivanova

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "The initiator must have won the conflict by at least 5 strength and must have neutralized at least 5 Military strength of fleets with attacks. Target ambassador gains +1 Diplomacy, +2 Leadership and a Destiny Mark.", pool empty.
2. flavour: printed flavour text present; pool empty.

Checked and not a difference:

- title: printed "Renowned Victory", pool id aftermath_renowned_victory — agrees.
- type: printed "Won Military Aftermath"; pool type AFTERMATH — agrees.

## Proposed corrected record

```json
{
  "id": "aftermath_renowned_victory",
  "title": "Renowned Victory",
  "type": "AFTERMATH",
  "cost": null,
  "text": "The initiator must have won the conflict by at least 5 strength and must have neutralized at least 5 Military strength of fleets with attacks. Target ambassador gains +1 Diplomacy, +2 Leadership and a Destiny Mark.",
  "flavour": "\"I say fight.\" —Susan Ivanova",
  "structured": {},
  "traits": [],
  "printedNumbers": ["5", "5", "+1", "+2"]
}
```
