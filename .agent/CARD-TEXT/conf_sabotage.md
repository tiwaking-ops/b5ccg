---
document:
  title: "Printed text of conf_sabotage read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Sabotage.jpg.gif"
  pool_record: {id: "conf_sabotage", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Sabotage

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Sabotage
Type line: Intrigue Conflict
Printed numbers: damage equal to amount succeeded
Printed traits: none printed as traits
Rules text:
Target a fleet controlled by another player.
The fleet's Military during resolution is
applied as opposition to this conflict.
If successful, the fleet takes damage equal
to the amount by which you succeeded.

Flavour text:
Two of the earlier Babylon 5 stations were sabotaged and destroyed.
Babylon 4 was infiltrated by a team that installed
a device capable of moving the station through time.
Security on warships and space stations
must remain high to prevent sabotage.

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "Target a fleet controlled by another player. The fleet's Military during resolution is applied as opposition to this conflict. If successful, the fleet takes damage equal to the amount by which you succeeded.", pool empty.
2. flavour: printed flavour text present; pool empty.

Checked and not a difference:

- title: printed "Sabotage", pool id conf_sabotage — agrees.
- type: printed "Intrigue Conflict"; pool type CONFLICT — agrees.

## Proposed corrected record

```json
{
  "id": "conf_sabotage",
  "title": "Sabotage",
  "type": "CONFLICT",
  "cost": null,
  "text": "Target a fleet controlled by another player. The fleet's Military during resolution is applied as opposition to this conflict. If successful, the fleet takes damage equal to the amount by which you succeeded.",
  "flavour": "Two of the earlier Babylon 5 stations were sabotaged and destroyed. Babylon 4 was infiltrated by a team that installed a device capable of moving the station through time. Security on warships and space stations must remain high to prevent sabotage.",
  "structured": {},
  "traits": [],
  "printedNumbers": []
}
```
