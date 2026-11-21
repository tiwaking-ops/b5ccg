---
document:
  title: "Printed text of loc_earth read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-hermes-ornith-1-5-01", version: "ornith-1.5-122b-free-2026-10-23"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Earth.jpg.gif"
  pool_record: {id: "loc_earth", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-23"
---

# Earth

## Printed text (transcribed verbatim)

Reading method: native vision read (ornith-1.5-122b:free session; see .agent/VISION.md). Full-image read. Bottom-right cost icon = 10 (= pool `cost`); top-left mark is the set marker, not a cost.

Title: Earth
Type line: Human Location
Printed numbers: bottom-right cost icon 10; rules-text bonus "+1 additional influence".
Printed traits: "Human Homeworld." (bold qualifier line).
Rules text:
> Human Homeworld.
> Location's Military may only be used to oppose conflicts targeting this location.
> Whenever you gain influence from a conflict, rotate this location to gain +1 additional influence.

Flavour text:
> In the 23rd Century, the Earth Alliance is a group of regional consortiums united by a global government based in Geneva. The Senate has a Babylon 5 Oversight Committee which guides policy in coordination with the President.

## Illegible regions

- None.

## Pool record text (current, quoted)

> loc_earth [premiere] type=LOCATION cost=10
> text: Human homeworld. Human only. Provides 2 Influence per round. Cannot be seized by Military conflict.
> structured: influencePerRound=2

## Verdict

CHANGED - printed card is a rotate-to-gain-+1 homeworld with a defense-only military rule; the pool invents a passive "Provides 2 Influence per round" and a "Cannot be seized" rule.

Differences (printed versus pool):

1. rules text: printed "Location's Military may only be used to oppose conflicts targeting this location. Whenever you gain influence from a conflict, rotate this location to gain +1 additional influence." vs pool "Human homeworld. Human only. Provides 2 Influence per round. Cannot be seized by Military conflict."
2. influencePerRound (structured): pool `influencePerRound=2` is unsupported — no passive per-round influence is printed; influence comes from the rotate-for-+1 ability.
3. behaviour: pool "Cannot be seized by Military conflict" (immunity) vs printed defense-only restriction on the location's own Military.
4. traits: printed carries "Human Homeworld."; pool has no traits field.

Checked and not a difference: title ("Earth") agrees; type category (LOCATION) agrees; cost — printed icon 10 equals pool `cost` 10.

## Proposed corrected record

```json
{
  "id": "loc_earth",
  "title": "Earth",
  "type": "LOCATION",
  "faction": "human",
  "subtype": "Homeworld",
  "cost": 10,
  "traits": ["Human Homeworld"],
  "text": "Location's Military may only be used to oppose conflicts targeting this location. Whenever you gain influence from a conflict, rotate this location to gain +1 additional influence.",
  "flavour": "In the 23rd Century, the Earth Alliance is a group of regional consortiums united by a global government based in Geneva. The Senate has a Babylon 5 Oversight Committee which guides policy in coordination with the President.",
  "influencePerRound": null,
  "note": "No passive per-round influence printed; influencePerRound=2 in the pool is a fabrication."
}
```

The proposed record is a proposal. The rewrite row decides what is applied, and it is a separate claim on `resources`.
