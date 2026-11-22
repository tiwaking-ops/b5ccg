---
document:
  title: "Printed text of enh_backroom_dealing read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-glm-5-3-flash-free-06", version: "glm-5-3-flash-free"}
  source_image: 'C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Backroom Dealing.jpg.gif'
  pool_record: {id: "enh_backroom_dealing", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-25"
---

# Backroom Dealing

## Printed text (transcribed verbatim)

Reading method: native vision read of the full scan (305x441), then a 3x upscaled, contrast-passed crop of the rules box to verify the small print. The crop was a local temp working copy; nothing was written to the repo.

Title: Backroom Dealing
Type line: Character Enhancement
Printed numbers: cost 7
Printed traits: none

Rules text:
Target your ambassador. During a vote, you may alter one "abstain" vote cast by an ambassador besides the Vorlons (whether actively played or not) to a "yes" or "no". Apply any amount of influence when you do this. Any player may apply 1 more influence than you applied to return the vote to "abstain".

Flavour text:
During the Earth-Minbari War, the Narns helped arm the Earth's military. The Narns will arm anyone for the right price, especially if it furthers their political interests. Sometimes, this policy backfires

## Illegible regions

- none

## Pool record text (current, quoted)

```json
{
  "id": "enh_backroom_dealing",
  "title": "Backroom Dealing",
  "type": "ENHANCEMENT",
  "subtype": "ENHANCEMENT_CHARACTER",
  "rarity": "UNCOMMON",
  "faction": "ANY",
  "set": "PREMIERE",
  "imageKey": "backroom_dealing",
  "text": "Attach to a Character. That character gains +2 Intrigue.",
  "diplomacyBonus": 0,
  "intrigueBonus": 2,
  "psiBonus": 0,
  "militaryBonus": 0,
  "leadershipBonus": 0,
  "cost": 7
}
```

## Verdict

CHANGED - the printed card is a vote-alteration effect with an influence contest; the pool's +2 Intrigue is not on the card.

Differences (printed versus pool):

1. text: printed "Target your ambassador. During a vote, you may alter one "abstain" vote cast by an ambassador besides the Vorlons (whether actively played or not) to a "yes" or "no". Apply any amount of influence when you do this. Any player may apply 1 more influence than you applied to return the vote to "abstain".", pool "Attach to a Character. That character gains +2 Intrigue."
2. intrigueBonus: printed none (no stat bonus on the card), pool 2.

Checked and not a difference: title ("Backroom Dealing") agrees; type line ("Character Enhancement" versus ENHANCEMENT / ENHANCEMENT_CHARACTER) agrees; cost (7) agrees. Rarity is not printed on the card and was not compared.

## Proposed corrected record

```json
{
  "id": "enh_backroom_dealing",
  "title": "Backroom Dealing",
  "type": "ENHANCEMENT",
  "subtype": "ENHANCEMENT_CHARACTER",
  "rarity": "UNCOMMON",
  "faction": "ANY",
  "set": "PREMIERE",
  "imageKey": "backroom_dealing",
  "text": "Target your ambassador. During a vote, you may alter one \"abstain\" vote cast by an ambassador besides the Vorlons (whether actively played or not) to a \"yes\" or \"no\". Apply any amount of influence when you do this. Any player may apply 1 more influence than you applied to return the vote to \"abstain\".",
  "diplomacyBonus": 0,
  "intrigueBonus": 0,
  "psiBonus": 0,
  "militaryBonus": 0,
  "leadershipBonus": 0,
  "cost": 7
}
```
