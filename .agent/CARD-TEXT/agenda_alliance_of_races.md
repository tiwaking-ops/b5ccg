---
document:
  title: "Printed text of agenda_alliance_of_races read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Alliance of Races.jpg.gif"
  pool_record: {id: "agenda_alliance_of_races", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Alliance of Races

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Alliance of Races
Type line: Human Agenda
Printed numbers: 1 influence per turn, 20 influence
Printed traits: none printed as traits
Rules text:
You may transfer 1 influence
per turn to Babylon 5.
If Babylon 5 reaches 20 influence
before the Shadow War begins,
count Babylon 5's influence as power.

Flavour text:
The League of Non-Aligned Worlds represents the minor star powers.
They collectively cast one vote when
the Babylon 5 Advisory Council is deadlocked.
Earth has good relations with the League.

## Illegible regions

none

## Pool record text (current, quoted)

> text: Human only. Win Condition: Reach 20 Influence. Ongoing: When you support another player's Diplomacy conflict and they win, gain 2 Influence.
> structured: isMajorAgenda=False; winCondition=INFLUENCE_20

## Verdict

CHANGED - printed text does not match pool record on any field.

Differences (printed versus pool):

1. text: printed "You may transfer 1 influence per turn to Babylon 5. If Babylon 5 reaches 20 influence before the Shadow War begins, count Babylon 5's influence as power.", pool "Human only. Win Condition: Reach 20 Influence. Ongoing: When you support another player's Diplomacy conflict and they win, gain 2 Influence."
2. traits: pool carries "Human only" as a restriction; printed type line reads "Human Agenda" — equivalent restriction expressed differently.
3. structured: pool carries winCondition=INFLUENCE_20; printed text states "If Babylon 5 reaches 20 influence ... count Babylon 5's influence as power" — equivalent concept, different phrasing.

Checked and not a difference:

- title: printed "Alliance of Races", pool id agenda_alliance_of_races — agrees.

## Proposed corrected record

```json
{
  "id": "agenda_alliance_of_races",
  "title": "Alliance of Races",
  "type": "AGENDA",
  "cost": null,
  "text": "You may transfer 1 influence per turn to Babylon 5. If Babylon 5 reaches 20 influence before the Shadow War begins, count Babylon 5's influence as power.",
  "flavour": "The League of Non-Aligned Worlds represents the minor star powers. They collectively cast one vote when the Babylon 5 Advisory Council is deadlocked. Earth has good relations with the League.",
  "structured": {
    "isMajorAgenda": false,
    "winCondition": "INFLUENCE_20",
    "raceRestriction": "Human"
  },
  "traits": [],
  "printedNumbers": ["1", "20"]
}
```
