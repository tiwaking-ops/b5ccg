---
document:
  title: "Printed text of agenda_servants_of_order read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Servants of Order.jpg.gif"
  pool_record: {id: "agenda_servants_of_order", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Servants of Order

## Printed text (transcribed verbatim)

Reading method: native image read of the scan at 305x441; all print legible at native resolution, no cropping or upscaling needed.

Title: Servants of Order
Type line: Minbari Agenda
Printed numbers: 2 (each 2 Vorlon Marks count as 1 power)
Printed traits: none printed (no traits line on the card)
Rules text:
Your ambassador gains a Vorlon Mark. Purge a Vorlon Mark to go through your deck until you find the first card requiring or picturing Vorlon Marks. Place that card in your hand, then shuffle your deck. Count each 2 Vorlon Marks you have as 1 power.

Flavour text:
"I am Grey. I stand between the candle and the star. We are Grey. We stand between the darkness and the light." — Traditional greeting spoken by members of the Grey Council.

## Illegible regions

None. All print legible.

## Pool record text (current, quoted)

> text: Minbari only. Win Condition: Have the most characters in your Inner Circle. Ongoing: At the start of each round, if you have 3 or more characters in your Inner Circle, gain 1 Influence.
> structured: isMajorAgenda=False; winCondition=MOST_INNER_CIRCLE

## Verdict

CHANGED - the printed text is a Vorlon-Mark agenda while the pool text describes an Inner Circle win condition; the printed card has no Inner Circle reference at all.

Differences (printed versus pool):

1. title: printed "Servants of Order", pool (not carried in text, type=AGENDA). Agrees.
2. type line: printed "Minbari Agenda", pool type=AGENDA (pool text carries "Minbari only" but no separate restriction field). PARTIAL: the printed type line expresses the Minbari restriction as part of the type line; the pool expresses it inside text.
3. text: printed "Your ambassador gains a Vorlon Mark. Purge a Vorlon Mark to go through your deck until you find the first card requiring or picturing Vorlon Marks. Place that card in your hand, then shuffle your deck. Count each 2 Vorlon Marks you have as 1 power.", pool "Minbari only. Win Condition: Have the most characters in your Inner Circle. Ongoing: At the start of each round, if you have 3 or more characters in your Inner Circle, gain 1 Influence." DIFFERS.
4. winCondition: printed has no win condition (no "Win Condition:" line), pool winCondition=MOST_INNER_CIRCLE. DIFFERS.
5. isMajorAgenda: printed card is just "Minbari Agenda" (not "Major Agenda"), pool isMajorAgenda=False. Agrees (both false), though the printed card's restriction is a Minbari-only restriction, not captured in a structured field.
6. cost: printed cost= (none stated), pool cost= (blank). Agrees.

Checked and not a difference: none substantive.

## Proposed corrected record

```json
{
  "id": "agenda_servants_of_order",
  "title": "Servants of Order",
  "type": "AGENDA",
  "cost": null,
  "text": "Your ambassador gains a Vorlon Mark. Purge a Vorlon Mark to go through your deck until you find the first card requiring or picturing Vorlon Marks. Place that card in your hand, then shuffle your deck. Count each 2 Vorlon Marks you have as 1 power.",
  "isMajorAgenda": false,
  "winCondition": null,
  "traits": [],
  "restriction": "Minbari only"
}
```
