---
document:
  title: "Printed text of aftermath_approval_of_the_grey read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Approval of the Grey.jpg.gif"
  pool_record: {id: "aftermath_approval_of_the_grey", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Approval of the Grey

## Printed text (transcribed verbatim)

Reading method: native image read of the scan at 305x441; all print legible at native resolution, no cropping or upscaling needed.

Title: Approval of the Grey
Type line: Minbari Won Aftermath
Printed numbers: none (no digits printed on the card)
Printed traits: none printed (no traits line on the card)
Rules text:
Target one of your supporting characters who is a Grey Council Member. Promote that character to the Inner Circle.

Flavour text:
The Grey Council, in keeping with tradition set 1,000 years ago by Valen, has nine members — three from the religious caste, three from the warrior caste, and three from the worker caste. Great deliberation goes into each Council decision.

## Illegible regions

None. All print legible.

## Pool record text (current, quoted)

> text: Minbari only. Play after winning any conflict. Gain 1 Influence and heal one face-down character.
> structured: triggerCondition=WON

## Verdict

CHANGED - the printed text (target a supporting character who is a Grey Council Member; promote to Inner Circle) bears no resemblance to the pool text (Minbari only; play after winning any conflict; gain 1 Influence; heal one face-down character). Unrelated mechanics.

Differences (printed versus pool):

1. title: printed "Approval of the Grey", pool (not carried in text, type=AFTERMATH). Agrees.
2. type line: printed "Minbari Won Aftermath", pool type=AFTERMATH (triggerCondition=WON). PARTIAL: pool triggerCondition=WON aligns with printed "Minbari Won Aftermath" but printed is more specific.
3. text: printed "Target one of your supporting characters who is a Grey Council Member. Promote that character to the Inner Circle.", pool "Minbari only. Play after winning any conflict. Gain 1 Influence and heal one face-down character." DIFFERS.
4. cost: printed cost= (none stated), pool cost= (blank). Agrees.

Checked and not a difference: title, cost.

## Proposed corrected record

```json
{
  "id": "aftermath_approval_of_the_grey",
  "title": "Approval of the Grey",
  "type": "AFTERMATH",
  "cost": null,
  "text": "Target one of your supporting characters who is a Grey Council Member. Promote that character to the Inner Circle.",
  "triggerCondition": "WON",
  "traits": []
}
```
