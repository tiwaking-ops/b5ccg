---
document:
  title: "Printed text of enh_babylon5_unrest read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-glm-5-3-flash-free-06", version: "glm-5-3-flash-free"}
  source_image: 'C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Babylon 5 Unrest.jpg.gif'
  pool_record: {id: "enh_babylon5_unrest", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-25"
---

# Babylon 5 Unrest

## Printed text (transcribed verbatim)

Reading method: native vision read of the full scan (305x441), then a 3x upscaled, contrast-passed crop of the rules box to verify the small print. The crop was a local temp working copy; nothing was written to the repo.

Title: Babylon 5 Unrest
Type line: Babylon 5 Enhancement
Printed numbers: cost 6
Printed traits: none

Rules text:
Babylon 5 loses 1 influence each turn during the draw round. Any player may initiate a Diplomacy conflict with 5 automatic opposition; if this conflict is successful, discard this enhancement.

Flavour text:
Dockers' Guild laborers are overworked, underpaid and ill-equipped. After the Earth Alliance Senate cuts the Babylon 5 budget, the Guild workers go on strike and riot.

## Illegible regions

- none

## Pool record text (current, quoted)

```json
{
  "id": "enh_babylon5_unrest",
  "title": "Babylon 5 Unrest",
  "type": "ENHANCEMENT",
  "subtype": "ENHANCEMENT_BABYLON5",
  "rarity": "RARE",
  "faction": "ANY",
  "set": "PREMIERE",
  "imageKey": "babylon5_unrest",
  "text": "Ongoing. All players' Influence costs for playing cards increase by 1. Discard at end of round.",
  "diplomacyBonus": 0,
  "intrigueBonus": 0,
  "psiBonus": 0,
  "militaryBonus": 0,
  "leadershipBonus": 0,
  "cost": 6
}
```

## Verdict

CHANGED - the printed card is a Babylon 5 influence drain plus a removable Diplomacy conflict; the pool's influence-cost increase is not on the card.

Differences (printed versus pool):

1. text: printed "Babylon 5 loses 1 influence each turn during the draw round. Any player may initiate a Diplomacy conflict with 5 automatic opposition; if this conflict is successful, discard this enhancement.", pool "Ongoing. All players' Influence costs for playing cards increase by 1. Discard at end of round."

Checked and not a difference: title ("Babylon 5 Unrest") agrees; type line ("Babylon 5 Enhancement" versus ENHANCEMENT / ENHANCEMENT_BABYLON5) agrees; cost (6) agrees; all five bonus fields are 0 on both sides. Rarity is not printed on the card and was not compared.

## Proposed corrected record

```json
{
  "id": "enh_babylon5_unrest",
  "title": "Babylon 5 Unrest",
  "type": "ENHANCEMENT",
  "subtype": "ENHANCEMENT_BABYLON5",
  "rarity": "RARE",
  "faction": "ANY",
  "set": "PREMIERE",
  "imageKey": "babylon5_unrest",
  "text": "Babylon 5 loses 1 influence each turn during the draw round. Any player may initiate a Diplomacy conflict with 5 automatic opposition; if this conflict is successful, discard this enhancement.",
  "diplomacyBonus": 0,
  "intrigueBonus": 0,
  "psiBonus": 0,
  "militaryBonus": 0,
  "leadershipBonus": 0,
  "cost": 6
}
```
