---
document:
  title: "Printed text of char_ngrath read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-nemotron-3-5-super-vl-27", version: "nemotron-3-5-super-vl-free-2026-11-01"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\N'Grath.jpg.gif"
  pool_record: {id: "char_ngrath", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-11-01"
---

# N'Grath

## Printed text (transcribed verbatim)

Reading method: native image read (305x441); badge digits re-read at 6x crop of the left badge rail; bottom-right cost orb at native scale; no canon correction applied.

Title: N'Grath
Type line: Neutral Character
Printed numbers: cost 1 (bottom-right orb); Diplomacy badge 5 (green, top-left). Intrigue PROVEN-ABSENT (no intrigue badge printed at 6x). Leadership PROVEN-ABSENT (no leadership badge printed at 6x). Psi PROVEN-ABSENT (no psi badge printed).
Printed traits: "Mercenary." printed as a standalone trait line between type line and rules box.
Rules text:
N'Grath will support or oppose one conflict,
as dictated by whoever offers him
the most influence during the turn.
N'Grath cannot become an Inner Circle character.

Flavour text:
N'Grath is an insectoid creature associated with Downbelow organized
crime. Known as a "fixer", N'Grath can provide bodyguards,
hit men, forged papers — anything for the right price.
To Security, N'Grath claims he engages
only in legitimate business practices.

## Illegible regions

None — all printed regions legible at native or 6x.

## Pool record text (current, quoted)

> id: char_ngrath; title: N'Grath; type: CHARACTER; subtype: CHARACTER_NEUTRAL; rarity: FIXED; faction: NEUTRAL; set: PREMIERE; imageKey: ngrath; text: Black market dealer. May be recruited by any faction. While in Inner Circle, once per round draw an extra card.; diplomacy=2; intrigue=5; psi=0; leadership=1; isAmbassador=False; cost=1

## Verdict

CHANGED — rules text completely different from pool (print = conflict support/oppose for highest bidder, cannot be Inner Circle; pool = Black market dealer Inner Circle draw card); Diplomacy wrong digit (print D5, pool D2); Intrigue unprinted on the card (pool carries intrigue=5); Leadership unprinted on the card (pool carries leadership=1); cost 1 agrees with print; Psi PROVEN-ABSENT agrees with pool psi=0; the printed trait "Mercenary." has no pool field; flavour not stored in the pool record.

Differences (printed versus pool):
1. rules_text: printed "N'Grath will support or oppose one conflict,\nas dictated by whoever offers him\nthe most influence during the turn.\nN'Grath cannot become an Inner Circle character.", pool "Black market dealer. May be recruited by any faction. While in Inner Circle, once per round draw an extra card."
2. diplomacy: printed D5, pool diplomacy=2 (wrong digit).
3. intrigue: printed PROVEN-ABSENT, pool intrigue=5.
4. leadership: printed PROVEN-ABSENT, pool leadership=1.

Checked and not a difference:
- title ("N'Grath") agrees.
- cost 1 (bottom-right orb) agrees with pool cost=1.
- Psi PROVEN-ABSENT agrees with pool psi=0.

## Proposed corrected record

```json
{
  "id": "char_ngrath",
  "title": "N'Grath",
  "type": "CHARACTER",
  "subtype": "CHARACTER_NEUTRAL",
  "rarity": "FIXED",
  "faction": "NEUTRAL",
  "set": "PREMIERE",
  "imageKey": "ngrath",
  "text": "N'Grath will support or oppose one conflict,\nas dictated by whoever offers him\nthe most influence during the turn.\nN'Grath cannot become an Inner Circle character.",
  "flavour": "N'Grath is an insectoid creature associated with Downbelow organized\ncrime. Known as a \"fixer\", N'Grath can provide bodyguards,\nhit men, forged papers — anything for the right price.\nTo Security, N'Grath claims he engages\nonly in legitimate business practices.",
  "traits": ["Mercenary."],
  "diplomacy": 5,
  "intrigue": 0,
  "psi": 0,
  "leadership": 0,
  "isAmbassador": false,
  "cost": 1,
  "source_of_truth": "authoritative-character-data.json",
  "source_of_truth_note": "advisory only - printed text scanned under B5-0173 v2 protocol; not authority until a separate resources row applies it"
}
```
