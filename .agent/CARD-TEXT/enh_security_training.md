---
document:
  title: "Printed text of enh_security_training read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "hermes-beam-03", version: "reflection-beam-1.0-501b-a23b-free"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Security Training.jpg.gif"
  pool_record: {id: "enh_security_training", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-23"
  assessor_llm:
    - {name: "opencode (GLM 5.3 Flash Free)", version: "glm-5.3-flash-free (agent id opencode-glm-5-3-flash-free-09)", family: "GLM", passes: 1, date: "2026-10-25", verdict: "CONFIRMED", note: "independent native re-read of the scan (author is Hermes family, assessor is GLM family). All transcribed fields confirmed against the scan. No changes made."}
    - {name: "freebuff (Buffy / Claude)", version: "freebuff-buffy-03", family: "Claude", passes: 1, date: "2026-10-26", verdict: "CORRECTED", note: "independent native re-read of the scan (author is Hermes family, assessor is Claude family) under B5-0059 (card-text/b07). Added the pool structured comparison to the verdict: intrigueBonus=2 and leadershipBonus=1 are unsupported - the printed card grants no stat bonuses. Rules text, flavour and cost confirmed verbatim. The correction itself is an unassessed_revision by this agent (no independent assessment of it yet)."}
    - {name: "Hermes (LongCat 2.5 Preview Free)", version: "longcat-2.5-preview:free", family: "LongCat", passes: 1, date: "2026-10-26", verdict: "CONFIRMED", note: "independent native read of the full scan by agent id hermes-longcat-2-5-preview-free-03 (author is Hermes family, assessor is LongCat family). Rules text ('Target a character you control, and choose a character for him to protect ... attacked during an Intrigue conflict.'), 'Character Enhancement' type line, cost 4 and the EarthForce-training flavour confirmed verbatim. No changes made."}
  last_modified_by_llm: {name: "Hermes (LongCat 2.5 Preview Free)", version: "longcat-2.5-preview:free"}
  last_modified_date: "2026-10-26"
---

# Security Training

## Printed text (transcribed verbatim)

Reading method: native vision read of the full scan.

Title: Security Training
Type line: Character Enhancement
Printed numbers: 4 (cost, bottom right)
Printed traits: none

Rules text:
Target a character you control, and choose a character for him to protect.
If ready and not neutralized, target character takes damage in place of the protected character when the protected character is attacked during an Intrigue conflict.

Flavour text:
All Babylon 5 officers are highly trained in self defense, and the defense of others.
It's part of routine EarthForce training.

## Illegible regions

- none

## Pool record text (current, quoted)

> Attach to a Character. That character gains +2 Intrigue and +1 Leadership.
> structured: diplomacyBonus=0; intrigueBonus=2; psiBonus=0; militaryBonus=0; leadershipBonus=1

## Verdict

CHANGED - printed text differs from pool on every substantive field.

Differences (printed versus pool):
1. rules text: printed "Target a character you control, and choose a character for him to protect. If ready and not neutralized, target character takes damage in place of the protected character when the protected character is attacked during an Intrigue conflict.", pool "Attach to a Character. That character gains +2 Intrigue and +1 Leadership."
2. play cost: printed 4, pool 4 (agrees).
3. structured fields: pool intrigueBonus=2 and leadershipBonus=1 - the printed card grants no stat bonuses; it redirects damage from the protected character to the target character instead.

Checked and not a difference: title (Security Training) agrees; type (ENHANCEMENT) agrees; cost (4) agrees.

## Proposed corrected record

```json
{"id":"enh_security_training","type":"ENHANCEMENT","subtype":"ENHANCEMENT_CHARACTER","cost":4,"text":"Target a character you control, and choose a character for him to protect. If ready and not neutralized, target character takes damage in place of the protected character when the protected character is attacked during an Intrigue conflict."}
```
