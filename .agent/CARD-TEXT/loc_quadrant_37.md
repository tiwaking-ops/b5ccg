---
document:
  title: "Printed text of loc_quadrant_37 read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-hermes-ornith-1-5-01", version: "ornith-1.5-122b-free-2026-10-23"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Quadrant 37.jpg.gif"
  pool_record: {id: "loc_quadrant_37", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-23"
---

# Quadrant 37

## Printed text (transcribed verbatim)

Reading method: native vision read (ornith-1.5-122b:free session; see .agent/VISION.md). Full-image read. This scan is the DELUXE printing (tool maps loc_quadrant_37 to de_loc_quadrant_37). Bottom-right cost icon = 10 (= pool `cost`); the "M10" circle to the left of the art is the set marker, not a cost.

Title: Quadrant 37
Type line: Narn Location
Printed numbers: bottom-right cost icon 10; rules-text figures "10 influence", "first" (deck search).
Printed traits: none printed as a separate qualifier line. (The word "limited" appears inside the rules text as a fleet-sponsorship qualifier, not as a card trait.)
Rules text:
> Location's Military may only be used to oppose conflicts targeting this location.
> Rotate and apply 10 influence. Search your deck from the top and find the first Narn fleet that could be sponsored (limited and not in play or multiple). Put it into play. Shuffle your deck. If the fleet is not neutralized by the end of the turn, place it back in your deck and reshuffle.

Flavour text:
> Quadrant 37 is the main Narn observation and patrol sector along the Nam-Centauri border.

(Printed flavour typo: "Nam-Centauri border" — transcribed as printed; presumably "Narn-Centauri".)

## Illegible regions

- None.

## Pool record text (current, quoted)

> loc_quadrant_37 [premiere] type=LOCATION cost=10
> text: Narn outer territory. Provides 1 Influence per round.
> structured: influencePerRound=1

> de_loc_quadrant_37 [deluxe] type=LOCATION subtype=LOCATION_NARN faction=NARN rarity=UNCOMMON cost=10
> text: Narn outer territory. Provides 1 Influence per round. (Deluxe text change: also gain 1 extra Influence when winning a Military conflict while controlling this.)
> structured: influencePerRound=1

This scan is the Deluxe printing. The deluxe pool record adds an unverified "(Deluxe text change: also gain 1 extra Influence when winning a Military conflict while controlling this.)" claim, a pool annotation, not printed text. Even with it, the printed card (rotate + apply 10 influence → fetch first sponsorable Narn fleet) does not match either pool record, so the CHANGED verdict holds against both.

## Verdict

CHANGED - the printed card is a rotate-and-apply-10-influence deck-search that fetches a Narn fleet; the pool invents a passive "Provides 1 Influence per round" and carries no trace of the fetch ability.

Differences (printed versus pool):

1. rules text: printed "Location's Military may only be used to oppose conflicts targeting this location. Rotate and apply 10 influence. Search your deck from the top and find the first Narn fleet that could be sponsored (limited and not in play or multiple). Put it into play. Shuffle your deck. If the fleet is not neutralized by the end of the turn, place it back in your deck and reshuffle." vs pool "Narn outer territory. Provides 1 Influence per round."
2. influencePerRound (structured): pool `influencePerRound=1` is unsupported — the printed "10 influence" is a cost/requirement of the fetch ability, not a per-round provision.
3. behaviour: the pool carries no record of the printed fleet-fetch (rotate + apply 10 influence → search for first sponsorable Narn fleet) ability at all — the pool's only text is the fabricated passive influence line.
4. traits: pool has no traits field.

Checked and not a difference: title ("Quadrant 37") agrees; type category (LOCATION) agrees; cost — printed icon 10 equals pool `cost` 10.

## Proposed corrected record

```json
{
  "id": "loc_quadrant_37",
  "title": "Quadrant 37",
  "type": "LOCATION",
  "faction": "narn",
  "subtype": "Outer Territory",
  "cost": 10,
  "traits": [],
  "text": "Location's Military may only be used to oppose conflicts targeting this location. Rotate and apply 10 influence. Search your deck from the top and find the first Narn fleet that could be sponsored (limited and not in play or multiple). Put it into play. Shuffle your deck. If the fleet is not neutralized by the end of the turn, place it back in your deck and reshuffle.",
  "flavour": "Quadrant 37 is the main Narn observation and patrol sector along the Narn-Centauri border.",
  "influencePerRound": null,
  "note": "Printed ability is rotate + apply 10 influence to fetch the first sponsorable Narn fleet; the pool's influencePerRound=1 is a fabrication and the fetch ability is absent from the pool entirely."
}
```

The proposed record is a proposal. The rewrite row decides what is applied, and it is a separate claim on `resources`.
