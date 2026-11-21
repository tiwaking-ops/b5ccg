---
document:
  title: "Printed text of char_zack_allen read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-nemotron-3-5-super-vl-27", version: "nemotron-3-5-super-vl-free-2026-11-01"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Zack Allan.jpg.gif"
  pool_record: {id: "char_zack_allen", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-11-01"
---

# Zack Allan

## Printed text (transcribed verbatim)

Reading method: native image read (305x441); badge digits re-read at 6x crop of the left badge rail; bottom-right cost orb at native scale; no canon correction applied.

Title: Zack Allan (printed with double-l "Allan")
Type line: Human Character
Printed numbers: cost 6 (bottom-right orb); Diplomacy badge 1 (green, top-left); Intrigue badge 1 (blue, top-left). Leadership PROVEN-ABSENT (no leadership badge printed at 6x). Psi PROVEN-ABSENT (no psi badge printed).
Printed traits: none printed as a separate trait line.
Rules text:
Zack Allan gains +1 Intrigue for each Inner Circle character you control who is Human.

Flavour text:
Sgt. Zack Allan is second-in-command in Security to Michael Garibaldi.
He arrived on the station in late 2258.
Zack is interested in joining the Night Watch
to earn an easy additional 50 credits per week.

## Illegible regions

None — all printed regions legible at native or 6x.

## Pool record text (current, quoted)

> id: char_zack_allen; title: Zack Allen; type: CHARACTER; subtype: CHARACTER_HUMAN; rarity: UNCOMMON; faction: HUMAN; set: PREMIERE; imageKey: zack_allen; text: While Zack Allen is in your Inner Circle, once per round you may discard a card to look at one opponent's hand.; diplomacy=1; intrigue=1; psi=0; leadership=2; isAmbassador=False; cost=6

## Verdict

CHANGED — rules text completely different from pool (print = +1 Intrigue per Human Inner Circle character controlled; pool = discard-a-card to look at opponent hand); title misspelled in pool (pool "Zack Allen", print "Zack Allan" — double-l preserved as printed per the no-canon-correction rule); Leadership unprinted on the card (pool carries leadership=2); D1/I1/cost 6 agree with print; pool `text` carries an ability not printed; flavour not stored in the pool record.

Differences (printed versus pool):
1. title: printed "Zack Allan", pool "Zack Allen" (print-derived spelling preserved; pool drops one "l").
2. rules_text: printed "Zack Allan gains +1 Intrigue for each Inner Circle character you control who is Human.", pool "While Zack Allen is in your Inner Circle, once per round you may discard a card to look at one opponent's hand."
3. leadership: printed PROVEN-ABSENT, pool leadership=2.

Checked and not a difference:
- cost 6 (bottom-right orb) agrees with pool cost=6.
- Diplomacy 1 agrees with pool diplomacy=1.
- Intrigue 1 agrees with pool intrigue=1.
- Psi PROVEN-ABSENT agrees with pool psi=0.

## Proposed corrected record

```json
{
  "id": "char_zack_allen",
  "title": "Zack Allan",
  "type": "CHARACTER",
  "subtype": "CHARACTER_HUMAN",
  "rarity": "UNCOMMON",
  "faction": "HUMAN",
  "set": "PREMIERE",
  "imageKey": "zack_allen",
  "text": "Zack Allan gains +1 Intrigue for each Inner Circle character you control who is Human.",
  "flavour": "Sgt. Zack Allan is second-in-command in Security to Michael Garibaldi.\nHe arrived on the station in late 2258.\nZack is interested in joining the Night Watch\nto earn an easy additional 50 credits per week.",
  "traits": [],
  "diplomacy": 1,
  "intrigue": 1,
  "psi": 0,
  "leadership": 0,
  "isAmbassador": false,
  "cost": 6,
  "source_of_truth": "authoritative-character-data.json",
  "source_of_truth_note": "advisory only - printed text scanned under B5-0173 v2 protocol; not authority until a separate resources row applies it"
}
```
