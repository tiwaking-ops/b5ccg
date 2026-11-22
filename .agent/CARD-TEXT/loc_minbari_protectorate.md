---
document:
  title: "Printed text of loc_minbari_protectorate read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-hermes-ornith-1-5-01", version: "ornith-1.5-122b-free-2026-10-23"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Minbari Protectorate.jpg.gif"
  pool_record: {id: "loc_minbari_protectorate", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-23"
---

# Minbari Protectorate

## Printed text (transcribed verbatim)

Reading method: native vision read (ornith-1.5-122b:free session; see .agent/VISION.md). Full-image read. This scan is the DELUXE printing (tool maps loc_minbari_protectorate to de_loc_minbari_protectorate). Bottom-right cost icon = 4 (= pool `cost`); the "15" circle at the art's lower-left is the set marker, not a cost.

Title: Minbari Protectorate
Type line: Minbari Location
Printed numbers: bottom-right cost icon 4; rules-text bonus "by 2" (sponsor-cost reduction).
Printed traits: none printed as a separate qualifier line.
Rules text:
> Location's Military may only be used to oppose conflicts targeting this location. While this location is in play, reduce your cost to sponsor neutral characters and characters from any race whose ambassador is not in play by 2.

Flavour text:
> Minbar is one of the most heavily fortified homeworlds in known space, for no other reason than Minbari technology is more advanced than all the other races'. They extend a degree of this protection to their allies and colonies.

## Illegible regions

- None.

## Pool record text (current, quoted)

> loc_minbari_protectorate [premiere] type=LOCATION cost=4
> text: Minbari protected world. Provides 1 Influence per round. Minbari Diplomacy conflicts here gain +1.
> structured: influencePerRound=1

> de_loc_minbari_protectorate [deluxe] type=LOCATION subtype=LOCATION_MINBARI faction=MINBARI rarity=UNCOMMON cost=4
> text: Minbari protected world. Provides 1 Influence per round. Minbari Diplomacy conflicts here gain +1.
> structured: influencePerRound=1

This scan is the Deluxe printing; the deluxe pool record carries the same paraphrase as premiere (no deluxe text-change annotation on this card), so the CHANGED verdict holds against both pool records.

## Verdict

CHANGED - the printed card reduces sponsor cost by 2 for eligible characters; the pool invents a passive "Provides 1 Influence per round" and a "+1 Diplomacy" bonus that are not the printed text.

Differences (printed versus pool):

1. rules text: printed "Location's Military may only be used to oppose conflicts targeting this location. While this location is in play, reduce your cost to sponsor neutral characters and characters from any race whose ambassador is not in play by 2." vs pool "Minbari protected world. Provides 1 Influence per round. Minbari Diplomacy conflicts here gain +1."
2. influencePerRound (structured): pool `influencePerRound=1` is unsupported — no passive per-round influence is printed.
3. bonus: pool "Minbari Diplomacy conflicts here gain +1" vs printed "reduce sponsor cost by 2 for neutral characters and characters whose race's ambassador is not in play" — different value, different mechanic, different target.
4. traits: pool has no traits field.

Checked and not a difference: title ("Minbari Protectorate") agrees; type category (LOCATION) agrees; cost — printed icon 4 equals pool `cost` 4.

## Proposed corrected record

```json
{
  "id": "loc_minbari_protectorate",
  "title": "Minbari Protectorate",
  "type": "LOCATION",
  "faction": "minbari",
  "subtype": "Protected World",
  "cost": 4,
  "traits": [],
  "text": "Location's Military may only be used to oppose conflicts targeting this location. While this location is in play, reduce your cost to sponsor neutral characters and characters from any race whose ambassador is not in play by 2.",
  "flavour": "Minbar is one of the most heavily fortified homeworlds in known space, for no other reason than Minbari technology is more advanced than all the other races'. They extend a degree of this protection to their allies and colonies.",
  "influencePerRound": null,
  "note": "Printed ability is a continuous -2 sponsor-cost reduction; the pool's influencePerRound=1 and '+1 Diplomacy' are fabrications."
}
```

The proposed record is a proposal. The rewrite row decides what is applied, and it is a separate claim on `resources`.
