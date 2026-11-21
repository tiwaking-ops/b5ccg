---
document:
  title: "Printed text of char_senator_voudreau read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-nemotron-3-5-super-vl-27", version: "nemotron-3-5-super-vl-free-2026-11-01"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Senator Voudreau.jpg.gif"
  pool_record: {id: "char_senator_voudreau", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-11-01"
---

# Senator Voudreau

## Printed text (transcribed verbatim)

Reading method: native image read (305x441); badge digits re-read at 6x crop of the left badge rail; bottom-right cost orb at native scale; no canon correction applied.

Title: Senator Voudreau
Type line: Human Character
Printed numbers: cost 8 (bottom-right orb); Diplomacy badge 7 (green, top-left); Intrigue badge 2 (blue, top-left). Leadership PROVEN-ABSENT (no leadership badge printed at 6x). Psi PROVEN-ABSENT (no psi badge printed).
Printed traits: "Earth Alliance Senator." printed as a standalone trait line between type line and rules box.
Rules text: none printed — the rules box is empty; the paragraph below it ("Elise Voudreau is an Earth Alliance Senator...") is flavour text, not rules text.
Flavour text:
Elise Voudreau is an Earth Alliance Senator.
She has a particular interest in activities on Babylon 5
that may be linked to the rebellion on Mars colony.
She believes that
"Practicality is more important than principles."

## Illegible regions

None — all printed regions legible at native or 6x.

## Pool record text (current, quoted)

> id: char_senator_voudreau; title: Senator Voudreau; type: CHARACTER; subtype: CHARACTER_HUMAN; rarity: UNCOMMON; faction: HUMAN; set: PREMIERE; imageKey: senator_voudreau; text: While Senator Voudreau is in your Inner Circle, Diplomacy conflicts you initiate cannot be cancelled by Event cards.; diplomacy=7; intrigue=2; psi=0; leadership=2; isAmbassador=False; cost=8

## Verdict

CHANGED — rules text completely different from pool (print = no rules text printed; pool = Inner Circle Diplomacy conflicts cannot be cancelled by Events); Leadership unprinted on the card (pool carries leadership=2); D7/I2/cost 8 agree with print; pool `text` carries an ability not printed; flavour not stored in the pool record.

Differences (printed versus pool):
1. rules_text: printed = none printed (empty rules box), pool "While Senator Voudreau is in your Inner Circle, Diplomacy conflicts you initiate cannot be cancelled by Event cards."
2. leadership: printed PROVEN-ABSENT, pool leadership=2.

Checked and not a difference:
- title ("Senator Voudreau") agrees.
- cost 8 (bottom-right orb) agrees with pool cost=8.
- Diplomacy 7 agrees with pool diplomacy=7.
- Intrigue 2 agrees with pool intrigue=2.
- Psi PROVEN-ABSENT agrees with pool psi=0.

## Proposed corrected record

```json
{
  "id": "char_senator_voudreau",
  "title": "Senator Voudreau",
  "type": "CHARACTER",
  "subtype": "CHARACTER_HUMAN",
  "rarity": "UNCOMMON",
  "faction": "HUMAN",
  "set": "PREMIERE",
  "imageKey": "senator_voudreau",
  "text": null,
  "flavour": "Elise Voudreau is an Earth Alliance Senator.\nShe has a particular interest in activities on Babylon 5\nthat may be linked to the rebellion on Mars colony.\nShe believes that\n\"Practicality is more important than principles.\"",
  "traits": ["Earth Alliance Senator."],
  "diplomacy": 7,
  "intrigue": 2,
  "psi": 0,
  "leadership": 0,
  "isAmbassador": false,
  "cost": 8,
  "source_of_truth": "authoritative-character-data.json",
  "source_of_truth_note": "advisory only - printed text scanned under B5-0173 v2 protocol; not authority until a separate resources row applies it"
}
```
