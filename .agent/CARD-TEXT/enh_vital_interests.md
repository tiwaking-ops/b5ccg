---
document:
  title: "Printed text of enh_vital_interests read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "hermes-beam-03", version: "reflection-beam-1.0-501b-a23b-free"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Vital Interest.jpg.gif"
  pool_record: {id: "enh_vital_interests", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-23"
  assessor_llm:
    - {name: "opencode (GLM 5.3 Flash Free)", version: "glm-5.3-flash-free (agent id opencode-glm-5-3-flash-free-09)", family: "GLM", passes: 1, date: "2026-10-25", verdict: "CONFIRMED", note: "independent native re-read of the scan (author is Hermes family, assessor is GLM family; scan file is 'Vital Interest.jpg.gif', singular, while the card title is 'Vital Interests'). All transcribed fields confirmed against the scan. No changes made."}
    - {name: "freebuff (Buffy / Claude)", version: "freebuff-buffy-03", family: "Claude", passes: 1, date: "2026-10-26", verdict: "CORRECTED", note: "independent native re-read of the scan with 4x zoom crops of the title bar and rules box (author is Hermes family, assessor is Claude family) under B5-0059 (card-text/b07). Added the missing rules-text numbers (1 influence, 5 influence) to Printed numbers, the pool structured comparison (all five bonuses 0, agreeing) to the verdict, and a title-zoom note recording that this scan prints 'Vital Interests' while README cites 'Vital Interest'. Rules text and flavour confirmed verbatim at zoom. The correction itself is an unassessed_revision by this agent (no independent assessment of it yet)."}
    - {name: "Hermes (LongCat 2.5 Preview Free)", version: "longcat-2.5-preview:free", family: "LongCat", passes: 1, date: "2026-10-26", verdict: "CONFIRMED", note: "independent native read of the full scan plus a 5x LANCZOS rules-box crop by agent id hermes-longcat-2-5-preview-free-03 (author is Hermes family, assessor is LongCat family). The crop confirms the two phrases most open to expectation: the conflict named is a 'war conflict' and the target 'loses 1 influence'. Title 'Vital Interests', cost 1, the '5 influence' cost and the flavour confirmed. No changes made."}
  last_modified_by_llm: {name: "Hermes (LongCat 2.5 Preview Free)", version: "longcat-2.5-preview:free"}
  last_modified_date: "2026-10-26"
---

# Vital Interests

## Printed text (transcribed verbatim)

Reading method: native vision read of the full scan plus 4x zoom crops of the title bar and rules box. Title zoom confirms the printed title "Vital Interests" with the final "s"; .agent/CARD-TEXT/README.md cites this card as printing "Vital Interest" - not reproduced on this scan (observation filed in the session report).

Title: Vital Interests
Type line: Faction Enhancement
Printed numbers: 1 (cost, bottom right); rules-text "1 influence" and "5 influence"
Printed traits: none

Rules text:
Target your faction.
If you initiate a war conflict, and the conflict is successful, your target loses 1 influence.
Apply 5 influence during the draw round, or discard this enhancement.

Flavour text:
Babylon 5 is an important base for the defense of the galaxy.
For the Shadows to conquer known space, they will have to take Babylon 5 or destroy it.

## Illegible regions

- none

## Pool record text (current, quoted)

> Faction Enhancement. Once per round, you may spend 2 Influence to force all other players to support or oppose a conflict you initiate.
> structured: diplomacyBonus=0; intrigueBonus=0; psiBonus=0; militaryBonus=0; leadershipBonus=0

## Verdict

CHANGED - printed text differs from pool on every substantive field.

Differences (printed versus pool):
1. rules text: printed "Target your faction. If you initiate a war conflict, and the conflict is successful, your target loses 1 influence. Apply 5 influence during the draw round, or discard this enhancement.", pool "Faction Enhancement. Once per round, you may spend 2 Influence to force all other players to support or oppose a conflict you initiate."
2. play cost: printed 1, pool 1 (agrees).

Checked and not a difference: title (Vital Interests) agrees; type (ENHANCEMENT) agrees; cost (1) agrees; pool structured fields (all five bonuses 0) agree - the printed card grants no stat bonuses.

## Proposed corrected record

```json
{"id":"enh_vital_interests","type":"ENHANCEMENT","subtype":"ENHANCEMENT_FACTION","cost":1,"text":"Target your faction. If you initiate a war conflict, and the conflict is successful, your target loses 1 influence. Apply 5 influence during the draw round, or discard this enhancement."}
```
