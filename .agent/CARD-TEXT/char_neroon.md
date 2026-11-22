---
document:
  title: "Printed text of char_neroon read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-nemotron-3-5-super-vl-27", version: "nemotron-3-5-super-vl-free-2026-11-01"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Neroon.jpg.gif"
  pool_record: {id: "char_neroon", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-11-01"
---

# Neroon

## Printed text (transcribed verbatim)

Reading method: native image read (305x441); badge digits re-read at 6x crop of the left badge rail; bottom-right cost orb at native scale; no canon correction applied.

Title: Neroon
Type line: Minbari Character
Printed numbers: cost 8 (bottom-right orb); Diplomacy badge 2 (green, top-left); Intrigue badge 1 (blue, top-left); Leadership badge 4 (red, top-left). Psi PROVEN-ABSENT (no psi badge printed at 6x).
Printed traits: "Warrior Caste." printed as a standalone trait line between type line and rules box.
Rules text:
You may choose to play aftermath cards which target your ambassador on Neroon instead.
If this is done, anytime the card refers to your ambassador, it affects Neroon instead.

Flavour text:
Alyt Neroon is a member of the Star Riders Clan. He harbors a deep resentment toward the Humans dating to the Earth-Minbari war.
If Delenn dares to undergo the transformation into a half-Human, Neroon is prepared to step into her position on the Grey Council.

## Illegible regions

None — all printed regions legible at native or 6x.

## Pool record text (current, quoted)

> id: char_neroon; title: Neroon; type: CHARACTER; subtype: CHARACTER_MINBARI; rarity: UNCOMMON; faction: MINBARI; set: PREMIERE; imageKey: neroon; text: While Neroon is in your Inner Circle, all your Military conflict totals gain +2.; diplomacy=2; intrigue=1; psi=0; leadership=5; isAmbassador=False; cost=4

## Verdict

CHANGED — rules text completely different from pool (print = aftermath-card retargeting on Neroon; pool = Inner Circle Military conflict totals +2); Leadership wrong digit (print L4, pool L5); cost wrong digit (print cost orb 8, pool cost=4); D2/I1 agree with print; Psi PROVEN-ABSENT agrees with pool psi=0; the printed trait "Warrior Caste." has no pool field; flavour not stored in the pool record.

Differences (printed versus pool):
1. rules_text: printed "You may choose to play aftermath cards which target your ambassador on Neroon instead.\nIf this is done, anytime the card refers to your ambassador, it affects Neroon instead.", pool "While Neroon is in your Inner Circle, all your Military conflict totals gain +2."
2. leadership: printed L4, pool leadership=5 (wrong digit).
3. cost: printed 8 (bottom-right orb), pool cost=4 (wrong digit).

Checked and not a difference:
- title ("Neroon") agrees.
- Diplomacy 2 agrees with pool diplomacy=2.
- Intrigue 1 agrees with pool intrigue=1.
- Psi PROVEN-ABSENT agrees with pool psi=0.

## Proposed corrected record

```json
{
  "id": "char_neroon",
  "title": "Neroon",
  "type": "CHARACTER",
  "subtype": "CHARACTER_MINBARI",
  "rarity": "UNCOMMON",
  "faction": "MINBARI",
  "set": "PREMIERE",
  "imageKey": "neroon",
  "text": "You may choose to play aftermath cards which target your ambassador on Neroon instead.\nIf this is done, anytime the card refers to your ambassador, it affects Neroon instead.",
  "flavour": "Alyt Neroon is a member of the Star Riders Clan. He harbors a deep resentment toward the Humans dating to the Earth-Minbari war.\nIf Delenn dares to undergo the transformation into a half-Human, Neroon is prepared to step into her position on the Grey Council.",
  "traits": ["Warrior Caste."],
  "diplomacy": 2,
  "intrigue": 1,
  "psi": 0,
  "leadership": 4,
  "isAmbassador": false,
  "cost": 8,
  "source_of_truth": "authoritative-character-data.json",
  "source_of_truth_note": "advisory only - printed text scanned under B5-0173 v2 protocol; not authority until a separate resources row applies it"
}
```
