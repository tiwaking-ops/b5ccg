---
document:
  title: "Printed text of aftermath_personal_involvement read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Personal Involvement.jpg.gif"
  pool_record: {id: "aftermath_personal_involvement", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Personal Involvement

## Printed text (transcribed verbatim)

Reading method: native image read of the scan at 305x441; all print legible at native resolution, no cropping or upscaling needed.

Title: Personal Involvement
Type line: Lost Aftermath
Printed numbers: none (no digits printed on the card)
Printed traits: none printed (no traits line on the card)
Rules text:
Discard a neutralized participant Inner Circle character. Cannot target an ambassador. (Discard this aftermath after play.)

Flavour text:
The command officers of Babylon 5 are constantly faced with difficult choices. Whatever decision they make, they will have to accept the consequences of their actions.

## Illegible regions

None. All print legible.

## Pool record text (current, quoted)

> text: Play after losing any conflict. Draw 1 card.
> structured: triggerCondition=LOST

## Verdict

CHANGED - the printed text differs completely from the pool text: printed discards a neutralized participant Inner Circle character (cannot target ambassador); pool simply makes the player draw 1 card after losing any conflict.

Differences (printed versus pool):

1. title: printed "Personal Involvement", pool (not carried in text, type=AFTERMATH). Agrees.
2. type line: printed "Lost Aftermath", pool type=AFTERMATH (triggerCondition=LOST). PARTIAL: aligns but printed is more specific.
3. text: printed "Discard a neutralized participant Inner Circle character. Cannot target an ambassador. (Discard this aftermath after play.)", pool "Play after losing any conflict. Draw 1 card." DIFFERS.
4. cost: printed cost= (none stated), pool cost= (blank). Agrees.

Checked and not a difference: title, cost.

## Proposed corrected record

```json
{
  "id": "aftermath_personal_involvement",
  "title": "Personal Involvement",
  "type": "AFTERMATH",
  "cost": null,
  "text": "Discard a neutralized participant Inner Circle character. Cannot target an ambassador. (Discard this aftermath after play.)",
  "triggerCondition": "LOST",
  "traits": []
}
```
