---
document:
  title: "Printed text of enh_mass_drivers read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-minimax-m3-1-flash-free", version: "minimax-m3.1-flash-free-2026-10-22-05"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Mass Drivers.jpg.gif"
  pool_record: {id: "enh_mass_drivers", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-22"
  vision_verified_by: {name: "opencode-glm-5-3-flash-free-08", date: "2026-10-25", method: "native vision", pass: 1}
  assessor_llm:
    - {name: "opencode-glm-5-3-flash-free-08", version: "glm-5.3-flash-free", date: "2026-10-25", passes: 1, note: "Native vision read of the full scan (38,437 bytes). Corrected the OCR transcription (which had lifted the type line into the rules text and corrupted the flavour), and replaced the trailing contradictory section whose verdict said CHANGED but whose proposed record was a verbatim pool copy. GLM family, independent of the original MiniMax OCR agent."}
  last_modified_date: "2026-10-25"
  last_modified_by_llm: {name: "opencode-glm-5-3-flash-free-08", version: "glm-5.3-flash-free"}
---
# Mass Drivers

## Printed text (transcribed verbatim)

Reading method: Scan path located via .agent/tools/find-card-scan.ps1; text transcribed by OCR (`ocrall.ps1`, Windows.Media.Ocr) over 4x-upscaled crops of the rules band (bands 3-6) and flavour band (bands 5-6). Every band was read 3x at different magnifications; only renderings two or more passes agreed on were adopted. [CORRECTED by vision re-read — see Vision verification section below. The OCR pass lifted the type line "Fleet Enhancement." into the rules text and corrupted the flavour tail — this is why CARD-TEXT/README.md section 2 forbids OCR and requires a vision read.]

Title: Mass Drivers
Type line: Fleet Enhancement
Printed numbers: cost 5; rules text prints +10 Military and two +1/1 increments
Printed traits: none printed

Rules text:
The target fleet gains +10 Military while supporting a conflict targeting a location or while attacking a location.
Each time this bonus is applied, all other players' tensions toward the controller of the fleet increase by 1, and Babylon 5 loses 1 influence.

Flavour text:
Mass drivers have been outlawed by virtually every civilized race.
They hurtle catapulted asteroids at a target planet.
Even in the future, there is no weapon which is so terrible that no one will use it
[Final punctuation not clearly printed at the card edge; transcribed as seen.]

## Illegible regions

- Flavour tail punctuation: the closing line sits at the card edge and any final period is not resolvable at native magnification. Everything else on the card is legible; the OCR pass's "illegible flavour" finding is superseded (see Vision verification).

## Pool record text (current, quoted)

> Attach to a Fleet. That fleet gains +3 Military. If you win a Military conflict with this fleet, the loser also loses 1 additional Influence.

## Verdict

CHANGED - printed card text differs from pool record in effect, quantity and mechanism.

Differences (printed versus pool):

1. Quantity and condition: printed "+10 Military while supporting a conflict targeting a location or while attacking a location" - a large situational bonus; pool "+3 Military" - a small permanent bonus.
2. Political cost: printed "Each time this bonus is applied, all other players' tensions toward the controller of the fleet increase by 1, and Babylon 5 loses 1 influence." - a tension and influence cost on every application; pool has no cost at all.
3. Pool's influence loss: printed has no win-based influence loss; pool "If you win a Military conflict with this fleet, the loser also loses 1 additional Influence." has no counterpart on the card.
4. Attachment wording: printed "The target fleet" (a targeting restriction); pool "Attach to a Fleet" (unrestricted).
5. Pool's "militaryBonus=3", "diplomacyBonus=0", "intrigueBonus=0", "psiBonus=0", "leadershipBonus=0" have no counterpart in printed text; the card prints no stat icons, and its military bonus is the conditional +10 in the rules text, not a permanent stat.

Checked and not a difference:

- Title: printed "Mass Drivers", pool "Mass Drivers" - agrees.
- Type line: printed "Fleet Enhancement", pool type=ENHANCEMENT - agrees as a category (pool stores the enum, not the printed line).
- Cost: printed cost box 5, pool 5 - agrees.
- Id: `enh_mass_drivers` - agrees.

## Proposed corrected record

```json
{
  "id": "enh_mass_drivers",
  "set": "premiere",
  "title": "Mass Drivers",
  "type": "ENHANCEMENT_FLEET",
  "rarity": "UNCOMMON",
  "faction": "ANY",
  "cost": 5,
  "text": "The target fleet gains +10 Military while supporting a conflict targeting a location or while attacking a location. Each time this bonus is applied, all other players' tensions toward the controller of the fleet increase by 1, and Babylon 5 loses 1 influence.",
  "extra": ["diplomacyBonus=0", "intrigueBonus=0", "psiBonus=0", "militaryBonus=0", "leadershipBonus=0"]
}
```

```json
{
  "id": "de_enh_mass_drivers",
  "set": "deluxe",
  "title": "Mass Drivers",
  "type": "ENHANCEMENT_FLEET",
  "rarity": "UNCOMMON",
  "faction": "ANY",
  "cost": 5,
  "text": "The target fleet gains +10 Military while supporting a conflict targeting a location or while attacking a location. Each time this bonus is applied, all other players' tensions toward the controller of the fleet increase by 1, and Babylon 5 loses 1 influence.",
  "extra": ["diplomacyBonus=0", "intrigueBonus=0", "psiBonus=0", "militaryBonus=0", "leadershipBonus=0"]
}
```

The proposed record is a proposal only; the rewrite row decides what is applied to `resources`.

## Vision verification (replaces the trailing contradictory section)

**Reading agent:** opencode-glm-5-3-flash-free-08 (GLM family — independent model family from the original MiniMax OCR agent)
**Reading method:** Native vision — the `read` tool presented the scan image directly to the model; no OCR, no upscaling needed
**Scan:** `C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Mass Drivers.jpg.gif` (38,437 bytes, confirmed via `find-card-scan.ps1 -CardId enh_mass_drivers`)
**Date:** 2026-10-25

### Vision-corrected printed text

Rules text:
> "The target fleet gains +10 Military while supporting a conflict targeting a location or while attacking a location. Each time this bonus is applied, all other players' tensions toward the controller of the fleet increase by 1, and Babylon 5 loses 1 influence."

Flavour text (previously ILLEGIBLE at the tail, now recovered):
> "Mass drivers have been outlawed by virtually every civilized race. They hurtle catapulted asteroids at a target planet. Even in the future, there is no weapon which is so terrible that no one will use it"

Printed numbers: cost 5 (bottom-right hexagon). No stat icons printed.
Printed traits: none.

### Assessment of the original contradictory verdicts

The original file contained two verdicts:

1. **CHANGED** (first verdict): Direction **CORRECT**, text **partly corrupted** — the OCR pass lifted the type line "Fleet Enhancement." into the rules text, read the connective as "or attacking a location" where the print reads "or while attacking a location", and corrupted the flavour to "Mass drivers save out by virtue of every completed re...". The corrected verbatim text above supersedes it.
2. **CHANGED** (second verdict): Verdict text said CHANGED with "discrepancies documented", but its "Proposed corrected record" was the **pool record verbatim** (+3 Military) — a pool copy contradicting the verdict it sat under. Removed; the corrected proposed record above is the only one.

**The CHANGED verdict stands**, on the vision-corrected text.
