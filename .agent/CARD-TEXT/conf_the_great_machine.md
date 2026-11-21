---
document:
  title: "Printed text of conf_the_great_machine read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\The Great Machine.jpg.gif"
  pool_record: {id: "conf_the_great_machine", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# The Great Machine

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: The Great Machine
Type line: Conflict
Printed numbers: +3 influence, +5 Diplomacy support
Printed traits: none printed as traits
Rules text:
Unique. Initiates both a Diplomacy and a Military
conflict. Any player may be supported in these
conflicts. If one player has the highest total
for both conflicts, he gains +3 influence;
otherwise, Babylon 5 gains +3 influence.
The first player to discard one ready Inner Circle
character generates +5 Diplomacy support for his side.

Flavour text:
The Great Machine was built by unknown aliens
underneth Epsilon III about 500 years ago.
It has a powerful defense and communications system.
The reason it was built remains unknown.

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "Unique. Initiates both a Diplomacy and a Military conflict. Any player may be supported in these conflicts. If one player has the highest total for both conflicts, he gains +3 influence; otherwise, Babylon 5 gains +3 influence. The first player to discard one ready Inner Circle character generates +5 Diplomacy support for his side.", pool empty.
2. flavour: printed flavour text present; pool empty.

Checked and not a difference:

- title: printed "The Great Machine", pool id conf_the_great_machine — agrees.
- type: printed "Conflict"; pool type CONFLICT — agrees.

## Proposed corrected record

```json
{
  "id": "conf_the_great_machine",
  "title": "The Great Machine",
  "type": "CONFLICT",
  "cost": null,
  "text": "Unique. Initiates both a Diplomacy and a Military conflict. Any player may be supported in these conflicts. If one player has the highest total for both conflicts, he gains +3 influence; otherwise, Babylon 5 gains +3 influence. The first player to discard one ready Inner Circle character generates +5 Diplomacy support for his side.",
  "flavour": "The Great Machine was built by unknown aliens underneth Epsilon III about 500 years ago. It has a powerful defense and communications system. The reason it was built remains unknown.",
  "structured": {},
  "traits": [],
  "printedNumbers": ["+3", "+3", "+5"]
}
```
