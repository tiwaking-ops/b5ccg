---
document:
  title: "Printed text of enh_covert_allies read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-glm-5-3-flash-free-06", version: "glm-5-3-flash-free"}
  source_image: 'C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Covert Allies.jpg.gif'
  pool_record: {id: "enh_covert_allies", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-25"
---

# Covert Allies

## Printed text (transcribed verbatim)

Reading method: native vision read of the full scan (305x441).

Title: Covert Allies
Type line: Character Enhancement
Printed numbers: cost 8
Printed traits: none

Rules text:
The target character gains a bonus to his Intrigue equal to half his Diplomacy (excluding any bonus from Power Posturing), rounded up. This bonus is recalculated each determine initiative step.

Flavour text:
"The most innocent people may turn out to be the most duplicitous of traitors."
Londo Mollari's third wife, Mariel, has a personal relationship with G'Kar, for her own reasons.

## Illegible regions

- none

## Pool record text (current, quoted)

```json
{
  "id": "enh_covert_allies",
  "title": "Covert Allies",
  "type": "ENHANCEMENT",
  "subtype": "ENHANCEMENT_CHARACTER",
  "rarity": "RARE",
  "faction": "ANY",
  "set": "PREMIERE",
  "imageKey": "covert_allies",
  "text": "Attach to a Character. That character gains +2 to all stats.",
  "diplomacyBonus": 2,
  "intrigueBonus": 2,
  "psiBonus": 2,
  "militaryBonus": 0,
  "leadershipBonus": 2,
  "cost": 8
}
```

## Verdict

CHANGED - the printed card is a dynamic Intrigue-only bonus derived from the character's Diplomacy; the pool's fixed +2 to all stats is not on the card.

Differences (printed versus pool):

1. text: printed "The target character gains a bonus to his Intrigue equal to half his Diplomacy (excluding any bonus from Power Posturing), rounded up. This bonus is recalculated each determine initiative step.", pool "Attach to a Character. That character gains +2 to all stats."
2. intrigueBonus: printed dynamic (half the character's Diplomacy, rounded up, recalculated each determine initiative step - not a fixed value), pool 2.
3. diplomacyBonus: printed none, pool 2.
4. psiBonus: printed none, pool 2.
5. leadershipBonus: printed none, pool 2.

Checked and not a difference: title ("Covert Allies") agrees; type line ("Character Enhancement" versus ENHANCEMENT / ENHANCEMENT_CHARACTER) agrees; cost (8) agrees. Rarity is not printed on the card and was not compared.

## Proposed corrected record

```json
{
  "id": "enh_covert_allies",
  "title": "Covert Allies",
  "type": "ENHANCEMENT",
  "subtype": "ENHANCEMENT_CHARACTER",
  "rarity": "RARE",
  "faction": "ANY",
  "set": "PREMIERE",
  "imageKey": "covert_allies",
  "text": "The target character gains a bonus to his Intrigue equal to half his Diplomacy (excluding any bonus from Power Posturing), rounded up. This bonus is recalculated each determine initiative step.",
  "diplomacyBonus": 0,
  "intrigueBonus": 0,
  "psiBonus": 0,
  "militaryBonus": 0,
  "leadershipBonus": 0,
  "cost": 8
}
```

The dynamic Intrigue bonus is text-only; a static intrigueBonus cannot represent it, so it is set to 0 and the behaviour lives in the text (A3 principle 3).
