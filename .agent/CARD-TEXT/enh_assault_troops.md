---
document:
  title: "Printed text of enh_assault_troops read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-glm-5-3-flash-free-06", version: "glm-5-3-flash-free"}
  source_image: 'C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Assault Troops.jpg.gif'
  pool_record: {id: "enh_assault_troops", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-25"
---

# Assault Troops

## Printed text (transcribed verbatim)

Reading method: native vision read of the full scan (305x441), then a 3x upscaled, contrast-passed crop of the rules box to verify the small print. The crop was a local temp working copy; nothing was written to the repo.

Title: Assault Troops
Type line: Faction Enhancement
Printed numbers: cost 4
Printed traits: none

Rules text:
For every influence the target player applies, he may apply +2 Military support to a Military conflict targeting a location.

Flavour text:
EarthForce infantry are known as GROPOS, or Ground Pounders. They may be sent into battle with little notice, for no cause other than to support Earth's alliances.

## Illegible regions

- none

## Pool record text (current, quoted)

```json
{
  "id": "enh_assault_troops",
  "title": "Assault Troops",
  "type": "ENHANCEMENT",
  "subtype": "ENHANCEMENT_FACTION",
  "rarity": "UNCOMMON",
  "faction": "ANY",
  "set": "PREMIERE",
  "imageKey": "assault_troops",
  "text": "Faction Enhancement. All your fleets gain +1 Military.",
  "diplomacyBonus": 0,
  "intrigueBonus": 0,
  "psiBonus": 0,
  "militaryBonus": 1,
  "leadershipBonus": 0,
  "cost": 4
}
```

## Verdict

CHANGED - the printed card is a per-influence conditional Military support effect; the pool's flat fleet bonus is not on the card.

Differences (printed versus pool):

1. text: printed "For every influence the target player applies, he may apply +2 Military support to a Military conflict targeting a location.", pool "Faction Enhancement. All your fleets gain +1 Military."
2. militaryBonus: printed none (no flat Military modifier; the +2 is conditional support applied during a conflict, not a stat bonus), pool 1.

Checked and not a difference: title ("Assault Troops") agrees; type line ("Faction Enhancement" versus ENHANCEMENT / ENHANCEMENT_FACTION) agrees; cost (4) agrees. Rarity is not printed on the card and was not compared.

## Proposed corrected record

```json
{
  "id": "enh_assault_troops",
  "title": "Assault Troops",
  "type": "ENHANCEMENT",
  "subtype": "ENHANCEMENT_FACTION",
  "rarity": "UNCOMMON",
  "faction": "ANY",
  "set": "PREMIERE",
  "imageKey": "assault_troops",
  "text": "For every influence the target player applies, he may apply +2 Military support to a Military conflict targeting a location.",
  "diplomacyBonus": 0,
  "intrigueBonus": 0,
  "psiBonus": 0,
  "militaryBonus": 0,
  "leadershipBonus": 0,
  "cost": 4
}
```
