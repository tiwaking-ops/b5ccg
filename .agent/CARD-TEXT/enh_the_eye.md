---
document:
  title: "Printed text of enh_the_eye read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "hermes-beam-03", version: "reflection-beam-1.0-501b-a23b-free"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\The Eye.jpg.gif"
  pool_record: {id: "enh_the_eye", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-23"
  assessor_llm:
    - {name: "opencode (GLM 5.3 Flash Free)", version: "glm-5.3-flash-free (agent id opencode-glm-5-3-flash-free-09)", family: "GLM", passes: 1, date: "2026-10-25", verdict: "CONFIRMED", note: "independent native re-read of the scan (author is Hermes family, assessor is GLM family). All transcribed fields confirmed against the scan. No changes made."}
    - {name: "freebuff (Buffy / Claude)", version: "freebuff-buffy-03", family: "Claude", passes: 1, date: "2026-10-26", verdict: "CORRECTED", note: "independent native re-read of the scan with 3x/5x zoom crops of the type line, trait, rules and flavour (author is Hermes family, assessor is Claude family) under B5-0059 (card-text/b07). Corrected: Printed traits was 'Unique, Centauri' (Centauri is only in the type line), the 'Unique.' trait line had been included in the rules text and the proposed JSON text, '+1 influence' was missing from Printed numbers, and the verdict omitted the structured comparison (diplomacyBonus=3 and intrigueBonus=2 unsupported). Rules text and flavour confirmed verbatim at zoom. The correction itself is an unassessed_revision by this agent (no independent assessment of it yet)."}
    - {name: "Hermes (LongCat 2.5 Preview Free)", version: "longcat-2.5-preview:free", family: "LongCat", passes: 1, date: "2026-10-26", verdict: "CONFIRMED", note: "independent native read of the full scan by agent id hermes-longcat-2-5-preview-free-03 (author is Hermes family, assessor is LongCat family). The 'Unique.' trait line, rules text ('gains +1 influence', 'Character gains a Destiny Mark.'), 'Centauri Character Enhancement' type line, cost 10 and the flavour confirmed verbatim. No changes made."}
  last_modified_by_llm: {name: "Hermes (LongCat 2.5 Preview Free)", version: "longcat-2.5-preview:free"}
  last_modified_date: "2026-10-26"
---

# The Eye

## Printed text (transcribed verbatim)

Reading method: native vision read of the full scan.

Title: The Eye
Type line: Centauri Character Enhancement
Printed numbers: 10 (cost, bottom right); rules-text "+1 influence"
Printed traits: Unique ("Centauri" appears only in the type line "Centauri Character Enhancement", not as a separate trait line)

Rules text:
The character's controller gains +1 influence while the character is enhanced by The Eye.
Character gains a Destiny Mark.

Flavour text:
The Eye was the symbol of Centauri power for the first Centauri Emperor. Whoever possesses it may be seen as a possible candidate for the throne.

## Illegible regions

- none

## Pool record text (current, quoted)

> Attach to a Centauri Character. That character gains +3 Diplomacy and +2 Intrigue. Only one Centauri character may have this Enhancement.
> structured: diplomacyBonus=3; intrigueBonus=2; psiBonus=0; militaryBonus=0; leadershipBonus=0

## Verdict

CHANGED - printed text differs from pool on every substantive field.

Differences (printed versus pool):
1. rules text: printed "The character's controller gains +1 influence while the character is enhanced by The Eye. Character gains a Destiny Mark.", pool "Attach to a Centauri Character. That character gains +3 Diplomacy and +2 Intrigue. Only one Centauri character may have this Enhancement."
2. printed traits: printed "Unique", pool none.
3. structured fields: pool diplomacyBonus=3 and intrigueBonus=2 - the printed card grants no stat bonuses; it gives the controller +1 influence and puts a Destiny Mark on the character (no pool field for either effect).
4. play cost: printed 10, pool 10 (agrees).

Checked and not a difference: title (The Eye) agrees; type (ENHANCEMENT) agrees; cost (10) agrees.

## Proposed corrected record

```json
{"id":"enh_the_eye","type":"ENHANCEMENT","subtype":"ENHANCEMENT_CENTAURI_CHARACTER","cost":10,"text":"The character's controller gains +1 influence while the character is enhanced by The Eye. Character gains a Destiny Mark.","traits":["Unique"]}
```
