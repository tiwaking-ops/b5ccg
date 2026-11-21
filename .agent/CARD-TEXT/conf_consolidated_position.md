---
document:
  title: "Printed text of conf_consolidated_position read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Consolidated Position.jpg.gif"
  pool_record: {id: "conf_consolidated_position", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Consolidated Position

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Consolidated Position
Type line: Diplomacy Conflict
Printed numbers: 5 (unrest threshold)
Printed traits: none printed as traits
Rules text:
Only members of your race
may participate in this conflict.
If the conflict is uncontested and support exceeds
at least your unrest times 5, this card becomes
an aftermath targeting your ambassador.
While in effect, no other player may play
aftermath cards targeting your ambassador.

Flavour text:
A significant part of the Centauri's historical decline was due to internal
strife, which allowed uprisings throughout their large colonial holdings.

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "Only members of your race may participate in this conflict. If the conflict is uncontested and support exceeds at least your unrest times 5, this card becomes an aftermath targeting your ambassador. While in effect, no other player may play aftermath cards targeting your ambassador.", pool empty.
2. flavour: printed flavour text present; pool empty.

Checked and not a difference:

- title: printed "Consolidated Position", pool id conf_consolidated_position — agrees.
- type: printed "Diplomacy Conflict"; pool type CONFLICT — agrees.

## Proposed corrected record

```json
{
  "id": "conf_consolidated_position",
  "title": "Consolidated Position",
  "type": "CONFLICT",
  "cost": null,
  "text": "Only members of your race may participate in this conflict. If the conflict is uncontested and support exceeds at least your unrest times 5, this card becomes an aftermath targeting your ambassador. While in effect, no other player may play aftermath cards targeting your ambassador.",
  "flavour": "A significant part of the Centauri's historical decline was due to internal strife, which allowed uprisings throughout their large colonial holdings.",
  "structured": {},
  "traits": [],
  "printedNumbers": ["5"]
}
```
