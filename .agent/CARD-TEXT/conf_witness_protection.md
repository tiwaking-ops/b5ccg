---
document:
  title: "Printed text of conf_witness_protection read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Witness Protection.jpg.gif"
  pool_record: {id: "conf_witness_protection", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Witness Protection

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Witness Protection
Type line: Intrigue Conflict
Printed numbers: character's influence cost
Printed traits: none printed as traits
Rules text:
Target one supporting character
in another player's discard pile.
If you succeed by at least that character's
influence cost, bring the target into play
as a supporting character for you.

Flavour text:
Commercial telepaths are sometimes paid by Babylon 5's security staff
to scan those accused of a crime — but only with the suspect's consent.
The scan can confirm a person's guilt.
They also perform the mindwipe sentence, death of personality.

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "Target one supporting character in another player's discard pile. If you succeed by at least that character's influence cost, bring the target into play as a supporting character for you.", pool empty.
2. flavour: printed flavour text present; pool empty.

Checked and not a difference:

- title: printed "Witness Protection", pool id conf_witness_protection — agrees.
- type: printed "Intrigue Conflict"; pool type CONFLICT — agrees.

## Proposed corrected record

```json
{
  "id": "conf_witness_protection",
  "title": "Witness Protection",
  "type": "CONFLICT",
  "cost": null,
  "text": "Target one supporting character in another player's discard pile. If you succeed by at least that character's influence cost, bring the target into play as a supporting character for you.",
  "flavour": "Commercial telepaths are sometimes paid by Babylon 5's security staff to scan those accused of a crime — but only with the suspect's consent. The scan can confirm a person's guilt. They also perform the mindwipe sentence, death of personality.",
  "structured": {},
  "traits": [],
  "printedNumbers": []
}
```
