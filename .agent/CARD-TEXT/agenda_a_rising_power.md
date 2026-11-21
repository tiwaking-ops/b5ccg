---
document:
  title: "Printed text of agenda_a_rising_power read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\A Rising Power.jpg.gif"
  pool_record: {id: "agenda_a_rising_power", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# A Rising Power

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: A Rising Power
Type line: Agenda
Printed numbers: +5 support, +1 power, Count each 10 Diplomacy
Printed traits: none printed as traits
Rules text:
Rotate this agenda to provide
+5 support to any Diplomacy conflict
that will give you influence.
Count each 10 Diplomacy you have from
ready characters you control as +1 power.

Flavour text:
As Londo's star ascends thanks to the tact support of the Shadows,
he attracts the attention of those who wish
to exploit him for their own political purposes.
Lord Refa desires the Centauri throne, and will use anyone to obtain it.

## Illegible regions

none

## Pool record text (current, quoted)

> text: Win Condition: Reach 20 Influence. Ongoing: Gain 1 additional Influence whenever you win a Diplomacy conflict.
> structured: isMajorAgenda=False; winCondition=INFLUENCE_20

## Verdict

CHANGED - printed text does not match pool record on any field.

Differences (printed versus pool):

1. text: printed "Rotate this agenda to provide +5 support to any Diplomacy conflict that will give you influence. Count each 10 Diplomacy you have from ready characters you control as +1 power.", pool "Win Condition: Reach 20 Influence. Ongoing: Gain 1 additional Influence whenever you win a Diplomacy conflict."
2. structured fields: printed card is not explicitly flagged "Major Agenda" and carries no winCondition=INFLUENCE_20 statement; pool carries winCondition=INFLUENCE_20 and isMajorAgenda=False.
3. traits: pool has no traits field; printed card prints no trait line either.

Checked and not a difference:

- title: printed "A Rising Power", pool id agenda_a_rising_power / title "A Rising Power" — agrees.

## Proposed corrected record

```json
{
  "id": "agenda_a_rising_power",
  "title": "A Rising Power",
  "type": "AGENDA",
  "cost": null,
  "text": "Rotate this agenda to provide +5 support to any Diplomacy conflict that will give you influence. Count each 10 Diplomacy you have from ready characters you control as +1 power.",
  "flavour": "As Londo's star ascends thanks to the tact support of the Shadows, he attracts the attention of those who wish to exploit him for their own political purposes. Lord Refa desires the Centauri throne, and will use anyone to obtain it.",
  "structured": {
    "isMajorAgenda": false,
    "winCondition": "none_printed"
  },
  "traits": [],
  "printedNumbers": ["+5", "+1", "10"]
}
```
