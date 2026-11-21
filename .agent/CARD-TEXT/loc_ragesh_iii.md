---
document:
  title: "Printed text of loc_ragesh_iii read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-hermes-solar-mini4-06", version: "upstage/solar-mini4:free"}
  source_image: "C:/temp/projects/Babylon5CCGGameDesign/investigations/card-images/Ragesh III.jpg.gif"
  pool_record: {id: "loc_ragesh_iii", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-23"
---

# Ragesh III

## Printed text (transcribed verbatim)

Reading method: Native vision read of the scan image (Ragesh III.jpg.gif); full card legible at native resolution, no cropping or upscaling required.

Title: Ragesh III
Type line: Centauri Location
Printed numbers: 6 (cost); 5,000 in flavour text
Printed traits: (none printed)

Rules text:
Location's Military may only be used to oppose conflicts targeting this location.
Rotate Ragesh III as an action to add a construction token to this card.
Each time you sponsor a card, remove all construction tokens from Ragesh III.
Each token removed reduces the cost for you to sponsor that card by 1 (to a minimum cost of 0).

Flavour text:
Ragesh III is a Centauri agricultural colony.
The world was once occupied by the Narn, but fell to the Centauri during the Republic's wave of colonial expansion over a century ago.
Today it is home to 5,000 Centauri.

## Illegible regions

(none)

## Pool record text (current, quoted)

> {
>   "id": "loc_ragesh_iii",
>   "title": "Ragesh III",
>   "type": "LOCATION",
>   "subtype": "LOCATION_CENTAURI",
>   "rarity": "FIXED",
>   "faction": "CENTAURI",
>   "set": "PREMIERE",
>   "imageKey": "ragesh_iii",
>   "text": "Centauri agricultural colony. Provides 1 Influence per round.",
>   "influencePerRound": 1,
>   "cost": 6
> }

## Verdict

CHANGED - the printed rules text is a construction-token sponsorship / rotate mechanism, not the pool's single-line "1 Influence per round" yield.

Differences (printed versus pool):

1. text: printed "Location's Military may only be used to oppose conflicts targeting this location. Rotate Ragesh III as an action to add a construction token to this card. Each time you sponsor a card, remove all construction tokens from Ragesh III. Each token removed reduces the cost for you to sponsor that card by 1 (to a minimum cost of 0).", pool "Centauri agricultural colony. Provides 1 Influence per round."
2. influencePerRound: printed (no influence yield; rules describe construction tokens/sponsorship), pool 1.
3. subtype: printed "Centauri Location" (with printed qualifier "Centauri"), pool "LOCATION_CENTAURI".

Checked and not a difference:

- title: "Ragesh III" agrees.
- cost: 6 agrees.
- faction: pool "CENTAURI"; printed type line "Centauri Location" agrees.

## Proposed corrected record

```json
{
  "id": "loc_ragesh_iii",
  "title": "Ragesh III",
  "type": "LOCATION",
  "subtype": "LOCATION_CENTAURI",
  "rarity": "FIXED",
  "faction": "CENTAURI",
  "set": "PREMIERE",
  "imageKey": "ragesh_iii",
  "text": "Centauri agricultural colony. Provides 1 Influence per round.",
  "influencePerRound": 1,
  "cost": 6
}
```

The proposed record is a proposal. The rewrite row decides what is applied, and it is a separate claim on `resources`.
