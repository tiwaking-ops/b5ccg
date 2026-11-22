---
document:
  title: "Printed text of char_morden read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-nemotron-3-5-super-vl-27", version: "nemotron-3-5-super-vl-free-2026-11-01"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Morden.jpg.gif"
  pool_record: {id: "char_morden", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-11-01"
---

# Morden

## Printed text (transcribed verbatim)

Reading method: native image read (305x441); badge digits re-read at 6x crop of the left badge rail; no canon correction applied.

Title: Morden
Type line: Neutral Character
Printed numbers: cost 8 (bottom-right orb); Diplomacy badge 2 (green, top-left); Intrigue badge 3 (blue, top-left); Leadership badge PROVEN-ABSENT (no leadership badge printed in any slot at 6x; the rail shows Diplomacy 2 and Intrigue 3 only). Psi PROVEN-ABSENT (no psi badge printed).
Printed traits: none printed as a separate trait line (the card carries Spider/Shadow-mark icons below the rules box but no trait word).
Rules text:
Requires 3 Shadow Marks to sponsor.
Morden gains +1 Intrigue for each Shadow Mark he has.
Rotate Morden to reduce the cost of any card providing or requiring Shadow Marks by the number of Shadow Marks he has (minimum cost 0).

Flavour text:
Morden was a worker aboard the Interplanetary Expeditions ship Icarus when it discovered Z'ha'dum. The crew awakened the Shadows. Those who did not agree to serve were killed.

## Illegible regions

None — all printed regions legible at native or 6x.

## Pool record text (current, quoted)

> id: char_morden; title: Morden; type: CHARACTER; subtype: CHARACTER_NEUTRAL; rarity: RARE; faction: NEUTRAL; set: PREMIERE; imageKey: morden; text: Agent of the Shadows. May be recruited by any faction. While in Inner Circle, once per round you may add 2 to any one conflict total (yours or an opponent's).; diplomacy=2; intrigue=3; psi=0; leadership=2; isAmbassador=False; cost=8

## Verdict

CHANGED — rules text completely different from pool (print = Shadow Marks sponsor/recruit mechanic; pool = Agent of Shadows conflict-total bonus); leadership unprinted on the card (print shows no leadership badge, pool carries leadership=2); D2/I3/cost=8 agree with print; pool `text` carries an ability not printed; flavour not stored in the pool record.

Differences (printed versus pool):
1. rules_text: printed "Requires 3 Shadow Marks to sponsor. Morden gains +1 Intrigue for each Shadow Mark he has. Rotate Morden to reduce the cost of any card providing or requiring Shadow Marks by the number of Shadow Marks he has (minimum cost 0).", pool "Agent of the Shadows. May be recruited by any faction. While in Inner Circle, once per round you may add 2 to any one conflict total (yours or an opponent's)."
2. leadership: printed PROVEN-ABSENT (no leadership badge), pool leadership=2.

Checked and not a difference:
- title ("Morden") agrees.
- cost 8 (bottom-right orb) agrees with pool cost=8.
- Diplomacy 2 agrees with pool diplomacy=2.
- Intrigue 3 agrees with pool intrigue=3.
- Psi PROVEN-ABSENT agrees with pool psi=0.

## Proposed corrected record

```json
{
  "id": "char_morden",
  "title": "Morden",
  "type": "CHARACTER",
  "subtype": "CHARACTER_NEUTRAL",
  "rarity": "RARE",
  "faction": "NEUTRAL",
  "set": "PREMIERE",
  "imageKey": "morden",
  "text": "Requires 3 Shadow Marks to sponsor.\nMorden gains +1 Intrigue for each Shadow Mark he has.\nRotate Morden to reduce the cost of any card providing or requiring Shadow Marks by the number of Shadow Marks he has (minimum cost 0).",
  "flavour": "Morden was a worker aboard the Interplanetary Expeditions ship Icarus when it discovered Z'ha'dum. The crew awakened the Shadows. Those who did not agree to serve were killed.",
  "traits": [],
  "diplomacy": 2,
  "intrigue": 3,
  "psi": 0,
  "leadership": 0,
  "isAmbassador": false,
  "cost": 8,
  "source_of_truth": "authoritative-character-data.json",
  "source_of_truth_note": "advisory only - printed text scanned under B5-0173 v2 protocol; not authority until a separate resources row applies it"
}
```
