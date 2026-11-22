---
document:
  title: "Printed text of aftermath_crisis_of_self read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Crisis of Self.jpg.gif"
  pool_record: {id: "aftermath_crisis_of_self", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Crisis of Self

## Printed text (transcribed verbatim)

Reading method: native image read of the scan at 305x441; all print legible at native resolution, no cropping or upscaling needed.

Title: Crisis of Self
Type line: Lost Aftermath
Printed numbers: 2 (twice the character's influence cost)
Printed traits: none printed (no traits line on the card)
Rules text:
Cannot target an ambassador. Rotate target participant character if he is ready. Owner must apply twice the character's influence cost to ready him. Discard this aftermath when this cost is applied.

Flavour text:
Even the steadiest of leaders may sometimes have a crisis of self. Foundationalists believe that they must go on "walkabout", an Earth Aboriginal custom. A person must keep walking until he meets himself, then must sit down and have a talk.

## Illegible regions

None. All print legible.

## Pool record text (current, quoted)

> text: Play on an opponent after they lose a conflict. That opponent must discard 2 cards.
> structured: triggerCondition=LOST

## Verdict

CHANGED - the printed text (Cannot target an ambassador. Rotate target participant character if ready. Owner applies twice influence cost to ready. Discard when cost applied) differs completely from the pool text (Play on an opponent after they lose a conflict. That opponent must discard 2 cards.). Related timing but different mechanics.

Differences (printed versus pool):

1. title: printed "Crisis of Self", pool (not carried in text, type=AFTERMATH). Agrees.
2. type line: printed "Lost Aftermath", pool type=AFTERMATH (triggerCondition=LOST). PARTIAL: aligns but printed is more specific.
3. text: printed "Cannot target an ambassador. Rotate target participant character if he is ready. Owner must apply twice the character's influence cost to ready him. Discard this aftermath when this cost is applied.", pool "Play on an opponent after they lose a conflict. That opponent must discard 2 cards." DIFFERS.
4. cost: printed cost= (none stated), pool cost= (blank). Agrees.

Checked and not a difference: title, cost.

## Proposed corrected record

```json
{
  "id": "aftermath_crisis_of_self",
  "title": "Crisis of Self",
  "type": "AFTERMATH",
  "cost": null,
  "text": "Cannot target an ambassador. Rotate target participant character if he is ready. Owner must apply twice the character's influence cost to ready him. Discard this aftermath when this cost is applied.",
  "triggerCondition": "LOST",
  "traits": []
}
```
