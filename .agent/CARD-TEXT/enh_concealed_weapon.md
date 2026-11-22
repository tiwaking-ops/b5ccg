---
document:
  title: "Printed text of enh_concealed_weapon read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-glm-5-3-flash-free-06", version: "glm-5-3-flash-free"}
  source_image: 'C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Concealed Weapon.jpg.gif'
  pool_record: {id: "enh_concealed_weapon", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-25"
---

# Concealed Weapon

## Printed text (transcribed verbatim)

Reading method: native vision read of the full scan (305x441).

Title: Concealed Weapon
Type line: Character Enhancement
Printed numbers: cost 3
Printed traits: Weapon.

Rules text:
May not be used with any other Weapon enhancement.
Target character gains a Strife Mark.

Flavour text:
"Blood cries out for blood."
"I know it burns, Londo. I know the things it makes you want to do, but this isn't the way. Not now, and not here."
—Michael Garibaldi replies to Londo Mollari

## Illegible regions

- the trait line is preceded by a small icon glyph (device/weapon mark) that does not resolve to a character at 1x; recorded as an icon, not transcribed as text. The word "Weapon." itself is legible.

## Pool record text (current, quoted)

```json
{
  "id": "enh_concealed_weapon",
  "title": "Concealed Weapon",
  "type": "ENHANCEMENT",
  "subtype": "ENHANCEMENT_CHARACTER",
  "rarity": "COMMON",
  "faction": "ANY",
  "set": "PREMIERE",
  "imageKey": "concealed_weapon",
  "text": "Attach to a Character. Once per conflict, rotate this Enhancement to add 2 to your Intrigue total.",
  "diplomacyBonus": 0,
  "intrigueBonus": 2,
  "psiBonus": 0,
  "militaryBonus": 0,
  "leadershipBonus": 0,
  "cost": 3
}
```

## Verdict

CHANGED - the printed card grants a Strife Mark and carries the Weapon trait with a usage restriction; the pool's rotate-for-+2-Intrigue effect is not on the card.

Differences (printed versus pool):

1. text: printed "May not be used with any other Weapon enhancement. Target character gains a Strife Mark.", pool "Attach to a Character. Once per conflict, rotate this Enhancement to add 2 to your Intrigue total."
2. intrigueBonus: printed none (no stat bonus on the card), pool 2.
3. traits: printed "Weapon.", pool carries no traits field at all (the pool has no traits field for any card), so the printed trait is unrepresentable in the current record shape.

Checked and not a difference: title ("Concealed Weapon") agrees; type line ("Character Enhancement" versus ENHANCEMENT / ENHANCEMENT_CHARACTER) agrees; cost (3) agrees. Rarity is not printed on the card and was not compared.

## Proposed corrected record

```json
{
  "id": "enh_concealed_weapon",
  "title": "Concealed Weapon",
  "type": "ENHANCEMENT",
  "subtype": "ENHANCEMENT_CHARACTER",
  "rarity": "COMMON",
  "faction": "ANY",
  "set": "PREMIERE",
  "imageKey": "concealed_weapon",
  "text": "May not be used with any other Weapon enhancement. Target character gains a Strife Mark.",
  "traits": ["Weapon"],
  "diplomacyBonus": 0,
  "intrigueBonus": 0,
  "psiBonus": 0,
  "militaryBonus": 0,
  "leadershipBonus": 0,
  "cost": 3
}
```

The `traits` field is a proposal only - the pool has no traits field today; adding one is a schema change for the rewrite row to decide.
