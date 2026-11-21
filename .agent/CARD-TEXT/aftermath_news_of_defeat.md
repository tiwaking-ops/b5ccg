---
document:
  title: "Printed text of aftermath_news_of_defeat read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\News of Defeat.jpg.gif"
  pool_record: {id: "aftermath_news_of_defeat", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# News of Defeat

## Printed text (transcribed verbatim)

Reading method: native image read of the scan at 305x441; all print legible at native resolution, no cropping or upscaling needed.

Title: News of Defeat
Type line: Military Participant Aftermath
Printed numbers: 1 (lose 1 point from an ability)
Printed traits: none printed (no traits line on the card)
Rules text:
Target a player who lost a fleet in the conflict. His ambassador loses 1 point from an ability of your choice.

Flavour text:
An ambassador's strength on the Babylon 5 Advisory Council is directly related to his race's military might. The news of defeat in battle means that threats of retaliation may not be taken seriously.

## Illegible regions

None. All print legible.

## Pool record text (current, quoted)

> text: Play after a Military conflict. The loser must discard 1 card.
> structured: triggerCondition=MILITARY_PARTICIPANT

## Verdict

CHANGED - the printed text differs completely from the pool text: printed targets a player who lost a fleet and reduces an ambassador ability by 1 point; pool simply makes the loser discard 1 card.

Differences (printed versus pool):

1. title: printed "News of Defeat", pool (not carried in text, type=AFTERMATH). Agrees.
2. type line: printed "Military Participant Aftermath", pool type=AFTERMATH (triggerCondition=MILITARY_PARTICIPANT). PARTIAL: aligns but printed is more specific.
3. text: printed "Target a player who lost a fleet in the conflict. His ambassador loses 1 point from an ability of your choice.", pool "Play after a Military conflict. The loser must discard 1 card." DIFFERS.
4. cost: printed cost= (none stated), pool cost= (blank). Agrees.

Checked and not a difference: title, cost.

## Proposed corrected record

```json
{
  "id": "aftermath_news_of_defeat",
  "title": "News of Defeat",
  "type": "AFTERMATH",
  "cost": null,
  "text": "Target a player who lost a fleet in the conflict. His ambassador loses 1 point from an ability of your choice.",
  "triggerCondition": "MILITARY_PARTICIPANT",
  "traits": []
}
```
