---
document:
  title: "Printed text of enh_isolated read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Isolated.jpg.gif"
  pool_record: {id: "enh_isolated", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-25"
---

# Isolated

## Printed text (transcribed verbatim)

Reading method: read directly from the scan at native resolution; the rules text box is legible at 1x.

Title: Isolated
Type line: Character Enhancement
Printed numbers: cost 1 (bottom-right circle)
Printed traits: none printed as a separate trait line
Rules text:

Rotate your ambassador and select a target character.
Call a Babylon 5 vote.
If the vote passes, Babylon 5 gains +1 influence
and the target character loses Intrigue equal to
half of Babylon 5's influence, rounded up,
to a minimum ability of 1.

Flavour text:

As Londo Mollari achieves his objective — the conquest of Nam —
he realizes he has paid a terrible price.
He is revived by his former friends on Babylon 5,
nor can he trust any of his fellow Centauri.

## Illegible regions

None.

## Pool record text (current, quoted)

--- enh_isolated [premiere] type=ENHANCEMENT cost=1 ---
  text: Attach to an opponent's Character. That character is removed from their Inner Circle and placed in Supporting Role. The character cannot be moved back to Inner Circle while this Enhancement is in play.
  structured: diplomacyBonus=0; intrigueBonus=0; psiBonus=0; militaryBonus=0; leadershipBonus=0

## Verdict

CHANGED - printed text and pool text are entirely different cards sharing only title/type/cost.

Differences (printed versus pool):

1. rules text: printed "Rotate your ambassador and select a target character. Call a Babylon 5 vote. If the vote passes, Babylon 5 gains +1 influence and the target character loses Intrigue equal to half of Babylon 5's influence, rounded up, to a minimum ability of 1.", pool "Attach to an opponent's Character. That character is removed from their Inner Circle and placed in Supporting Role. The character cannot be moved back to Inner Circle while this Enhancement is in play."
2. behaviour: printed card calls a Babylon 5 vote and adjusts Intrigue; pool card attaches and removes a character from Inner Circle to Supporting Role. Entirely different mechanics.

Checked and not a difference:
- cost: printed 1, pool cost=1. Agrees.
- type line: printed "Character Enhancement", pool type=ENHANCEMENT subtype Character Enhancement. Agrees.
- title: printed "Isolated", pool id enh_isolated / title Isolated. Agrees.

## Proposed corrected record

```json
{
  "id": "enh_isolated",
  "title": "Isolated",
  "type": "ENHANCEMENT",
  "subtype": "Character Enhancement",
  "cost": 1,
  "text": "Rotate your ambassador and select a target character. Call a Babylon 5 vote. If the vote passes, Babylon 5 gains +1 influence and the target character loses Intrigue equal to half of Babylon 5's influence, rounded up, to a minimum ability of 1.",
  "flavour": "As Londo Mollari achieves his objective — the conquest of Nam — he realizes he has paid a terrible price. He is revived by his former friends on Babylon 5, nor can he trust any of his fellow Centauri.",
  "traits": [],
  "diplomacyBonus": 0,
  "intrigueBonus": 0,
  "psiBonus": 0,
  "militaryBonus": 0,
  "leadershipBonus": 0
}
```
