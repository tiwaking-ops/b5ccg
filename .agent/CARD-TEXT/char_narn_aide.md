---
document:
  title: "Printed text of char_narn_aide read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-nemotron-3-5-super-vl-27", version: "nemotron-3-5-super-vl-free-2026-11-01"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Narn Aide.jpg.gif"
  pool_record: {id: "char_narn_aide", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-11-01"
---

# Narn Aide

## Printed text (transcribed verbatim)

Reading method: native image read (305x441); badge digits re-read at 6x crop of the left badge rail; no canon correction applied.

Title: Narn Aide
Type line: Narn Character
Printed numbers: cost 3 (bottom-right orb); Diplomacy badge 2 (green, top-left). Intrigue PROVEN-ABSENT (no intrigue badge printed at 6x). Leadership PROVEN-ABSENT (no leadership badge printed at 6x). Psi PROVEN-ABSENT (no psi badge printed).
Printed traits: "Multiple." printed as a standalone trait line between type line and rules box.
Rules text: none printed — the rules box is empty; the paragraph below it ("With Narn more than 12 light-years away...") is flavour text, not rules text.
Flavour text:
With Narn more than 12 light-years away from Babylon 5,
Ambassador G'Kar must rely on diplomatic couriers
to carry sensitive items, data crystals and documents
G'Kar's orders come from the Kh'Ri,
the Narn ruling body.

## Illegible regions

None — all printed regions legible at native or 6x.

## Pool record text (current, quoted)

> id: char_narn_aide; title: Narn Aide; type: CHARACTER; subtype: CHARACTER_NARN; rarity: FIXED; faction: NARN; set: PREMIERE; imageKey: narn_aide; text: Generic Narn aide.; diplomacy=2; intrigue=2; psi=0; leadership=1; isAmbassador=False; cost=3

## Verdict

CHANGED — rules text completely different from pool (print = no rules text printed; pool = "Generic Narn aide." placeholder); Intrigue unprinted on the card (pool carries intrigue=2); Leadership unprinted on the card (pool carries leadership=1); Diplomacy 2 and cost 3 agree with print; Psi PROVEN-ABSENT agrees with pool psi=0; the printed trait "Multiple." has no pool field; flavour not stored in the pool record.

Differences (printed versus pool):
1. rules_text: printed = none printed (empty rules box), pool "Generic Narn aide."
2. intrigue: printed PROVEN-ABSENT, pool intrigue=2.
3. leadership: printed PROVEN-ABSENT, pool leadership=1.

Checked and not a difference:
- title ("Narn Aide") agrees.
- cost 3 (bottom-right orb) agrees with pool cost=3.
- Diplomacy 2 agrees with pool diplomacy=2.
- Psi PROVEN-ABSENT agrees with pool psi=0.

## Proposed corrected record

```json
{
  "id": "char_narn_aide",
  "title": "Narn Aide",
  "type": "CHARACTER",
  "subtype": "CHARACTER_NARN",
  "rarity": "FIXED",
  "faction": "NARN",
  "set": "PREMIERE",
  "imageKey": "narn_aide",
  "text": null,
  "flavour": "With Narn more than 12 light-years away from Babylon 5,\nAmbassador G'Kar must rely on diplomatic couriers\nto carry sensitive items, data crystals and documents\nG'Kar's orders come from the Kh'Ri,\nthe Narn ruling body.",
  "traits": ["Multiple"],
  "diplomacy": 2,
  "intrigue": 0,
  "psi": 0,
  "leadership": 0,
  "isAmbassador": false,
  "cost": 3,
  "source_of_truth": "authoritative-character-data.json",
  "source_of_truth_note": "advisory only - printed text scanned under B5-0173 v2 protocol; not authority until a separate resources row applies it"
}
```
