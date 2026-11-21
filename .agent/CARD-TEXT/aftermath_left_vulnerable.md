---
document:
  title: "Printed text of aftermath_left_vulnerable read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-08)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Left Vulnerable.jpg.gif"
  pool_record: {id: "aftermath_left_vulnerable", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Left Vulnerable

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Left Vulnerable
Type line: Lost Diplomacy Aftermath
Printed numbers: 3 influence, 1 ability
Printed traits: none printed as traits
Rules text:
Each turn, all players may apply influence to
lower one of the target ambassador's abilities.
For every 3 influence a player applies,
one ability of his choice is reduced by 1
until the end of the turn (minimum 0).

Flavour text:
A leader who is backed into a corner has few options,
and his ability to act is severely hampered.
We cannot escape the consequences of our actions.

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "Each turn, all players may apply influence to lower one of the target ambassador's abilities. For every 3 influence a player applies, one ability of his choice is reduced by 1 until the end of the turn (minimum 0).", pool empty.
2. flavour: printed flavour text present; pool empty.

Checked and not a difference:

- title: printed "Left Vulnerable", pool id aftermath_left_vulnerable — agrees.
- type: printed "Lost Diplomacy Aftermath"; pool type AFTERMATH — agrees.

## Proposed corrected record

```json
{
  "id": "aftermath_left_vulnerable",
  "title": "Left Vulnerable",
  "type": "AFTERMATH",
  "cost": null,
  "text": "Each turn, all players may apply influence to lower one of the target ambassador's abilities. For every 3 influence a player applies, one ability of his choice is reduced by 1 until the end of the turn (minimum 0).",
  "flavour": "A leader who is backed into a corner has few options, and his ability to act is severely hampered. We cannot escape the consequences of our actions.",
  "structured": {},
  "traits": [],
  "printedNumbers": ["3", "1"]
}
```
