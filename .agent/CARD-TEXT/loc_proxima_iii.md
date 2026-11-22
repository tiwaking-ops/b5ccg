---
document:
  title: "Printed text of loc_proxima_iii read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-hermes-ornith-1-5-01", version: "ornith-1.5-122b-free-2026-10-23"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Proxima III.jpg.gif"
  pool_record: {id: "loc_proxima_iii", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-23"
---

# Proxima III

## Printed text (transcribed verbatim)

Reading method: native vision read (ornith-1.5-122b:free session; see .agent/VISION.md). Full-image read. This scan is the DELUXE printing (tool maps loc_proxima_iii to de_loc_proxima_iii). Bottom-right cost icon = 4 (= pool `cost`); the "M10" circle to the left of the art is the set marker, not a cost.

Title: Proxima III
Type line: Human Location
Printed numbers: bottom-right cost icon 4; rules-text bonus "by 2 (to a minimum cost of 0)".
Printed traits: none printed as a separate qualifier line.
Rules text:
> Location's Military may only be used to oppose conflicts targeting this location.
> Your cost to promote any character to your Inner Circle is reduced by 2 (to a minimum cost of 0).

Flavour text:
> Proxima III is a major Earth colony and a central commercial transportation port. Although the colony has not protested Earth rule as Mars has, they might attempt to break away if EarthGov turns despotic.

## Illegible regions

- None.

## Pool record text (current, quoted)

> loc_proxima_iii [premiere] type=LOCATION cost=4
> text: Human colony. Provides 1 Influence per round. Human Military conflicts here gain +1.
> structured: influencePerRound=1

> de_loc_proxima_iii [deluxe] type=LOCATION subtype=LOCATION_HUMAN faction=HUMAN rarity=UNCOMMON cost=4
> text: Human colony. Provides 1 Influence per round. Human Military conflicts here gain +1. (Deluxe text change: also gains +1 to Intrigue conflicts.)
> structured: influencePerRound=1

This scan is the Deluxe printing. The deluxe pool record adds an unverified "(Deluxe text change: also gains +1 to Intrigue conflicts.)" claim, which is a pool annotation, not printed text. Even with that annotation the printed card (Inner-Circle promotion cost -2) still does not match either pool record, so the CHANGED verdict holds against both.

## Verdict

CHANGED - the printed card reduces Inner-Circle promotion cost by 2; the pool invents a passive "Provides 1 Influence per round" and a "+1 Military" bonus that are not the printed text.

Differences (printed versus pool):

1. rules text: printed "Location's Military may only be used to oppose conflicts targeting this location. Your cost to promote any character to your Inner Circle is reduced by 2 (to a minimum cost of 0)." vs pool "Human colony. Provides 1 Influence per round. Human Military conflicts here gain +1."
2. influencePerRound (structured): pool `influencePerRound=1` is unsupported — no passive per-round influence is printed.
3. bonus: pool "Human Military conflicts here gain +1" vs printed "reduce Inner-Circle promotion cost by 2 (min 0)" — different value, different mechanic, different target.
4. traits: pool has no traits field.

Checked and not a difference: title ("Proxima III") agrees; type category (LOCATION) agrees; cost — printed icon 4 equals pool `cost` 4.

## Proposed corrected record

```json
{
  "id": "loc_proxima_iii",
  "title": "Proxima III",
  "type": "LOCATION",
  "faction": "human",
  "subtype": "Colony",
  "cost": 4,
  "traits": [],
  "text": "Location's Military may only be used to oppose conflicts targeting this location. Your cost to promote any character to your Inner Circle is reduced by 2 (to a minimum cost of 0).",
  "flavour": "Proxima III is a major Earth colony and a central commercial transportation port. Although the colony has not protested Earth rule as Mars has, they might attempt to break away if EarthGov turns despotic.",
  "influencePerRound": null,
  "note": "Printed ability is a continuous -2 Inner-Circle promotion cost reduction; the pool's influencePerRound=1 and '+1 Military' are fabrications."
}
```

The proposed record is a proposal. The rewrite row decides what is applied, and it is a separate claim on `resources`.
