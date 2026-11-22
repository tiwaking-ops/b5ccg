---
document:
  title: "Printed text of loc_minbar read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-hermes-ornith-1-5-01", version: "ornith-1.5-122b-free-2026-10-23"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Minbar.jpg.gif"
  pool_record: {id: "loc_minbar", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-23"
---

# Minbar

## Printed text (transcribed verbatim)

Reading method: native vision read (ornith-1.5-122b:free session; see .agent/VISION.md). Full-image read; the title header was crop-verified letter-by-letter as "Minbar" (the initial full read's "Minbari" was a conflation with the faction name). Bottom-right cost icon = 10 (= pool `cost`); the left "M" circle is the set/faction marker, not a cost.

Title: Minbar
Type line: Minbari Location
Printed numbers: bottom-right cost icon 10; rules-text bonus "+1 additional influence".
Printed traits: "Minbari Homeworld." (bold qualifier line under the type line).
Rules text:
> Minbari Homeworld.
> Location's Military may only be used to oppose conflicts targeting this location.
> Whenever you gain influence from a conflict, rotate this location to gain +1 additional influence.

Flavour text:
> The Minbari homeworld is the seventh planet in its solar system. The northern polar ice cap covers nearly one-quarter of the planet's surface. The planet is rich in crystal deposits, and many cities are cut directly out of the crystal.

## Illegible regions

- None.

## Pool record text (current, quoted)

> loc_minbar [premiere] type=LOCATION cost=10
> text: Minbari homeworld. Minbari only. Provides 2 Influence per round. Cannot be seized by Military conflict.
> structured: influencePerRound=2

## Verdict

CHANGED - printed card is a rotate-to-gain-+1 homeworld with a defense-only military rule; the pool invents a passive "Provides 2 Influence per round" and a "Cannot be seized" rule.

Differences (printed versus pool):

1. rules text: printed "Location's Military may only be used to oppose conflicts targeting this location. Whenever you gain influence from a conflict, rotate this location to gain +1 additional influence." vs pool "Minbari homeworld. Minbari only. Provides 2 Influence per round. Cannot be seized by Military conflict."
2. influencePerRound (structured): pool `influencePerRound=2` is unsupported — no passive per-round influence is printed.
3. behaviour: pool "Cannot be seized by Military conflict" (immunity) vs printed defense-only restriction on the location's own Military.
4. traits: printed carries "Minbari Homeworld."; pool has no traits field.

Checked and not a difference: title ("Minbar", crop-verified) agrees; type category (LOCATION) agrees; cost — printed icon 10 equals pool `cost` 10.

## Proposed corrected record

```json
{
  "id": "loc_minbar",
  "title": "Minbar",
  "type": "LOCATION",
  "faction": "minbari",
  "subtype": "Homeworld",
  "cost": 10,
  "traits": ["Minbari Homeworld"],
  "text": "Location's Military may only be used to oppose conflicts targeting this location. Whenever you gain influence from a conflict, rotate this location to gain +1 additional influence.",
  "flavour": "The Minbari homeworld is the seventh planet in its solar system. The northern polar ice cap covers nearly one-quarter of the planet's surface. The planet is rich in crystal deposits, and many cities are cut directly out of the crystal.",
  "influencePerRound": null,
  "note": "No passive per-round influence printed; influencePerRound=2 in the pool is a fabrication."
}
```

The proposed record is a proposal. The rewrite row decides what is applied, and it is a separate claim on `resources`.
