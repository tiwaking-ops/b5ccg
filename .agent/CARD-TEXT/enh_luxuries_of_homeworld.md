---
document:
  title: "Printed text of enh_luxuries_of_homeworld read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-minimax-m3-1-flash-free", version: "minimax-m3.1-flash-free-2026-10-22-05"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Luxuries of Homeworld.jpg.gif"
  pool_record: {id: "enh_luxuries_of_homeworld", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-22"
  vision_verified_by: {name: "opencode-glm-5-3-flash-free-08", date: "2026-10-25", method: "native vision", pass: 1}
  assessor_llm:
    - {name: "opencode-glm-5-3-flash-free-08", version: "glm-5.3-flash-free", date: "2026-10-25", passes: 1, note: "Native vision read of the full scan (35,186 bytes). Replaced the corrupted OCR transcription and the falsified COMPLETED verdict (a pool copy with no scan basis) with the verbatim printed text. GLM family, independent of the original MiniMax OCR agent."}
  last_modified_date: "2026-10-25"
  last_modified_by_llm: {name: "opencode-glm-5-3-flash-free-08", version: "glm-5.3-flash-free"}
---
# Luxuries of Homeworld

## Printed text (transcribed verbatim)

Reading method: Scan path located via .agent/tools/find-card-scan.ps1; text transcribed by OCR (`ocrall.ps1`, Windows.Media.Ocr) over 4x-upscaled crops of the rules band (bands 3-6) and flavour band (bands 5-6). Every band was read 3x at different magnifications; only renderings two or more passes agreed on were adopted. [CORRECTED by vision re-read — see Vision verification section below. The OCR pass corrupted the rules text tail and the whole flavour, and dropped the "un-" from "once unneutralized," — this is why CARD-TEXT/README.md section 2 forbids OCR and requires a vision read.]

Title: Luxuries of Homeworld
Type line: Character Enhancement
Printed numbers: cost 6
Printed traits: none printed

Rules text:
Target a supporting character.
The target may act as an Inner Circle character until he is neutralized.
Then, the character is not discarded and heals as an Inner Circle character, but once unneutralized, this enhancement must be discarded.

Flavour text:
Babylon 5 is light-years away from the homeworlds of the many races. Even by hyperspace, it may be weeks before perishables can be delivered, and transport space is at a premium. Precious luxuries are, therefore, highly valued.

## Illegible regions

- None. The full card was legible in the native read; the OCR pass's "illegible flavour" finding is superseded (see Vision verification).

## Pool record text (current, quoted)

> Attach to a Character. That character gains +2 Diplomacy. Once per round, you may spend 1 Influence to prevent this character from being rotated.

## Verdict

CHANGED - printed card text differs from pool record in effect and mechanism.

Differences (printed versus pool):

1. Effect: printed "The target may act as an Inner Circle character until he is neutralized. Then, the character is not discarded and heals as an Inner Circle character, but once unneutralized, this enhancement must be discarded." - an Inner Circle substitution effect with a discard condition; pool "Attach to a Character. That character gains +2 Diplomacy. Once per round, you may spend 1 Influence to prevent this character from being rotated." - a permanent stat bonus with a passive prevention.
2. Mechanic type: printed an Inner Circle behaviour rule; pool a Diplomacy-bonus rule. Different category of card effect.
3. Attachment wording: printed "Target a supporting character" (a targeting restriction); pool "Attach to a Character" (unrestricted).
4. Pool's "diplomacyBonus=2", "intrigueBonus=0", "psiBonus=0", "militaryBonus=0", "leadershipBonus=0" have no counterpart in printed text; the card prints no stat icons at all, so diplomacyBonus=2 is unsupported by the print.

Checked and not a difference:

- Title: printed "Luxuries of Homeworld", pool "Luxuries of Homeworld" - agrees.
- Type line: printed "Character Enhancement", pool type=ENHANCEMENT - agrees as a category (pool stores the enum, not the printed line).
- Cost: printed cost box 6, pool 6 - agrees.
- Id: `enh_luxuries_of_homeworld` - agrees.

## Proposed corrected record

```json
{
  "id": "enh_luxuries_of_homeworld",
  "set": "premiere",
  "title": "Luxuries of Homeworld",
  "type": "ENHANCEMENT_CHARACTER",
  "rarity": "UNCOMMON",
  "faction": "ANY",
  "cost": 6,
  "text": "Target a supporting character. The target may act as an Inner Circle character until he is neutralized. Then, the character is not discarded and heals as an Inner Circle character, but once unneutralized, this enhancement must be discarded.",
  "extra": ["diplomacyBonus=0", "intrigueBonus=0", "psiBonus=0", "militaryBonus=0", "leadershipBonus=0"]
}
```

```json
{
  "id": "de_enh_luxuries_of_homeworld",
  "set": "deluxe",
  "title": "Luxuries of Homeworld",
  "type": "ENHANCEMENT_CHARACTER",
  "rarity": "UNCOMMON",
  "faction": "ANY",
  "cost": 6,
  "text": "Target a supporting character. The target may act as an Inner Circle character until he is neutralized. Then, the character is not discarded and heals as an Inner Circle character, but once unneutralized, this enhancement must be discarded.",
  "extra": ["diplomacyBonus=0", "intrigueBonus=0", "psiBonus=0", "militaryBonus=0", "leadershipBonus=0"]
}
```

The proposed record is a proposal only; the rewrite row decides what is applied to `resources`.

## Vision verification (replaces contradictory COMPLETED verdict)

**Reading agent:** opencode-glm-5-3-flash-free-08 (GLM family — independent model family from the original MiniMax OCR agent)
**Reading method:** Native vision — the `read` tool presented the scan image directly to the model; no OCR, no upscaling needed
**Scan:** `C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Luxuries of Homeworld.jpg.gif` (35,186 bytes, confirmed via `find-card-scan.ps1 -CardId enh_luxuries_of_homeworld`)
**Date:** 2026-10-25

### Vision-corrected printed text

Rules text:
> "Target a supporting character. The target may act as an Inner Circle character until he is neutralized. Then, the character is not discarded and heals as an Inner Circle character, but once unneutralized, this enhancement must be discarded."

Flavour text (previously ILLEGIBLE, now recovered):
> "Babylon 5 is light-years away from the homeworlds of the many races. Even by hyperspace, it may be weeks before perishables can be delivered, and transport space is at a premium. Precious luxuries are, therefore, highly valued."

Printed numbers: cost 6 (bottom-right hexagon). No stat icons printed.
Printed traits: none.

### Assessment of the original contradictory verdicts

The original file contained two contradictory verdicts:

1. **CHANGED** (first verdict): Direction **CORRECT**, text **corrupted** — the OCR transcription was partly garbage ("Babylon 5 S Fight. Yeah's away from the trereny rates..."), mixed flavour into the rules block, and dropped the "un-" from "once unneutralized,". The corrected verbatim text above supersedes it.
2. **COMPLETED** (second verdict): Claimed "text matches pool record" and carried the pool's "+2 Diplomacy" text and `diplomacyBonus=2` as its "corrected record" — **INCORRECT**. The printed card carries no Diplomacy bonus of any kind; this section was a pool copy with no scan basis, the exact falsified-record class recorded in `.agent/VISION.md` (auto/vision "silently dropped the image").

**The CHANGED verdict stands**, on the vision-corrected text. The proposed corrected record above (with the verbatim printed text and zeroed stat bonuses) supersedes the pool-copy JSON of the COMPLETED section, which is removed.
