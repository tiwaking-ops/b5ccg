---
document:
  title: "Printed text of aftermath_personal_sacrifice read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Personal Sacrifice.jpg.gif"
  pool_record: {id: "aftermath_personal_sacrifice", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Personal Sacrifice

## Printed text (transcribed verbatim)

Reading method: native image read of the scan at 305x441; all print legible at native resolution, no cropping or upscaling needed.

Title: Personal Sacrifice
Type line: Won Aftermath
Printed numbers: 2 (damage required drops by 2), +2 (+2 Diplomacy)
Printed traits: none printed (no traits line on the card)
Rules text:
Target your participant ambassador. The amount of damage required to neutralize your ambassador drops by 2. However, apply +2 Diplomacy when your ambassador supports a conflict (this is not an ability increase).

Flavour text:
Above all, Ambassador Delenn values life. She will sacrifice her own life if she can save the lives of others. When a life is lost which could have been saved, she feels personal grief and anguish.

## Illegible regions

None. All print legible.

## Pool record text (current, quoted)

> text: Play after winning any conflict. Gain 1 Influence.
> structured: triggerCondition=WON

## Verdict

CHANGED - the printed text differs completely from the pool text: printed reduces damage needed to neutralize the participant ambassador by 2 and grants +2 Diplomacy when supporting; pool simply grants 1 Influence after winning any conflict.

Differences (printed versus pool):

1. title: printed "Personal Sacrifice", pool (not carried in text, type=AFTERMATH). Agrees.
2. type line: printed "Won Aftermath", pool type=AFTERMATH (triggerCondition=WON). PARTIAL: aligns but printed is more specific.
3. text: printed "Target your participant ambassador. The amount of damage required to neutralize your ambassador drops by 2. However, apply +2 Diplomacy when your ambassador supports a conflict (this is not an ability increase).", pool "Play after winning any conflict. Gain 1 Influence." DIFFERS.
4. cost: printed cost= (none stated), pool cost= (blank). Agrees.

Checked and not a difference: title, cost.

## Proposed corrected record

```json
{
  "id": "aftermath_personal_sacrifice",
  "title": "Personal Sacrifice",
  "type": "AFTERMATH",
  "cost": null,
  "text": "Target your participant ambassador. The amount of damage required to neutralize your ambassador drops by 2. However, apply +2 Diplomacy when your ambassador supports a conflict (this is not an ability increase).",
  "triggerCondition": "WON",
  "traits": []
}
```
