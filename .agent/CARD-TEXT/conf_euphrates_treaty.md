---
document:
  title: "Printed text of conf_euphrates_treaty read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Euphrates Treaty.jpg.gif"
  pool_record: {id: "conf_euphrates_treaty", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Euphrates Treaty

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Euphrates Treaty
Type line: Diplomacy Conflict
Printed numbers: +1 tension drop, +2 Diplomacy, +1 influence, +1 additional influence per 10 strength
Printed traits: none printed as traits
Rules text:
Unique. Target the Nam or the Centauri.
Nam — Centauri tension drops by 1.
Nam and Centauri characters gain +2 Diplomacy
while participating in this conflict.
If successful, the target race gains
+1 influence, and gains +1 additional influence
for each 10 strength with which the conflict succeeded.
If it fails, the other race gains both these benefits.

Flavour text:
The Euphrates Treaty is one small step in ending the hostilities
between the Centauri Republic and the Narn Regime.
It is negotiated by Babylon 5 between Londo and G'Kar,
with Jeffrey Sinclair acting as mediator.

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "Unique. Target the Nam or the Centauri. Nam — Centauri tension drops by 1. Nam and Centauri characters gain +2 Diplomacy while participating in this conflict. If successful, the target race gains +1 influence, and gains +1 additional influence for each 10 strength with which the conflict succeeded. If it fails, the other race gains both these benefits.", pool empty.
2. flavour: printed flavour text present; pool empty.

Checked and not a difference:

- title: printed "Euphrates Treaty", pool id conf_euphrates_treaty — agrees.
- type: printed "Diplomacy Conflict"; pool type CONFLICT — agrees.

## Proposed corrected record

```json
{
  "id": "conf_euphrates_treaty",
  "title": "Euphrates Treaty",
  "type": "CONFLICT",
  "cost": null,
  "text": "Unique. Target the Nam or the Centauri. Nam — Centauri tension drops by 1. Nam and Centauri characters gain +2 Diplomacy while participating in this conflict. If successful, the target race gains +1 influence, and gains +1 additional influence for each 10 strength with which the conflict succeeded. If it fails, the other race gains both these benefits.",
  "flavour": "The Euphrates Treaty is one small step in ending the hostilities between the Centauri Republic and the Narn Regime. It is negotiated by Babylon 5 between Londo and G'Kar, with Jeffrey Sinclair acting as mediator.",
  "structured": {},
  "traits": [],
  "printedNumbers": ["1", "+2", "+1", "+1", "10"]
}
```
