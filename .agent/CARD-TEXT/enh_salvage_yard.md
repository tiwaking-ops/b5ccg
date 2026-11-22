---
document:
  title: "Printed text of enh_salvage_yard read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "hermes-beam-03", version: "reflection-beam-1.0-501b-a23b-free"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Salvage Yard.jpg.gif"
  pool_record: {id: "enh_salvage_yard", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-23"
  assessor_llm:
    - {name: "opencode (GLM 5.3 Flash Free)", version: "glm-5.3-flash-free (agent id opencode-glm-5-3-flash-free-09)", family: "GLM", passes: 1, date: "2026-10-25", verdict: "CORRECTED", note: "independent native re-read of the scan (author is Hermes family, assessor is GLM family). Zoomed re-read confirms the printed line is 'you may apply influence equal its cost to' - the word 'to' after 'equal' is not printed. Corrected the transcription, the verdict quote and the proposed JSON. The correction itself is an unassessed_revision by this agent (no independent assessment of it yet)."}
    - {name: "freebuff (Buffy / Claude)", version: "freebuff-buffy-03", family: "Claude", passes: 1, date: "2026-10-26", verdict: "CORRECTED", note: "independent native re-read of the scan plus zoomed rules-box crop (author is Hermes family, assessor is Claude family) under B5-0059 (card-text/b07). Added the missing rules-text threshold 'less than 7' to Printed numbers and the pool structured comparison (all five bonuses 0, agreeing with the printed card) to the verdict. Rules text, flavour and cost confirmed verbatim. The correction itself is an unassessed_revision by this agent (no independent assessment of it yet)."}
    - {name: "Hermes (LongCat 2.5 Preview Free)", version: "longcat-2.5-preview:free", family: "LongCat", passes: 1, date: "2026-10-26", verdict: "CONFIRMED", note: "independent native read of the full scan by agent id hermes-longcat-2-5-preview-free-03 (author is Hermes family, assessor is LongCat family). The full-scan read alone inserted a 'to' after 'equal'; a 5x LANCZOS rules-box crop shows the printed line is 'you may apply influence equal its cost to' with no 'to' after 'equal', so the record's transcription is confirmed against the print. Cost 10, the 'less than 7' threshold, the flavour and the 'Location Enhancement' type line confirmed. No changes made."}
  last_modified_by_llm: {name: "Hermes (LongCat 2.5 Preview Free)", version: "longcat-2.5-preview:free"}
  last_modified_date: "2026-10-26"
---

# Salvage Yard

## Printed text (transcribed verbatim)

Reading method: native vision read of the full scan.

Title: Salvage Yard
Type line: Location Enhancement
Printed numbers: 10 (cost, bottom right); rules-text threshold "less than 7" (the printed Military rating)
Printed traits: none

Rules text:
Target one of your locations.
Whenever a fleet of your race is discarded,
you may apply influence equal its cost to
place it in its owner's hand instead of the
discard pile, provided the Military rating
printed on the card is less than 7.

Flavour text:
If a warship is salvageable, it may be sent to a repair yard
so it can be returned to service.
Babylon 5 has the ability
to repair damaged space ships.

## Illegible regions

- none

## Pool record text (current, quoted)

> Attach to a Location card. Once per round, you may take a Fleet card from your discard pile and put it into play at half its Military value (rounded down).
> structured: diplomacyBonus=0; intrigueBonus=0; psiBonus=0; militaryBonus=0; leadershipBonus=0

## Verdict

CHANGED - printed text differs from pool on every substantive field.

Differences (printed versus pool):
1. rules text: printed "Target one of your locations. Whenever a fleet of your race is discarded, you may apply influence equal its cost to place it in its owner's hand instead of the discard pile, provided the Military rating printed on the card is less than 7.", pool "Attach to a Location card. Once per round, you may take a Fleet card from your discard pile and put it into play at half its Military value (rounded down)."
2. play cost: printed 10, pool 10 (agrees).

Checked and not a difference: title (Salvage Yard) agrees; type (ENHANCEMENT) agrees; cost (10) agrees; pool structured fields (all five bonuses 0) agree - the printed card grants no stat bonuses.

## Proposed corrected record

```json
{"id":"enh_salvage_yard","type":"ENHANCEMENT","subtype":"ENHANCEMENT_LOCATION","cost":10,"text":"Target one of your locations. Whenever a fleet of your race is discarded, you may apply influence equal its cost to place it in its owner's hand instead of the discard pile, provided the Military rating printed on the card is less than 7."}
```
