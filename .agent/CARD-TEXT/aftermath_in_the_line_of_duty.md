---
document:
  title: "Printed text of aftermath_in_the_line_of_duty read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-08)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\In the Line of Duty.jpg.gif"
  pool_record: {id: "aftermath_in_the_line_of_duty", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# In the Line of Duty

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: In the Line of Duty
Type line: Participant Aftermath
Printed numbers: none printed as numbers
Printed traits: none printed as traits
Rules text:
Play when a limited supporting character
was neutralized during an attack.
Remove the character from play.
(No copy of the character can reenter play.)
(Discard this aftermath after play.)

Flavour text:
"From the stars we came, and to the stars we return."
—John Sheridan

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "Play when a limited supporting character was neutralized during an attack. Remove the character from play. (No copy of the character can reenter play.) (Discard this aftermath after play.)", pool empty.
2. flavour: printed flavour text present; pool empty.

Checked and not a difference:

- title: printed "In the Line of Duty", pool id aftermath_in_the_line_of_duty — agrees.
- type: printed "Participant Aftermath"; pool type AFTERMATH — agrees.

## Proposed corrected record

```json
{
  "id": "aftermath_in_the_line_of_duty",
  "title": "In the Line of Duty",
  "type": "AFTERMATH",
  "cost": null,
  "text": "Play when a limited supporting character was neutralized during an attack. Remove the character from play. (No copy of the character can reenter play.) (Discard this aftermath after play.)",
  "flavour": "\"From the stars we came, and to the stars we return.\" —John Sheridan",
  "structured": {},
  "traits": [],
  "printedNumbers": []
}
```
