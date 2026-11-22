---
document:
  title: "Printed text of enh_crystal_cities read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-glm-5-3-flash-free-06", version: "glm-5-3-flash-free"}
  source_image: 'C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Crystal Cities.jpg.gif'
  pool_record: {id: "enh_crystal_cities", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-25"
---

# Crystal Cities

## Printed text (transcribed verbatim)

Reading method: native vision read of the full scan (305x441), then a 3x upscaled, contrast-passed crop of the flavour block and a 5x zoom on the flavour's first line to verify two uncertain words. The crops were local temp working copies; nothing was written to the repo.

Title: Crystal Cities
Type line: Minbari Location Enhancement
Printed numbers: cost 6
Printed traits: none

Rules text:
Rotate this enhancement and apply influence.
For each 3 influence you apply, add +1 support or opposition to one Diplomacy conflict.

Flavour text:
"Because our world is rich with crystalline deposits, many of our cities are cut directly out of crystal formations."
"During the spring, the patterns of color caused by the light are breathtaking."
—Ambassador Delenn, ISN interview

## Illegible regions

- none. Two words were uncertain on the native pass and were settled by the crops: "cut" (not "out") and "crystalline" (double l, verified at 5x).

## Pool record text (current, quoted)

```json
{
  "id": "enh_crystal_cities",
  "title": "Crystal Cities",
  "type": "ENHANCEMENT",
  "subtype": "ENHANCEMENT_MINBARI_LOCATION",
  "rarity": "FIXED",
  "faction": "MINBARI",
  "set": "PREMIERE",
  "imageKey": "crystal_cities",
  "text": "Minbari Location only. That Location provides 2 Influence per round instead of 1.",
  "diplomacyBonus": 0,
  "intrigueBonus": 0,
  "psiBonus": 0,
  "militaryBonus": 0,
  "leadershipBonus": 0,
  "cost": 6
}
```

## Verdict

CHANGED - the printed card is a rotate-and-apply-influence conflict support effect; the pool's 2-Influence-per-round Location boost is not on the card.

Differences (printed versus pool):

1. text: printed "Rotate this enhancement and apply influence. For each 3 influence you apply, add +1 support or opposition to one Diplomacy conflict.", pool "Minbari Location only. That Location provides 2 Influence per round instead of 1."
2. Missing in pool: the printed "Minbari Location only." restriction is conveyed on the card by the type line ("Minbari Location Enhancement") rather than by a text sentence; the pool carries it in text. Not a mechanical difference, but the rewrite row should pick one convention.

Checked and not a difference: title ("Crystal Cities") agrees; type line ("Minbari Location Enhancement" versus ENHANCEMENT / ENHANCEMENT_MINBARI_LOCATION) agrees; faction (MINBARI) agrees with the printed Minbari type line; cost (6) agrees; all five bonus fields are 0 on both sides. Rarity is not printed on the card and was not compared.

## Proposed corrected record

```json
{
  "id": "enh_crystal_cities",
  "title": "Crystal Cities",
  "type": "ENHANCEMENT",
  "subtype": "ENHANCEMENT_MINBARI_LOCATION",
  "rarity": "FIXED",
  "faction": "MINBARI",
  "set": "PREMIERE",
  "imageKey": "crystal_cities",
  "text": "Rotate this enhancement and apply influence. For each 3 influence you apply, add +1 support or opposition to one Diplomacy conflict.",
  "diplomacyBonus": 0,
  "intrigueBonus": 0,
  "psiBonus": 0,
  "militaryBonus": 0,
  "leadershipBonus": 0,
  "cost": 6
}
```
