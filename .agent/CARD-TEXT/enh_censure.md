---
document:
  title: "Printed text of enh_censure read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-glm-5-3-flash-free-06", version: "glm-5-3-flash-free"}
  source_image: 'C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Censure.jpg.gif'
  pool_record: {id: "enh_censure", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-25"
---

# Censure

## Printed text (transcribed verbatim)

Reading method: native vision read of the full scan (305x441).

Title: Censure
Type line: Fleet Enhancement
Printed numbers: cost 1
Printed traits: none

Rules text:
Rotate your ambassador and select a target fleet. Call a Babylon 5 vote. If the vote passes, Babylon 5 gains +1 influence and the target fleet loses Military equal to half of Babylon 5's influence, rounded up, to a minimum ability of 1.

Flavour text:
The Babylon 5 Advisory Council can act to formally censure a diplomatic official or an entire government for its behavior. The League can advise, but not vote, unless there is a tie.

## Illegible regions

- none

## Pool record text (current, quoted)

```json
{
  "id": "enh_censure",
  "title": "Censure",
  "type": "ENHANCEMENT",
  "subtype": "ENHANCEMENT_FLEET",
  "rarity": "UNCOMMON",
  "faction": "ANY",
  "set": "PREMIERE",
  "imageKey": "censure",
  "text": "Attach to an opponent's Fleet. That fleet's Military value is reduced by 2 (minimum 1).",
  "diplomacyBonus": 0,
  "intrigueBonus": 0,
  "psiBonus": 0,
  "militaryBonus": -2,
  "leadershipBonus": 0,
  "cost": 1
}
```

## Verdict

CHANGED - the printed card is a vote-gated, variable Military reduction plus a Babylon 5 influence gain; the pool's static attach -2 is a different effect.

Differences (printed versus pool):

1. text: printed "Rotate your ambassador and select a target fleet. Call a Babylon 5 vote. If the vote passes, Babylon 5 gains +1 influence and the target fleet loses Military equal to half of Babylon 5's influence, rounded up, to a minimum ability of 1.", pool "Attach to an opponent's Fleet. That fleet's Military value is reduced by 2 (minimum 1)."
2. militaryBonus: printed none as a static value (the loss is conditional on the vote and sized at half of Babylon 5's influence, rounded up), pool -2.
3. Missing in pool: the printed "Babylon 5 gains +1 influence" consequence has no field in the record.

Checked and not a difference: title ("Censure") agrees; type line ("Fleet Enhancement" versus ENHANCEMENT / ENHANCEMENT_FLEET) agrees; cost (1) agrees. Rarity is not printed on the card and was not compared.

## Proposed corrected record

```json
{
  "id": "enh_censure",
  "title": "Censure",
  "type": "ENHANCEMENT",
  "subtype": "ENHANCEMENT_FLEET",
  "rarity": "UNCOMMON",
  "faction": "ANY",
  "set": "PREMIERE",
  "imageKey": "censure",
  "text": "Rotate your ambassador and select a target fleet. Call a Babylon 5 vote. If the vote passes, Babylon 5 gains +1 influence and the target fleet loses Military equal to half of Babylon 5's influence, rounded up, to a minimum ability of 1.",
  "diplomacyBonus": 0,
  "intrigueBonus": 0,
  "psiBonus": 0,
  "militaryBonus": 0,
  "leadershipBonus": 0,
  "cost": 1
}
```
