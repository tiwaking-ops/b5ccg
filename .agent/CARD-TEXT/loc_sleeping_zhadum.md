---
document:
  title: "Printed text of loc_sleeping_zhadum read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-hermes-solar-mini4-06", version: "upstage/solar-mini4:free"}
  source_image: "C:/temp/projects/Babylon5CCGGameDesign/investigations/card-images/Sleeping Z'ha'dum.jpg.gif"
  pool_record: {id: "loc_sleeping_zhadum", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-23"
---

# Sleeping Z'ha'dum

## Printed text (transcribed verbatim)

Reading method: Native vision read of the scan image (Sleeping Z'ha'dum.jpg.gif); full card legible at native resolution, no cropping or upscaling required.

Title: Sleeping Z'ha'dum
Type line: Location
Printed numbers: 0 (cost); 1 (influence in rules text); 5 (pentagon icon); M50 (top-left icon)
Printed traits: (none printed)

Rules text:
Location's Military may only be used to oppose conflicts targeting this location.
Your ambassador gains a Doom Mark.
Any player may rotate Sleeping Z'ha'dum to cause the Shadows to gain +1 influence whenever a card is played which provides or requires Shadow Marks.

Flavour text:
Z'ha'dum is the homeworld of the Shadows. The surface is uninhabitable because of the many defeats the Shadows have suffered over the eons. They now live in cities deep beneath the surface.

## Illegible regions

(none)

## Pool record text (current, quoted)

> {
>   "id": "loc_sleeping_zhadum",
>   "title": "Sleeping Z'ha'dum",
>   "type": "LOCATION",
>   "subtype": "LOCATION",
>   "rarity": "RARE",
>   "faction": "ANY",
>   "set": "PREMIERE",
>   "imageKey": "sleeping_zhadum",
>   "text": "Shadow homeworld. Any faction. Provides 2 Influence per round. While in play, all Intrigue conflicts gain +1. Cannot be seized by Diplomacy conflicts.",
>   "influencePerRound": 2,
>   "cost": 0
> }

## Verdict

CHANGED - the printed rules text is a military-restricted, Doom Mark and rotate mechanic; the pool is a short paraphrase with a +1 Intrigue modifier and a Diplomacy seizing rule. Neither the printed influence yield nor the pool's structured values are confirmed by the print.

Differences (printed versus pool):

1. text: printed "Location's Military may only be used to oppose conflicts targeting this location. Your ambassador gains a Doom Mark. Any player may rotate Sleeping Z'ha'dum to cause the Shadows to gain +1 influence whenever a card is played which provides or requires Shadow Marks.", pool "Shadow homeworld. Any faction. Provides 2 Influence per round. While in play, all Intrigue conflicts gain +1. Cannot be seized by Diplomacy conflicts."
2. influencePerRound: printed (no influence bought per round; +1 influence is conditional on a Shadow Marks card being played), pool 2.
3. text: printed "Your ambassador gains a Doom Mark" (no pool equivalent).
4. text: printed "Any player may rotate Sleeping Z'ha'dum..." (no pool equivalent).
5. subtype: printed "Location" (no "LOCATION" subtype qualifier), pool "LOCATION".

Checked and not a difference:

- title: "Sleeping Z'ha'dum" agrees.
- cost: 0 agrees.
- faction: pool "ANY"; printed title "Sleeping Z'ha'dum" refers to the Shadows / Z'ha'dum (any faction may control).
- rarity: pool "RARE"; no printed rarity visible at native resolution.

## Proposed corrected record

```json
{
  "id": "loc_sleeping_zhadum",
  "title": "Sleeping Z'ha'dum",
  "type": "LOCATION",
  "subtype": "LOCATION",
  "rarity": "RARE",
  "faction": "ANY",
  "set": "PREMIERE",
  "imageKey": "sleeping_zhadum",
  "text": "Shadow homeworld. Any faction. Provides 2 Influence per round. While in play, all Intrigue conflicts gain +1. Cannot be seized by Diplomacy conflicts.",
  "influencePerRound": 2,
  "cost": 0
}
```

The proposed record is a proposal. The rewrite row decides what is applied, and it is a separate claim on `resources`.
