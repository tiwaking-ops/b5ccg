---
document:
  title: "Printed text of aftermath_battle_tested read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Battle Tested.jpg.gif"
  pool_record: {id: "aftermath_battle_tested", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Battle Tested

## Printed text (transcribed verbatim)

Reading method: native image read of the scan at 305x441; all print legible at native resolution, no cropping or upscaling needed.

Title: Battle Tested
Type line: Military Participant Aftermath
Printed numbers: 1 (Increase the target's Leadership by 1), 2 (drops by 2)
Printed traits: none printed (no traits line on the card)
Rules text:
Target a character who led a participating fleet. Increase the target's Leadership by 1. If the target's fleet supported a Lost Conflict or opposed a Won Conflict, the total damage he can sustain drops by 2.

Flavour text:
Commanding officers are torn between their sworn loyalty to their government's constitution, and following orders that may be legal or immoral. They may turn, but the consequences may be a court martial or worse.

## Illegible regions

None. All print legible.

## Pool record text (current, quoted)

> text: Play after participating in a Military conflict. One of your characters gains +1 Leadership permanently.
> structured: triggerCondition=MILITARY_PARTICIPANT

## Verdict

CHANGED - the printed text (Target a character who led a participating fleet. Increase Leadership by 1; conditional damage reduction) differs from the pool text (Play after participating in a Military conflict. One of your characters gains +1 Leadership permanently.). Related domain but different mechanics.

Differences (printed versus pool):

1. title: printed "Battle Tested", pool (not carried in text, type=AFTERMATH). Agrees.
2. type line: printed "Military Participant Aftermath", pool type=AFTERMATH (triggerCondition=MILITARY_PARTICIPANT). PARTIAL: aligns but printed is more specific.
3. text: printed "Target a character who led a participating fleet. Increase the target's Leadership by 1. If the target's fleet supported a Lost Conflict or opposed a Won Conflict, the total damage he can sustain drops by 2.", pool "Play after participating in a Military conflict. One of your characters gains +1 Leadership permanently." DIFFERS.
4. cost: printed cost= (none stated), pool cost= (blank). Agrees.

Checked and not a difference: title, cost.

## Proposed corrected record

```json
{
  "id": "aftermath_battle_tested",
  "title": "Battle Tested",
  "type": "AFTERMATH",
  "cost": null,
  "text": "Target a character who led a participating fleet. Increase the target's Leadership by 1. If the target's fleet supported a Lost Conflict or opposed a Won Conflict, the total damage he can sustain drops by 2.",
  "triggerCondition": "MILITARY_PARTICIPANT",
  "traits": []
}
```
