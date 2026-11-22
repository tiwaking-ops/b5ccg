---
document:
  title: "Printed text of agenda_the_hope_of_peace read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\The Hope of Peace.jpg.gif"
  pool_record: {id: "agenda_the_hope_of_peace", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# The Hope of Peace

## Printed text (transcribed verbatim)

Reading method: native image read of the scan at 305x441; all print legible at native resolution, no cropping or upscaling needed.

Title: The Hope of Peace
Type line: Agenda
Printed numbers: +1 (Diplomacy), 4 (every 4 points of Babylon 5's influence as 1 power)
Printed traits: none printed (no traits line on the card)
Rules text:
Each character you control gains +1 Diplomacy. Count every 4 points of Babylon 5's influence as 1 power.

Flavour text:
Command and Control (C&C), also known as the Observation Dome, is the operations center for Babylon 5. It is located at the forward end of the station, providing a full view of docking ships.

## Illegible regions

None. All print legible.

## Pool record text (current, quoted)

> text: Win Condition: Reach 20 Influence. Ongoing: Gain 1 Influence at the end of any round in which no conflict was lost by you.
> structured: isMajorAgenda=False; winCondition=INFLUENCE_20

## Verdict

CHANGED - the printed text is a Diplomacy-granting, influence-to-power conversion agenda; the pool asserts an INFLUENCE_20 win condition and a round-end influence trigger that do not appear on the card at all.

Differences (printed versus pool):

1. title: printed "The Hope of Peace", pool (not carried in text, type=AGENDA). Agrees.
2. type line: printed "Agenda", pool type=AGENDA. Agrees.
3. text: printed "Each character you control gains +1 Diplomacy. Count every 4 points of Babylon 5's influence as 1 power.", pool "Win Condition: Reach 20 Influence. Ongoing: Gain 1 Influence at the end of any round in which no conflict was lost by you." DIFFERS.
4. winCondition: printed has no win condition, pool winCondition=INFLUENCE_20. DIFFERS.
5. isMajorAgenda: printed card is just "Agenda", pool isMajorAgenda=False. Agrees.
6. cost: printed cost= (none stated), pool cost= (blank). Agrees.

Checked and not a difference: title, type line, isMajorAgenda, cost.

## Proposed corrected record

```json
{
  "id": "agenda_the_hope_of_peace",
  "title": "The Hope of Peace",
  "type": "AGENDA",
  "cost": null,
  "text": "Each character you control gains +1 Diplomacy. Count every 4 points of Babylon 5's influence as 1 power.",
  "isMajorAgenda": false,
  "winCondition": null,
  "traits": []
}
```
