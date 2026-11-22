---
document:
  title: "Printed text of char_natoth read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-nemotron-3-5-super-vl-27", version: "nemotron-3-5-super-vl-free-2026-11-01"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Na Toth.jpg.gif"
  pool_record: {id: "char_natoth", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-11-01"
---

# Na'Toth

## Printed text (transcribed verbatim)

Reading method: native image read (305x441); badge digits re-read at 6x crop of the left badge rail; no canon correction applied.

Title: Na'Toth
Type line: Narn Character
Printed numbers: cost 5 (bottom-right orb); Diplomacy badge 3 (green, top-left); Intrigue badge 1 (blue, top-left); Leadership badge 3 (red, top-left). Psi PROVEN-ABSENT (no psi badge printed at 6x).
Printed traits: "Narn Ambassador's Assistant." printed as a standalone trait line between type line and rules box (the asterisk/special marker beside it is not transcribed as a separate trait).
Rules text:
Na'Toth may replace Ko'Dath.

Flavour text:
Na'Toth replaced Ko'Dath as G'Kar's aide.
Fierce even for a Narn, she has sworn to avenge
the deaths of family members by "Deathwalker".
Her duties often take her back to the homeworld,
which may be dangerous.

## Illegible regions

None — all printed regions legible at native or 6x.

## Pool record text (current, quoted)

> id: char_natoth; title: Na'Toth; type: CHARACTER; subtype: CHARACTER_NARN; rarity: FIXED; faction: NARN; set: PREMIERE; imageKey: natoth; text: While Na'Toth is in your Inner Circle, your Intrigue conflict totals gain +2.; diplomacy=3; intrigue=1; psi=0; leadership=2; isAmbassador=False; cost=5

## Verdict

CHANGED — rules text completely different from pool (print = "Na'Toth may replace Ko'Dath."; pool = Inner Circle Intrigue conflict totals +2); Leadership wrong digit (print L3, pool L2); D3/I1/cost=5 agree with print; pool `text` carries an ability not printed; flavour not stored in the pool record.

Differences (printed versus pool):
1. rules_text: printed "Na'Toth may replace Ko'Dath.", pool "While Na'Toth is in your Inner Circle, your Intrigue conflict totals gain +2."
2. leadership: printed L3, pool leadership=2 (wrong digit).

Checked and not a difference:
- title ("Na'Toth") agrees.
- cost 5 (bottom-right orb) agrees with pool cost=5.
- Diplomacy 3 agrees with pool diplomacy=3.
- Intrigue 1 agrees with pool intrigue=1.
- Psi PROVEN-ABSENT agrees with pool psi=0.

## Proposed corrected record

```json
{
  "id": "char_natoth",
  "title": "Na'Toth",
  "type": "CHARACTER",
  "subtype": "CHARACTER_NARN",
  "rarity": "FIXED",
  "faction": "NARN",
  "set": "PREMIERE",
  "imageKey": "natoth",
  "text": "Na'Toth may replace Ko'Dath.",
  "flavour": "Na'Toth replaced Ko'Dath as G'Kar's aide.\nFierce even for a Narn, she has sworn to avenge\nthe deaths of family members by \"Deathwalker\".\nHer duties often take her back to the homeworld,\nwhich may be dangerous.",
  "traits": ["Narn Ambassador's Assistant."],
  "diplomacy": 3,
  "intrigue": 1,
  "psi": 0,
  "leadership": 3,
  "isAmbassador": false,
  "cost": 5,
  "source_of_truth": "authoritative-character-data.json",
  "source_of_truth_note": "advisory only - printed text scanned under B5-0173 v2 protocol; not authority until a separate resources row applies it"
}
```
