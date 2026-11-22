---
document:
  title: "Printed text of enh_energy_mines read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Energy Mines.jpg.gif"
  pool_record: {id: "enh_energy_mines", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-25"
---

# Energy Mines

## Printed text (transcribed verbatim)

Reading method: read directly from the scan at native resolution; the rules text box is legible at 1x.

Title: Energy Mines
Type line: Narn Fleet Enhancement
Printed numbers: cost 6 (bottom-right circle)
Printed traits: none printed as a separate trait line
Rules text:

All fleets attacking or being attacked
by the target fleet suffer 1 point of
damage before the attack is resolved.

Flavour text:

The Narn use custom-designed energy mines
at long range to initiate most fleet engagements.
Though not often lethal in and of themselves,
they are a useful method of "scouring up" an enemy fleet.

## Illegible regions

None.

## Pool record text (current, quoted)

--- enh_energy_mines [premiere] type=ENHANCEMENT cost=6 ---
  text: Narn Fleet only. That fleet gains +2 Military. Opponents' fleets that attack this fleet take 1 extra damage.
  structured: diplomacyBonus=0; intrigueBonus=0; psiBonus=0; militaryBonus=2; leadershipBonus=0

## Verdict

CHANGED - printed text and pool text differ on rules text and structured fields; cost matches (6), type line agrees (both are fleet enhancements of the Narn faction).

Differences (printed versus pool):

1. rules text: printed "All fleets attacking or being attacked by the target fleet suffer 1 point of damage before the attack is resolved.", pool "Narn Fleet only. That fleet gains +2 Military. Opponents' fleets that attack this fleet take 1 extra damage." The printed card inflicts damage on ALL fleets attacking or attacked-by the target (a symmetric condition), whereas the pool text restricts the grant to "Narn Fleet only" and frames the damage as retaliation on attackers only.
2. structured fields: pool carries militaryBonus=2; printed card has no military bonus field printed on its face (the printed text does not grant +2 Military to the target fleet at all).

Checked and not a difference:
- cost: printed 6, pool cost=6. Agrees.
- type line: printed "Narn Fleet Enhancement", pool type=ENHANCEMENT. Agrees.
- title: printed "Energy Mines", pool id enh_energy_mines / title Energy Mines. Agrees.

## Proposed corrected record

```json
{
  "id": "enh_energy_mines",
  "title": "Energy Mines",
  "type": "ENHANCEMENT",
  "subtype": "Narn Fleet Enhancement",
  "cost": 6,
  "text": "All fleets attacking or being attacked by the target fleet suffer 1 point of damage before the attack is resolved.",
  "flavour": "The Narn use custom-designed energy mines at long range to initiate most fleet engagements. Though not often lethal in and of themselves, they are a useful method of \"scouring up\" an enemy fleet.",
  "traits": [],
  "diplomacyBonus": 0,
  "intrigueBonus": 0,
  "psiBonus": 0,
  "militaryBonus": 0,
  "leadershipBonus": 0
}
```
