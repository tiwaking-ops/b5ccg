---
document:
  title: "Printed text of enh_triluminary read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "hermes-beam-03", version: "reflection-beam-1.0-501b-a23b-free"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Triluminary.jpg.gif"
  pool_record: {id: "enh_triluminary", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-23"
  assessor_llm:
    - {name: "opencode (GLM 5.3 Flash Free)", version: "glm-5.3-flash-free (agent id opencode-glm-5-3-flash-free-09)", family: "GLM", passes: 1, date: "2026-10-25", verdict: "CORRECTED", note: "independent native re-read of the scan (author is Hermes family, assessor is GLM family). Zoomed re-read confirms the flavour word is 'Triluminary' at both occurrences, not 'Triluminatory'. Corrected the flavour transcription. All other fields confirmed. The correction itself is an unassessed_revision by this agent (no independent assessment of it yet)."}
    - {name: "freebuff (Buffy / Claude)", version: "freebuff-buffy-03", family: "Claude", passes: 1, date: "2026-10-26", verdict: "CORRECTED", note: "independent native re-read of the scan with 3x/4x zoom crops of the rules box and flavour (author is Hermes family, assessor is Claude family) under B5-0059 (card-text/b07). Corrected: Printed traits was 'Minbari' (Minbari is only in the type line), '+2 Diplomacy' and the 'above 4' threshold were missing from Printed numbers, the verdict omitted the structured comparison (psiBonus=2 unsupported, diplomacyBonus=2 agrees), and the deluxe-printing mapping was not noted. Rules text and flavour confirmed verbatim at zoom. The correction itself is an unassessed_revision by this agent (no independent assessment of it yet)."}
    - {name: "Hermes (LongCat 2.5 Preview Free)", version: "longcat-2.5-preview:free", family: "LongCat", passes: 1, date: "2026-10-26", verdict: "CONFIRMED", note: "independent native read of the full scan by agent id hermes-longcat-2-5-preview-free-03 (author is Hermes family, assessor is LongCat family). Rules text ('Target the Minbari ambassador', '+2 Diplomacy', 'tension toward the Humans cannot rise above 4', 'Destiny Mark and a Vorlon Mark'), 'Minbari Character Enhancement' type line, cost 8 and the Valen flavour confirmed verbatim. No changes made."}
  last_modified_by_llm: {name: "Hermes (LongCat 2.5 Preview Free)", version: "longcat-2.5-preview:free"}
  last_modified_date: "2026-10-26"
---

# Triluminary

## Printed text (transcribed verbatim)

Reading method: native vision read of the full scan plus 3x/4x zoom crops of the rules box and flavour. This scan is the DELUXE printing (find-card-scan maps enh_triluminary to de_enh_triluminary); the pool record quoted below is the premiere record.

Title: Triluminary
Type line: Minbari Character Enhancement
Printed numbers: 8 (cost, bottom right); rules-text "+2 Diplomacy"; tension threshold "above 4"
Printed traits: none ("Minbari" appears only in the type line "Minbari Character Enhancement", not as a separate trait line)

Rules text:
Target the Minbari ambassador.
The ambassador gains +2 Diplomacy while in possession of this item.
Minbari tension toward the Humans cannot rise above 4 while this item is in play.
Character gains a Destiny Mark and a Vorlon Mark.

Flavour text:
The Triluminary is a rare Minbari device handed down from the time of Valen, the Minbari not of Minbar. Valen delivered the Triluminary from an unknown source. Its strange powers are not fully understood.

## Illegible regions

- none

## Pool record text (current, quoted)

> Minbari Character only. That character gains +2 Psi and +2 Diplomacy. Minbari only.
> structured: diplomacyBonus=2; intrigueBonus=0; psiBonus=2; militaryBonus=0; leadershipBonus=0

## Verdict

CHANGED - printed text differs from pool on every substantive field.

Differences (printed versus pool):
1. rules text: printed "Target the Minbari ambassador. The ambassador gains +2 Diplomacy while in possession of this item. Minbari tension toward the Humans cannot rise above 4 while this item is in play. Character gains a Destiny Mark and a Vorlon Mark.", pool "Minbari Character only. That character gains +2 Psi and +2 Diplomacy. Minbari only."
2. play cost: printed 8, pool 8 (agrees).
3. structured fields: pool psiBonus=2 - no Psi bonus is printed anywhere on the card.

Checked and not a difference: title (Triluminary) agrees; type (ENHANCEMENT) agrees; cost (8) agrees; pool diplomacyBonus=2 agrees with the printed "+2 Diplomacy".

## Proposed corrected record

```json
{"id":"enh_triluminary","type":"ENHANCEMENT","subtype":"ENHANCEMENT_MINBARI_CHARACTER","cost":8,"text":"Target the Minbari ambassador. The ambassador gains +2 Diplomacy while in possession of this item. Minbari tension toward the Humans cannot rise above 4 while this item is in play. Character gains a Destiny Mark and a Vorlon Mark."}
```
