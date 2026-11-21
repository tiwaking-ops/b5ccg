---
document:
  title: "Printed text of char_sarah read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-nemotron-3-5-super-vl-27", version: "nemotron-3-5-super-vl-free-2026-11-01"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Sarah.jpg.gif"
  pool_record: {id: "char_sarah", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-11-01"
---

# Sarah

## Printed text (transcribed verbatim)

Reading method: native image read (305x441); badge digits re-read at 6x crop of the left badge rail; bottom-right cost orb at native scale; no canon correction applied.

Title: Sarah
Type line: Human Character
Printed numbers: cost 7 (bottom-right orb); Intrigue badge 5 (blue, top-left). Diplomacy PROVEN-ABSENT (no diplomacy badge printed at 6x). Leadership PROVEN-ABSENT (no leadership badge printed at 6x). Psi PROVEN-ABSENT (no psi badge printed).
Printed traits: none printed as a separate trait line.
Rules text:
Sarah cannot attack.
The cost for the Human player to sponsor Sarah is reduced by an amount equal to Human unrest.

Flavour text:
Sarah is an undercover operative for General Hague.
She acts as a liaison with Captain Sheridan,
delivering orders to help investigate
the possible plot within EarthGov.

## Illegible regions

None — all printed regions legible at native or 6x.

## Pool record text (current, quoted)

> id: char_sarah; title: Sarah; type: CHARACTER; subtype: CHARACTER_HUMAN; rarity: UNCOMMON; faction: HUMAN; set: PREMIERE; imageKey: sarah; text: Human character. Psi Corps operative. +1 Psi to any character while in Inner Circle.; diplomacy=1; intrigue=5; psi=2; leadership=1; isAmbassador=False; cost=7

## Verdict

CHANGED — rules text completely different from pool (print = cannot attack; sponsor cost reduced by Human unrest; pool = Psi Corps operative +1 Psi); Diplomacy unprinted on the card (pool carries diplomacy=1); Psi unprinted on the card (pool carries psi=2); Leadership unprinted on the card (pool carries leadership=1); Intrigue 5 and cost 7 agree with print; pool `text` carries an ability not printed; flavour not stored in the pool record.

Differences (printed versus pool):
1. rules_text: printed "Sarah cannot attack.\nThe cost for the Human player to sponsor Sarah is reduced by an amount equal to Human unrest.", pool "Human character. Psi Corps operative. +1 Psi to any character while in Inner Circle."
2. diplomacy: printed PROVEN-ABSENT, pool diplomacy=1.
3. psi: printed PROVEN-ABSENT, pool psi=2.
4. leadership: printed PROVEN-ABSENT, pool leadership=1.

Checked and not a difference:
- title ("Sarah") agrees.
- cost 7 (bottom-right orb) agrees with pool cost=7.
- Intrigue 5 agrees with pool intrigue=5.

## Proposed corrected record

```json
{
  "id": "char_sarah",
  "title": "Sarah",
  "type": "CHARACTER",
  "subtype": "CHARACTER_HUMAN",
  "rarity": "UNCOMMON",
  "faction": "HUMAN",
  "set": "PREMIERE",
  "imageKey": "sarah",
  "text": "Sarah cannot attack.\nThe cost for the Human player to sponsor Sarah is reduced by an amount equal to Human unrest.",
  "flavour": "Sarah is an undercover operative for General Hague.\nShe acts as a liaison with Captain Sheridan,\ndelivering orders to help investigate\nthe possible plot within EarthGov.",
  "traits": [],
  "diplomacy": 0,
  "intrigue": 5,
  "psi": 0,
  "leadership": 0,
  "isAmbassador": false,
  "cost": 7,
  "source_of_truth": "authoritative-character-data.json",
  "source_of_truth_note": "advisory only - printed text scanned under B5-0173 v2 protocol; not authority until a separate resources row applies it"
}
```
