---
document:
  title: "Printed text of enh_forced_commitment read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Forced Commitment.jpg.gif"
  pool_record: {id: "enh_forced_commitment", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-25"
---

# Forced Commitment

## Printed text (transcribed verbatim)

Reading method: read directly from the scan at native resolution; the rules text box is legible at 1x.

Title: Forced Commitment
Type line: Faction Enhancement
Printed numbers: cost 1 (bottom-right circle); "5 influence" mentioned in rules text; "at least two fleets" threshold in rules text
Printed traits: none printed as a separate trait line
Rules text:

Target yourself.
Any war conflict initiated against you
must be supported by at least two fleets
or the initiator automatically loses the conflict.
Apply 5 influence during the draw round,
or discard this enhancement.

Flavour text:

It is tactically wise to hold some forces in reserve,
in case an initial attack or defensive force
suffers unexpected setbacks.

## Illegible regions

None.

## Pool record text (current, quoted)

--- enh_forced_commitment [premiere] type=ENHANCEMENT cost=1 ---
  text: Faction Enhancement. Once per round, you may force one opponent to commit their ambassador to a conflict you initiate.
  structured: diplomacyBonus=0; intrigueBonus=0; psiBonus=0; militaryBonus=0; leadershipBonus=0

## Verdict

CHANGED - printed text and pool text differ; cost matches (1), type line matches (Faction Enhancement), behaviour differs.

Differences (printed versus pool):

1. rules text: printed text targets yourself and requires war conflicts against you to be supported by at least two fleets or the initiator loses, plus apply 5 influence during the draw round or discard; pool text forces one opponent to commit their ambassador to a conflict you initiate.
2. behaviour: printed card is defensive (protects you when attacked); pool card is offensive (forces an opponent to commit ambassador). These are opposite polarity effects.

Checked and not a difference:
- cost: printed 1, pool cost=1. Agrees.
- type line: printed "Faction Enhancement", pool type=ENHANCEMENT subtype Faction Enhancement. Agrees.
- title: printed "Forced Commitment", pool id enh_forced_commitment / title Forced Commitment. Agrees.

## Proposed corrected record

```json
{
  "id": "enh_forced_commitment",
  "title": "Forced Commitment",
  "type": "ENHANCEMENT",
  "subtype": "Faction Enhancement",
  "cost": 1,
  "text": "Target yourself. Any war conflict initiated against you must be supported by at least two fleets or the initiator automatically loses the conflict. Apply 5 influence during the draw round, or discard this enhancement.",
  "flavour": "It is tactically wise to hold some forces in reserve, in case an initial attack or defensive force suffers unexpected setbacks.",
  "traits": [],
  "diplomacyBonus": 0,
  "intrigueBonus": 0,
  "psiBonus": 0,
  "militaryBonus": 0,
  "leadershipBonus": 0
}
```
