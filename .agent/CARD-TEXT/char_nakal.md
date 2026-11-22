---
document:
  title: "Printed text of char_nakal read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-nemotron-3-5-super-vl-27", version: "nemotron-3-5-super-vl-free-2026-11-01"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Na Kal.jpg.gif"
  pool_record: {id: "char_nakal", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-11-01"
---

# Na'Kal

## Printed text (transcribed verbatim)

Reading method: native image read (305x441); badge digits re-read at 6x crop of the left badge rail; no canon correction applied.

Title: Na'Kal
Type line: Narn Character
Printed numbers: cost 8 (bottom-right orb); Diplomacy badge 2 (green, top-left); Leadership badge 4 (red, top-left). Intrigue PROVEN-ABSENT (no intrigue badge printed at 6x). Psi PROVEN-ABSENT (no psi badge printed).
Printed traits: none printed as a separate trait line.
Rules text:
While ready, you may choose to withdraw a Narn fleet that is being attacked from a conflict. If this is done, the fleet inflicts and receives no damage. The Narn fleet is no longer participating in the conflict.
Rotate Na'Kal when this effect is used.

Flavour text:
War Leader Na'Kal is the commanding officer of the Narn star cruiser G'Tok.
He is resourceful enough to escape from Centauri attack, but may also be afraid to commit his ship
to battle if the odds are against him.

## Illegible regions

None — all printed regions legible at native or 6x.

## Pool record text (current, quoted)

> id: char_nakal; title: Na'Kal; type: CHARACTER; subtype: CHARACTER_NARN; rarity: FIXED; faction: NARN; set: PREMIERE; imageKey: nakal; text: While Na'Kal is in your Inner Circle, all your Military conflicts gain +1.; diplomacy=2; intrigue=2; psi=0; leadership=4; isAmbassador=False; cost=8

## Verdict

CHANGED — rules text completely different from pool (print = withdraw Narn fleet from combat on use; pool = Inner Circle Military conflicts +1); intrigue unprinted on the card (print shows no intrigue badge, pool carries intrigue=2); D2/L4/cost=8 agree with print; pool `text` carries an ability not printed; flavour not stored in the pool record.

Differences (printed versus pool):
1. rules_text: printed "While ready, you may choose to withdraw a Narn fleet that is being attacked from a conflict. If this is done, the fleet inflicts and receives no damage. The Narn fleet is no longer participating in the conflict. Rotate Na'Kal when this effect is used.", pool "While Na'Kal is in your Inner Circle, all your Military conflicts gain +1."
2. intrigue: printed PROVEN-ABSENT, pool intrigue=2.

Checked and not a difference:
- title ("Na'Kal") agrees.
- cost 8 (bottom-right orb) agrees with pool cost=8.
- Diplomacy 2 agrees with pool diplomacy=2.
- Leadership 4 agrees with pool leadership=4.
- Psi PROVEN-ABSENT agrees with pool psi=0.

## Proposed corrected record

```json
{
  "id": "char_nakal",
  "title": "Na'Kal",
  "type": "CHARACTER",
  "subtype": "CHARACTER_NARN",
  "rarity": "FIXED",
  "faction": "NARN",
  "set": "PREMIERE",
  "imageKey": "nakal",
  "text": "While ready, you may choose to withdraw a Narn fleet that is being attacked from a conflict.\nIf this is done, the fleet inflicts and receives no damage.\nThe Narn fleet is no longer participating in the conflict.\nRotate Na'Kal when this effect is used.",
  "flavour": "War Leader Na'Kal is the commanding officer of the Narn star cruiser G'Tok.\nHe is resourceful enough to escape from Centauri attack, but may also be afraid to commit his ship\nto battle if the odds are against him.",
  "traits": [],
  "diplomacy": 2,
  "intrigue": 0,
  "psi": 0,
  "leadership": 4,
  "isAmbassador": false,
  "cost": 8,
  "source_of_truth": "authoritative-character-data.json",
  "source_of_truth_note": "advisory only - printed text scanned under B5-0173 v2 protocol; not authority until a separate resources row applies it"
}
```
