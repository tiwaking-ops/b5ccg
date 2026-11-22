---
document:
  title: "Printed text of enh_prophecy read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-minimax-m3-1-flash-free", version: "minimax-m3.1-flash-free-2026-10-22-05"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Prophecy.jpg.gif"
  pool_record: {id: "enh_prophecy", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-22"
  vision_verified_by: {name: "opencode-glm-5-3-flash-free-08", date: "2026-10-25", method: "native vision", pass: 1}
  assessor_llm:
    - {name: "opencode-glm-5-3-flash-free-08", version: "glm-5.3-flash-free", date: "2026-10-25", passes: 1, note: "Native vision read of the full scan (26,970 bytes). Recovered the full attributed flavour quote (ILLEGIBLE to the OCR pass), unmashed the type line from the rules block, and replaced the falsified COMPLETED verdict (a pool copy with no scan basis) with the verbatim printed text. GLM family, independent of the original MiniMax OCR agent."}
  last_modified_date: "2026-10-25"
  last_modified_by_llm: {name: "opencode-glm-5-3-flash-free-08", version: "glm-5.3-flash-free"}
---
# Prophecy

## Printed text (transcribed verbatim)

Reading method: Scan path located via .agent/tools/find-card-scan.ps1; text transcribed by OCR (`ocrall.ps1`, Windows.Media.Ocr) over 4x-upscaled crops of the rules band (bands 3-6) and flavour band (bands 5-6). Every band was read 3x at different magnifications; only renderings two or more passes agreed on were adopted. [CORRECTED by vision re-read — see Vision verification section below. The OCR pass lost the flavour entirely, mashed the type line into the rules block, and left the flavour as corrupted fragments — this is why CARD-TEXT/README.md section 2 forbids OCR and requires a vision read.]

Title: Prophecy
Type line: Character Enhancement
Printed numbers: cost 2
Printed traits: one small icon at the bottom-left corner (blue/white, triangle-like); not conclusively identifiable at scan resolution — recorded as uncertain, not guessed

Rules text:
Must be sponsored by a seeress.
Target character gains a Destiny Mark and a Doom Mark.

Flavour text:
"The future reveals itself only reluctantly, Ambassador.
Take the sign for what it is. Look for it when it appears...
One more thing — you will be Emperor.
That part of your destiny cannot be avoided."
— Lady Morella to Londo Mollari

## Illegible regions

- Flavour: fully legible in the native read; the OCR pass's "ILLEGIBLE flavour" finding is superseded (see Vision verification).
- Bottom-left icon: present but not conclusively identifiable at scan resolution; recorded as uncertain (see Printed traits).

## Pool record text (current, quoted)

> Attach to a Character. Once per game, rotate this Enhancement to look at the top 5 cards of any draw pile and rearrange them in any order.

## Verdict

CHANGED - printed card text differs from pool record in effect and mechanism.

Differences (printed versus pool):

1. Effect: printed "Must be sponsored by a seeress. Target character gains a Destiny Mark and a Doom Mark." - a sponsorship-gated grant of two marks; pool "Once per game, rotate this Enhancement to look at the top 5 cards of any draw pile and rearrange them in any order." - a draw-pile peek-and-rearrange mechanic.
2. Sponsorship: printed "Must be sponsored by a seeress" - a sponsor-type restriction; pool has no sponsorship condition.
3. Marks: printed grants "a Destiny Mark and a Doom Mark"; pool has no marks.
4. Activation: printed a passive grant on sponsorship; pool an activated "once per game" rotate effect.
5. Language: printed carries an attributed flavour quote; pool is purely mechanical.
6. Pool's "psiBonus=1", "diplomacyBonus=0", "intrigueBonus=0", "militaryBonus=0", "leadershipBonus=0" have no counterpart in printed text; the card prints no stat bonuses.

Checked and not a difference:

- Title: printed "Prophecy", pool "Prophecy" - agrees.
- Type line: printed "Character Enhancement", pool type=ENHANCEMENT - agrees as a category (pool stores the enum, not the printed line).
- Cost: printed cost box 2, pool 2 - agrees.
- Id: `enh_prophecy` - agrees.

## Proposed corrected record

```json
{
  "id": "enh_prophecy",
  "set": "premiere",
  "title": "Prophecy",
  "type": "ENHANCEMENT_CHARACTER",
  "rarity": "FIXED",
  "faction": "ANY",
  "cost": 2,
  "text": "Must be sponsored by a seeress. Target character gains a Destiny Mark and a Doom Mark.",
  "extra": ["diplomacyBonus=0", "intrigueBonus=0", "psiBonus=0", "militaryBonus=0", "leadershipBonus=0"]
}
```

```json
{
  "id": "de_enh_prophecy",
  "set": "deluxe",
  "title": "Prophecy",
  "type": "ENHANCEMENT_CHARACTER",
  "rarity": "FIXED",
  "faction": "ANY",
  "cost": 2,
  "text": "Must be sponsored by a seeress. Target character gains a Destiny Mark and a Doom Mark.",
  "extra": ["diplomacyBonus=0", "intrigueBonus=0", "psiBonus=0", "militaryBonus=0", "leadershipBonus=0"]
}
```

The proposed record is a proposal only; the rewrite row decides what is applied to `resources`.

## Vision verification (replaces contradictory COMPLETED verdict)

**Reading agent:** opencode-glm-5-3-flash-free-08 (GLM family — independent model family from the original MiniMax OCR agent)
**Reading method:** Native vision — the `read` tool presented the scan image directly to the model; no OCR, no upscaling needed
**Scan:** `C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Prophecy.jpg.gif` (26,970 bytes, confirmed via `find-card-scan.ps1 -CardId enh_prophecy`)
**Date:** 2026-10-25

### Vision-corrected printed text

Rules text:
> "Must be sponsored by a seeress. Target character gains a Destiny Mark and a Doom Mark."

Flavour text (previously ILLEGIBLE, now recovered in full, including its attribution):
> "The future reveals itself only reluctantly, Ambassador. Take the sign for what it is. Look for it when it appears... One more thing — you will be Emperor. That part of your destiny cannot be avoided." — Lady Morella to Londo Mollari

Printed numbers: cost 2 (bottom-right hexagon). No stat bonuses printed.
Printed traits: one small icon at the bottom-left corner (blue/white, triangle-like); not conclusively identifiable at scan resolution — recorded as uncertain, not guessed.

### Assessment of the original contradictory verdicts

The original file contained two contradictory verdicts:

1. **CHANGED** (first verdict): Direction **CORRECT**, rules text **nearly correct** — the OCR transcription had the rules text essentially right but mashed the type line "Character Enhancement." into the rules block, and lost the flavour entirely (corrupted fragments "iJture reveeS Lmkbrtwhennap*arse", "04 rote — Eft•czorr Tlat part of par ISy b"). The corrected verbatim text above supersedes it.
2. **COMPLETED** (second verdict): Claimed "text matches pool record" and carried the pool's "Attach to a Character. Once per game, rotate this Enhancement..." text with the pool's psiBonus=1 as its "corrected record" — **INCORRECT**. The printed card's effect, sponsorship condition and marks all differ from the pool; this section was a pool copy with no scan basis, the exact falsified-record class recorded in `.agent/VISION.md`.

**The CHANGED verdict stands**, on the vision-corrected text. The proposed corrected record above (with the verbatim printed text) supersedes the pool-copy JSON of the COMPLETED section, which is removed.
