---
document:
  title: "Printed text of conf_trade_pact read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Trade Pact.jpg.gif"
  pool_record: {id: "conf_trade_pact", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Trade Pact

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Trade Pact
Type line: Diplomacy Conflict
Printed numbers: +1 influence rating
Printed traits: none printed as traits
Rules text:
Target another race with whom you have a mutual
tension of 3 or less and no Free Trade state.
Characters of your two races apply double
Diplomacy during resolution. If successful,
there exists a state of Free Trade between your
two races. While this is in effect, factions of your
two races each have +1 influence rating.

Flavour text:
One of Babylon 5's major objectives is to foster trade
and commerce among the various races.
If these star powers have a common economic interest,
they are less likely to engage in war with one another.

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "Target another race with whom you have a mutual tension of 3 or less and no Free Trade state. Characters of your two races apply double Diplomacy during resolution. If successful, there exists a state of Free Trade between your two races. While this is in effect, factions of your two races each have +1 influence rating.", pool empty.
2. flavour: printed flavour text present; pool empty.

Checked and not a difference:

- title: printed "Trade Pact", pool id conf_trade_pact — agrees.
- type: printed "Diplomacy Conflict"; pool type CONFLICT — agrees.

## Proposed corrected record

```json
{
  "id": "conf_trade_pact",
  "title": "Trade Pact",
  "type": "CONFLICT",
  "cost": null,
  "text": "Target another race with whom you have a mutual tension of 3 or less and no Free Trade state. Characters of your two races apply double Diplomacy during resolution. If successful, there exists a state of Free Trade between your two races. While this is in effect, factions of your two races each have +1 influence rating.",
  "flavour": "One of Babylon 5's major objectives is to foster trade and commerce among the various races. If these star powers have a common economic interest, they are less likely to engage in war with one another.",
  "structured": {},
  "traits": [],
  "printedNumbers": ["3", "+1"]
}
```
