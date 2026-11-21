---
document:
  title: "Printed text of enh_pulling_strings read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-minimax-m3-1-flash-free", version: "minimax-m3.1-flash-free-2026-10-22-05"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Pulling Strings.jpg.gif"
  pool_record: {id: "enh_pulling_strings", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-22"
  vision_verified_by: {name: "opencode-glm-5-3-flash-free-08", date: "2026-10-25", method: "native vision", pass: 1}
  assessor_llm:
    - {name: "opencode-glm-5-3-flash-free-08", version: "glm-5.3-flash-free", date: "2026-10-25", passes: 1, note: "Native vision read of the full scan (33,996 bytes). Replaced the corrupted OCR transcription (which dropped '2 influence to give the target character' from the action's cost clause and left the flavour ILLEGIBLE) and the falsified COMPLETED verdict (a pool copy with no scan basis) with the verbatim printed text. GLM family, independent of the original MiniMax OCR agent."}
  last_modified_date: "2026-10-25"
  last_modified_by_llm: {name: "opencode-glm-5-3-flash-free-08", version: "glm-5.3-flash-free"}
---
# Pulling Strings

## Printed text (transcribed verbatim)

Reading method: Scan path located via .agent/tools/find-card-scan.ps1; text transcribed by OCR (`ocrall.ps1`, Windows.Media.Ocr) over 4x-upscaled crops of the rules band (bands 3-6) and flavour band (bands 5-6). Every band was read 3x at different magnifications; only renderings two or more passes agreed on were adopted. [CORRECTED by vision re-read — see Vision verification section below. The OCR pass dropped the action's influence cost and left the flavour ILLEGIBLE — this is why CARD-TEXT/README.md section 2 forbids OCR and requires a vision read.]

Title: Pulling Strings
Type line: Character Enhancement
Printed numbers: cost 4
Printed traits: none printed

Rules text:
If target character does not have a Destiny Mark, discard this enhancement.
As an action, the character's controller
may rotate this enhancement and apply 2
influence to give the target character
+2 Diplomacy for the rest of the turn.

Flavour text:
The Centauri bureaucracy is a highly developed
web of patronage, influence and intrigue.

## Illegible regions

- None. The full card was legible in the native read; the OCR pass's "illegible flavour" finding is superseded (see Vision verification).

## Pool record text (current, quoted)

> Attach to a Character. That character gains +1 to all stats.

## Verdict

CHANGED - printed card text differs from pool record in effect, mechanism and cost structure.

Differences (printed versus pool):

1. Effect: printed "apply 2 influence to give the target character +2 Diplomacy for the rest of the turn" - an activated, turn-limited Diplomacy bonus with an influence cost; pool "That character gains +1 to all stats." - a permanent bonus to every stat.
2. Discard condition: printed "If target character does not have a Destiny Mark, discard this enhancement" - a conditional discard trigger; pool has no discard condition.
3. Activation: printed "As an action, the character's controller may rotate this enhancement and apply 2 influence" - a rotate-and-pay action; pool is always on with no activation.
4. Scope: printed +2 Diplomacy only; pool +1 to Diplomacy, Intrigue, Psi and Leadership simultaneously.
5. Language: printed carries flavour text; pool is purely mechanical.
6. Pool's "diplomacyBonus=1", "intrigueBonus=1", "psiBonus=1", "leadershipBonus=1", "militaryBonus=0" have no counterpart in printed text; the card prints no stat icons and no static bonuses (the +2 Diplomacy is activated and turn-limited, not a static bonus).

Checked and not a difference:

- Title: printed "Pulling Strings", pool "Pulling Strings" - agrees.
- Type line: printed "Character Enhancement", pool type=ENHANCEMENT - agrees as a category (pool stores the enum, not the printed line).
- Cost: printed cost box 4, pool 4 - agrees.
- Id: `enh_pulling_strings` - agrees.

## Proposed corrected record

```json
{
  "id": "enh_pulling_strings",
  "set": "premiere",
  "title": "Pulling Strings",
  "type": "ENHANCEMENT_CHARACTER",
  "rarity": "COMMON",
  "faction": "ANY",
  "cost": 4,
  "text": "If target character does not have a Destiny Mark, discard this enhancement. As an action, the character's controller may rotate this enhancement and apply 2 influence to give the target character +2 Diplomacy for the rest of the turn.",
  "extra": ["diplomacyBonus=0", "intrigueBonus=0", "psiBonus=0", "militaryBonus=0", "leadershipBonus=0"]
}
```

```json
{
  "id": "de_enh_pulling_strings",
  "set": "deluxe",
  "title": "Pulling Strings",
  "type": "ENHANCEMENT_CHARACTER",
  "rarity": "COMMON",
  "faction": "ANY",
  "cost": 4,
  "text": "If target character does not have a Destiny Mark, discard this enhancement. As an action, the character's controller may rotate this enhancement and apply 2 influence to give the target character +2 Diplomacy for the rest of the turn.",
  "extra": ["diplomacyBonus=0", "intrigueBonus=0", "psiBonus=0", "militaryBonus=0", "leadershipBonus=0"]
}
```

The proposed record is a proposal only; the rewrite row decides what is applied to `resources`.

## Vision verification (replaces contradictory COMPLETED verdict)

**Reading agent:** opencode-glm-5-3-flash-free-08 (GLM family — independent model family from the original MiniMax OCR agent)
**Reading method:** Native vision — the `read` tool presented the scan image directly to the model; no OCR, no upscaling needed
**Scan:** `C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Pulling Strings.jpg.gif` (33,996 bytes, confirmed via `find-card-scan.ps1 -CardId enh_pulling_strings`)
**Date:** 2026-10-25

### Vision-corrected printed text

Rules text:
> "If target character does not have a Destiny Mark, discard this enhancement. As an action, the character's controller may rotate this enhancement and apply 2 influence to give the target character +2 Diplomacy for the rest of the turn."

Flavour text (previously ILLEGIBLE, now recovered in full):
> "The Centauri bureaucracy is a highly developed web of patronage, influence and intrigue."

Printed numbers: cost 4 (bottom-right hexagon). No stat bonuses printed.
Printed traits: none.

### Assessment of the original contradictory verdicts

The original file contained two contradictory verdicts:

1. **CHANGED** (first verdict): Direction **CORRECT**, text **corrupted** — the OCR transcription dropped "2 influence to give the target character" from the action's cost clause (reading "...may rotate this enhancement and apply +2 Diplomacy for the rest of the turn", which also mis-attaches "+2 Diplomacy" to "apply"), mashed the type line into the rules block, and left the flavour as an ILLEGIBLE fragment. Its proposed JSON also carried a static diplomacyBonus=2 although the printed bonus is activated and turn-limited. The corrected verbatim text above supersedes it.
2. **COMPLETED** (second verdict): Claimed "text matches pool record" and carried the pool's "Attach to a Character. That character gains +1 to all stats." text with the pool's four +1 bonuses as its "corrected record" — **INCORRECT**. The printed card's effect, discard condition, activation and cost structure all differ from the pool; this section was a pool copy with no scan basis, the exact falsified-record class recorded in `.agent/VISION.md`.

**The CHANGED verdict stands**, on the vision-corrected text. The proposed corrected record above (with the verbatim printed text) supersedes the pool-copy JSON of the COMPLETED section, which is removed.
