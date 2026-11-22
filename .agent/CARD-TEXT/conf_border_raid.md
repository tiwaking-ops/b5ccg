---
document:
  title: "Printed text of conf_border_raid read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "hermes-beam-03", version: "reflection-beam-1.0-501b-a23b-free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Border Raid.jpg.gif"
  pool_record: {id: "conf_border_raid", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-23"
---

# Border Raid

## Printed text (transcribed verbatim)

Reading method: native vision read of the full scan.

Title: Border Raid
Type line: Military Conflict
Printed numbers: 1, 5, +1, 1
Printed traits: Military Conflict

Rules text:
Target another faction. Only the following cards can participate in this conflict: One fleet from you and your target, and leaders for those fleets.
If this conflict is uncontested, the target loses 1 influence.
If you win by 5 or more, gain +1 influence.
Tensions between your two races increase by 1.

Flavour text:
Many worlds on the border between the Centauri Republic and the Narn Regime have changed hands over the last century. Both star powers claim the right to these planets.

## Illegible regions

- none

## Pool record text (current, quoted)

> Military conflict. Winner gains 2 Influence and may rotate one opposing Location card.

## Verdict

CHANGED - printed text differs from pool on every substantive field.

Differences (printed versus pool):
1. type line: printed "Military Conflict", pool "Military conflict conflict" (pool record describes a different conflict type/content).
2. rules text: printed "Target another faction. Only the following cards can participate in this conflict: One fleet from you and your target, and leaders for those fleets. If this conflict is uncontested, the target loses 1 influence. If you win by 5 or more, gain +1 influence. Tensions between your two races increase by 1.", pool "Military conflict. Winner gains 2 Influence and may rotate one opposing Location card.".

Checked and not a difference: title (Border Raid) agrees.

## Proposed corrected record

```json
{"id":"conf_border_raid","type":"MILITARY CONFLICT","text":"Target another faction. Only the following cards can participate in this conflict: One fleet from you and your target, and leaders for those fleets. If this conflict is uncontested, the target loses 1 influence. If you win by 5 or more, gain +1 influence. Tensions between your two races increase by 1."}
```
