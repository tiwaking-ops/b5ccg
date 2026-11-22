---
document:
  title: "Printed text of enh_draft read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Draft.jpg.gif"
  pool_record: {id: "enh_draft", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-25"
---

# Draft

## Printed text (transcribed verbatim)

Reading method: read directly from the scan at native resolution; the rules text box is legible at 1x.

Title: Draft
Type line: Faction Enhancement
Printed numbers: cost 1 (bottom-right circle)
Printed traits: none printed as a separate trait line
Rules text:

If the target player is at war,
his cost to sponsor fleets and any
characters with Leadership of 2 or higher
is reduced by 1.

Flavour text:

Infantry men and women usually enter the
service voluntarily, accepting the risks in
exchange for the learning experience.
Some choose the military as a career.
During times of war, some governments may
enact a compulsory draft to supplement their
military numbers.

## Illegible regions

None.

## Pool record text (current, quoted)

--- enh_draft [premiere] type=ENHANCEMENT cost=1 ---
  text: Faction Enhancement. Once per round, you may bring one fleet from your draw pile into play for 1 Influence.
  structured: diplomacyBonus=0; intrigueBonus=0; psiBonus=0; militaryBonus=0; leadershipBonus=0

## Verdict

CHANGED - printed text and pool text are entirely different cards; cost matches (1) and type line matches (Faction Enhancement), but every behaviour field differs.

Differences (printed versus pool):

1. rules text: printed "If the target player is at war, his cost to sponsor fleets and any characters with Leadership of 2 or higher is reduced by 1.", pool "Faction Enhancement. Once per round, you may bring one fleet from your draw pile into play for 1 Influence."
2. structured fields: printed carries no structured bonus fields on the card face; pool carries diplomacyBonus=0; intrigueBonus=0; psiBonus=0; militaryBonus=0; leadershipBonus=0. The printed card grants no bonus fields at all (no military/influence/etc. bonus printed), while the pool's structured bonus block is all zeros but exists as a field block.

Checked and not a difference:
- cost: printed 1, pool cost=1. Agrees.
- type line: printed "Faction Enhancement", pool type=ENHANCEMENT subtype Faction Enhancement. Agrees.
- title: printed "Draft", pool id enh_draft / title Draft. Agrees.

## Proposed corrected record

```json
{
  "id": "enh_draft",
  "title": "Draft",
  "type": "ENHANCEMENT",
  "subtype": "Faction Enhancement",
  "cost": 1,
  "text": "If the target player is at war, his cost to sponsor fleets and any characters with Leadership of 2 or higher is reduced by 1.",
  "flavour": "Infantry men and women usually enter the service voluntarily, accepting the risks in exchange for the learning experience. Some choose the military as a career. During times of war, some governments may enact a compulsory draft to supplement their military numbers.",
  "traits": [],
  "diplomacyBonus": 0,
  "intrigueBonus": 0,
  "psiBonus": 0,
  "militaryBonus": 0,
  "leadershipBonus": 0
}
```
