---
document:
  title: "Printed text of char_sandra_hiroshi read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-nemotron-3-5-super-vl-27", version: "nemotron-3-5-super-vl-free-2026-11-01"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Sandra Hiroshi.jpg.gif"
  pool_record: {id: "char_sandra_hiroshi", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-11-01"
---

# Sandra Hiroshi

## Printed text (transcribed verbatim)

Reading method: native image read (305x441); badge digits re-read at 6x crop of the left badge rail; bottom-right cost orb at native scale; no canon correction applied.

Title: Sandra Hiroshi
Type line: Human Character
Printed numbers: cost 5 (bottom-right orb); Leadership badge 3 (red, top-left). Diplomacy PROVEN-ABSENT (no diplomacy badge printed at 6x). Intrigue PROVEN-ABSENT (no intrigue badge printed at 6x). Psi PROVEN-ABSENT (no psi badge printed).
Printed traits: none printed as a separate trait line.
Rules text:
Events played by you that target Sandra Hiroshi are played at -3 influence cost (minimum cost 0).

Flavour text:
Captain Sandra Hiroshi is the commanding officer of the Omega-Class warship E.A.S. Churchill.
Loyal to the Earth Alliance Constitution,
she is willing to sacrifice her life and her ship if need be.

## Illegible regions

None — all printed regions legible at native or 6x.

## Pool record text (current, quoted)

> id: char_sandra_hiroshi; title: Sandra Hiroshi; type: CHARACTER; subtype: CHARACTER_HUMAN; rarity: COMMON; faction: HUMAN; set: PREMIERE; imageKey: sandra_hiroshi; text: Human character. Supporting role only.; diplomacy=2; intrigue=2; psi=0; leadership=3; isAmbassador=False; cost=5

## Verdict

CHANGED — rules text completely different from pool (print = events targeting Sandra Hiroshi at -3 influence cost; pool = "Human character. Supporting role only." placeholder); Diplomacy unprinted on the card (pool carries diplomacy=2); Intrigue unprinted on the card (pool carries intrigue=2); L3 and cost 5 agree with print; Psi PROVEN-ABSENT agrees with pool psi=0; pool `text` carries an ability not printed; flavour not stored in the pool record.

Differences (printed versus pool):
1. rules_text: printed "Events played by you that target Sandra Hiroshi are played at -3 influence cost (minimum cost 0).", pool "Human character. Supporting role only."
2. diplomacy: printed PROVEN-ABSENT, pool diplomacy=2.
3. intrigue: printed PROVEN-ABSENT, pool intrigue=2.

Checked and not a difference:
- title ("Sandra Hiroshi") agrees.
- cost 5 (bottom-right orb) agrees with pool cost=5.
- Leadership 3 agrees with pool leadership=3.
- Psi PROVEN-ABSENT agrees with pool psi=0.

## Proposed corrected record

```json
{
  "id": "char_sandra_hiroshi",
  "title": "Sandra Hiroshi",
  "type": "CHARACTER",
  "subtype": "CHARACTER_HUMAN",
  "rarity": "COMMON",
  "faction": "HUMAN",
  "set": "PREMIERE",
  "imageKey": "sandra_hiroshi",
  "text": "Events played by you that target Sandra Hiroshi are played at -3 influence cost (minimum cost 0).",
  "flavour": "Captain Sandra Hiroshi is the commanding officer of the Omega-Class warship E.A.S. Churchill.\nLoyal to the Earth Alliance Constitution,\nshe is willing to sacrifice her life and her ship if need be.",
  "traits": [],
  "diplomacy": 0,
  "intrigue": 0,
  "psi": 0,
  "leadership": 3,
  "isAmbassador": false,
  "cost": 5,
  "source_of_truth": "authoritative-character-data.json",
  "source_of_truth_note": "advisory only - printed text scanned under B5-0173 v2 protocol; not authority until a separate resources row applies it"
}
```
