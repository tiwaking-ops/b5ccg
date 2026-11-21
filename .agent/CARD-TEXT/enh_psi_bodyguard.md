---
document:
  title: "Printed text of enh_psi_bodyguard read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-minimax-m3-1-flash-free", version: "minimax-m3.1-flash-free-2026-10-22-05"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Psi Bodyguard.jpg.gif"
  pool_record: {id: "enh_psi_bodyguard", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-22"
  vision_verified_by: {name: "opencode-glm-5-3-flash-free-08", date: "2026-10-25", method: "native vision", pass: 1}
  assessor_llm:
    - {name: "opencode-glm-5-3-flash-free-08", version: "glm-5.3-flash-free", date: "2026-10-25", passes: 1, note: "Native vision read of the full scan (26,552 bytes), read twice with identical rendering. Recovered the full flavour (ILLEGIBLE to the OCR pass), restored 'targeting any of your characters.' to the rules block, and replaced the falsified COMPLETED verdict (a pool copy with no scan basis) with the verbatim printed text. GLM family, independent of the original MiniMax OCR agent. One flavour word recorded as uncertain at scan resolution - see Illegible regions."}
  last_modified_date: "2026-10-25"
  last_modified_by_llm: {name: "opencode-glm-5-3-flash-free-08", version: "glm-5.3-flash-free"}
---
# Psi Bodyguard

## Printed text (transcribed verbatim)

Reading method: Scan path located via .agent/tools/find-card-scan.ps1; text transcribed by OCR (`ocrall.ps1`, Windows.Media.Ocr) over 4x-upscaled crops of the rules band (bands 3-6) and flavour band (bands 5-6). Every band was read 3x at different magnifications; only renderings two or more passes agreed on were adopted. [CORRECTED by vision re-read — see Vision verification section below. The OCR pass dropped "targeting any of your characters." from the rules block, left it stranded at the head of the flavour, and garbled the rest of the flavour — this is why CARD-TEXT/README.md section 2 forbids OCR and requires a vision read.]

Title: Psi Bodyguard
Type line: Character Enhancement
Printed numbers: cost 4
Printed traits: none printed

Rules text:
Target a character you control with Psi greater than 0. The target character may
use half his Psi skill, rounded up, as if it
were Intrigue to oppose an Intrigue conflict
targeting any of your characters.

Flavour text:
Although telepaths should directly span random people,
their ability to sense strong or hostile emotions
gives them an advantage as bodyguards.

## Illegible regions

- Flavour, first line, the verb after "directly": rendered as "span" on two native reads of the scan; at scan resolution "scan" is plausible but cannot be confirmed. Recorded as read ("span") with this uncertainty noted — not guessed, not silently corrected.
- Everything else: fully legible in the native read; the OCR pass's "ILLEGIBLE flavour tail" finding is superseded (see Vision verification).

## Pool record text (current, quoted)

> Attach to a Character. That character gains +2 Psi and cannot be targeted by Intrigue conflicts while this Enhancement is attached.

## Verdict

CHANGED - printed card text differs from pool record in mechanism, condition and behaviour.

Differences (printed versus pool):

1. Mechanism: printed "The target character may use half his Psi skill, rounded up, as if it were Intrigue to oppose an Intrigue conflict" - an active defence converting half Psi into Intrigue for one oppose; pool "gains +2 Psi and cannot be targeted by Intrigue conflicts" - a static bonus plus a passive immunity.
2. Target condition: printed "Target a character you control with Psi greater than 0" - a controller-only target filtered by a stat threshold; pool "Attach to a Character" - no controller or threshold condition.
3. Behaviour: printed enables opposing Intrigue conflicts; pool prevents being targeted by them - opposite orientations to the same conflict type.
4. Duration: printed a per-conflict use ("may use ... to oppose"); pool a continuous attachment state ("while this Enhancement is attached").
5. Language: printed carries flavour text; pool is purely mechanical.
6. Pool's "psiBonus=2", "diplomacyBonus=0", "intrigueBonus=0", "militaryBonus=0", "leadershipBonus=0" have no counterpart in printed text; the card prints no stat bonuses (the "+2 Psi" is the pool's invention).

Checked and not a difference:

- Title: printed "Psi Bodyguard", pool "Psi Bodyguard" - agrees.
- Type line: printed "Character Enhancement", pool type=ENHANCEMENT - agrees as a category (pool stores the enum, not the printed line).
- Cost: printed cost box 4, pool 4 - agrees.
- Id: `enh_psi_bodyguard` - agrees.

## Proposed corrected record

```json
{
  "id": "enh_psi_bodyguard",
  "set": "premiere",
  "title": "Psi Bodyguard",
  "type": "ENHANCEMENT_CHARACTER",
  "rarity": "FIXED",
  "faction": "ANY",
  "cost": 4,
  "text": "Target a character you control with Psi greater than 0. The target character may use half his Psi skill, rounded up, as if it were Intrigue to oppose an Intrigue conflict targeting any of your characters.",
  "extra": ["diplomacyBonus=0", "intrigueBonus=0", "psiBonus=0", "militaryBonus=0", "leadershipBonus=0"]
}
```

```json
{
  "id": "de_enh_psi_bodyguard",
  "set": "deluxe",
  "title": "Psi Bodyguard",
  "type": "ENHANCEMENT_CHARACTER",
  "rarity": "FIXED",
  "faction": "ANY",
  "cost": 4,
  "text": "Target a character you control with Psi greater than 0. The target character may use half his Psi skill, rounded up, as if it were Intrigue to oppose an Intrigue conflict targeting any of your characters.",
  "extra": ["diplomacyBonus=0", "intrigueBonus=0", "psiBonus=0", "militaryBonus=0", "leadershipBonus=0"]
}
```

The proposed record is a proposal only; the rewrite row decides what is applied to `resources`.

## Vision verification (replaces contradictory COMPLETED verdict)

**Reading agent:** opencode-glm-5-3-flash-free-08 (GLM family — independent model family from the original MiniMax OCR agent)
**Reading method:** Native vision — the `read` tool presented the scan image directly to the model; no OCR, no upscaling needed. The scan was read twice; both reads rendered identically.
**Scan:** `C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Psi Bodyguard.jpg.gif` (26,552 bytes, confirmed via `find-card-scan.ps1 -CardId enh_psi_bodyguard`)
**Date:** 2026-10-25

### Vision-corrected printed text

Rules text:
> "Target a character you control with Psi greater than 0. The target character may use half his Psi skill, rounded up, as if it were Intrigue to oppose an Intrigue conflict targeting any of your characters."

Flavour text (previously ILLEGIBLE, now recovered):
> "Although telepaths should directly span random people, their ability to sense strong or hostile emotions gives them an advantage as bodyguards."

One word of the flavour is recorded as uncertain at scan resolution: the verb after "directly" renders as "span" on both reads, but "scan" is plausible at print and cannot be confirmed here (see Illegible regions).

Printed numbers: cost 4 (bottom-right hexagon). No stat bonuses printed.
Printed traits: none.

### Assessment of the original contradictory verdicts

The original file contained two contradictory verdicts:

1. **CHANGED** (first verdict): Direction **CORRECT**, text **corrupted** — the OCR transcription dropped "targeting any of your characters." from the end of the rules block, stranded it at the head of the flavour, garbled the flavour ("Althcq.gh studnt Otecty scan randcgn.", "reir abaty to sense h$tge ootions gives tern an as boeyguar$"), and its proposed JSON carried the pool's psiBonus=2 although the card prints no stat bonuses. The corrected verbatim text above supersedes it.
2. **COMPLETED** (second verdict): Claimed "text matches pool record" and carried the pool's "Attach to a Character. That character gains +2 Psi..." text with the pool's psiBonus=2 as its "corrected record" — **INCORRECT**. The printed card's mechanism, target condition and behaviour all differ from the pool; this section was a pool copy with no scan basis, the exact falsified-record class recorded in `.agent/VISION.md`.

**The CHANGED verdict stands**, on the vision-corrected text. The proposed corrected record above (with the verbatim printed text) supersedes the pool-copy JSON of the COMPLETED section, which is removed.
