---
document:
  title: "Printed text of event_knowledge_of_the_soul read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Knowledge of the Soul.jpg.gif"
  pool_record: {id: "event_knowledge_of_the_soul", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Knowledge of the Soul

## Printed text (transcribed verbatim)

Reading method: native image read of the scan at 305x441; all print legible at native resolution, no cropping or upscaling needed.

Title: Knowledge of the Soul
Type line: Event
Printed numbers: none (no digits printed on the card)
Printed traits: none printed (no traits line on the card)
Rules text:
Rotate a Soul Hunter you control. Target a character in another player's discard pile who is not currently in play. The character becomes your supporting character for the rest of the turn, and is then discarded (to the same discard pile).

Flavour text:
The Soul Hunters travel the galaxy collecting the souls of great thinkers, philosophers and leaders. The souls are stored for posterity in small orbs. Soul Hunters are especially feared by the Minbari, who see their presence as a portent of death.

## Illegible regions

None. All print legible.

## Pool record text (current, quoted)

> text: Play any time. Search your draw pile for any one card and add it to your hand. Shuffle your draw pile.

## Verdict

CHANGED - the printed text is a Soul Hunter rotation/discard-pile targeting effect; the pool text describes a draw-pile search effect. The two are unrelated mechanics.

Differences (printed versus pool):

1. title: printed "Knowledge of the Soul", pool (not carried in text, type=EVENT). Agrees.
2. type line: printed "Event", pool type=EVENT. Agrees.
3. text: printed "Rotate a Soul Hunter you control. Target a character in another player's discard pile who is not currently in play. The character becomes your supporting character for the rest of the turn, and is then discarded (to the same discard pile).", pool "Play any time. Search your draw pile for any one card and add it to your hand. Shuffle your draw pile." DIFFERS.
4. cost: printed cost= (none stated), pool cost= (blank). Agrees.
5. play timing: printed card states no "Play any time" timing, pool carries it. DIFFERS.

Checked and not a difference: title, type line, cost.

## Proposed corrected record

```json
{
  "id": "event_knowledge_of_the_soul",
  "title": "Knowledge of the Soul",
  "type": "EVENT",
  "cost": null,
  "text": "Rotate a Soul Hunter you control. Target a character in another player's discard pile who is not currently in play. The character becomes your supporting character for the rest of the turn, and is then discarded (to the same discard pile).",
  "traits": []
}
```
