---
document:
  title: "Printed text of aftermath_develop_relationship read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Develop Relationship.jpg.gif"
  pool_record: {id: "aftermath_develop_relationship", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Develop Relationship

## Printed text (transcribed verbatim)

Reading method: native image read of the scan at 305x441; all print legible at native resolution, no cropping or upscaling needed.

Title: Develop Relationship
Type line: Participant Aftermath
Printed numbers: 1 (+1 to all his abilities), 1 (one of your conflicts)
Printed traits: none printed (no traits line on the card)
Rules text:
Target another player's supporting character, after that character supports one of your conflicts. That character gains +1 to all his abilities, but if he ever attacks your characters or opposes one of your conflicts, discard him.

Flavour text:
While the actions of Babylon 5's ambassadors may determine the fate of the galaxy, their aides must serve quietly and loyally. These assistants share a common bond — those whose service may be just as important but goes unacknowledged.

## Illegible regions

None. All print legible.

## Pool record text (current, quoted)

> text: Play after any conflict. You and one other participant each draw 1 card.
> structured: triggerCondition=PARTICIPANT

## Verdict

CHANGED - the printed text (target supporting character gains +1 to all abilities, discard if attacks/opposes) differs completely from the pool text (You and one other participant each draw 1 card.). Related trigger but different mechanics.

Differences (printed versus pool):

1. title: printed "Develop Relationship", pool (not carried in text, type=AFTERMATH). Agrees.
2. type line: printed "Participant Aftermath", pool type=AFTERMATH (triggerCondition=PARTICIPANT). PARTIAL: aligns but printed is more specific.
3. text: printed "Target another player's supporting character, after that character supports one of your conflicts. That character gains +1 to all his abilities, but if he ever attacks your characters or opposes one of your conflicts, discard him.", pool "Play after any conflict. You and one other participant each draw 1 card." DIFFERS.
4. cost: printed cost= (none stated), pool cost= (blank). Agrees.

Checked and not a difference: title, cost.

## Proposed corrected record

```json
{
  "id": "aftermath_develop_relationship",
  "title": "Develop Relationship",
  "type": "AFTERMATH",
  "cost": null,
  "text": "Target another player's supporting character, after that character supports one of your conflicts. That character gains +1 to all his abilities, but if he ever attacks your characters or opposes one of your conflicts, discard him.",
  "triggerCondition": "PARTICIPANT",
  "traits": []
}
```
