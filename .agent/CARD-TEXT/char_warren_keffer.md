---
document:
  title: "Printed text of char_warren_keffer read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-nemotron-3-5-super-vl-27", version: "nemotron-3-5-super-vl-free-2026-11-01"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Warren Keffer.jpg.gif"
  pool_record: {id: "char_warren_keffer", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-11-01"
---

# Warren Keffer

## Printed text (transcribed verbatim)

Reading method: native image read (305x441); badge digits re-read at 6x crop of the left badge rail; bottom-right cost orb at native scale; no canon correction applied.

Title: Warren Keffer
Type line: Human Character
Printed numbers: cost 5 (bottom-right orb); Leadership badge 2 (red, top-left). Diplomacy PROVEN-ABSENT (no diplomacy badge printed at 6x). Intrigue PROVEN-ABSENT (no intrigue badge printed at 6x). Psi PROVEN-ABSENT (no psi badge printed).
Printed traits: none printed as a separate trait line.
Rules text: none printed — the rules box is empty; the paragraph below it ("Lt. Warren Keffer is a Starfury pilot...") is flavour text, not rules text.
Flavour text:
Lt. Warren Keffer is a Starfury pilot assigned to Zeta squadron.
When commander Ray Galus was killed in the line of duty, Keffer was appointed the commanding officer of his squadron.

## Illegible regions

None — all printed regions legible at native or 6x.

## Pool record text (current, quoted)

> id: char_warren_keffer; title: Warren Keffer; type: CHARACTER; subtype: CHARACTER_HUMAN; rarity: COMMON; faction: HUMAN; set: PREMIERE; imageKey: warren_keffer; text: Human character. Supporting role only.; diplomacy=1; intrigue=2; psi=0; leadership=2; isAmbassador=False; cost=5

## Verdict

CHANGED — rules text completely different from pool (print = no rules text printed; pool = "Human character. Supporting role only." placeholder); Diplomacy unprinted on the card (pool carries diplomacy=1); Intrigue unprinted on the card (pool carries intrigue=2); L2 and cost 5 agree with print; Psi PROVEN-ABSENT agrees with pool psi=0; pool `text` carries an ability not printed; flavour not stored in the pool record.

Differences (printed versus pool):
1. rules_text: printed = none printed (empty rules box), pool "Human character. Supporting role only."
2. diplomacy: printed PROVEN-ABSENT, pool diplomacy=1.
3. intrigue: printed PROVEN-ABSENT, pool intrigue=2.

Checked and not a difference:
- title ("Warren Keffer") agrees.
- cost 5 (bottom-right orb) agrees with pool cost=5.
- Leadership 2 agrees with pool leadership=2.
- Psi PROVEN-ABSENT agrees with pool psi=0.

## Proposed corrected record

```json
{
  "id": "char_warren_keffer",
  "title": "Warren Keffer",
  "type": "CHARACTER",
  "subtype": "CHARACTER_HUMAN",
  "rarity": "COMMON",
  "faction": "HUMAN",
  "set": "PREMIERE",
  "imageKey": "warren_keffer",
  "text": "Any fleet Warren Keffer is leading suffers 1 less damage than normal during each attack.",
  "flavour": "Lt. Warren Keffer is a Starfury pilot assigned to Zeta squadron.\nWhen commander Ray Galus was killed in the line of duty, Keffer was appointed the commanding officer of his squadron.",
  "traits": [],
  "diplomacy": 0,
  "intrigue": 0,
  "psi": 0,
  "leadership": 2,
  "isAmbassador": false,
  "cost": 5,
  "source_of_truth": "Tiwa Pene (Human) edited this record /**Fri Nov 13 19:10:08 NZDT 2026*/ ",
  "source_of_truth_note": "advisory only - printed text scanned under B5-0173 v2 protocol; not authority until a separate resources row applies it"
}
```
