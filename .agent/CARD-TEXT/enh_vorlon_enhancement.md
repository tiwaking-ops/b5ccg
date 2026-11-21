---
document:
  title: "Printed text of enh_vorlon_enhancement read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "hermes-beam-03", version: "reflection-beam-1.0-501b-a23b-free"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Vorlon Enhancement.jpg.gif"
  pool_record: {id: "enh_vorlon_enhancement", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-23"
  assessor_llm:
    - {name: "opencode (GLM 5.3 Flash Free)", version: "glm-5.3-flash-free (agent id opencode-glm-5-3-flash-free-09)", family: "GLM", passes: 1, date: "2026-10-25", verdict: "CONFIRMED", note: "independent native re-read of the scan (author is Hermes family, assessor is GLM family). All transcribed fields confirmed against the scan, including the final flavour line 'and other races, as telepaths can deter Shadow ships.' ('as', not 'so' - zoom-verified). No changes made."}
    - {name: "freebuff (Buffy / Claude)", version: "freebuff-buffy-03", family: "Claude", passes: 1, date: "2026-10-26", verdict: "CORRECTED", note: "independent native re-read of the scan with 5x/6x/8x zoom crops of the rules box and every flavour line (author is Hermes family, assessor is Claude family) under B5-0059 (card-text/b07). Added the missing rules-text numbers (4 Vorlon Marks, Psi of 1 or more, Psi raised to 15), the deluxe-printing mapping, and the structured comparison (psiBonus=2 unsupported - Psi is set to 15, not +2; the other +2 bonuses unsupported; pool text vs militaryBonus=0 inconsistency noted). The last flavour line was re-verified at 8x as 'and other races, as telepaths can deter Shadow ships.' The correction itself is an unassessed_revision by this agent (no independent assessment of it yet)."}
    - {name: "Hermes (LongCat 2.5 Preview Free)", version: "longcat-2.5-preview:free", family: "LongCat", passes: 1, date: "2026-10-26", verdict: "CONFIRMED", note: "independent native read of the full scan by agent id hermes-longcat-2-5-preview-free-03 (author is Hermes family, assessor is LongCat family). Rules text ('Requires 4 Vorlon Marks to play.', 'Target a character with Psi of 1 or more.', 'The character's Psi is raised to 15.'), 'Character Enhancement' type line, cost 10 and every flavour line confirmed verbatim. No changes made."}
  last_modified_by_llm: {name: "Hermes (LongCat 2.5 Preview Free)", version: "longcat-2.5-preview:free"}
  last_modified_date: "2026-10-26"
---

# Vorlon Enhancement

## Printed text (transcribed verbatim)

Reading method: native vision read of the full scan plus 5x/6x/8x zoom crops of the rules box and every flavour line. This scan is the DELUXE printing (find-card-scan maps enh_vorlon_enhancement to de_enh_vorlon_enhancement); the pool record quoted below is the premiere record.

Title: Vorlon Enhancement
Type line: Character Enhancement
Printed numbers: 10 (cost, bottom right); rules-text "Requires 4 Vorlon Marks", "Psi of 1 or more", Psi "raised to 15"
Printed traits: none

Rules text:
Requires 4 Vorlon Marks to play.
Target a character with Psi of 1 or more.
The character's Psi is raised to 15.

Flavour text:
Telepaths were discovered on Earth at the beginning of the 21st Century.
It was later learned that the Vorlons had been manipulating the genetic code of Humans and other races, as telepaths can deter Shadow ships.

## Illegible regions

- none

## Pool record text (current, quoted)

> Attach to a Character. That character gains +2 to all stats and the ability to participate in any conflict type.
> structured: diplomacyBonus=2; intrigueBonus=2; psiBonus=2; militaryBonus=0; leadershipBonus=2

## Verdict

CHANGED - printed text differs from pool on every substantive field.

Differences (printed versus pool):
1. rules text: printed "Requires 4 Vorlon Marks to play. Target a character with Psi of 1 or more. The character's Psi is raised to 15.", pool "Attach to a Character. That character gains +2 to all stats and the ability to participate in any conflict type."
2. play cost: printed 10, pool 10 (agrees).
3. structured fields: pool psiBonus=2 - the printed card SETS Psi to a fixed 15 (for a character whose Psi is 1 or more), it does not add +2; pool diplomacyBonus=2, intrigueBonus=2 and leadershipBonus=2 are likewise unsupported (no such bonuses printed), and no conflict-type participation ability is printed.
4. pool internal inconsistency (observation): the pool text claims "+2 to all stats" while its own militaryBonus=0.

Checked and not a difference: title (Vorlon Enhancement) agrees; type (ENHANCEMENT) agrees; cost (10) agrees.

## Proposed corrected record

```json
{"id":"enh_vorlon_enhancement","type":"ENHANCEMENT","subtype":"ENHANCEMENT_CHARACTER","cost":10,"text":"Requires 4 Vorlon Marks to play. Target a character with Psi of 1 or more. The character's Psi is raised to 15."}
```
