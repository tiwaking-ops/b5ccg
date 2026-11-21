---
document:
  title: "Printed text of aftermath_no_escape read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\No Escape.jpg.gif"
  pool_record: {id: "aftermath_no_escape", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# No Escape

## Printed text (transcribed verbatim)

Reading method: native image read of the scan at 305x441; all print legible at native resolution, no cropping or upscaling needed.

Title: No Escape
Type line: Military Participant Aftermath
Printed numbers: none (half is relative, not a digit printed)
Printed traits: none printed (no traits line on the card)
Rules text:
Discard one participant fleet that received at least half its printed military ability in damage during the turn. (Discard this aftermath after play.)

Flavour text:
It is very dangerous to enter hyperspace with a damaged jump drive. If a jump point collapses, it will destroy any ships trying to use it.

## Illegible regions

None. All print legible.

## Pool record text (current, quoted)

> text: Play after a Military conflict. The loser may not withdraw any fleets; all committed fleets are rotated.
> structured: triggerCondition=MILITARY_PARTICIPANT

## Verdict

CHANGED - the printed text differs completely from the pool text: printed discards a participant fleet that took damage; pool prevents withdrawal and rotates all committed fleets.

Differences (printed versus pool):

1. title: printed "No Escape", pool (not carried in text, type=AFTERMATH). Agrees.
2. type line: printed "Military Participant Aftermath", pool type=AFTERMATH (triggerCondition=MILITARY_PARTICIPANT). PARTIAL: aligns but printed is more specific.
3. text: printed "Discard one participant fleet that received at least half its printed military ability in damage during the turn. (Discard this aftermath after play.)", pool "Play after a Military conflict. The loser may not withdraw any fleets; all committed fleets are rotated." DIFFERS.
4. cost: printed cost= (none stated), pool cost= (blank). Agrees.

Checked and not a difference: title, cost.

## Proposed corrected record

```json
{
  "id": "aftermath_no_escape",
  "title": "No Escape",
  "type": "AFTERMATH",
  "cost": null,
  "text": "Discard one participant fleet that received at least half its printed military ability in damage during the turn. (Discard this aftermath after play.)",
  "triggerCondition": "MILITARY_PARTICIPANT",
  "traits": []
}
```
