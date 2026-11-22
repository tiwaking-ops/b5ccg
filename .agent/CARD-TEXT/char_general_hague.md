---
document:
  title: "Printed text of char_general_hague read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "freebuff-buffy-01", version: "buffy-freebuff-2026-10-26-01"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\General Hague.jpg.gif"
  pool_record: {id: "char_general_hague", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
  supersedes: "pre-batch record authored by hermes-beam-03 (2026-10-23); this is an independent re-transcription from the scan for B5-0088, the earlier authorship is named here rather than overwritten silently"
---

# General Hague

## Printed text (transcribed verbatim)

Reading method: native vision read of the full scan (305x447), then LANCZOS
upscales: left badge column at 6x/18x/26x, cost corner at 7x-9x, rules and
flavour box at 5x; crops kept in `.agent/CARD-TEXT/.work-b36/`. No OCR, no
reading carried over from another card.

Title: General Hague
Type line: Human Character
Printed numbers:
- cost orb, bottom right: 10
- left-edge badges, top to bottom: green 3, blue 3, orange-brown 3
- each badge digit is preceded by a small circled glyph (see Illegible regions)
- "2" and "0" inside the rules text ("reduces the cost for you to sponsor that fleet by 2 (to a minimum cost of 0)")

Printed traits: none on a separate trait line and none printed as a qualifier.

Rules text:
Rotate General Hague as an action to add a construction token to this card. Each time you sponsor a fleet, remove all construction tokens from General Hague. Each token removed reduces the cost for you to sponsor that fleet by 2 (to a minimum cost of 0).

Flavour text:
A member of the EarthForce Joint Chiefs of Staff, Hague suspects a conspiracy to take over the Earth Alliance government. He secretly organized resistance to the corruption he sees spreading through EarthGov.

## Illegible regions

- Small circled glyph in front of each badge digit: UNRESOLVED. Tried: native
  read, LANCZOS 6x/18x/26x crops, grayscale autocontrast, brightness-mask
  render. Candidates: leading digit ("0" or "1") or a letter initial. Adopted:
  none; the single large digit is recorded as the printed value. The pre-batch
  record read the third badge as "13", which is the same ambiguity expressed as
  a two-digit number; neither reading is adopted for the glyph.
- Badge colour to stat name: no label printed on the card. Not adopted.

## Pool record text (current, quoted)

> While General Hague is in your Inner Circle, you may initiate Military conflicts even when another player has declared a blockade.

Full pool record: `{"id":"char_general_hague","title":"General Hague","type":"CHARACTER","subtype":"CHARACTER_HUMAN","rarity":"FIXED","faction":"HUMAN","set":"PREMIERE","imageKey":"general_hague","text":"While General Hague is in your Inner Circle, you may initiate Military conflicts even when another player has declared a blockade.","diplomacy":2,"intrigue":3,"psi":0,"leadership":4,"isAmbassador":false,"cost":10}`

The deluxe record `de_char_general_hague` carries the same text plus an
annotation: "(Deluxe: clarified to apply only to Blockade conflict cards, not
all blockade effects.)" - not printed on the scan read; recorded as an
unverified claim, not printed text.

## Verdict

CHANGED - the printed construction-token cost-reduction ability is absent from
the pool, and the pool's blockade-initiation ability is printed nowhere.

Differences (printed versus pool):

1. rules text: printed "Rotate General Hague as an action to add a construction token to this card. Each time you sponsor a fleet, remove all construction tokens from General Hague. Each token removed reduces the cost for you to sponsor that fleet by 2 (to a minimum cost of 0).", pool "While General Hague is in your Inner Circle, you may initiate Military conflicts even when another player has declared a blockade." The entire printed token economy is missing from the pool; the Inner-Circle blockade-initiation ability is printed nowhere on the card.
2. printed numbers inside the rules text: 2 (cost reduction per token) and 0 (minimum cost). The pool text carries no such numbers and no pool field holds them.
3. printed numbers vs structured stats: printed badges {green 3, blue 3, orange-brown 3}, pool {diplomacy 2, intrigue 3, psi 0, leadership 4}. Printed 3 appears three times; the pool holds a single 3 (intrigue). The sets cannot be reconciled from the card alone.
4. deluxe annotation "(Deluxe: clarified to apply only to Blockade conflict cards, not all blockade effects.)" is an unverified claim, not printed text of the scan read.

Checked and not a difference: title ("General Hague") agrees; type line ("Human Character") agrees with type CHARACTER, subtype CHARACTER_HUMAN, faction HUMAN; cost 10 agrees with pool cost 10; set PREMIERE agrees with the Premiere printing read.

## Proposed corrected record

```json
{"id":"char_general_hague","title":"General Hague","type":"CHARACTER","subtype":"CHARACTER_HUMAN","rarity":"FIXED","faction":"HUMAN","set":"PREMIERE","imageKey":"general_hague","text":"Rotate General Hague as an action to add a construction token to this card. Each time you sponsor a fleet, remove all construction tokens from General Hague. Each token removed reduces the cost for you to sponsor that fleet by 2 (to a minimum cost of 0).","traits":[],"printedBadges":[3,3,3],"printedBadgeColours":["green","blue","orange-brown"],"cost":10,"diplomacy":2,"intrigue":3,"psi":0,"leadership":4,"isAmbassador":false,"_notes":"text is the printed rules text of record. The pool's Inner-Circle blockade-initiation ability is not printed on the card and is dropped from the proposal; that removal changes behaviour, so the engine owner must confirm it (flagged, not applied). Stats keep the pool values - badge-to-stat binding unresolved. The deluxe clarification stays an unverified claim."}
```

The proposed record is a proposal. The rewrite row decides what is applied, and it is a separate claim on `resources`.
