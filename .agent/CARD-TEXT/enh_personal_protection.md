---
document:
  title: "Printed text of enh_personal_protection read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-minimax-m3-1-flash-free", version: "minimax-m3.1-flash-free-2026-10-22-05"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Personal Protection.jpg.gif"
  pool_record: {id: "enh_personal_protection", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-22"
  vision_verified_by: {name: "opencode-glm-5-3-flash-free-08", date: "2026-10-25", method: "native vision", pass: 1}
  assessor_llm:
    - {name: "opencode-glm-5-3-flash-free-08", version: "glm-5.3-flash-free", date: "2026-10-25", passes: 1, note: "Native vision read of the full scan (38,611 bytes). Replaced the corrupted OCR transcription (which dropped 'when the protected character is' from the damage clause, truncated the flavour mid-sentence, and mashed the type line into the rules block) and the falsified COMPLETED verdict (a pool copy with no scan basis) with the verbatim printed text. GLM family, independent of the original MiniMax OCR agent."}
  last_modified_date: "2026-10-25"
  last_modified_by_llm: {name: "opencode-glm-5-3-flash-free-08", version: "glm-5.3-flash-free"}
---
# Personal Protection

## Printed text (transcribed verbatim)

Reading method: Scan path located via .agent/tools/find-card-scan.ps1; text transcribed by OCR (`ocrall.ps1`, Windows.Media.Ocr) over 4x-upscaled crops of the rules band (bands 3-6) and flavour band (bands 5-6). Every band was read 3x at different magnifications; only renderings two or more passes agreed on were adopted. [CORRECTED by vision re-read — see Vision verification section below. The OCR pass dropped "when the protected character is" from the damage clause, truncated the flavour mid-sentence, and mashed the type line into the rules block — this is why CARD-TEXT/README.md section 2 forbids OCR and requires a vision read.]

Title: Personal Protection
Type line: Character Enhancement
Printed numbers: cost 4
Printed traits: none printed

Rules text:
Target a character you control, and choose a character for him to protect.
If ready and not neutralized, target character takes damage in place of the protected character when the protected character is attacked during a Diplomacy conflict.

Flavour text:
There are a select few who are so selfless that they will lay down their own lives to protect that of another.
Some do it for love, others do it out of duty, or just a respect for the sanctity of life.

## Illegible regions

- None. The full card was legible in the native read; the OCR pass's "illegible flavour tail" finding is superseded (see Vision verification).

## Pool record text (current, quoted)

> Attach to a Character. That character cannot be targeted by Intrigue conflicts.

## Verdict

CHANGED - printed card text differs from pool record in effect, mechanism and conflict type.

Differences (printed versus pool):

1. Effect: printed "target character takes damage in place of the protected character when the protected character is attacked during a Diplomacy conflict" - a damage-substitution shield; pool "That character cannot be targeted by Intrigue conflicts" - a passive targeting immunity.
2. Conflict type: printed "during a Diplomacy conflict" - protects in Diplomacy conflicts; pool "Intrigue conflicts" - a different conflict type.
3. Target: printed "Target a character you control, and choose a character for him to protect" - two choices, a protector and a protected character; pool attaches to a single Character with no protected-character choice.
4. Condition: printed "If ready and not neutralized" - a state check on the protector; pool has no condition.
5. Language: printed carries flavour text; pool is purely mechanical.
6. Pool's "diplomacyBonus=0", "intrigueBonus=0", "psiBonus=0", "militaryBonus=0", "leadershipBonus=0" have no counterpart in printed text; the card prints no stat icons.

Checked and not a difference:

- Title: printed "Personal Protection", pool "Personal Protection" - agrees.
- Type line: printed "Character Enhancement", pool type=ENHANCEMENT - agrees as a category (pool stores the enum, not the printed line).
- Cost: printed cost box 4, pool 4 - agrees.
- Id: `enh_personal_protection` - agrees.

## Proposed corrected record

```json
{
  "id": "enh_personal_protection",
  "set": "premiere",
  "title": "Personal Protection",
  "type": "ENHANCEMENT_CHARACTER",
  "rarity": "UNCOMMON",
  "faction": "ANY",
  "cost": 4,
  "text": "Target a character you control, and choose a character for him to protect. If ready and not neutralized, target character takes damage in place of the protected character when the protected character is attacked during a Diplomacy conflict.",
  "extra": ["diplomacyBonus=0", "intrigueBonus=0", "psiBonus=0", "militaryBonus=0", "leadershipBonus=0"]
}
```

```json
{
  "id": "de_enh_personal_protection",
  "set": "deluxe",
  "title": "Personal Protection",
  "type": "ENHANCEMENT_CHARACTER",
  "rarity": "UNCOMMON",
  "faction": "ANY",
  "cost": 4,
  "text": "Target a character you control, and choose a character for him to protect. If ready and not neutralized, target character takes damage in place of the protected character when the protected character is attacked during a Diplomacy conflict.",
  "extra": ["diplomacyBonus=0", "intrigueBonus=0", "psiBonus=0", "militaryBonus=0", "leadershipBonus=0"]
}
```

The proposed record is a proposal only; the rewrite row decides what is applied to `resources`.

## Vision verification (replaces contradictory COMPLETED verdict)

**Reading agent:** opencode-glm-5-3-flash-free-08 (GLM family — independent model family from the original MiniMax OCR agent)
**Reading method:** Native vision — the `read` tool presented the scan image directly to the model; no OCR, no upscaling needed
**Scan:** `C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Personal Protection.jpg.gif` (38,611 bytes, confirmed via `find-card-scan.ps1 -CardId enh_personal_protection`)
**Date:** 2026-10-25

### Vision-corrected printed text

Rules text:
> "Target a character you control, and choose a character for him to protect. If ready and not neutralized, target character takes damage in place of the protected character when the protected character is attacked during a Diplomacy conflict."

Flavour text (previously ILLEGIBLE at the tail, now recovered in full):
> "There are a select few who are so selfless that they will lay down their own lives to protect that of another. Some do it for love, others do it out of duty, or just a respect for the sanctity of life."

Printed numbers: cost 4 (bottom-right hexagon). No stat icons printed.
Printed traits: none.

### Assessment of the original contradictory verdicts

The original file contained two contradictory verdicts:

1. **CHANGED** (first verdict): Direction **CORRECT**, text **corrupted** — the OCR transcription dropped "when the protected character is" from the damage clause (reading "...in place of the protected character attacked during a Diplomacy conflict"), truncated the flavour mid-sentence ("...to protect that of..."), prepended the type line "Character Enhancement." into the rules block, and left the flavour tail as an ILLEGIBLE fragment. The corrected verbatim text above supersedes it.
2. **COMPLETED** (second verdict): Claimed "text matches pool record" and carried the pool's "Attach to a Character. That character cannot be targeted by Intrigue conflicts." text as its "corrected record" — **INCORRECT**. The printed card's effect, conflict type, target structure and condition all differ from the pool; this section was a pool copy with no scan basis, the exact falsified-record class recorded in `.agent/VISION.md`.

**The CHANGED verdict stands**, on the vision-corrected text. The proposed corrected record above (with the verbatim printed text) supersedes the pool-copy JSON of the COMPLETED section, which is removed.
