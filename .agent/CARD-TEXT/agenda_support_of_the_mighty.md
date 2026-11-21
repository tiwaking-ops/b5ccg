---
document:
  title: "Printed text of agenda_support_of_the_mighty read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Support of the Mighty.jpg.gif"
  pool_record: {id: "agenda_support_of_the_mighty", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Support of the Mighty

## Printed text (transcribed verbatim)

Reading method: native image read of the scan at 305x441; all print legible at native resolution, no cropping or upscaling needed.

Title: Support of the Mighty
Type line: Agenda
Printed numbers: 6 (ability threshold for both clauses), 2 (cost reduced by), 1 (power per ready character)
Printed traits: none printed (no traits line on the card)
Rules text:
Your cost to sponsor any character with an ability of 6 or higher is reduced by 2. Count each of your ready characters with an ability of 6 or more as 1 power.

Flavour text:
The support of a great nation's leader is critically important to success. It means that goals and objectives might be achieved without bloodshed; or, if war breaks out, that victory is more likely.

## Illegible regions

None. All print legible.

## Pool record text (current, quoted)

> text: Win Condition: Reach 20 Influence. Ongoing: When you support another player's conflict, gain 1 Influence if that player wins.
> structured: isMajorAgenda=False; winCondition=INFLUENCE_20

## Verdict

CHANGED - the printed text is a character-sponsorship cost reduction and power-counting agenda; the pool asserts an INFLUENCE_20 win condition and a conflict-support influence trigger that do not appear on the card at all.

Differences (printed versus pool):

1. title: printed "Support of the Mighty", pool (not carried in text, type=AGENDA). Agrees.
2. type line: printed "Agenda", pool type=AGENDA. Agrees.
3. text: printed "Your cost to sponsor any character with an ability of 6 or higher is reduced by 2. Count each of your ready characters with an ability of 6 or more as 1 power.", pool "Win Condition: Reach 20 Influence. Ongoing: When you support another player's conflict, gain 1 Influence if that player wins." DIFFERS.
4. winCondition: printed has no win condition, pool winCondition=INFLUENCE_20. DIFFERS.
5. isMajorAgenda: printed card is just "Agenda", pool isMajorAgenda=False. Agrees.
6. cost: printed cost= (none stated), pool cost= (blank). Agrees.

Checked and not a difference: title, type line, isMajorAgenda, cost.

## Proposed corrected record

```json
{
  "id": "agenda_support_of_the_mighty",
  "title": "Support of the Mighty",
  "type": "AGENDA",
  "cost": null,
  "text": "Your cost to sponsor any character with an ability of 6 or higher is reduced by 2. Count each of your ready characters with an ability of 6 or more as 1 power.",
  "isMajorAgenda": false,
  "winCondition": null,
  "traits": []
}
```
