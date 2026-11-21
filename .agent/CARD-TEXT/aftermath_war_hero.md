---
document:
  title: "Printed text of aftermath_war_hero read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "Nemotron 3.5 Super VL 120B A12B", version: "nvidia/nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\War Hero.jpg.gif (30,932 bytes)"
  pool_record: {id: "aftermath_war_hero", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-11-05"
---

# War Hero

## Printed text (transcribed verbatim)

Reading method: native-resolution read of the full scan; the type line, rules text and flavour block were each legible without cropping or upscaling. The digit "2" in "+2 Diplomacy and +2 Leadership" was read directly at native resolution.

Title: War Hero
Type line: Won Military Aftermath
Printed numbers: +2 Diplomacy, +2 Leadership (ability ratings)
Printed traits: none printed
Rules text:
Target an ambassador after his faction captures a location.
The ambassador gains +2 Diplomacy and +2 Leadership.

Flavour text:
Although ideological differences may drive nations into war, career military officers share the common fate of following orders without question, even at the risk of death. A great military leader is often respected by all sides, even by an old enemy.

## Illegible regions

None.

## Pool record text (current, quoted)

id: aftermath_war_hero [premiere] type=AFTERMATH cost=
text: Play after winning a Military conflict. One of your characters gains +2 Leadership permanently.
structured: triggerCondition=WON_MILITARY

## Verdict

CHANGED - printed text, target, effects and structured fields differ from the pool record.

Differences (printed versus pool):

1. text: printed "Target an ambassador after his faction captures a location. The ambassador gains +2 Diplomacy and +2 Leadership." vs pool "Play after winning a Military conflict. One of your characters gains +2 Leadership permanently."
2. target: printed targets "an ambassador"; pool targets "one of your characters".
3. effect stats: printed grants +2 Diplomacy AND +2 Leadership to the ambassador; pool grants +2 Leadership only (permanently) to one character.
4. trigger/condition framing: printed conditions on "after his faction captures a location"; pool states triggerCondition=WON_MILITARY ("winning a Military conflict"). "Captures a location" vs "winning a Military conflict" is a behavioural difference.

Checked and not a difference:

- title: printed "War Hero" agrees with the pool id/title.
- type line: printed "Won Military Aftermath" agrees with pool type=AFTERMATH.
- cost: none printed on the card; pool cost is empty (none). Agrees.

## Proposed corrected record

```json
{
  "id": "aftermath_war_hero",
  "title": "War Hero",
  "type": "AFTERMATH",
  "cost": null,
  "text": "Target an ambassador after his faction captures a location. The ambassador gains +2 Diplomacy and +2 Leadership.",
  "triggerCondition": "WON_MILITARY",
  "traits": [],
  "note": "Pool text 'Play after winning a Military conflict. One of your characters gains +2 Leadership permanently.' does not match print; print targets an ambassador, grants +2 Diplomacy and +2 Leadership, and conditions on faction capturing a location. Pool triggerCondition WON_MILITARY references military conflicts but differs on winning vs location-capture and on the effect itself."
}
```
