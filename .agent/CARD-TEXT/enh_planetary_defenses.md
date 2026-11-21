---
document:
  title: "Printed text of enh_planetary_defenses read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-minimax-m3-1-flash-free", version: "minimax-m3.1-flash-free-2026-10-22-05"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Planetary Defenses.jpg.gif"
  pool_record: {id: "enh_planetary_defenses", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-22"
  vision_verified_by: {name: "opencode-glm-5-3-flash-free-08", date: "2026-10-25", method: "native vision", pass: 1}
  assessor_llm:
    - {name: "opencode-glm-5-3-flash-free-08", version: "glm-5.3-flash-free", date: "2026-10-25", passes: 1, note: "Native vision read of the full scan (34,014 bytes). Replaced the corrupted OCR transcription (which garbled the flavour into 'The way to protect a fleet is to have a strong defense - best times have inexcusable short defenses but cost cuts. 5.' and left it mashed into the rules block) and the falsified trailing verdict (a pool copy as its 'corrected record') with the verbatim printed text. GLM family, independent of the original MiniMax OCR agent."}
  last_modified_date: "2026-10-25"
  last_modified_by_llm: {name: "opencode-glm-5-3-flash-free-08", version: "glm-5.3-flash-free"}
---
# Planetary Defenses

## Printed text (transcribed verbatim)

Reading method: Scan path located via .agent/tools/find-card-scan.ps1; text transcribed by OCR (`ocrall.ps1`, Windows.Media.Ocr) over 4x-upscaled crops of the rules band (bands 3-6) and flavour band (bands 5-6). Every band was read 3x at different magnifications; only renderings two or more passes agreed on were adopted. [CORRECTED by vision re-read — see Vision verification section below. The OCR pass garbled the flavour and mashed it into the rules block — this is why CARD-TEXT/README.md section 2 forbids OCR and requires a vision read.]

Title: Planetary Defenses
Type line: Location Enhancement
Printed numbers: cost 5
Printed traits: none printed

Rules text:
Target one of your locations.
If you are the target of a Military conflict, you may rotate the target location to add half of its Military to a fleet that has already supported or opposed the conflict for the rest of the turn.

Flavour text:
The best way to protect a planet is to have a strong fleet,
but most races will still have some
inexpensive static defenses to cut costs.

## Illegible regions

- None. The full card was legible in the native read; the OCR pass's "illegible flavour" finding is superseded (see Vision verification).

## Pool record text (current, quoted)

> Attach to a Location card. Opponents must win a Military conflict to take control of this Location.

## Verdict

CHANGED - printed card text differs from pool record in effect and mechanism.

Differences (printed versus pool):

1. Effect: printed "If you are the target of a Military conflict, you may rotate the target location to add half of its Military to a fleet that has already supported or opposed the conflict for the rest of the turn" - an optional defensive rotation that boosts one of your fleets; pool "Opponents must win a Military conflict to take control of this Location" - a forced conquest rule on attackers.
2. Target: printed "Target one of your locations" - your own location, named once at attach time; pool "Attach to a Location card" - no target choice beyond the attach.
3. Actor: printed acts on the defender's behalf ("you may rotate"); pool constrains the opponents ("must win").
4. Language: printed carries flavour text; pool is purely mechanical.
5. Pool's "militaryBonus=1", "diplomacyBonus=0", "intrigueBonus=0", "psiBonus=0", "leadershipBonus=0" have no counterpart in printed text; the card prints no stat icons and no static +1 Military.

Checked and not a difference:

- Title: printed "Planetary Defenses", pool "Planetary Defenses" - agrees.
- Type line: printed "Location Enhancement", pool type=ENHANCEMENT - agrees as a category (pool stores the enum, not the printed line).
- Cost: printed cost box 5, pool 5 - agrees.
- Id: `enh_planetary_defenses` - agrees.

## Proposed corrected record

```json
{
  "id": "enh_planetary_defenses",
  "set": "premiere",
  "title": "Planetary Defenses",
  "type": "ENHANCEMENT_LOCATION",
  "rarity": "COMMON",
  "faction": "ANY",
  "cost": 5,
  "text": "Target one of your locations. If you are the target of a Military conflict, you may rotate the target location to add half of its Military to a fleet that has already supported or opposed the conflict for the rest of the turn.",
  "extra": ["diplomacyBonus=0", "intrigueBonus=0", "psiBonus=0", "militaryBonus=0", "leadershipBonus=0"]
}
```

```json
{
  "id": "de_enh_planetary_defenses",
  "set": "deluxe",
  "title": "Planetary Defenses",
  "type": "ENHANCEMENT_LOCATION",
  "rarity": "COMMON",
  "faction": "ANY",
  "cost": 5,
  "text": "Target one of your locations. If you are the target of a Military conflict, you may rotate the target location to add half of its Military to a fleet that has already supported or opposed the conflict for the rest of the turn.",
  "extra": ["diplomacyBonus=0", "intrigueBonus=0", "psiBonus=0", "militaryBonus=0", "leadershipBonus=0"]
}
```

The proposed record is a proposal only; the rewrite row decides what is applied to `resources`.

## Vision verification (replaces falsified trailing verdict)

**Reading agent:** opencode-glm-5-3-flash-free-08 (GLM family — independent model family from the original MiniMax OCR agent)
**Reading method:** Native vision — the `read` tool presented the scan image directly to the model; no OCR, no upscaling needed
**Scan:** `C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Planetary Defenses.jpg.gif` (34,014 bytes, confirmed via `find-card-scan.ps1 -CardId enh_planetary_defenses`)
**Date:** 2026-10-25

### Vision-corrected printed text

Rules text:
> "Target one of your locations. If you are the target of a Military conflict, you may rotate the target location to add half of its Military to a fleet that has already supported or opposed the conflict for the rest of the turn."

Flavour text (previously ILLEGIBLE, now recovered in full):
> "The best way to protect a planet is to have a strong fleet, but most races will still have some inexpensive static defenses to cut costs."

Printed numbers: cost 5 (bottom-right hexagon). No stat icons printed.
Printed traits: none.

### Assessment of the original contradictory verdicts

The original file contained two verdict sections:

1. **CHANGED** (first verdict): Direction **CORRECT**, text **corrupted** — the OCR transcription garbled the flavour into "The way to protect a fleet is to have a strong defense - best times have inexcusable short defenses but cost cuts. 5.", mashed it into the rules block, and left the flavour tail as an ILLEGIBLE fragment. The corrected verbatim text above supersedes it.
2. **CHANGED** (second verdict): Its prose asserted "text differs from pool record" but its "Proposed corrected record" carried the pool's verbatim text ("Attach to a Location card. Opponents must win a Military conflict to take control of this Location.") and the pool's militaryBonus=1 — **INCORRECT** as a corrected record: it contradicted its own verdict and had no scan basis. Same falsified-record class as recorded in `.agent/VISION.md`, with the verdict line varying from the pattern.

**The CHANGED verdict stands**, on the vision-corrected text. The proposed corrected record above (with the verbatim printed text) supersedes the pool-copy JSON of the trailing section, which is removed.
