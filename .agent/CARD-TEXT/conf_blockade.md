---
document:
  title: "Printed text of conf_blockade read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "hermes-beam-03", version: "reflection-beam-1.0-501b-a23b-free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Blockade.jpg.gif"
  pool_record: {id: "conf_blockade", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-23"
---

# Blockade

## Printed text (transcribed verbatim)

Reading method: native vision read of the full scan.

Title: Blockade
Type line: Military Conflict
Printed numbers: 4, 5, 10
Printed traits: Military Conflict

Rules text:
Target one race with whom you have a tension of 4 or 5. If successful, reduce the influence rating of all factions of the target race to the level at which they began the turn (to a minimum of 10). Those factions cannot gain any more influence this turn, and this conflict is returned to your hand.

Flavour text:
Far-flung colonies may rebel for independence if they disagree with a homeworld's policies. Governments may respond with military force to ensure loyalty.

## Illegible regions

- none

## Pool record text (current, quoted)

> Military conflict. Winner gains 3 Influence. If winner has a Location in play, gain 1 additional Influence. The loser's fleets may not participate in other conflicts this round.

## Verdict

CHANGED - printed text differs from pool on every substantive field.

Differences (printed versus pool):
1. type line: printed "Military Conflict", pool "Military conflict conflict" (pool record describes a different conflict type/content).
2. rules text: printed "Target one race with whom you have a tension of 4 or 5. If successful, reduce the influence rating of all factions of the target race to the level at which they began the turn (to a minimum of 10). Those factions cannot gain any more influence this turn, and this conflict is returned to your hand.", pool "Military conflict. Winner gains 3 Influence. If winner has a Location in play, gain 1 additional Influence. The loser's fleets may not participate in other conflicts this round.".

Checked and not a difference: title (Blockade) agrees.

## Proposed corrected record

```json
{"id":"conf_blockade","type":"MILITARY CONFLICT","text":"Target one race with whom you have a tension of 4 or 5. If successful, reduce the influence rating of all factions of the target race to the level at which they began the turn (to a minimum of 10). Those factions cannot gain any more influence this turn, and this conflict is returned to your hand."}
```
