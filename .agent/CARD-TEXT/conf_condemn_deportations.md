---
document:
  title: "Printed text of conf_condemn_deportations read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Comdemn Deportations.jpg.gif"
  pool_record: {id: "conf_condemn_deportations", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Condemn Deportations

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Condemn Deportations
Type line: Diplomacy Conflict
Printed numbers: 1 (tension increase), 5 (tension threshold), 1 influence lost per faction
Printed traits: none printed as traits
Rules text:
Target another race.
If this conflict is successful, the tensions of all
races toward the target race increase by 1.
If any race was already at 5 tension toward
the target race when this tension increase occurred,
each faction of the target race loses 1 influence.

Flavour text:
Extremist groups on Earth oppose what they see
as growing alien influence on Earth culture.
One of these groups, the Homeguard,
was absorbed into the Night Watch,
an arm of the Ministry of Peace.

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "Target another race. If this conflict is successful, the tensions of all races toward the target race increase by 1. If any race was already at 5 tension toward the target race when this tension increase occurred, each faction of the target race loses 1 influence.", pool empty.
2. flavour: printed flavour text present; pool empty.

Checked and not a difference:

- title: printed "Condemn Deportations", pool id conf_condemn_deportations — agrees.
- type: printed "Diplomacy Conflict"; pool type CONFLICT — agrees.

## Proposed corrected record

```json
{
  "id": "conf_condemn_deportations",
  "title": "Condemn Deportations",
  "type": "CONFLICT",
  "cost": null,
  "text": "Target another race. If this conflict is successful, the tensions of all races toward the target race increase by 1. If any race was already at 5 tension toward the target race when this tension increase occurred, each faction of the target race loses 1 influence.",
  "flavour": "Extremist groups on Earth oppose what they see as growing alien influence on Earth culture. One of these groups, the Homeguard, was absorbed into the Night Watch, an arm of the Ministry of Peace.",
  "structured": {},
  "traits": [],
  "printedNumbers": ["1", "5", "1"]
}
```
