---
document:
  title: "Printed text of conf_affirmation_of_peace read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "hermes-beam-03", version: "reflection-beam-1.0-501b-a23b-free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Affirmation of Peace.jpg.gif"
  pool_record: {id: "conf_affirmation_of_peace", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-23"
---

# Affirmation of Peace

## Printed text (transcribed verbatim)

Reading method: native vision read of the full scan.

Title: Affirmation of Peace
Type line: Diplomacy Conflict
Printed numbers: none visible
Printed traits: Diplomacy Conflict

Rules text:
If this conflict succeeds, all tensions for all players are lowered by 1.
Also, if this conflict succeeds, hold a Babylon 5 vote. If the vote passes, you and Babylon 5 each gain 2 influence.

Flavour text:
The unified voice of the major star powers on the Babylon 5 Advisory Council can have a strong influence in the settling of disputes.

## Illegible regions

- none

## Pool record text (current, quoted)

> Diplomacy conflict. Winner gains 2 Influence. Loser loses 1 Influence.

## Verdict

CHANGED - printed text differs from pool on every substantive field.

Differences (printed versus pool):
1. type line: printed "Diplomacy Conflict", pool "Diplomacy conflict conflict" (pool record describes a different conflict type/content).
2. rules text: printed "If this conflict succeeds, all tensions for all players are lowered by 1. Also, if this conflict succeeds, hold a Babylon 5 vote. If the vote passes, you and Babylon 5 each gain 2 influence.", pool "Diplomacy conflict. Winner gains 2 Influence. Loser loses 1 Influence.".

Checked and not a difference: title (Affirmation of Peace) agrees.

## Proposed corrected record

```json
{"id":"conf_affirmation_of_peace","type":"DIPLOMACY CONFLICT","text":"If this conflict succeeds, all tensions for all players are lowered by 1. Also, if this conflict succeeds, hold a Babylon 5 vote. If the vote passes, you and Babylon 5 each gain 2 influence."}
```
