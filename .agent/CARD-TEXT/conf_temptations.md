---
document:
  title: "Printed text of conf_temptations read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Temptations.jpg.gif"
  pool_record: {id: "conf_temptations", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Temptations

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Temptations
Type line: Intrigue Conflict
Printed numbers: 5 (succeeds by threshold)
Printed traits: none printed as traits
Rules text:
Target a supporting character.
If you succeed by 5 or more, this conflict becomes a
character enhancement on the target. The target's
owner must apply the character's influence cost
each turn during the draw round or discard him.
Discard this card if the character
is promoted to an Inner Circle character.

Flavour text:
The Shadows find it easiest to gain supporters
by giving ruthless people the power they desire.

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "Target a supporting character. If you succeed by 5 or more, this conflict becomes a character enhancement on the target. The target's owner must apply the character's influence cost each turn during the draw round or discard him. Discard this card if the character is promoted to an Inner Circle character.", pool empty.
2. flavour: printed flavour text present; pool empty.

Checked and not a difference:

- title: printed "Temptations", pool id conf_temptations — agrees.
- type: printed "Intrigue Conflict"; pool type CONFLICT — agrees.

## Proposed corrected record

```json
{
  "id": "conf_temptations",
  "title": "Temptations",
  "type": "CONFLICT",
  "cost": null,
  "text": "Target a supporting character. If you succeed by 5 or more, this conflict becomes a character enhancement on the target. The target's owner must apply the character's influence cost each turn during the draw round or discard him. Discard this card if the character is promoted to an Inner Circle character.",
  "flavour": "The Shadows find it easiest to gain supporters by giving ruthless people the power they desire.",
  "structured": {},
  "traits": [],
  "printedNumbers": ["5"]
}
```
