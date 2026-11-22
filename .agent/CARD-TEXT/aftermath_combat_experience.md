---
document:
  title: "Printed text of aftermath_combat_experience read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Combat Experience.jpg.gif"
  pool_record: {id: "aftermath_combat_experience", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Combat Experience

## Printed text (transcribed verbatim)

Reading method: native image read of the scan at 305x441; all print legible at native resolution, no cropping or upscaling needed.

Title: Combat Experience
Type line: Military Participant Aftermath
Printed numbers: 1 (+1 Leadership)
Printed traits: none printed (no traits line on the card)
Rules text:
Participant character gains +1 Leadership.

Flavour text:
Combat pilots and soldiers can practice in simulators, but nothing equals the experience of actual combat.

## Illegible regions

None. All print legible.

## Pool record text (current, quoted)

> text: Play after participating in a Military conflict. Draw 1 card.
> structured: triggerCondition=MILITARY_PARTICIPANT

## Verdict

CHANGED - the printed text (Participant character gains +1 Leadership) differs from the pool text (Play after participating in a Military conflict. Draw 1 card.). Related domain but different effects.

Differences (printed versus pool):

1. title: printed "Combat Experience", pool (not carried in text, type=AFTERMATH). Agrees.
2. type line: printed "Military Participant Aftermath", pool type=AFTERMATH (triggerCondition=MILITARY_PARTICIPANT). PARTIAL: aligns but printed is more specific.
3. text: printed "Participant character gains +1 Leadership.", pool "Play after participating in a Military conflict. Draw 1 card." DIFFERS.
4. cost: printed cost= (none stated), pool cost= (blank). Agrees.

Checked and not a difference: title, cost.

## Proposed corrected record

```json
{
  "id": "aftermath_combat_experience",
  "title": "Combat Experience",
  "type": "AFTERMATH",
  "cost": null,
  "text": "Participant character gains +1 Leadership.",
  "triggerCondition": "MILITARY_PARTICIPANT",
  "traits": []
}
```
