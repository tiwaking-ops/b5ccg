---
document:
  title: "Printed text of char_rathenn read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-nemotron-3-5-super-vl-27", version: "nemotron-3-5-super-vl-free-2026-11-01"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Rathenn.jpg.gif"
  pool_record: {id: "char_rathenn", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-11-01"
---

# Rathenn

## Printed text (transcribed verbatim)

Reading method: native image read (305x441); badge digits re-read at 6x crop of the left badge rail; bottom-right cost orb at native scale; no canon correction applied.

Title: Rathenn
Type line: Minbari Character
Printed numbers: cost 9 (bottom-right orb); Diplomacy badge 7 (green, top-left); Intrigue badge 2 (blue, top-left). Psi PROVEN-ABSENT (no psi badge printed at 6x). Leadership PROVEN-ABSENT (no leadership badge printed at 6x).
Printed traits: "Grey Council Member." and "Religious Caste." printed as standalone trait lines between type line and rules box.
Rules text:
Rotate to alter the Minbari tension toward any race by 1.

Flavour text:
The members of the Grey Council
convene on a star ship, travelling between
their worlds and directing their people.

## Illegible regions

None — all printed regions legible at native or 6x.

## Pool record text (current, quoted)

> id: char_rathenn; title: Rathenn; type: CHARACTER; subtype: CHARACTER_MINBARI; rarity: RARE; faction: MINBARI; set: PREMIERE; imageKey: rathenn; text: While Rathenn is in your Inner Circle, each round you may discard the top card of any opponent's draw pile.; diplomacy=7; intrigue=2; psi=2; leadership=3; isAmbassador=False; cost=9

## Verdict

CHANGED — rules text completely different from pool (print = alter Minbari tension toward any race by 1 on rotation; pool = Inner Circle discard-top-of-draw-pile each round); Psi unprinted on the card (pool carries psi=2); Leadership unprinted on the card (pool carries leadership=3); D7/I2/cost 9 agree with print; pool `text` carries an ability not printed; flavour not stored in the pool record.

Differences (printed versus pool):
1. rules_text: printed "Rotate to alter the Minbari tension toward any race by 1.", pool "While Rathenn is in your Inner Circle, each round you may discard the top card of any opponent's draw pile."
2. psi: printed PROVEN-ABSENT, pool psi=2.
3. leadership: printed PROVEN-ABSENT, pool leadership=3.

Checked and not a difference:
- title ("Rathenn") agrees.
- cost 9 (bottom-right orb) agrees with pool cost=9.
- Diplomacy 7 agrees with pool diplomacy=7.
- Intrigue 2 agrees with pool intrigue=2.

## Proposed corrected record

```json
{
  "id": "char_rathenn",
  "title": "Rathenn",
  "type": "CHARACTER",
  "subtype": "CHARACTER_MINBARI",
  "rarity": "RARE",
  "faction": "MINBARI",
  "set": "PREMIERE",
  "imageKey": "rathenn",
  "text": "Rotate to alter the Minbari tension toward any race by 1.",
  "flavour": "The members of the Grey Council\nconvene on a star ship, travelling between\ntheir worlds and directing their people.",
  "traits": ["Grey Council Member.", "Religious Caste."],
  "diplomacy": 7,
  "intrigue": 2,
  "psi": 0,
  "leadership": 0,
  "isAmbassador": false,
  "cost": 9,
  "source_of_truth": "authoritative-character-data.json",
  "source_of_truth_note": "advisory only - printed text scanned under B5-0173 v2 protocol; not authority until a separate resources row applies it"
}
```
