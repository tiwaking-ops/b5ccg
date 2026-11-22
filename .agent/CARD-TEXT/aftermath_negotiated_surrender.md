---
document:
  title: "Printed text of aftermath_negotiated_surrender read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Negotiated Surrender.jpg.gif"
  pool_record: {id: "aftermath_negotiated_surrender", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Negotiated Surrender

## Printed text (transcribed verbatim)

Reading method: native image read of the scan at 305x441; all print legible at native resolution, no cropping or upscaling needed.

Title: Negotiated Surrender
Type line: Military Participant Aftermath
Printed numbers: 4 (reduce tension to), 2 (lose 2 influence / gain 2 influence)
Printed traits: none printed (no traits line on the card)
Rules text:
Target both parties in a war conflict. Reduce both parties' tension toward each other to 4 and end the war. The loser of the conflict loses 2 influence, the winner gains 2 influence. If either participant has more influence than Babylon 5, he may negate this card. (Discard this aftermath after play.)

Flavour text:
The loss of one battle does not mean the war is over. The war ends only when one side is finally willing to surrender. Unless that happens, there is always still the chance for victory.

## Illegible regions

None. All print legible.

## Pool record text (current, quoted)

> text: Play after a Military conflict. The loser may keep one fleet from being rotated. Gain 1 Influence.
> structured: triggerCondition=MILITARY_PARTICIPANT

## Verdict

CHANGED - the printed text differs completely from the pool text: printed targets both parties in a war conflict, reduces tension to 4, ends the war, loser loses 2 influence and winner gains 2 influence, with a negate clause tied to Babylon 5's influence; pool simply lets the loser keep one fleet from being rotated and grants 1 Influence.

Differences (printed versus pool):

1. title: printed "Negotiated Surrender", pool (not carried in text, type=AFTERMATH). Agrees.
2. type line: printed "Military Participant Aftermath", pool type=AFTERMATH (triggerCondition=MILITARY_PARTICIPANT). PARTIAL: aligns but printed is more specific.
3. text: printed "Target both parties in a war conflict. Reduce both parties' tension toward each other to 4 and end the war. The loser of the conflict loses 2 influence, the winner gains 2 influence. If either participant has more influence than Babylon 5, he may negate this card. (Discard this aftermath after play.)", pool "Play after a Military conflict. The loser may keep one fleet from being rotated. Gain 1 Influence." DIFFERS.
4. cost: printed cost= (none stated), pool cost= (blank). Agrees.

Checked and not a difference: title, cost.

## Proposed corrected record

```json
{
  "id": "aftermath_negotiated_surrender",
  "title": "Negotiated Surrender",
  "type": "AFTERMATH",
  "cost": null,
  "text": "Target both parties in a war conflict. Reduce both parties' tension toward each other to 4 and end the war. The loser of the conflict loses 2 influence, the winner gains 2 influence. If either participant has more influence than Babylon 5, he may negate this card. (Discard this aftermath after play.)",
  "triggerCondition": "MILITARY_PARTICIPANT",
  "traits": []
}
```
