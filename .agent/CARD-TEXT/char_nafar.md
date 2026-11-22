---
document:
  title: "Printed text of char_nafar read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-nemotron-3-5-super-vl-27", version: "nemotron-3-5-super-vl-free-2026-11-01"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Na Far.jpg.gif"
  pool_record: {id: "char_nafar", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-11-01"
---

# Na'Far

## Printed text (transcribed verbatim)

Reading method: native image read (305x441); badge digits re-read at 6x crop of the left badge rail; no canon correction applied.

Title: Na'Far
Type line: Narn Character
Printed numbers: cost 8 (bottom-right orb); Diplomacy badge 5 (green, top-left); Intrigue badge 2 (blue, top-left). Leadership PROVEN-ABSENT (no leadership badge printed at 6x). Psi PROVEN-ABSENT (no psi badge printed).
Printed traits: none printed as a separate trait line.
Rules text:
While ready, you may cause any Narn character who is attacked to suffer 3 less damage.
Rotate Na'Far when this effect is used.

Flavour text:
Councilor Na'Far is assigned by the Centauri
prosecutorate ruling Nam to replace Citizen G'Kar
as the world's representative to Babylon 5.
To Na'Far, it is more important to rebuild his
world and feed the hungry than to win freedom for his people.

## Illegible regions

None — all printed regions legible at native or 6x.

## Pool record text (current, quoted)

> id: char_nafar; title: Na'Far; type: CHARACTER; subtype: CHARACTER_NARN; rarity: UNCOMMON; faction: NARN; set: PREMIERE; imageKey: nafar; text: While Na'Far is in your Inner Circle, you gain 1 extra Influence whenever you win an Intrigue conflict.; diplomacy=5; intrigue=2; psi=0; leadership=2; isAmbassador=False; cost=8

## Verdict

CHANGED — rules text completely different from pool (print = Narn-attacked-damage-reduction on use; pool = Inner Circle intrigue-win +1 Influence); leadership unprinted on the card (print shows no leadership badge, pool carries leadership=2); D5/I2/cost=8 agree with print; pool `text` carries an ability not printed; flavour not stored in the pool record.

Differences (printed versus pool):
1. rules_text: printed "While ready, you may cause any Narn character who is attacked to suffer 3 less damage. Rotate Na'Far when this effect is used.", pool "While Na'Far is in your Inner Circle, you gain 1 extra Influence whenever you win an Intrigue conflict."
2. leadership: printed PROVEN-ABSENT, pool leadership=2.

Checked and not a difference:
- title ("Na'Far") agrees.
- cost 8 (bottom-right orb) agrees with pool cost=8.
- Diplomacy 5 agrees with pool diplomacy=5.
- Intrigue 2 agrees with pool intrigue=2.
- Psi PROVEN-ABSENT agrees with pool psi=0.

## Proposed corrected record

```json
{
  "id": "char_nafar",
  "title": "Na'Far",
  "type": "CHARACTER",
  "subtype": "CHARACTER_NARN",
  "rarity": "UNCOMMON",
  "faction": "NARN",
  "set": "PREMIERE",
  "imageKey": "nafar",
  "text": "While ready, you may cause any Narn character who is attacked to suffer 3 less damage.\nRotate Na'Far when this effect is used.",
  "flavour": "Councilor Na'Far is assigned by the Centauri\nprosecutorate ruling Nam to replace Citizen G'Kar\nas the world's representative to Babylon 5.\nTo Na'Far, it is more important to rebuild his\nworld and feed the hungry than to win freedom for his people.",
  "traits": [],
  "diplomacy": 5,
  "intrigue": 2,
  "psi": 0,
  "leadership": 0,
  "isAmbassador": false,
  "cost": 8,
  "source_of_truth": "authoritative-character-data.json",
  "source_of_truth_note": "advisory only - printed text scanned under B5-0173 v2 protocol; not authority until a separate resources row applies it"
}
```
