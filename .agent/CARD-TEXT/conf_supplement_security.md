---
document:
  title: "Printed text of conf_supplement_security read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Supplement Security.jpg.gif"
  pool_record: {id: "conf_supplement_security", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Supplement Security

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Supplement Security
Type line: Diplomacy Conflict
Printed numbers: 2 damage reduction
Printed traits: none printed as traits
Rules text:
If successful, this card becomes
a faction enhancement for you,
which reduces all damage
your characters suffer
when attacked during an Intrigue conflict by 2.

Flavour text:
With Babylon 5's security forces depleted due to the deportation
of those sympathetic to the Night Watch,
G'Kar volunteers his Narn followers to serve.
This has an unsettling effect on the Centauri aboard Babylon 5.

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "If successful, this card becomes a faction enhancement for you, which reduces all damage your characters suffer when attacked during an Intrigue conflict by 2.", pool empty.
2. flavour: printed flavour text present; pool empty.

Checked and not a difference:

- title: printed "Supplement Security", pool id conf_supplement_security — agrees.
- type: printed "Diplomacy Conflict"; pool type CONFLICT — agrees.

## Proposed corrected record

```json
{
  "id": "conf_supplement_security",
  "title": "Supplement Security",
  "type": "CONFLICT",
  "cost": null,
  "text": "If successful, this card becomes a faction enhancement for you, which reduces all damage your characters suffer when attacked during an Intrigue conflict by 2.",
  "flavour": "With Babylon 5's security forces depleted due to the deportation of those sympathetic to the Night Watch, G'Kar volunteers his Narn followers to serve. This has an unsettling effect on the Centauri aboard Babylon 5.",
  "structured": {},
  "traits": [],
  "printedNumbers": ["2"]
}
```
