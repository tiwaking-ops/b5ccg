---
document:
  title: "Printed text of event_news_of_galactic_import read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\News of Galactic Import.jpg.gif"
  pool_record: {id: "event_news_of_galactic_import", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# News of Galactic Import

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: News of Galactic Import
Type line: Event
Printed numbers: 1 (in bottom-right corner circle)
Printed traits: none printed as traits
Rules text:
No conflicts may be played next turn.
News of Galactic Import
cannot be played next turn.

Flavour text:
Stunning news may bring a pause to the ebb and flow of daily events.
People stop to reflect on how this will affect their lives.
Truly tragic news may create time for people
to think little more thoroughly about
the consequences of their actions.

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "No conflicts may be played next turn. News of Galactic Import cannot be played next turn.", pool empty.
2. flavour: printed flavour text present; pool empty.
3. structured: pool empty; printed card has cost "1" in corner circle.

Checked and not a difference:

- title: printed "News of Galactic Import", pool id event_news_of_galactic_import — agrees.
- type: printed "Event"; pool type EVENT — agrees.

## Proposed corrected record

```json
{
  "id": "event_news_of_galactic_import",
  "title": "News of Galactic Import",
  "type": "EVENT",
  "cost": 1,
  "text": "No conflicts may be played next turn. News of Galactic Import cannot be played next turn.",
  "flavour": "Stunning news may bring a pause to the ebb and flow of daily events. People stop to reflect on how this will affect their lives. Truly tragic news may create time for people to think little more thoroughly about the consequences of their actions.",
  "structured": {},
  "traits": [],
  "printedNumbers": ["1"]
}
```
