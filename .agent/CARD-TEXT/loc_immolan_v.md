---
document:
  title: "Printed text of loc_immolan_v read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-hermes-ornith-1-5-01", version: "ornith-1.5-122b-free-2026-10-23"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Immolan V.jpg.gif"
  pool_record: {id: "loc_immolan_v", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-23"
---

# Immolan V

## Printed text (transcribed verbatim)

Reading method: native vision read (ornith-1.5-122b:free session; see .agent/VISION.md). Full-image read. This scan is the DELUXE printing (the tool maps loc_immolan_v to de_loc_immolan_v). Bottom-right cost icon = 6 (= pool `cost`); the "15" circle at the art's lower-left is the set marker, not a cost.

Title: Immolan V
Type line: Centauri Location
Printed numbers: bottom-right cost icon 6; rules-text bonus "+3 Intrigue".
Printed traits: none printed as a separate qualifier line.
Rules text:
> Location's Military may only be used to oppose conflicts targeting this location.
> Rotate this location while your ambassador is supporting a conflict to give him +3 Intrigue for the rest of the turn.

Flavour text:
> Immolan V, along with Centauri Beta I, derives most of its income from tourism. Both are among the oldest colonies of the Centauri Republic.

## Illegible regions

- None.

## Pool record text (current, quoted)

> loc_immolan_v [premiere] type=LOCATION cost=6
> text: Centauri colony world. Provides 1 Influence per round. Centauri Military conflicts defending this Location gain +1.
> structured: influencePerRound=1

> de_loc_immolan_v [deluxe] type=LOCATION subtype=LOCATION_CENTAURI faction=CENTAURI rarity=UNCOMMON cost=6
> text: Centauri colony world. Provides 1 Influence per round. Centauri Military conflicts defending this Location gain +1.
> structured: influencePerRound=1

This scan is the Deluxe printing; the deluxe pool record carries the same paraphrase as premiere (no deluxe text-change annotation on this card), so the CHANGED verdict holds against both pool records.

## Verdict

CHANGED - the printed card is an ambassador-support +3 Intrigue engine; the pool invents a passive "Provides 1 Influence per round" and a "+1 defending Military" bonus that are not the printed text.

Differences (printed versus pool):

1. rules text: printed "Location's Military may only be used to oppose conflicts targeting this location. Rotate this location while your ambassador is supporting a conflict to give him +3 Intrigue for the rest of the turn." vs pool "Centauri colony world. Provides 1 Influence per round. Centauri Military conflicts defending this Location gain +1."
2. influencePerRound (structured): pool `influencePerRound=1` is unsupported — no passive per-round influence is printed.
3. bonus: pool "Centauri Military conflicts defending this Location gain +1" vs printed "+3 Intrigue to a supporting ambassador" — different value, different trigger, different stat.
4. traits: pool has no traits field; the printed "colony world" concept is not carried as a structured trait.

Checked and not a difference: title ("Immolan V") agrees; type category (LOCATION) agrees; cost — printed icon 6 equals pool `cost` 6.

## Proposed corrected record

```json
{
  "id": "loc_immolan_v",
  "title": "Immolan V",
  "type": "LOCATION",
  "faction": "centauri",
  "subtype": "Colony",
  "cost": 6,
  "traits": [],
  "text": "Location's Military may only be used to oppose conflicts targeting this location. Rotate this location while your ambassador is supporting a conflict to give him +3 Intrigue for the rest of the turn.",
  "flavour": "Immolan V, along with Centauri Beta I, derives most of its income from tourism. Both are among the oldest colonies of the Centauri Republic.",
  "influencePerRound": null,
  "note": "Printed ability is a rotate-while-ambassador-supporting +3 Intrigue; the pool's influencePerRound=1 and '+1 defending Military' are both fabrications."
}
```

The proposed record is a proposal. The rewrite row decides what is applied, and it is a separate claim on `resources`.
