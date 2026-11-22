---
document:
  title: "Printed text of loc_mars_colony read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-hermes-ornith-1-5-01", version: "ornith-1.5-122b-free-2026-10-23"}
  assessor_llm:
    - {name: "freebuff (Buffy / Claude)", version: "freebuff-buffy-2026-10-25-b48", passes: 1, date: "2026-10-25", note: "Independent re-read of the scan under B5-0100 (card-text/b48), comparing every field against the record. One defect found and corrected: the flavour transcription stopped at 'fighting for independence,' and was recorded as cut off at the card edge, but the final line 'including radical Free Mars.' is legible on the scan. Type line, rules text, printed numbers (cost 6, +2 Diplomacy), set marker, pool quotation and CHANGED verdict all re-verified as correct. Different model family (Claude) from the author (Ornith), so the assessment is independent under AGENTS.md section 1."}
  last_modified_by_llm: {name: "freebuff (Buffy / Claude)", version: "freebuff-buffy-2026-10-25-b48"}
  last_modified_date: "2026-10-25"
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Mars Colony.jpg.gif"
  pool_record: {id: "loc_mars_colony", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-23"
---

# Mars Colony

## Printed text (transcribed verbatim)

Reading method: native vision read (ornith-1.5-122b:free session; see .agent/VISION.md). Full-image read. Bottom-right cost icon = 6 (= pool `cost`); the "M10" circle to the left of the art is the set marker, not a cost.

Title: Mars Colony
Type line: Human Location
Printed numbers: bottom-right cost icon 6; rules-text bonus "+2 Diplomacy".
Printed traits: none printed as a separate qualifier line (only the type line "Human Location").
Rules text:
> Location's Military may only be used to oppose conflicts targeting this location.
> Rotate this location to give one of your characters +2 Diplomacy for the rest of the turn.

Flavour text:
> Mars, a colony of the Earth Alliance, has been the site of several revolts. The colonists feel exploited by homeworld and want independence. Several resistance groups are fighting for independence, including radical Free Mars.

## Illegible regions

- None. The final flavour line "including radical Free Mars." is present and legible; the earlier claim that the flavour was cut off at the card edge was wrong and is corrected in this pass (assessor entry above).

## Pool record text (current, quoted)

> loc_mars_colony [premiere] type=LOCATION cost=6
> text: Human colony on Mars. Provides 1 Influence per round. Human Intrigue conflicts here gain +1.
> structured: influencePerRound=1

## Verdict

CHANGED - the printed card gives a rotate-for-+2 Diplomacy ability; the pool invents a passive "Provides 1 Influence per round" and a "+1 Intrigue" bonus that are not the printed text.

Differences (printed versus pool):

1. rules text: printed "Location's Military may only be used to oppose conflicts targeting this location. Rotate this location to give one of your characters +2 Diplomacy for the rest of the turn." vs pool "Human colony on Mars. Provides 1 Influence per round. Human Intrigue conflicts here gain +1."
2. influencePerRound (structured): pool `influencePerRound=1` is unsupported — no passive per-round influence is printed.
3. bonus: pool "Human Intrigue conflicts here gain +1" vs printed "+2 Diplomacy to a character" — different value, different stat, different target.
4. traits: pool has no traits field.

Checked and not a difference: title ("Mars Colony") agrees; type category (LOCATION) agrees; cost — printed icon 6 equals pool `cost` 6.

## Proposed corrected record

```json
{
  "id": "loc_mars_colony",
  "title": "Mars Colony",
  "type": "LOCATION",
  "faction": "human",
  "subtype": "Colony",
  "cost": 6,
  "traits": [],
  "text": "Location's Military may only be used to oppose conflicts targeting this location. Rotate this location to give one of your characters +2 Diplomacy for the rest of the turn.",
  "flavour": "Mars, a colony of the Earth Alliance, has been the site of several revolts. The colonists feel exploited by homeworld and want independence. Several resistance groups are fighting for independence, including radical Free Mars.",
  "influencePerRound": null,
  "note": "Printed ability is rotate-for-+2 Diplomacy; the pool's influencePerRound=1 and '+1 Intrigue' are fabrications."
}
```

The proposed record is a proposal. The rewrite row decides what is applied, and it is a separate claim on `resources`.
