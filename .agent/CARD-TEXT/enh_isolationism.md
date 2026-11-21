---
document:
  title: "Printed text of enh_isolationism read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Isolationism.jpg.gif"
  pool_record: {id: "enh_isolationism", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-25"
---

# Isolationism

## Printed text (transcribed verbatim)

Reading method: read directly from the scan at native resolution; the rules text box is legible at 1x.

Title: Isolationism
Type line: Faction Enhancement
Printed numbers: cost 1 (bottom-right circle)
Printed traits: none printed as a separate trait line
Rules text:

Target your faction.
When players not of your race sponsor characters
of your race, the cost for the character increases
by an amount equal to your tension toward their race.
Apply influence equal to your lowest tension during
the draw round, or discard this enhancement.

Flavour text:

Expansion into the unknown always
fragments a segment of the population.
There are those who would withdraw within their borders,
turn their backs on the galaxy,
and forget the problems of others.

## Illegible regions

None.

## Pool record text (current, quoted)

--- enh_isolationism [premiere] type=ENHANCEMENT cost=1 ---
  text: Faction Enhancement. Your characters cannot be targeted by Psi conflicts. Your Psi conflicts gain -1.
  structured: diplomacyBonus=0; intrigueBonus=0; psiBonus=0; militaryBonus=0; leadershipBonus=0

## Verdict

CHANGED - printed text and pool text are entirely different cards sharing only title/type/cost.

Differences (printed versus pool):

1. rules text: printed "Target your faction. When players not of your race sponsor characters of your race, the cost for the character increases by an amount equal to your tension toward their race. Apply influence equal to your lowest tension during the draw round, or discard this enhancement.", pool "Faction Enhancement. Your characters cannot be targeted by Psi conflicts. Your Psi conflicts gain -1."
2. behaviour: printed card raises sponsor costs for non-race characters and applies influence from lowest tension; pool card protects against Psi conflicts and penalizes Psi conflicts. Entirely different mechanics.

Checked and not a difference:
- cost: printed 1, pool cost=1. Agrees.
- type line: printed "Faction Enhancement", pool type=ENHANCEMENT subtype Faction Enhancement. Agrees.
- title: printed "Isolationism", pool id enh_isolationism / title Isolationism. Agrees.

## Proposed corrected record

```json
{
  "id": "enh_isolationism",
  "title": "Isolationism",
  "type": "ENHANCEMENT",
  "subtype": "Faction Enhancement",
  "cost": 1,
  "text": "Target your faction. When players not of your race sponsor characters of your race, the cost for the character increases by an amount equal to your tension toward their race. Apply influence equal to your lowest tension during the draw round, or discard this enhancement.",
  "flavour": "Expansion into the unknown always fragments a segment of the population. There are those who would withdraw within their borders, turn their backs on the galaxy, and forget the problems of others.",
  "traits": [],
  "diplomacyBonus": 0,
  "intrigueBonus": 0,
  "psiBonus": 0,
  "militaryBonus": 0,
  "leadershipBonus": 0
}
```
