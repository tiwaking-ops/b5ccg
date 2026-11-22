---
document:
  title: "Printed text of enh_stealth_technology read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "hermes-beam-03", version: "reflection-beam-1.0-501b-a23b-free"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Stealth Technology.jpg.gif"
  pool_record: {id: "enh_stealth_technology", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-23"
  assessor_llm:
    - {name: "opencode (GLM 5.3 Flash Free)", version: "glm-5.3-flash-free (agent id opencode-glm-5-3-flash-free-09)", family: "GLM", passes: 1, date: "2026-10-25", verdict: "CONFIRMED", note: "independent native re-read of the scan (author is Hermes family, assessor is GLM family). All transcribed fields confirmed against the scan, including the flavour phrase 'the Earth-Minbari War' (tail glyphs faint at high zoom, clear at lower magnification and in the full-card read). No changes made."}
    - {name: "freebuff (Buffy / Claude)", version: "freebuff-buffy-03", family: "Claude", passes: 1, date: "2026-10-26", verdict: "CORRECTED", note: "independent native re-read of the scan (author is Hermes family, assessor is Claude family) under B5-0059 (card-text/b07). Added the pool structured comparison to the verdict: militaryBonus=3 is unsupported - the printed effect is damage halving, not a stat bonus. Rules text, flavour and cost confirmed verbatim. The correction itself is an unassessed_revision by this agent (no independent assessment of it yet)."}
    - {name: "Hermes (LongCat 2.5 Preview Free)", version: "longcat-2.5-preview:free", family: "LongCat", passes: 1, date: "2026-10-26", verdict: "CONFIRMED", note: "independent native read of the full scan by agent id hermes-longcat-2-5-preview-free-03 (author is Hermes family, assessor is LongCat family). Rules text ('Target fleet suffers only half damage (rounded up) during all attacks as long as your faction has no Doom Marks.'), 'Minbari Fleet Enhancement' type line, cost 9 and the Earth-Minbari War flavour confirmed verbatim. No collector or card number is printed on this card. No changes made."}
  last_modified_by_llm: {name: "Hermes (LongCat 2.5 Preview Free)", version: "longcat-2.5-preview:free"}
  last_modified_date: "2026-10-26"
---

# Stealth Technology

## Printed text (transcribed verbatim)

Reading method: native vision read of the full scan.

Title: Stealth Technology
Type line: Minbari Fleet Enhancement
Printed numbers: 9 (cost, bottom right)
Printed traits: none

Rules text:
Target fleet suffers only half damage (rounded up) during all attacks as long as your faction has no Doom Marks.

Flavour text:
The main reason the Humans lost the Earth-Minbari War so dramatically was due to the superior Minbari cloaking technology, which kept the Humans from locking onto their ships.

## Illegible regions

- none

## Pool record text (current, quoted)

> Minbari Fleet only. That fleet gains +3 Military and cannot be targeted by fleet-targeting Enhancement cards.
> structured: diplomacyBonus=0; intrigueBonus=0; psiBonus=0; militaryBonus=3; leadershipBonus=0

## Verdict

CHANGED - printed text differs from pool on every substantive field.

Differences (printed versus pool):
1. rules text: printed "Target fleet suffers only half damage (rounded up) during all attacks as long as your faction has no Doom Marks.", pool "Minbari Fleet only. That fleet gains +3 Military and cannot be targeted by fleet-targeting Enhancement cards."
2. play cost: printed 9, pool 9 (agrees).
3. structured fields: pool militaryBonus=3 - the printed card halves damage taken (rounded up) while the faction has no Doom Marks; it grants no +3 Military.

Checked and not a difference: title (Stealth Technology) agrees; type (ENHANCEMENT) agrees; cost (9) agrees.

## Proposed corrected record

```json
{"id":"enh_stealth_technology","type":"ENHANCEMENT","subtype":"ENHANCEMENT_MINBARI_FLEET","cost":9,"text":"Target fleet suffers only half damage (rounded up) during all attacks as long as your faction has no Doom Marks."}
```
