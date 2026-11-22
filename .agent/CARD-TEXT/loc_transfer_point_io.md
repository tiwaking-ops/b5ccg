---
document:
  title: "Printed text of loc_transfer_point_io read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-hermes-solar-mini4-06", version: "upstage/solar-mini4:free"}
  source_image: "C:/temp/projects/Babylon5CCGGameDesign/investigations/card-images/Transfer Point Io.jpg.gif"
  pool_record: {id: "loc_transfer_point_io", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-23"
---

# Transfer Point Io

## Printed text (transcribed verbatim)

Reading method: Native vision read of the scan image (Transfer Point Io.jpg.gif); full card legible at native resolution, no cropping or upscaling required.

Title: Transfer Point Io
Type line: Human Location
Printed numbers: 6 (cost); M10 (set symbol, bottom-left), 6 (cost, bottom-right)
Printed traits: (none printed)

Rules text:
Location's Military may only be used to oppose conflicts targeting this location.
Rotate with a character when you sponsor a card besides a character.
Reduce the cost of that card by the number of Trade Pacts in play.

Flavour text:
The Io Transfer Station is a major military and commercial port. It's the major point of transit between the Earth solar system and the rest of the galaxy. A nearby jump gate provides access to hyperspace.

## Illegible regions

(none)

## Pool record text (current, quoted)

> {
>   "id": "loc_transfer_point_io",
>   "title": "Transfer Point Io",
>   "type": "LOCATION",
>   "subtype": "LOCATION_HUMAN",
>   "rarity": "UNCOMMON",
>   "faction": "ANY",
>   "set": "PREMIERE",
>   "imageKey": "transfer_point_io",
>   "text": "Neutral trading hub. Any faction may control this. Provides 1 Influence per round. Draw 1 extra card per round while controlling this.",
>   "influencePerRound": 1,
>   "cost": 6
> }

## Verdict

CHANGED - the printed rules text describes a Military restriction and a rotate/sponsorship-cost mechanic; the pool is a trading-hub yield ("1 Influence per round", "draw 1 extra card"). The printed "6" cost and "Human Location" type agree with the pool, but the behaviour is entirely different.

Differences (printed versus pool):

1. text: printed "Location's Military may only be used to oppose conflicts targeting this location. Rotate with a character when you sponsor a card besides a character. Reduce the cost of that card by the number of Trade Pacts in play.", pool "Neutral trading hub. Any faction may control this. Provides 1 Influence per round. Draw 1 extra card per round while controlling this."
2. influencePerRound: printed (no influence yield; rules describe rotation and Trade Pacts cost reduction), pool 1.
3. text: printed "Rotate with a character when you sponsor a card besides a character." (no pool equivalent).
4. text: printed "Reduce the cost of that card by the number of Trade Pacts in play." (no pool equivalent).
5. subtype: printed "Human Location" (with printed qualifier "Human"), pool "LOCATION_HUMAN".

Checked and not a difference:

- title: "Transfer Point Io" agrees.
- cost: 6 agrees.
- faction: pool "ANY"; printed type line "Human Location" narrows the print to human locations (a qualifier, not a contradiction).
- set symbol: printed "M10" (bottom-left) — no pool equivalent; treat as a visual identifier.

## Proposed corrected record

```json
{
  "id": "loc_transfer_point_io",
  "title": "Transfer Point Io",
  "type": "LOCATION",
  "subtype": "LOCATION_HUMAN",
  "rarity": "UNCOMMON",
  "faction": "ANY",
  "set": "PREMIERE",
  "imageKey": "transfer_point_io",
  "text": "Neutral trading hub. Any faction may control this. Provides 1 Influence per round. Draw 1 extra card per round while controlling this.",
  "influencePerRound": 1,
  "cost": 6
}
```

The proposed record is a proposal. The rewrite row decides what is applied, and it is a separate claim on `resources`.
