---
document:
  title: "Printed text of aftermath_martyr read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-08)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Martyr.jpg.gif"
  pool_record: {id: "aftermath_martyr", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Martyr

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Martyr
Type line: Aftermath
Printed numbers: none printed as numbers
Printed traits: none printed as traits
Rules text:
Play on yourself.
Discard one of your Inner Circle characters.
Convert all of your
Doom Marks into Destiny Marks.
(Discard this aftermath after play.)

Flavour text:
Minbari warriors deeply value honor above all else.
They are willing to sacrifice their lives
for the greater good, or for a greater cause.
A warrior who dies for the protection of Minbari
ideals may be viewed as a martyr by his people.

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "Play on yourself. Discard one of your Inner Circle characters. Convert all of your Doom Marks into Destiny Marks. (Discard this aftermath after play.)", pool empty.
2. flavour: printed flavour text present; pool empty.

Checked and not a difference:

- title: printed "Martyr", pool id aftermath_martyr — agrees.
- type: printed "Aftermath"; pool type AFTERMATH — agrees.

## Proposed corrected record

```json
{
  "id": "aftermath_martyr",
  "title": "Martyr",
  "type": "AFTERMATH",
  "cost": null,
  "text": "Play on yourself. Discard one of your Inner Circle characters. Convert all of your Doom Marks into Destiny Marks. (Discard this aftermath after play.)",
  "flavour": "Minbari warriors deeply value honor above all else. They are willing to sacrifice their lives for the greater good, or for a greater cause. A warrior who dies for the protection of Minbari ideals may be viewed as a martyr by his people.",
  "structured": {},
  "traits": [],
  "printedNumbers": []
}
```
