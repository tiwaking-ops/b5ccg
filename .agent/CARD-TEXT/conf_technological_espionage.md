---
document:
  title: "Printed text of conf_technological_espionage read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Technological Espionage.jpg.gif"
  pool_record: {id: "conf_technological_espionage", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Technological Espionage

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Technological Espionage
Type line: Intrigue Conflict
Printed numbers: +1 damage per faction, +1 influence
Printed traits: none printed as traits
Rules text:
Target one race. If successful, this card becomes a
faction enhancement for you. This enhancement
causes each of your races to inflict +1 damage
when attacking or being attacked by fleets of the
target race. You may have one Technological
Espionage enhancement for each race. In addition,
if you win by 10 or more, gain +1 influence.

Flavour text:
The theft of ideas still remains
a most profitable aspect of espionage.

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "Target one race. If successful, this card becomes a faction enhancement for you. This enhancement causes each of your races to inflict +1 damage when attacking or being attacked by fleets of the target race. You may have one Technological Espionage enhancement for each race. In addition, if you win by 10 or more, gain +1 influence.", pool empty.
2. flavour: printed flavour text present; pool empty.

Checked and not a difference:

- title: printed "Technological Espionage", pool id conf_technological_espionage — agrees.
- type: printed "Intrigue Conflict"; pool type CONFLICT — agrees.

## Proposed corrected record

```json
{
  "id": "conf_technological_espionage",
  "title": "Technological Espionage",
  "type": "CONFLICT",
  "cost": null,
  "text": "Target one race. If successful, this card becomes a faction enhancement for you. This enhancement causes each of your races to inflict +1 damage when attacking or being attacked by fleets of the target race. You may have one Technological Espionage enhancement for each race. In addition, if you win by 10 or more, gain +1 influence.",
  "flavour": "The theft of ideas still remains a most profitable aspect of espionage.",
  "structured": {},
  "traits": [],
  "printedNumbers": ["+1", "+1", "10", "+1"]
}
```
