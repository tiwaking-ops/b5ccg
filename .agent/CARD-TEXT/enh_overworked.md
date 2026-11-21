---
document:
  title: "Printed text of enh_overworked read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-minimax-m3-1-flash-free", version: "minimax-m3.1-flash-free-2026-10-22-05"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Overworked.jpg.gif"
  pool_record: {id: "enh_overworked", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-22"
  vision_verified_by: {name: "opencode-glm-5-3-flash-free-08", date: "2026-10-25", method: "native vision", pass: 1}
  assessor_llm:
    - {name: "opencode-glm-5-3-flash-free-08", version: "glm-5.3-flash-free", date: "2026-10-25", passes: 1, note: "Native vision read of the full scan (32,732 bytes). Replaced the corrupted OCR transcription (which dropped the discard clause, doubled 'ready', and mashed flavour into the rules block) and the falsified COMPLETED verdict (a pool copy with no scan basis) with the verbatim printed text. GLM family, independent of the original MiniMax OCR agent."}
  last_modified_date: "2026-10-25"
  last_modified_by_llm: {name: "opencode-glm-5-3-flash-free-08", version: "glm-5.3-flash-free"}
---
# Overworked

## Printed text (transcribed verbatim)

Reading method: Scan path located via .agent/tools/find-card-scan.ps1; text transcribed by OCR (`ocrall.ps1`, Windows.Media.Ocr) over 4x-upscaled crops of the rules band (bands 3-6) and flavour band (bands 5-6). Every band was read 3x at different magnifications; only renderings two or more passes agreed on were adopted. [CORRECTED by vision re-read — see Vision verification section below. The OCR pass dropped the discard clause, read "each ready round" for "each round", and mashed the flavour's opening into the rules block — this is why CARD-TEXT/README.md section 2 forbids OCR and requires a vision read.]

Title: Overworked
Type line: Character Enhancement
Printed numbers: cost 2
Printed traits: none printed

Rules text:
Target an ambassador whose Ambassador's Assistant is not in play.
The controller must apply 1 influence to ready his ambassador each round, or he does not ready. Discard this enhancement when the Ambassador's Assistant enters play.

Flavour text:
An ambassador or commanding officer may feel the need to take on as many responsibilities as possible, to ensure that work is being done, and done correctly.
If not given the occasional break, this can affect the leader's abilities over time.

## Illegible regions

- None. The full card was legible in the native read; the OCR pass's "illegible flavour" finding is superseded (see Vision verification).

## Pool record text (current, quoted)

> Attach to an opponent's Character. That character is rotated at the start of each round. The opponent must spend 1 extra Influence to unrotate it.

## Verdict

CHANGED - printed card text differs from pool record in target, effect and mechanism.

Differences (printed versus pool):

1. Target: printed "Target an ambassador whose Ambassador's Assistant is not in play" - any ambassador filtered by the Assistant's absence; pool "Attach to an opponent's Character" - any opponent's character, no Assistant condition, and an "opponent's" restriction the print does not carry.
2. Effect: printed "The controller must apply 1 influence to ready his ambassador each round, or he does not ready." - an upkeep cost for readiness; pool "That character is rotated at the start of each round. The opponent must spend 1 extra Influence to unrotate it." - a forced rotation with an unrotate cost.
3. Card interaction: printed "Discard this enhancement when the Ambassador's Assistant enters play." - a removal condition tied to another specific card; pool has no counterpart.
4. Pool's "diplomacyBonus=0", "intrigueBonus=0", "psiBonus=0", "militaryBonus=0", "leadershipBonus=0" have no counterpart in printed text; the card prints no stat icons.

Checked and not a difference:

- Title: printed "Overworked", pool "Overworked" - agrees.
- Type line: printed "Character Enhancement", pool type=ENHANCEMENT - agrees as a category (pool stores the enum, not the printed line).
- Cost: printed cost box 2, pool 2 - agrees.
- Id: `enh_overworked` - agrees.

## Proposed corrected record

```json
{
  "id": "enh_overworked",
  "set": "premiere",
  "title": "Overworked",
  "type": "ENHANCEMENT_CHARACTER",
  "rarity": "COMMON",
  "faction": "ANY",
  "cost": 2,
  "text": "Target an ambassador whose Ambassador's Assistant is not in play. The controller must apply 1 influence to ready his ambassador each round, or he does not ready. Discard this enhancement when the Ambassador's Assistant enters play.",
  "extra": ["diplomacyBonus=0", "intrigueBonus=0", "psiBonus=0", "militaryBonus=0", "leadershipBonus=0"]
}
```

```json
{
  "id": "de_enh_overworked",
  "set": "deluxe",
  "title": "Overworked",
  "type": "ENHANCEMENT_CHARACTER",
  "rarity": "COMMON",
  "faction": "ANY",
  "cost": 2,
  "text": "Target an ambassador whose Ambassador's Assistant is not in play. The controller must apply 1 influence to ready his ambassador each round, or he does not ready. Discard this enhancement when the Ambassador's Assistant enters play.",
  "extra": ["diplomacyBonus=0", "intrigueBonus=0", "psiBonus=0", "militaryBonus=0", "leadershipBonus=0"]
}
```

The proposed record is a proposal only; the rewrite row decides what is applied to `resources`.

## Vision verification (replaces contradictory COMPLETED verdict)

**Reading agent:** opencode-glm-5-3-flash-free-08 (GLM family — independent model family from the original MiniMax OCR agent)
**Reading method:** Native vision — the `read` tool presented the scan image directly to the model; no OCR, no upscaling needed
**Scan:** `C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Overworked.jpg.gif` (32,732 bytes, confirmed via `find-card-scan.ps1 -CardId enh_overworked`)
**Date:** 2026-10-25

### Vision-corrected printed text

Rules text:
> "Target an ambassador whose Ambassador's Assistant is not in play. The controller must apply 1 influence to ready his ambassador each round, or he does not ready. Discard this enhancement when the Ambassador's Assistant enters play."

Flavour text (previously ILLEGIBLE, now recovered):
> "An ambassador or commanding officer may feel the need to take on as many responsibilities as possible, to ensure that work is being done, and done correctly. If not given the occasional break, this can affect the leader's abilities over time."

Printed numbers: cost 2 (bottom-right hexagon). No stat icons printed.
Printed traits: none.

### Assessment of the original contradictory verdicts

The original file contained two contradictory verdicts:

1. **CHANGED** (first verdict): Direction **CORRECT**, text **corrupted** — the OCR transcription dropped the discard clause ("Discard this enhancement when the Ambassador's Assistant enters play."), read "each ready round" for "each round", and appended a mashup of the flavour's opening ("An ambassador officer may try to take on as many as one Ambassador's Assistant at a time") to the rules block. The corrected verbatim text above supersedes it.
2. **COMPLETED** (second verdict): Claimed "text matches pool record" and carried the pool's "Attach to an opponent's Character..." text as its "corrected record" — **INCORRECT**. The printed card's target, effect and discard condition all differ from the pool; this section was a pool copy with no scan basis, the exact falsified-record class recorded in `.agent/VISION.md`.

**The CHANGED verdict stands**, on the vision-corrected text. The proposed corrected record above (with the verbatim printed text) supersedes the pool-copy JSON of the COMPLETED section, which is removed.
