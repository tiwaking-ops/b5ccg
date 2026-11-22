---
document:
  title: "Printed text of loc_centauri_prime read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-hermes-ornith-1-5-01", version: "ornith-1.5-122b-free-2026-10-23"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Centauri Prime.jpg.gif"
  pool_record: {id: "loc_centauri_prime", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-23"
---

# Centauri Prime

## Printed text (transcribed verbatim)

Reading method: native vision read (ornith-1.5-122b:free session; see .agent/VISION.md). Full-image read. The bottom-right circular icon (verified by crop = 10) is the play-cost icon and equals the pool `cost` field; the top-left "M20" circle is the set marker, not a cost, so no cost is taken from it.

Title: Centauri Prime
Type line: Centauri Location
Printed numbers: bottom-right cost icon 10; rules-text bonus "+1 additional influence".
Printed traits: "Centauri Homeworld." (bold qualifier line under the type line).
Rules text:
> Centauri Homeworld.
> Location's Military may only be used to oppose conflicts targeting this location.
> Whenever you gain influence from a conflict, rotate this location to gain +1 additional influence.

Flavour text:
> the homeworld of the Centauri Republic is known as Centauri Prime. It currently has a population of three billion people, and is located about 75 light-years from Babylon 5. A second species known as the Xon once lived there, but where annihilated.

(Printed typo: "where annihilated" — transcribed as printed; presumably "were".)

## Illegible regions

- None.

## Pool record text (current, quoted)

> loc_centauri_prime [premiere] type=LOCATION cost=10
> text: Centauri homeworld. Centauri only. Provides 2 Influence per round. Cannot be seized by Military conflict.
> structured: influencePerRound=2

## Verdict

CHANGED - the printed card is a rotate-to-gain-+1 homeworld with a defense-only military rule; the pool invents a passive "Provides 2 Influence per round" and a "Cannot be seized" rule that are not the printed text.

Differences (printed versus pool):

1. rules text: printed "Location's Military may only be used to oppose conflicts targeting this location. Whenever you gain influence from a conflict, rotate this location to gain +1 additional influence." vs pool "Centauri homeworld. Centauri only. Provides 2 Influence per round. Cannot be seized by Military conflict."
2. influencePerRound (structured): pool `influencePerRound=2` is unsupported — the printed card grants no passive per-round influence; its influence comes from the rotate-for-+1 ability.
3. behaviour: pool "Cannot be seized by Military conflict" (an immunity) vs printed "Location's Military may only be used to oppose conflicts targeting this location" (a defense-only restriction on the location's own forces) — different mechanics.
4. traits: printed carries the "Centauri Homeworld." qualifier; the pool has no traits field.
5. bonus: printed "+1 additional influence (on rotate)"; the pool encodes no such ability, only the passive influencePerRound.

Checked and not a difference: title ("Centauri Prime") agrees; type category (LOCATION) agrees; cost — printed bottom-right icon 10 equals pool `cost` 10.

## Proposed corrected record

```json
{
  "id": "loc_centauri_prime",
  "title": "Centauri Prime",
  "type": "LOCATION",
  "faction": "centauri",
  "subtype": "Homeworld",
  "cost": 10,
  "traits": ["Centauri Homeworld"],
  "text": "Location's Military may only be used to oppose conflicts targeting this location. Whenever you gain influence from a conflict, rotate this location to gain +1 additional influence.",
  "flavour": "The homeworld of the Centauri Republic is known as Centauri Prime. It currently has a population of three billion people, and is located about 75 light-years from Babylon 5. A second species known as the Xon once lived there, but were annihilated.",
  "influencePerRound": null,
  "note": "Printed card has no passive per-round influence; influencePerRound in the pool is a fabrication. Rewrite row to decide the structured encoding of the rotate-for-+1 ability."
}
```

The proposed record is a proposal. The rewrite row decides what is applied, and it is a separate claim on `resources`.
