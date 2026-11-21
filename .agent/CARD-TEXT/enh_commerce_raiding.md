---
document:
  title: "Printed text of enh_commerce_raiding read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-glm-5-3-flash-free-06", version: "glm-5-3-flash-free"}
  source_image: 'C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Commerce Raiding.jpg.gif'
  pool_record: {id: "enh_commerce_raiding", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-25"
---

# Commerce Raiding

## Printed text (transcribed verbatim)

Reading method: native vision read of the full scan (305x441).

Title: Commerce Raiding
Type line: Global Enhancement
Printed numbers: cost 7
Printed traits: none

Rules text:
All Free Trade states are suspended (they are not in effect), and your faction has +1 influence rating while Commerce Raiding is in play. Any player may initiate a Military conflict with 10 automatic opposition. If this conflict is successful, discard this enhancement.

Flavour text:
"Even after we cut off their supply of heavy weapons, the Raiders have continued to escalate their attacks. The last two have been in close proximity to Babylon 5. Ships that small have to use jumpgates, same as anyone else."
—Michael Garibaldi

## Illegible regions

- none

## Pool record text (current, quoted)

```json
{
  "id": "enh_commerce_raiding",
  "title": "Commerce Raiding",
  "type": "ENHANCEMENT",
  "subtype": "ENHANCEMENT_GLOBAL",
  "rarity": "UNCOMMON",
  "faction": "ANY",
  "set": "PREMIERE",
  "imageKey": "commerce_raiding",
  "text": "Global Enhancement. At the start of each round, each player with no Location cards in play loses 1 Influence.",
  "diplomacyBonus": 0,
  "intrigueBonus": 0,
  "psiBonus": 0,
  "militaryBonus": 0,
  "leadershipBonus": 0,
  "cost": 7
}
```

## Verdict

CHANGED - the pool's lose-1-Influence drain is not on the card; the printed card suspends Free Trade, raises the owner's influence rating, and enables a removable Military conflict.

Differences (printed versus pool):

1. text: printed "All Free Trade states are suspended (they are not in effect), and your faction has +1 influence rating while Commerce Raiding is in play. Any player may initiate a Military conflict with 10 automatic opposition. If this conflict is successful, discard this enhancement.", pool "Global Enhancement. At the start of each round, each player with no Location cards in play loses 1 Influence."
2. Missing in pool: the printed "+1 influence rating" for the owner's faction and the Free Trade suspension have no fields in the record (all bonus fields are 0 on both sides; the effect exists only in text).

Checked and not a difference: title ("Commerce Raiding") agrees; type line ("Global Enhancement" versus ENHANCEMENT / ENHANCEMENT_GLOBAL) agrees; cost (7) agrees. Rarity is not printed on the card and was not compared.

## Proposed corrected record

```json
{
  "id": "enh_commerce_raiding",
  "title": "Commerce Raiding",
  "type": "ENHANCEMENT",
  "subtype": "ENHANCEMENT_GLOBAL",
  "rarity": "UNCOMMON",
  "faction": "ANY",
  "set": "PREMIERE",
  "imageKey": "commerce_raiding",
  "text": "All Free Trade states are suspended (they are not in effect), and your faction has +1 influence rating while Commerce Raiding is in play. Any player may initiate a Military conflict with 10 automatic opposition. If this conflict is successful, discard this enhancement.",
  "diplomacyBonus": 0,
  "intrigueBonus": 0,
  "psiBonus": 0,
  "militaryBonus": 0,
  "leadershipBonus": 0,
  "cost": 7
}
```
