---
document:
  title: "Printed text of enh_shunned read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "hermes-beam-03", version: "reflection-beam-1.0-501b-a23b-free"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Shunned.jpg.gif"
  pool_record: {id: "enh_shunned", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-23"
  assessor_llm:
    - {name: "opencode (GLM 5.3 Flash Free)", version: "glm-5.3-flash-free (agent id opencode-glm-5-3-flash-free-09)", family: "GLM", passes: 1, date: "2026-10-25", verdict: "CONFIRMED", note: "independent native re-read of the scan (author is Hermes family, assessor is GLM family). All transcribed fields confirmed against the scan. No changes made."}
    - {name: "freebuff (Buffy / Claude)", version: "freebuff-buffy-03", family: "Claude", passes: 1, date: "2026-10-26", verdict: "CORRECTED", note: "independent native re-read of the scan (author is Hermes family, assessor is Claude family) under B5-0059 (card-text/b07). Added the missing rules-text numbers (+1 influence, minimum ability of 1) to Printed numbers and the pool structured comparison (the flat -2 to all stats is unsupported) to the verdict. Rules text, flavour and cost confirmed verbatim. The correction itself is an unassessed_revision by this agent (no independent assessment of it yet)."}
    - {name: "Hermes (LongCat 2.5 Preview Free)", version: "longcat-2.5-preview:free", family: "LongCat", passes: 1, date: "2026-10-26", verdict: "CONFIRMED", note: "independent native read of the full scan by agent id hermes-longcat-2-5-preview-free-03 (author is Hermes family, assessor is LongCat family). Rules text ('Call a Babylon 5 vote', 'Babylon 5 gains +1 influence', 'minimum ability of 1'), 'Character Enhancement' type line, cost 1 and the flavour confirmed verbatim. No changes made."}
  last_modified_by_llm: {name: "Hermes (LongCat 2.5 Preview Free)", version: "longcat-2.5-preview:free"}
  last_modified_date: "2026-10-26"
---

# Shunned

## Printed text (transcribed verbatim)

Reading method: native vision read of the full scan.

Title: Shunned
Type line: Character Enhancement
Printed numbers: 1 (cost, bottom right); rules-text "+1 influence"; "minimum ability of 1"
Printed traits: none

Rules text:
Rotate your ambassador and select a target character. Call a Babylon 5 vote.
If the vote passes, Babylon 5 gains +1 influence and the target character loses Diplomacy equal to half of Babylon 5's influence, rounded up, to a minimum ability of 1.

Flavour text:
An ambassador may find himself with diminishing influence if he takes an unpopular course of action, or if his empire's military might weakens.

## Illegible regions

- none

## Pool record text (current, quoted)

> Attach to an opponent's Character. That character loses 2 from all stats (minimum 0). Discard when that character is healed.
> structured: diplomacyBonus=-2; intrigueBonus=-2; psiBonus=-2; militaryBonus=-2; leadershipBonus=-2

## Verdict

CHANGED - printed text differs from pool on every substantive field.

Differences (printed versus pool):
1. rules text: printed "Rotate your ambassador and select a target character. Call a Babylon 5 vote. If the vote passes, Babylon 5 gains +1 influence and the target character loses Diplomacy equal to half of Babylon 5's influence, rounded up, to a minimum ability of 1.", pool "Attach to an opponent's Character. That character loses 2 from all stats (minimum 0). Discard when that character is healed."
2. play cost: printed 1, pool 1 (agrees).
3. structured fields: pool carries -2 on all five bonuses - the printed effect is a vote-based Diplomacy loss only (equal to half of Babylon 5's influence, rounded up, to a minimum ability of 1), not a flat -2 to all stats.

Checked and not a difference: title (Shunned) agrees; type (ENHANCEMENT) agrees; cost (1) agrees.

## Proposed corrected record

```json
{"id":"enh_shunned","type":"ENHANCEMENT","subtype":"ENHANCEMENT_CHARACTER","cost":1,"text":"Rotate your ambassador and select a target character. Call a Babylon 5 vote. If the vote passes, Babylon 5 gains +1 influence and the target character loses Diplomacy equal to half of Babylon 5's influence, rounded up, to a minimum ability of 1."}
```
