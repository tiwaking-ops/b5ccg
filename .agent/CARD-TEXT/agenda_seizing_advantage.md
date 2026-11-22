---
document:
  title: "Printed text of agenda_seizing_advantage read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Seizing Advantage.jpg.gif"
  pool_record: {id: "agenda_seizing_advantage", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Seizing Advantage

## Printed text (transcribed verbatim)

Reading method: native image read of the scan at 305x441; all print legible at native resolution, no cropping or upscaling needed.

Title: Seizing Advantage
Type line: Agenda
Printed numbers: 5 (influence cost to play), 1 (power, permanent faction bonus), Doom Mark (a mark, not a number)
Printed traits: none printed (no traits line on the card)
Rules text:
Pay 5 influence (in addition to other conflict requirements) to play a conflict card from another player's discard pile (as if it were from your hand). Each time your faction neutralizes a character with an attack and the character is discarded that same turn, your neutralizing character gains a Doom Mark and your faction (permanently) gains +1 power.

Flavour text:
Shrewd politicians may incite trouble for someone else simply because it puts them in a more advantageous position to achieve their own goals.

## Illegible regions

None. All print legible.

## Pool record text (current, quoted)

> text: Major Agenda. Win Condition: Reach 20 Influence. Ongoing: When any player is eliminated from a conflict, gain 1 Influence.
> structured: isMajorAgenda=True; winCondition=INFLUENCE_20

## Verdict

CHANGED - the printed text bears no resemblance to the pool text; the card prints no win condition at all where the pool asserts INFLUENCE_20.

Differences (printed versus pool):

1. title: printed "Seizing Advantage", pool (not carried in text, type=AGENDA). Agrees.
2. type line: printed "Agenda", pool type=AGENDA. Agrees.
3. text: printed "Pay 5 influence (in addition to other conflict requirements) to play a conflict card from another player's discard pile (as if it were from your hand). Each time your faction neutralizes a character with an attack and the character is discarded that same turn, your neutralizing character gains a Doom Mark and your faction (permanently) gains +1 power.", pool "Major Agenda. Win Condition: Reach 20 Influence. Ongoing: When any player is eliminated from a conflict, gain 1 Influence." DIFFERS.
4. winCondition: printed has no win condition (no "Win Condition:" line appears anywhere on the card), pool winCondition=INFLUENCE_20. DIFFERS.
5. isMajorAgenda: printed card carries no "Major Agenda" designation (it is just "Agenda"), pool isMajorAgenda=True. DIFFERS.
6. cost: printed "Pay 5 influence", pool cost= (blank in tool output). DIFFERS.

Checked and not a difference: none beyond title/type.

## Proposed corrected record

```json
{
  "id": "agenda_seizing_advantage",
  "title": "Seizing Advantage",
  "type": "AGENDA",
  "cost": 5,
  "text": "Pay 5 influence (in addition to other conflict requirements) to play a conflict card from another player's discard pile (as if it were from your hand). Each time your faction neutralizes a character with an attack and the character is discarded that same turn, your neutralizing character gains a Doom Mark and your faction (permanently) gains +1 power.",
  "isMajorAgenda": false,
  "winCondition": null,
  "traits": []
}
```
