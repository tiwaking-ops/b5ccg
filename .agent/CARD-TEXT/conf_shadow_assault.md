---
document:
  title: "Printed text of conf_shadow_assault read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Shadow Assault.jpg.gif"
  pool_record: {id: "conf_shadow_assault", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Shadow Assault

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Shadow Assault
Type line: Military Conflict
Printed numbers: 3 Shadow Marks
Printed traits: none printed as traits
Rules text:
Requires three Shadow Marks to play.
Target a location controlled by a player of
another race. Shadows support the conflict with
strength equal to Shadow influence. If successful,
you may discard the location, or you may
rotate one fleet to start a war against the
location's owner and you capture the location.

Flavour text:
The Shadow capital ships are the primary
offensive weapon of their dark fleet.
They are operated by a sentient being wired
as a central processor into its core.

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "Requires three Shadow Marks to play. Target a location controlled by a player of another race. Shadows support the conflict with strength equal to Shadow influence. If successful, you may discard the location, or you may rotate one fleet to start a war against the location's owner and you capture the location.", pool empty.
2. flavour: printed flavour text present; pool empty.

Checked and not a difference:

- title: printed "Shadow Assault", pool id conf_shadow_assault — agrees.
- type: printed "Military Conflict"; pool type CONFLICT — agrees.

## Proposed corrected record

```json
{
  "id": "conf_shadow_assault",
  "title": "Shadow Assault",
  "type": "CONFLICT",
  "cost": null,
  "text": "Requires three Shadow Marks to play. Target a location controlled by a player of another race. Shadows support the conflict with strength equal to Shadow influence. If successful, you may discard the location, or you may rotate one fleet to start a war against the location's owner and you capture the location.",
  "flavour": "The Shadow capital ships are the primary offensive weapon of their dark fleet. They are operated by a sentient being wired as a central processor into its core.",
  "structured": {},
  "traits": [],
  "printedNumbers": ["3"]
}
```
