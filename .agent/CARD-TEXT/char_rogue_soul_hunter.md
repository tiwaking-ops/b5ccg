---
document:
  title: "Printed text of char_rogue_soul_hunter read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-nemotron-3-5-super-vl-27", version: "nemotron-3-5-super-vl-free-2026-11-01"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Rogue Soul Hunter.jpg.gif"
  pool_record: {id: "char_rogue_soul_hunter", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-11-01"
---

# Rogue Soul Hunter

## Printed text (transcribed verbatim)

Reading method: native image read (305x441); badge digits re-read at 6x crop of the left badge rail; bottom-right cost orb at native scale; no canon correction applied.

Title: Rogue Soul Hunter
Type line: Neutral Character
Printed numbers: cost 9 (bottom-right orb); Intrigue badge 3 (blue, top-left). Diplomacy PROVEN-ABSENT (no diplomacy badge printed at 6x). Leadership PROVEN-ABSENT (no leadership badge printed at 6x). Psi PROVEN-ABSENT (no psi badge printed).
Printed traits: "Soul Hunter." printed as a standalone trait line between type line and rules box.
Rules text:
Soul Hunter. Cannot be sponsored by the Minbari faction.
Rotate to cause the top character in another player's discard pile to become a supporting character for you for the rest of the turn.
At the end of the turn, return him to the same discard pile.
If the character is Limited, no other copy of that character may be in play.

Flavour text:
According to their tradition, Soul Hunters need only be present when a
great leader is about to die, so the soul can be collected.
But a deranged Soul Hunter may try to cause the death,
so no opportunity will be missed.

## Illegible regions

None — all printed regions legible at native or 6x.

## Pool record text (current, quoted)

> id: char_rogue_soul_hunter; title: Rogue Soul Hunter; type: CHARACTER; subtype: CHARACTER_NEUTRAL; rarity: RARE; faction: NEUTRAL; set: PREMIERE; imageKey: rogue_soul_hunter; text: May be recruited by any faction. When the Rogue Soul Hunter participates in an Intrigue conflict and you win, take 1 card at random from the losing player's hand.; diplomacy=2; intrigue=3; psi=3; leadership=1; isAmbassador=False; cost=9

## Verdict

CHANGED — rules text completely different from pool (print = Soul Hunter discard-pile rotation effect; pool = Intrigue conflict win take card); Diplomacy unprinted on the card (pool carries diplomacy=2); Psi unprinted on the card (pool carries psi=3); Leadership unprinted on the card (pool carries leadership=1); Intrigue 3 and cost 9 agree with print; the printed trait "Soul Hunter." has no pool field; flavour not stored in the pool record.

Differences (printed versus pool):
1. rules_text: printed "Soul Hunter. Cannot be sponsored by the Minbari faction.\nRotate to cause the top character in another player's discard pile to become a supporting character for you for the rest of the turn.\nAt the end of the turn, return him to the same discard pile.\nIf the character is Limited, no other copy of that character may be in play.", pool "May be recruited by any faction. When the Rogue Soul Hunter participates in an Intrigue conflict and you win, take 1 card at random from the losing player's hand."
2. diplomacy: printed PROVEN-ABSENT, pool diplomacy=2.
3. psi: printed PROVEN-ABSENT, pool psi=3.
4. leadership: printed PROVEN-ABSENT, pool leadership=1.

Checked and not a difference:
- title ("Rogue Soul Hunter") agrees.
- cost 9 (bottom-right orb) agrees with pool cost=9.
- Intrigue 3 agrees with pool intrigue=3.

## Proposed corrected record

```json
{
  "id": "char_rogue_soul_hunter",
  "title": "Rogue Soul Hunter",
  "type": "CHARACTER",
  "subtype": "CHARACTER_NEUTRAL",
  "rarity": "RARE",
  "faction": "NEUTRAL",
  "set": "PREMIERE",
  "imageKey": "rogue_soul_hunter",
  "text": "Soul Hunter. Cannot be sponsored by the Minbari faction.\nRotate to cause the top character in another player's discard pile to become a supporting character for you for the rest of the turn.\nAt the end of the turn, return him to the same discard pile.\nIf the character is Limited, no other copy of that character may be in play.",
  "flavour": "According to their tradition, Soul Hunters need only be present when a\ngreat leader is about to die, so the soul can be collected.\nBut a deranged Soul Hunter may try to cause the death,\nso no opportunity will be missed.",
  "traits": ["Soul Hunter."],
  "diplomacy": 0,
  "intrigue": 3,
  "psi": 0,
  "leadership": 0,
  "isAmbassador": false,
  "cost": 9,
  "source_of_truth": "authoritative-character-data.json",
  "source_of_truth_note": "advisory only - printed text scanned under B5-0173 v2 protocol; not authority until a separate resources row applies it"
}
```
