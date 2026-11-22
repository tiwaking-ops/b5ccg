---
document:
  title: "Printed text of conf_test_their_mettle read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Test Their Mettle.jpg.gif"
  pool_record: {id: "conf_test_their_mettle", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Test Their Mettle

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Test Their Mettle
Type line: Diplomacy Conflict
Printed numbers: double Diplomacy, +1 influence, 5 succeeds by threshold, 1 influence lost
Printed traits: none printed as traits
Rules text:
Target a faction of another race. Characters of your
two races apply double Diplomacy during
resolution. Your target may choose (at initiation
to allow Military to support and oppose this conflict.
If successful, gain +1 influence, and if you win
by 5 or more your target loses 1 influence.
If unsuccessful, exchange recipients of these effects.

Flavour text:
A galactic power is only as strong as its people.
If an opponent can find a weak link in the chain of command,
diplomatic advantage is the result.

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "Target a faction of another race. Characters of your two races apply double Diplomacy during resolution. Your target may choose (at initiation to allow Military to support and oppose this conflict. If successful, gain +1 influence, and if you win by 5 or more your target loses 1 influence. If unsuccessful, exchange recipients of these effects.", pool empty.
2. flavour: printed flavour text present; pool empty.

Checked and not a difference:

- title: printed "Test Their Mettle", pool id conf_test_their_mettle — agrees.
- type: printed "Diplomacy Conflict"; pool type CONFLICT — agrees.

## Proposed corrected record

```json
{
  "id": "conf_test_their_mettle",
  "title": "Test Their Mettle",
  "type": "CONFLICT",
  "cost": null,
  "text": "Target a faction of another race. Characters of your two races apply double Diplomacy during resolution. Your target may choose (at initiation to allow Military to support and oppose this conflict. If successful, gain +1 influence, and if you win by 5 or more your target loses 1 influence. If unsuccessful, exchange recipients of these effects.",
  "flavour": "A galactic power is only as strong as its people. If an opponent can find a weak link in the chain of command, diplomatic advantage is the result.",
  "structured": {},
  "traits": [],
  "printedNumbers": ["double", "+1", "5", "1"]
}
```
