---
document:
  title: "Printed text of event_war_by_popular_decree read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\War by Popular Decree.jpg.gif"
  pool_record: {id: "event_war_by_popular_decree", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# War by Popular Decree

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: War by Popular Decree
Type line: Event
Printed numbers: 3 unrest threshold, 5 tension threshold, 5 (in bottom-right corner circle)
Printed traits: none printed as traits
Rules text:
Target a player who has 3 or more unrest
and choose a race toward whom
the player's race has a tension of 5.
The player's race declares war
against the chosen race.

Flavour text:
It is wise to remember before starting a war
that the consequences can be great, and the costs high.

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "Target a player who has 3 or more unrest and choose a race toward whom the player's race has a tension of 5. The player's race declares war against the chosen race.", pool empty.
2. flavour: printed flavour text present; pool empty.
3. structured: pool empty; printed card has cost "5" in corner circle.

Checked and not a difference:

- title: printed "War by Popular Decree", pool id event_war_by_popular_decree — agrees.
- type: printed "Event"; pool type EVENT — agrees.

## Proposed corrected record

```json
{
  "id": "event_war_by_popular_decree",
  "title": "War by Popular Decree",
  "type": "EVENT",
  "cost": 5,
  "text": "Target a player who has 3 or more unrest and choose a race toward whom the player's race has a tension of 5. The player's race declares war against the chosen race.",
  "flavour": "It is wise to remember before starting a war that the consequences can be great, and the costs high.",
  "structured": {},
  "traits": [],
  "printedNumbers": ["3", "5", "5"]
}
```
