---
document:
  title: "Printed text of aftermath_lamentations read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-08)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Lamentations.jpg.gif"
  pool_record: {id: "aftermath_lamentations", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Lamentations

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Lamentations
Type line: Lost Aftermath
Printed numbers: none printed as numbers
Printed traits: none printed as traits
Rules text:
Target ambassador cannot
participate in any conflict.
Discard this aftermath at the
beginning of the next aftermath round.

Flavour text:
"They're in pain. Frightened. Dying.
Minbari are taught that at such a time,
the afflicted should be ministered to, comforted...
They are afraid. We wish to do what little we can."
—Delenn

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "Target ambassador cannot participate in any conflict. Discard this aftermath at the beginning of the next aftermath round.", pool empty.
2. flavour: printed flavour text present; pool empty.

Checked and not a difference:

- title: printed "Lamentations", pool id aftermath_lamentations — agrees.
- type: printed "Lost Aftermath"; pool type AFTERMATH — agrees.

## Proposed corrected record

```json
{
  "id": "aftermath_lamentations",
  "title": "Lamentations",
  "type": "AFTERMATH",
  "cost": null,
  "text": "Target ambassador cannot participate in any conflict. Discard this aftermath at the beginning of the next aftermath round.",
  "flavour": "\"They're in pain. Frightened. Dying. Minbari are taught that at such a time, the afflicted should be ministered to, comforted... They are afraid. We wish to do what little we can.\" —Delenn",
  "structured": {},
  "traits": [],
  "printedNumbers": []
}
```
