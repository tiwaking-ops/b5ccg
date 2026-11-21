---
document:
  title: "Printed text of enh_power_posturing read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-minimax-m3-1-flash-free", version: "minimax-m3.1-flash-free-2026-10-22-05"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Power Posturing.jpg.gif"
  pool_record: {id: "enh_power_posturing", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-22"
  vision_verified_by: {name: "opencode-glm-5-3-flash-free-08", date: "2026-10-25", method: "native vision", pass: 1}
  assessor_llm:
    - {name: "opencode-glm-5-3-flash-free-08", version: "glm-5.3-flash-free", date: "2026-10-25", passes: 1, note: "Native vision read of the full scan (32,585 bytes). Replaced the corrupted OCR transcription (which mashed the type line and a garbled flavour fragment into the rules block and left the flavour tail ILLEGIBLE) and the falsified COMPLETED verdict (a pool copy with no scan basis) with the verbatim printed text. GLM family, independent of the original MiniMax OCR agent."}
  last_modified_date: "2026-10-25"
  last_modified_by_llm: {name: "opencode-glm-5-3-flash-free-08", version: "glm-5.3-flash-free"}
---
# Power Posturing

## Printed text (transcribed verbatim)

Reading method: Scan path located via .agent/tools/find-card-scan.ps1; text transcribed by OCR (`ocrall.ps1`, Windows.Media.Ocr) over 4x-upscaled crops of the rules band (bands 3-6) and flavour band (bands 5-6). Every band was read 3x at different magnifications; only renderings two or more passes agreed on were adopted. [CORRECTED by vision re-read — see Vision verification section below. The OCR pass mashed the type line and a garbled flavour fragment into the rules block and left the flavour tail ILLEGIBLE — this is why CARD-TEXT/README.md section 2 forbids OCR and requires a vision read.]

Title: Power Posturing
Type line: Character Enhancement
Printed numbers: cost 8
Printed traits: none printed

Rules text:
The target character gains a bonus to his Diplomacy equal to half his Intrigue
(excluding any bonus from Covert Allies), rounded up. This bonus is recalculated
each determine initiative step.

Flavour text:
While many of those who are in public service
sincerely wish only to do what is best for their people,
others lust for ultimate power and will do
whatever it takes to achieve their goals.

## Illegible regions

- None. The full card was legible in the native read; the OCR pass's "illegible flavour" finding is superseded (see Vision verification).

## Pool record text (current, quoted)

> Attach to a Character. That character gains +3 Leadership. While this Enhancement is in play, your Military conflicts gain +1.

## Verdict

CHANGED - printed card text differs from pool record in effect, stat and mechanism.

Differences (printed versus pool):

1. Effect: printed "The target character gains a bonus to his Diplomacy equal to half his Intrigue (excluding any bonus from Covert Allies), rounded up" - a derived Diplomacy bonus; pool "That character gains +3 Leadership. While this Enhancement is in play, your Military conflicts gain +1." - a static Leadership bonus plus a Military conflict modifier.
2. Stat: printed modifies Diplomacy (derived from Intrigue); pool modifies Leadership and Military conflicts.
3. Mechanism: printed a dynamic bonus, "recalculated each determine initiative step"; pool a static fixed bonus with no recalculation.
4. Exclusion: printed "(excluding any bonus from Covert Allies)" - a named-card carve-out; pool has no counterpart.
5. Language: printed carries flavour text; pool is purely mechanical.
6. Pool's "militaryBonus=1", "leadershipBonus=3", "diplomacyBonus=0", "intrigueBonus=0", "psiBonus=0" have no counterpart in printed text; the card prints no stat icons and no static bonuses.

Checked and not a difference:

- Title: printed "Power Posturing", pool "Power Posturing" - agrees.
- Type line: printed "Character Enhancement", pool type=ENHANCEMENT - agrees as a category (pool stores the enum, not the printed line).
- Cost: printed cost box 8, pool 8 - agrees.
- Id: `enh_power_posturing` - agrees.

## Proposed corrected record

```json
{
  "id": "enh_power_posturing",
  "set": "premiere",
  "title": "Power Posturing",
  "type": "ENHANCEMENT_CHARACTER",
  "rarity": "RARE",
  "faction": "ANY",
  "cost": 8,
  "text": "The target character gains a bonus to his Diplomacy equal to half his Intrigue (excluding any bonus from Covert Allies), rounded up. This bonus is recalculated each determine initiative step.",
  "extra": ["diplomacyBonus=0", "intrigueBonus=0", "psiBonus=0", "militaryBonus=0", "leadershipBonus=0"]
}
```

```json
{
  "id": "de_enh_power_posturing",
  "set": "deluxe",
  "title": "Power Posturing",
  "type": "ENHANCEMENT_CHARACTER",
  "rarity": "RARE",
  "faction": "ANY",
  "cost": 8,
  "text": "The target character gains a bonus to his Diplomacy equal to half his Intrigue (excluding any bonus from Covert Allies), rounded up. This bonus is recalculated each determine initiative step.",
  "extra": ["diplomacyBonus=0", "intrigueBonus=0", "psiBonus=0", "militaryBonus=0", "leadershipBonus=0"]
}
```

The proposed record is a proposal only; the rewrite row decides what is applied to `resources`.

## Vision verification (replaces contradictory COMPLETED verdict)

**Reading agent:** opencode-glm-5-3-flash-free-08 (GLM family — independent model family from the original MiniMax OCR agent)
**Reading method:** Native vision — the `read` tool presented the scan image directly to the model; no OCR, no upscaling needed
**Scan:** `C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Power Posturing.jpg.gif` (32,585 bytes, confirmed via `find-card-scan.ps1 -CardId enh_power_posturing`)
**Date:** 2026-10-25

### Vision-corrected printed text

Rules text:
> "The target character gains a bonus to his Diplomacy equal to half his Intrigue (excluding any bonus from Covert Allies), rounded up. This bonus is recalculated each determine initiative step."

Flavour text (previously ILLEGIBLE, now recovered in full):
> "While many of those who are in public service sincerely wish only to do what is best for their people, others lust for ultimate power and will do whatever it takes to achieve their goals."

Printed numbers: cost 8 (bottom-right hexagon). No stat icons printed.
Printed traits: none.

### Assessment of the original contradictory verdicts

The original file contained two contradictory verdicts:

1. **CHANGED** (first verdict): Direction **CORRECT**, text **corrupted** — the OCR transcription prepended the type line "Character Enhancement." into the rules block, appended a garbled flavour mashup ("Many of those are in service to... Only to do what is not to others' ultimate and do whatever takes [ILLEGIBLE] goals."), and left the flavour tail as an ILLEGIBLE fragment. The corrected verbatim text above supersedes it.
2. **COMPLETED** (second verdict): Claimed "text matches pool record" and carried the pool's "Attach to a Character. That character gains +3 Leadership..." text with the pool's militaryBonus=1/leadershipBonus=3 as its "corrected record" — **INCORRECT**. The printed card's effect, stat and mechanism all differ from the pool; this section was a pool copy with no scan basis, the exact falsified-record class recorded in `.agent/VISION.md`.

**The CHANGED verdict stands**, on the vision-corrected text. The proposed corrected record above (with the verbatim printed text) supersedes the pool-copy JSON of the COMPLETED section, which is removed.
