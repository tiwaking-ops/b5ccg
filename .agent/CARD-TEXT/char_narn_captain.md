---
document:
  title: "Printed text of char_narn_captain read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-nemotron-3-5-super-vl-27", version: "nemotron-3-5-super-vl-free-2026-11-01"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Narn Captain.jpg.gif"
  pool_record: {id: "char_narn_captain", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-11-01"
---

# Narn Captain

## Printed text (transcribed verbatim)

Reading method: native image read (305x441); badge digits re-read at 6x crop of the left badge rail; no canon correction applied.

Title: Narn Captain
Type line: Narn Character
Printed numbers: cost 4 (bottom-right orb); Diplomacy badge 3 (green, top-left). Intrigue PROVEN-ABSENT (no intrigue badge printed at 6x). Leadership PROVEN-ABSENT (no leadership badge printed at 6x). Psi PROVEN-ABSENT (no psi badge printed).
Printed traits: "Multiple." printed as a standalone trait line between type line and rules box.
Rules text: none printed — the rules box is empty; the paragraph below it ("Having survived a century of Centauri occupation...") is flavour text, not rules text.
Flavour text:
Having survived a century of Centauri occupation,
the Nam military have become fierce and aggressive warriors.
Expect a Nam captain to be extremely loyal
to his people,
and to be willing to sacrifice himself
and his ship to protect Nam civilians.

## Illegible regions

None — all printed regions legible at native or 6x.

## Pool record text (current, quoted)

> id: char_narn_captain; title: Narn Captain; type: CHARACTER; subtype: CHARACTER_NARN; rarity: FIXED; faction: NARN; set: PREMIERE; imageKey: narn_captain; text: Generic Narn captain. +1 Military to one Narn fleet while in Inner Circle.; diplomacy=1; intrigue=1; psi=0; leadership=3; isAmbassador=False; cost=4

## Verdict

CHANGED — rules text completely different from pool (print = no rules text printed; pool = "Generic Narn captain. +1 Military to one Narn fleet while in Inner Circle."); Diplomacy wrong digit (print D3, pool D1); Intrigue unprinted on the card (pool carries intrigue=1); Leadership unprinted on the card (pool carries leadership=3); cost 4 agrees with print; Psi PROVEN-ABSENT agrees with pool psi=0; the printed trait "Multiple." has no pool field; flavour not stored in the pool record.

Differences (printed versus pool):
1. rules_text: printed = none printed (empty rules box), pool "Generic Narn captain. +1 Military to one Narn fleet while in Inner Circle."
2. diplomacy: printed D3, pool diplomacy=1 (wrong digit).
3. intrigue: printed PROVEN-ABSENT, pool intrigue=1.
4. leadership: printed PROVEN-ABSENT, pool leadership=3.

Checked and not a difference:
- title ("Narn Captain") agrees.
- cost 4 (bottom-right orb) agrees with pool cost=4.
- Psi PROVEN-ABSENT agrees with pool psi=0.

## Proposed corrected record

```json
{
  "id": "char_narn_captain",
  "title": "Narn Captain",
  "type": "CHARACTER",
  "subtype": "CHARACTER_NARN",
  "rarity": "FIXED",
  "faction": "NARN",
  "set": "PREMIERE",
  "imageKey": "narn_captain",
  "text": null,
  "flavour": "Having survived a century of Centauri occupation,\nthe Nam military have become fierce and aggressive warriors.\nExpect a Nam captain to be extremely loyal\nto his people,\nand to be willing to sacrifice himself\nand his ship to protect Nam civilians.",
  "traits": ["Multiple"],
  "diplomacy": 3,
  "intrigue": 0,
  "psi": 0,
  "leadership": 0,
  "isAmbassador": false,
  "cost": 4,
  "source_of_truth": "authoritative-character-data.json",
  "source_of_truth_note": "advisory only - printed text scanned under B5-0173 v2 protocol; not authority until a separate resources row applies it"
}
```
