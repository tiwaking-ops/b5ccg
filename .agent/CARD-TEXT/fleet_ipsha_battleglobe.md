---
document:
  title: "Printed text of fleet_ipsha_battleglobe read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL)", version: "nemotron-3.5-super-vl-free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Ipsha Battleglobe.jpg.gif"
  pool_record: {id: "fleet_ipsha_battleglobe", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-25"
---

# Ipsha Battleglobe

## Printed text (transcribed verbatim)

Reading method: read natively at full resolution; no cropping or upscaling needed - all print is legible.

Title: Ipsha Battleglobe
Type line: Non-Aligned Fleet
Printed numbers: cost=2; military=4
Printed traits: (none visible)
Rules text:
Any player may sponsor this fleet.
Apply 2 influence when you rotate Ipsha Battleglobe.
The first player each turn to apply 2 influence to the Ipsha Battleglobe takes control of the fleet.
A player may apply this cost even if he already controls the fleet.

Flavour text:
During the Dilgar Invasion of 2230, the Non-Aligned worlds were forced to band together for mutual protection.
It was a lesson quickly forgotten once the Dilgar were defeated.

## Illegible regions

(none - all print legible)

## Pool record text (current, quoted)

--- fleet_ipsha_battleglobe  [premiere]  type=FLEET  cost=2 ---
  text: Ipsha warships. May be played by any faction. May participate in both Military and Diplomacy conflicts.
  structured: military=4; fleetClass=IPSHA

## Verdict

CHANGED - printed rules text differs substantially from the pool record text; military and cost match.

Differences (printed versus pool):

1. rules text: printed "Any player may sponsor this fleet. Apply 2 influence when you rotate Ipsha Battleglobe. The first player each turn to apply 2 influence to the Ipsha Battleglobe takes control of the fleet. A player may apply this cost even if he already controls the fleet.", pool "Ipsha warships. May be played by any faction. May participate in both Military and Diplomacy conflicts."

Checked and not a difference:

- title: printed "Ipsha Battleglobe" agrees with pool id fleet_ipsha_battleglobe.
- type: printed "Non-Aligned Fleet" type line agrees with pool type=FLEET (fleetClass=IPSHA in pool matches Non-Aligned).
- cost: printed 2 agrees with pool cost=2.
- military: printed 4 agrees with pool military=4.
- traits: printed has no visible traits; pool has no traits field - agree.

## Proposed corrected record

```json
{
  "id": "fleet_ipsha_battleglobe",
  "file": "b5ccg/resources/cards/premiere.json",
  "title": "Ipsha Battleglobe",
  "type": "FLEET",
  "cost": 2,
  "military": 4,
  "text": "Any player may sponsor this fleet. Apply 2 influence when you rotate Ipsha Battleglobe. The first player each turn to apply 2 influence to the Ipsha Battleglobe takes control of the fleet. A player may apply this cost even if he already controls the fleet.",
  "fleetClass": "IPSHA",
  "flavour": "During the Dilgar Invasion of 2230, the Non-Aligned worlds were forced to band together for mutual protection. It was a lesson quickly forgotten once the Dilgar were defeated."
}
```
