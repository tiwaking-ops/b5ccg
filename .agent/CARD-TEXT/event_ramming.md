---
document:
  title: "Printed text of event_ramming read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Ramming.jpg.gif"
  pool_record: {id: "event_ramming", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Ramming

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Ramming
Type line: Event
Printed numbers: none printed as numbers in rules text
Printed traits: none printed as traits
Rules text:
Target one of your fleets
that was attacked and neutralized.
Purge a Destiny Mark.
The fleet that attacked your fleet takes damage
equal to your neutralized fleet's printed Military.

Flavour text:
If the battle is lost, the last desperate act of a warship captain
may be to take out her enemy's ship with her own.
The effect is to even the score, although more lives are lost.

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "Target one of your fleets that was attacked and neutralized. Purge a Destiny Mark. The fleet that attacked your fleet takes damage equal to your neutralized fleet's printed Military.", pool empty.
2. flavour: printed flavour text present; pool empty.

Checked and not a difference:

- title: printed "Ramming", pool id event_ramming — agrees.
- type: printed "Event"; pool type EVENT — agrees.

## Proposed corrected record

```json
{
  "id": "event_ramming",
  "title": "Ramming",
  "type": "EVENT",
  "cost": null,
  "text": "Target one of your fleets that was attacked and neutralized. Purge a Destiny Mark. The fleet that attacked your fleet takes damage equal to your neutralized fleet's printed Military.",
  "flavour": "If the battle is lost, the last desperate act of a warship captain may be to take out her enemy's ship with her own. The effect is to even the score, although more lives are lost.",
  "structured": {},
  "traits": [],
  "printedNumbers": []
}
```
