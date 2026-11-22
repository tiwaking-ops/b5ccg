---
document:
  title: "Printed text of enh_armed_resistance read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-glm-5-3-flash-free-06", version: "glm-5-3-flash-free"}
  source_image: 'C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Armed Resistance.jpg.gif'
  pool_record: {id: "enh_armed_resistance", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-25"
---

# Armed Resistance

## Printed text (transcribed verbatim)

Reading method: native vision read of the full scan (305x441), then a 3x upscaled, contrast-passed crop of the rules box to verify the small print line by line. The crop was a local temp working copy; nothing was written to the repo.

Title: Armed Resistance
Type line: Location Enhancement
Printed numbers: cost 4
Printed traits: none

Rules text:
Target a location you played which was conquered. The unrest level of the current controller of the location increases by 1. You may initiate an extra Intrigue conflict each turn. If you win this conflict by 10 or more, you reconquer the location and this enhancement is discarded.

Flavour text:
Occupation forces are formidable, but no conquering force can totally extinguish the flames of freedom. Once-free people will fight to regain their independence.

## Illegible regions

- none

## Pool record text (current, quoted)

```json
{
  "id": "enh_armed_resistance",
  "title": "Armed Resistance",
  "type": "ENHANCEMENT",
  "subtype": "ENHANCEMENT_LOCATION",
  "rarity": "UNCOMMON",
  "faction": "ANY",
  "set": "PREMIERE",
  "imageKey": "armed_resistance",
  "text": "Attach to a Location card. That Location gains +2 Military defense. Opponents targeting this Location lose 1 Influence even if they win.",
  "diplomacyBonus": 0,
  "intrigueBonus": 0,
  "psiBonus": 0,
  "militaryBonus": 2,
  "leadershipBonus": 0,
  "cost": 4
}
```

## Verdict

CHANGED - the printed card is a conquest/unrest/reconquest effect; the pool's text and its +2 Military bonus describe a different card.

Differences (printed versus pool):

1. text: printed "Target a location you played which was conquered. The unrest level of the current controller of the location increases by 1. You may initiate an extra Intrigue conflict each turn. If you win this conflict by 10 or more, you reconquer the location and this enhancement is discarded.", pool "Attach to a Location card. That Location gains +2 Military defense. Opponents targeting this Location lose 1 Influence even if they win."
2. militaryBonus: printed none (the card carries no Military modifier), pool 2.

Checked and not a difference: title ("Armed Resistance") agrees; type line ("Location Enhancement" versus ENHANCEMENT / ENHANCEMENT_LOCATION) agrees; cost (4) agrees. Rarity is not printed on the card and was not compared.

## Proposed corrected record

```json
{
  "id": "enh_armed_resistance",
  "title": "Armed Resistance",
  "type": "ENHANCEMENT",
  "subtype": "ENHANCEMENT_LOCATION",
  "rarity": "UNCOMMON",
  "faction": "ANY",
  "set": "PREMIERE",
  "imageKey": "armed_resistance",
  "text": "Target a location you played which was conquered. The unrest level of the current controller of the location increases by 1. You may initiate an extra Intrigue conflict each turn. If you win this conflict by 10 or more, you reconquer the location and this enhancement is discarded.",
  "diplomacyBonus": 0,
  "intrigueBonus": 0,
  "psiBonus": 0,
  "militaryBonus": 0,
  "leadershipBonus": 0,
  "cost": 4
}
```
