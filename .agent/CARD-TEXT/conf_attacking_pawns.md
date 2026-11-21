---
document:
  title: "Printed text of conf_attacking_pawns read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "hermes-beam-03", version: "reflection-beam-1.0-501b-a23b-free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Attacking Pawns.jpg.gif"
  pool_record: {id: "conf_attacking_pawns", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-23"
---

# Attacking Pawns

## Printed text (transcribed verbatim)

Reading method: native vision read of the full scan.

Title: Attacking Pawns
Type line: Intrigue Conflict
Printed numbers: 5, 10, +1
Printed traits: Intrigue Conflict

Rules text:
Your ambassador gains a Doom Mark.
Target another player's supporting character.
If you succeed by 5 or more, discard the target character.
If you succeed by 10 or more, gain +1 influence.

Flavour text:
The enemy may travel under many guises, and may attack without warning.
One must always be on guard against any and all threats.

## Illegible regions

- none

## Pool record text (current, quoted)

> Intrigue conflict. Winner gains 1 Influence and may look at one opponent's hand.

## Verdict

CHANGED - printed text differs from pool on every substantive field.

Differences (printed versus pool):
1. type line: printed "Intrigue Conflict", pool "Intrigue conflict conflict" (pool record describes a different conflict type/content).
2. rules text: printed "Your ambassador gains a Doom Mark. Target another player's supporting character. If you succeed by 5 or more, discard the target character. If you succeed by 10 or more, gain +1 influence.", pool "Intrigue conflict. Winner gains 1 Influence and may look at one opponent's hand.".

Checked and not a difference: title (Attacking Pawns) agrees.

## Proposed corrected record

```json
{"id":"conf_attacking_pawns","type":"INTRIGUE CONFLICT","text":"Your ambassador gains a Doom Mark. Target another player's supporting character. If you succeed by 5 or more, discard the target character. If you succeed by 10 or more, gain +1 influence."}
```
