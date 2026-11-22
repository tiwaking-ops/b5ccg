---
document:
  title: "Printed text of conf_purge_the_disloyal read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Purge the Disloyal.jpg.gif"
  pool_record: {id: "conf_purge_the_disloyal", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Purge the Disloyal

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Purge the Disloyal
Type line: Intrigue Conflict
Printed numbers: 1 (unrest reduce), 1 supporting character
Printed traits: none printed as traits
Rules text:
If successful, reduce your unrest by 1
and force another player to discard
one supporting character of your race.

Flavour text:
To keep the peace on Babylon 5,
only security officers may carry weapons.
Ambassadors, or those outside the law, may try to smuggle weapons
onto the station to commit crimes or to pursue their own interests.

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "If successful, reduce your unrest by 1 and force another player to discard one supporting character of your race.", pool empty.
2. flavour: printed flavour text present; pool empty.

Checked and not a difference:

- title: printed "Purge the Disloyal", pool id conf_purge_the_disloyal — agrees.
- type: printed "Intrigue Conflict"; pool type CONFLICT — agrees.

## Proposed corrected record

```json
{
  "id": "conf_purge_the_disloyal",
  "title": "Purge the Disloyal",
  "type": "CONFLICT",
  "cost": null,
  "text": "If successful, reduce your unrest by 1 and force another player to discard one supporting character of your race.",
  "flavour": "To keep the peace on Babylon 5, only security officers may carry weapons. Ambassadors, or those outside the law, may try to smuggle weapons onto the station to commit crimes or to pursue their own interests.",
  "structured": {},
  "traits": [],
  "printedNumbers": ["1", "1"]
}
```
