---
document:
  title: "Printed text of enh_book_of_gquan read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-glm-5-3-flash-free-06", version: "glm-5-3-flash-free"}
  source_image: 'C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Book of G''Quan.jpg.gif'
  pool_record: {id: "enh_book_of_gquan", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-25"
---

# Book of G'Quan

## Printed text (transcribed verbatim)

Reading method: native vision read of the full scan (305x441), then 3x upscaled crops of the trait line and rules text (line by line) to verify the small print. The crops were local temp working copies; nothing was written to the repo.

Title: Book of G'Quan
Type line: Narn Character Enhancement
Printed numbers: cost 8
Printed traits: Limited.

Rules text:
Target character gains +2 Diplomacy and +1 Leadership while enhanced by this card. Character gains a Destiny Mark.

Flavour text:
The Book of G'Quan is the holy scripture of the Narn people. It was written by the great revolutionary G'Quan when the Shadows occupied Narn 1,000 years ago.

## Illegible regions

- none

## Pool record text (current, quoted)

```json
{
  "id": "enh_book_of_gquan",
  "title": "Book of G'Quan",
  "type": "ENHANCEMENT",
  "subtype": "ENHANCEMENT_NARN_CHARACTER",
  "rarity": "FIXED",
  "faction": "NARN",
  "set": "PREMIERE",
  "imageKey": "book_of_gquan",
  "text": "Narn Character only. That character gains +2 Intrigue and +2 Leadership.",
  "diplomacyBonus": 0,
  "intrigueBonus": 2,
  "psiBonus": 0,
  "militaryBonus": 0,
  "leadershipBonus": 2,
  "cost": 8
}
```

## Verdict

CHANGED - the printed stats and the printed trait differ from the pool, and the Destiny Mark effect is missing from the pool entirely.

Differences (printed versus pool):

1. text: printed "Target character gains +2 Diplomacy and +1 Leadership while enhanced by this card. Character gains a Destiny Mark.", pool "Narn Character only. That character gains +2 Intrigue and +2 Leadership."
2. diplomacyBonus: printed +2, pool 0.
3. intrigueBonus: printed none, pool 2.
4. leadershipBonus: printed +1, pool 2.
5. traits: printed "Limited.", pool carries no traits field at all (the pool has no traits field for any card), so the printed trait is unrepresentable in the current record shape.

Checked and not a difference: title ("Book of G'Quan") agrees; type line ("Narn Character Enhancement" versus ENHANCEMENT / ENHANCEMENT_NARN_CHARACTER) agrees; cost (8) agrees; faction (NARN) is consistent with the printed Narn type line. Rarity is not printed on the card and was not compared.

## Proposed corrected record

```json
{
  "id": "enh_book_of_gquan",
  "title": "Book of G'Quan",
  "type": "ENHANCEMENT",
  "subtype": "ENHANCEMENT_NARN_CHARACTER",
  "rarity": "FIXED",
  "faction": "NARN",
  "set": "PREMIERE",
  "imageKey": "book_of_gquan",
  "text": "Target character gains +2 Diplomacy and +1 Leadership while enhanced by this card. Character gains a Destiny Mark.",
  "traits": ["Limited"],
  "diplomacyBonus": 2,
  "intrigueBonus": 0,
  "psiBonus": 0,
  "militaryBonus": 0,
  "leadershipBonus": 1,
  "cost": 8
}
```

The `traits` field is a proposal only - the pool has no traits field today; adding one is a schema change for the rewrite row to decide.
