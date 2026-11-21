---
document:
  title: "Printed text of conf_dishonor read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Dishonor.jpg.gif"
  pool_record: {id: "conf_dishonor", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Dishonor

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Dishonor
Type line: Intrigue Conflict
Printed numbers: +1 per 5 points (succeded by), 0 minimum
Printed traits: none printed as traits
Rules text:
Target another player's ambassador. Diplomacy
may be used to support or oppose the conflict.
If successful, this card becomes
an aftermath on the target ambassador,
reducing all his abilities by 1 per 5 points by which
the conflict succeeded (a minimum of 0).

Flavour text:
To act dishonorably is the most
courageous behavior imaginable to a Minbari.
Captain Sheridan destroyed the Minbari cruiser Black Star
during the war using mines — a "sneak attack," that earned him
the nickname Starkiller among the Minbari.

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "Target another player's ambassador. Diplomacy may be used to support or oppose the conflict. If successful, this card becomes an aftermath on the target ambassador, reducing all his abilities by 1 per 5 points by which the conflict succeeded (a minimum of 0).", pool empty.
2. flavour: printed flavour text present; pool empty.

Checked and not a difference:

- title: printed "Dishonor", pool id conf_dishonor — agrees.
- type: printed "Intrigue Conflict"; pool type CONFLICT — agrees.

## Proposed corrected record

```json
{
  "id": "conf_dishonor",
  "title": "Dishonor",
  "type": "CONFLICT",
  "cost": null,
  "text": "Target another player's ambassador. Diplomacy may be used to support or oppose the conflict. If successful, this card becomes an aftermath on the target ambassador, reducing all his abilities by 1 per 5 points by which the conflict succeeded (a minimum of 0).",
  "flavour": "To act dishonorably is the most courageous behavior imaginable to a Minbari. Captain Sheridan destroyed the Minbari cruiser Black Star during the war using mines — a \"sneak attack,\" that earned him the nickname Starkiller among the Minbari.",
  "structured": {},
  "traits": [],
  "printedNumbers": ["+1", "5", "0"]
}
```
