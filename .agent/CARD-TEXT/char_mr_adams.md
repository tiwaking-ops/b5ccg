---
document:
  title: "Printed text of char_mr_adams read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-nemotron-3-5-super-vl-27", version: "nemotron-3-5-super-vl-free-2026-11-01"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Mr. Adams.jpg.gif"
  pool_record: {id: "char_mr_adams", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-11-01"
---

# Mr. Adams

## Printed text (transcribed verbatim)

Reading method: native image read (305x441); badge digits re-read at 6x crop of the left badge rail; no canon correction applied.

Title: Mr. Adams
Type line: Neutral Character
Printed numbers: cost 6 (bottom-right orb); Intrigue badge 1 (blue, top-left). Diplomacy PROVEN-ABSENT (no diplomacy badge printed at 6x). Leadership PROVEN-ABSENT (no leadership badge printed at 6x). Psi PROVEN-ABSENT (no psi badge printed).
Printed traits: none printed as a separate trait line.
Rules text:
Rotate Mr. Adams to give one character you control +2 to any ability, if that character is participating in a conflict that can increase one player's influence while reducing another player's influence.

Flavour text:
Mr. Adams is looking for his dog and cat.
He has to find them,
because they're plotting to take over the galaxy,
and Babylon 5 has enough problems as it is.

## Illegible regions

None — all printed regions legible at native or 6x.

## Pool record text (current, quoted)

> id: char_mr_adams; title: Mr. Adams; type: CHARACTER; subtype: CHARACTER_NEUTRAL; rarity: UNCOMMON; faction: NEUTRAL; set: PREMIERE; imageKey: mr_adams; text: Neutral character. While in Inner Circle, opponents' Event cards targeting you cost 1 extra Influence.; diplomacy=2; intrigue=1; psi=0; leadership=1; isAmbassador=False; cost=6

## Verdict

CHANGED — rules text completely different from pool (print = rotation to give +2 to an ability in an influence-conflict; pool = Inner Circle event-cost +1 Influence); Diplomacy unprinted on the card (print shows no diplomacy badge, pool carries diplomacy=2); Leadership unprinted on the card (pool carries leadership=1); Intrigue 1 and cost 6 agree with print; pool `text` carries an ability not printed; flavour not stored in the pool record.

Differences (printed versus pool):
1. rules_text: printed "Rotate Mr. Adams to give one character you control +2 to any ability, if that character is participating in a conflict that can increase one player's influence while reducing another player's influence.", pool "Neutral character. While in Inner Circle, opponents' Event cards targeting you cost 1 extra Influence."
2. diplomacy: printed PROVEN-ABSENT, pool diplomacy=2.
3. leadership: printed PROVEN-ABSENT, pool leadership=1.

Checked and not a difference:
- title ("Mr. Adams") agrees.
- cost 6 (bottom-right orb) agrees with pool cost=6.
- Intrigue 1 agrees with pool intrigue=1.
- Psi PROVEN-ABSENT agrees with pool psi=0.

## Proposed corrected record

```json
{
  "id": "char_mr_adams",
  "title": "Mr. Adams",
  "type": "CHARACTER",
  "subtype": "CHARACTER_NEUTRAL",
  "rarity": "UNCOMMON",
  "faction": "NEUTRAL",
  "set": "PREMIERE",
  "imageKey": "mr_adams",
  "text": "Rotate Mr. Adams to give one character you control +2 to any ability, if that character is participating in a conflict that can increase one player's influence while reducing another player's influence.",
  "flavour": "Mr. Adams is looking for his dog and cat.\nHe has to find them,\nbecause they're plotting to take over the galaxy,\nand Babylon 5 has enough problems as it is.",
  "traits": [],
  "diplomacy": 0,
  "intrigue": 1,
  "psi": 0,
  "leadership": 0,
  "isAmbassador": false,
  "cost": 6,
  "source_of_truth": "authoritative-character-data.json",
  "source_of_truth_note": "advisory only - printed text scanned under B5-0173 v2 protocol; not authority until a separate resources row applies it"
}
```
