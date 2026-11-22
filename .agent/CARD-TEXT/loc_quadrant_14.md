---
document:
  title: "Printed text of loc_quadrant_14 read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-hermes-ornith-1-5-01", version: "ornith-1.5-122b-free-2026-10-23"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Quadrant 14.jpg.gif"
  pool_record: {id: "loc_quadrant_14", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-23"
---

# Quadrant 14

## Printed text (transcribed verbatim)

Reading method: native vision read (ornith-1.5-122b:free session; see .agent/VISION.md). Full-image read. This scan is the DELUXE printing (tool maps loc_quadrant_14 to de_loc_quadrant_14). Bottom-right cost icon = 6 (= pool `cost`); the "M15" circle at the art's lower-left is the set marker, not a cost.

Title: Quadrant 14
Type line: Narn Location
Printed numbers: bottom-right cost icon 6; rules-text bonus "by 2 (to a minimum cost of 0)".
Printed traits: none printed as a separate qualifier line.
Rules text:
> Location's Military may only be used to oppose conflicts targeting this location.
> Rotate Quadrant 14 as an action to add a construction token to this card. Each time you sponsor a fleet, remove all construction tokens from Quadrant 14. Each token removed reduces the cost for you to sponsor that fleet by 2 (to a minimum cost of 0).

Flavour text:
> The Narn have built a colony on a planet in Quadrant 14, near the Centauri border. The colony is home to 250,000 Nams. Should the Centauri move against the Narn, Quadrant 14 is a likely target.

(Printed typo: "250,000 Nams" — transcribed as printed; presumably "Narns".)

## Illegible regions

- None.

## Pool record text (current, quoted)

> loc_quadrant_14 [premiere] type=LOCATION cost=6
> text: Narn border territory. Provides 1 Influence per round. Narn Military conflicts here gain +2.
> structured: influencePerRound=1

> de_loc_quadrant_14 [deluxe] type=LOCATION subtype=LOCATION_NARN faction=NARN rarity=FIXED cost=6
> text: Narn border territory. Provides 1 Influence per round. Narn Military conflicts here gain +2. (Deluxe text change: bonus also applies when Narn defends this territory.)
> structured: influencePerRound=1

This scan is the Deluxe printing. The deluxe pool record adds an unverified "(Deluxe text change: bonus also applies when Narn defends this territory.)" claim, a pool annotation, not printed text. Even with it, the printed card (construction-token fleet-sponsor-cost reducer) does not match either pool record, so the CHANGED verdict holds against both.

## Verdict

CHANGED - the printed card is a construction-token fleet-sponsor-cost engine; the pool invents a passive "Provides 1 Influence per round" and a "+2 Military" bonus that are not the printed text.

Differences (printed versus pool):

1. rules text: printed "Location's Military may only be used to oppose conflicts targeting this location. Rotate Quadrant 14 as an action to add a construction token to this card. Each time you sponsor a fleet, remove all construction tokens from Quadrant 14. Each token removed reduces the cost for you to sponsor that fleet by 2 (to a minimum cost of 0)." vs pool "Narn border territory. Provides 1 Influence per round. Narn Military conflicts here gain +2."
2. influencePerRound (structured): pool `influencePerRound=1` is unsupported — no passive per-round influence is printed.
3. bonus: pool "Narn Military conflicts here gain +2" vs printed construction-token mechanic that reduces fleet sponsor cost by 2 per token — different value, different mechanic, different target.
4. traits: pool has no traits field.

Checked and not a difference: title ("Quadrant 14") agrees; type category (LOCATION) agrees; cost — printed icon 6 equals pool `cost` 6.

## Proposed corrected record

```json
{
  "id": "loc_quadrant_14",
  "title": "Quadrant 14",
  "type": "LOCATION",
  "faction": "narn",
  "subtype": "Border Territory",
  "cost": 6,
  "traits": [],
  "text": "Location's Military may only be used to oppose conflicts targeting this location. Rotate Quadrant 14 as an action to add a construction token to this card. Each time you sponsor a fleet, remove all construction tokens from Quadrant 14. Each token removed reduces the cost for you to sponsor that fleet by 2 (to a minimum cost of 0).",
  "flavour": "The Narn have built a colony on a planet in Quadrant 14, near the Centauri border. The colony is home to 250,000 Narns. Should the Centauri move against the Narn, Quadrant 14 is a likely target.",
  "influencePerRound": null,
  "note": "Printed ability is a construction-token fleet-sponsor-cost reducer; the pool's influencePerRound=1 and '+2 Military' are fabrications."
}
```

The proposed record is a proposal. The rewrite row decides what is applied, and it is a separate claim on `resources`.
