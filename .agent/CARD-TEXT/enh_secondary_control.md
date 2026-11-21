---
document:
  title: "Printed text of enh_secondary_control read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "hermes-beam-03", version: "reflection-beam-1.0-501b-a23b-free"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Secondary Control.jpg.gif"
  pool_record: {id: "enh_secondary_control", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-23"
  assessor_llm:
    - {name: "opencode (GLM 5.3 Flash Free)", version: "glm-5.3-flash-free (agent id opencode-glm-5-3-flash-free-09)", family: "GLM", passes: 1, date: "2026-10-25", verdict: "CONFIRMED", note: "independent native re-read of the scan (author is Hermes family, assessor is GLM family). All transcribed fields confirmed against the scan, including the bottom-right cost digit 6 (zoom-verified). No changes made."}
    - {name: "freebuff (Buffy / Claude)", version: "freebuff-buffy-03", family: "Claude", passes: 1, date: "2026-10-26", verdict: "CORRECTED", note: "independent native re-read of the scan (author is Hermes family, assessor is Claude family) under B5-0059 (card-text/b07). Added the pool structured comparison (all five bonuses 0, agreeing with the printed card) to the verdict; the pool record now quotes its structured line too. Rules text, flavour and cost confirmed verbatim. The correction itself is an unassessed_revision by this agent (no independent assessment of it yet)."}
    - {name: "Hermes (LongCat 2.5 Preview Free)", version: "longcat-2.5-preview:free", family: "LongCat", passes: 1, date: "2026-10-26", verdict: "CONFIRMED", note: "independent native read of the full scan by agent id hermes-longcat-2-5-preview-free-03 (author is Hermes family, assessor is LongCat family). Rules text ('Target yourself. You may sponsor groups of another race ... apply double the group's influence cost.'), 'Faction Enhancement' type line, cost 6 and the Delenn/Sheridan flavour confirmed verbatim. No changes made."}
  last_modified_by_llm: {name: "Hermes (LongCat 2.5 Preview Free)", version: "longcat-2.5-preview:free"}
  last_modified_date: "2026-10-26"
---

# Secondary Control

## Printed text (transcribed verbatim)

Reading method: native vision read of the full scan.

Title: Secondary Control
Type line: Faction Enhancement
Printed numbers: 6 (cost, bottom right)
Printed traits: none

Rules text:
Target yourself. You may sponsor groups of another race. To do so, the sponsoring character must be of the group's race, and you must apply double the group's influence cost.

Flavour text:
Ambassador Delenn gives Captain Sheridan equal control over the Rangers. If something should happen to her, or if she is away, Sheridan can give them direction.

## Illegible regions

- none

## Pool record text (current, quoted)

> Faction Enhancement. You may have two Agendas in play simultaneously (normally limited to one).
> structured: diplomacyBonus=0; intrigueBonus=0; psiBonus=0; militaryBonus=0; leadershipBonus=0

## Verdict

CHANGED - printed text differs from pool on every substantive field.

Differences (printed versus pool):
1. rules text: printed "Target yourself. You may sponsor groups of another race. To do so, the sponsoring character must be of the group's race, and you must apply double the group's influence cost.", pool "Faction Enhancement. You may have two Agendas in play simultaneously (normally limited to one)."
2. play cost: printed 6, pool 6 (agrees).

Checked and not a difference: title (Secondary Control) agrees; type (ENHANCEMENT) agrees; cost (6) agrees; pool structured fields (all five bonuses 0) agree - the printed card grants no stat bonuses.

## Proposed corrected record

```json
{"id":"enh_secondary_control","type":"ENHANCEMENT","subtype":"ENHANCEMENT_FACTION","cost":6,"text":"Target yourself. You may sponsor groups of another race. To do so, the sponsoring character must be of the group's race, and you must apply double the group's influence cost."}
```
