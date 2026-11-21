---
document:
  title: "Printed text of conf_saber_rattling read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Saber Rattling.jpg.gif"
  pool_record: {id: "conf_saber_rattling", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Saber Rattling

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Saber Rattling
Type line: Diplomacy Conflict
Printed numbers: +1 influence, +1 tension per player, +1 influence
Printed traits: none printed as traits
Rules text:
Military may be used to support
or oppose this conflict. Target a player.
If successful, you gain +1 influence and the target
increases his tension toward all players
who supported the conflict by 1.
If unsuccessful, the target gains +1 influence.

Flavour text:
An actual battle can often be avoided
if military strength can be demonstrated.
The shrewd leader will realize that he has inferior forces,
and will wait to fight another day.

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "Military may be used to support or oppose this conflict. Target a player. If successful, you gain +1 influence and the target increases his tension toward all players who supported the conflict by 1. If unsuccessful, the target gains +1 influence.", pool empty.
2. flavour: printed flavour text present; pool empty.

Checked and not a difference:

- title: printed "Saber Rattling", pool id conf_saber_rattling — agrees.
- type: printed "Diplomacy Conflict"; pool type CONFLICT — agrees.

## Proposed corrected record

```json
{
  "id": "conf_saber_rattling",
  "title": "Saber Rattling",
  "type": "CONFLICT",
  "cost": null,
  "text": "Military may be used to support or oppose this conflict. Target a player. If successful, you gain +1 influence and the target increases his tension toward all players who supported the conflict by 1. If unsuccessful, the target gains +1 influence.",
  "flavour": "An actual battle can often be avoided if military strength can be demonstrated. The shrewd leader will realize that he has inferior forces, and will wait to fight another day.",
  "structured": {},
  "traits": [],
  "printedNumbers": ["+1", "+1", "+1"]
}
```
