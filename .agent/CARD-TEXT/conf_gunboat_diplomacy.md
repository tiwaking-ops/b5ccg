---
document:
  title: "Printed text of conf_gunboat_diplomacy read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Gunboat Diplomacy.jpg.gif"
  pool_record: {id: "conf_gunboat_diplomacy", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Gunboat Diplomacy

## Printed text (transcribed verbatim)

Reading method: native image read of the scan at 305x441; all print legible at native resolution, no cropping or upscaling needed.

Title: Gunboat Diplomacy
Type line: Military Conflict
Printed numbers: 1 (lose 1 influence), 5-9 (win by 5-9), +1 (gain +1 influence), 10 (win by 10 or more), +2 (gain +2 influence), 1 (B5 loses 1 influence), 1 (tensions grow by 1)
Printed traits: none printed (no traits line on the card)
Rules text:
Target another race. If successful, players of that race lose 1 influence, and you gain +1 influence if you win by 5-9, or +2 influence if you win by 10 or more. If unsuccessful, exchange recipients of these effects. If one or more fleet attacks occur, Babylon 5 loses 1 influence and all players' tensions grow by 1 toward the race of the fleet that first attacked.

Flavour text:
Thanks to the tact support of the Shadows, the Centauri war machine is numerically superior to its enemies. Although Centauri and Narn technology is roughly comparable, Nam forces are being attrited because of the Shadows.

## Illegible regions

None. All print legible.

## Pool record text (current, quoted)

> text: Target another race. If successful, players of that race lose 1 influence, and you gain +1 influence if you win by 5-9, or +2 influence if you win by 10 or more. If unsuccessful, exchange recipients of these effects. If one or more fleet attacks occur, Babylon 5 loses 1 influence and all players' tensions grow by 1 toward the race of the fleet that first attacked.
> structured: conflictType=MILITARY; influenceReward=2; participation=@{players=INITIATOR_TARGET; requiresTarget=True; cardTypes=System.Object[]; perPlayerQuota=; leadersIncluded=True}

## Verdict

MATCH - the printed rules text matches the pool text verbatim; title, type line, and cost agree.

Differences (printed versus pool):

None. The printed text agrees with the pool text on every field.

Checked and not a difference:

1. title: printed "Gunboat Diplomacy", pool (not carried in text, type=CONFLICT). Agrees.
2. type line: printed "Military Conflict", pool conflictType=MILITARY. Agrees.
3. text: printed "Target another race. If successful, players of that race lose 1 influence, and you gain +1 influence if you win by 5-9, or +2 influence if you win by 10 or more. If unsuccessful, exchange recipients of these effects. If one or more fleet attacks occur, Babylon 5 loses 1 influence and all players' tensions grow by 1 toward the race of the fleet that first attacked.", pool identical. Agrees.
4. cost: printed cost= (none stated), pool cost= (blank). Agrees.

## Proposed corrected record

```json
{
  "id": "conf_gunboat_diplomacy",
  "title": "Gunboat Diplomacy",
  "type": "CONFLICT",
  "cost": null,
  "text": "Target another race. If successful, players of that race lose 1 influence, and you gain +1 influence if you win by 5-9, or +2 influence if you win by 10 or more. If unsuccessful, exchange recipients of these effects. If one or more fleet attacks occur, Babylon 5 loses 1 influence and all players' tensions grow by 1 toward the race of the fleet that first attacked.",
  "conflictType": "MILITARY",
  "influenceReward": 2,
  "participation": {
    "players": "INITIATOR_TARGET",
    "requiresTarget": true,
    "cardTypes": [],
    "perPlayerQuota": null,
    "leadersIncluded": true
  },
  "traits": []
}
```
