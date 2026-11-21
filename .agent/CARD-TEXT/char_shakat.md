---
document:
  title: "Printed text of char_shakat read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-nemotron-3-5-super-vl-27", version: "nemotron-3-5-super-vl-free-2026-11-01"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Shakat.jpg.gif"
  pool_record: {id: "char_shakat", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-11-01"
---

# Shakat

## Printed text (transcribed verbatim)

Reading method: native image read (305x441); badge digits re-read at 6x crop of the left badge rail; bottom-right cost orb at native scale; no canon correction applied.

Title: Shakat
Type line: Minbari Character
Printed numbers: cost 10 (bottom-right orb); Diplomacy badge 6 (green, top-left); Intrigue badge 3 (blue, top-left); Leadership badge 4 (red, top-left). Psi PROVEN-ABSENT (no psi badge printed at 6x).
Printed traits: "Grey Council Member." and "Warrior Caste." printed as standalone trait lines between type line and rules box.
Rules text:
For each point of damage Shakat heals you must apply 1 influence.

Flavour text:
When Valen created the Grey Council one thousand years ago, he gave
each of the three castes three positions on the Council.
The warrior caste approointees are usually quick
to advocate a forceful response to any crisis.

## Illegible regions

None — all printed regions legible at native or 6x.

## Pool record text (current, quoted)

> id: char_shakat; title: Shakat; type: CHARACTER; subtype: CHARACTER_MINBARI; rarity: RARE; faction: MINBARI; set: PREMIERE; imageKey: shakat; text: Warrior caste. While in Inner Circle, your fleets that participate in Military conflicts gain +2 Military.; diplomacy=6; intrigue=3; psi=0; leadership=4; isAmbassador=False; cost=10

## Verdict

CHANGED — stats and cost fully agree (D6/I3/P0/L4/cost 10), but rules text completely different from pool (print = damage-healing cost mechanic; pool = Inner Circle fleets +2 Military); pool `text` carries an ability not printed; flavour not stored in the pool record; the printed traits have no pool field.

Differences (printed versus pool):
1. rules_text: printed "For each point of damage Shakat heals you must apply 1 influence.", pool "Warrior caste. While in Inner Circle, your fleets that participate in Military conflicts gain +2 Military."

Checked and not a difference:
- title ("Shakat") agrees.
- cost 10 (bottom-right orb) agrees with pool cost=10.
- Diplomacy 6 agrees with pool diplomacy=6.
- Intrigue 3 agrees with pool intrigue=3.
- Psi PROVEN-ABSENT agrees with pool psi=0.
- Leadership 4 agrees with pool leadership=4.

## Proposed corrected record

```json
{
  "id": "char_shakat",
  "title": "Shakat",
  "type": "CHARACTER",
  "subtype": "CHARACTER_MINBARI",
  "rarity": "RARE",
  "faction": "MINBARI",
  "set": "PREMIERE",
  "imageKey": "shakat",
  "text": "For each point of damage Shakat heals you must apply 1 influence.",
  "flavour": "When Valen created the Grey Council one thousand years ago, he gave\neach of the three castes three positions on the Council.\nThe warrior caste approointees are usually quick\nto advocate a forceful response to any crisis.",
  "traits": ["Grey Council Member.", "Warrior Caste."],
  "diplomacy": 6,
  "intrigue": 3,
  "psi": 0,
  "leadership": 4,
  "isAmbassador": false,
  "cost": 10,
  "source_of_truth": "authoritative-character-data.json",
  "source_of_truth_note": "advisory only - printed text scanned under B5-0173 v2 protocol; not authority until a separate resources row applies it"
}
```
