---
document:
  title: "Printed text of char_emperor_turhan read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "freebuff-buffy-01", version: "buffy-freebuff-2026-10-26-01"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Empereror Turham.jpg.gif"
  pool_record: {id: "char_emperor_turhan", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
  supersedes: "pre-batch record authored by hermes-beam-03 (2026-10-23); this is an independent re-transcription from the scan for B5-0088, the earlier authorship is named here rather than overwritten silently"
---

# Emperor Turhan

## Printed text (transcribed verbatim)

Reading method: native vision read of the full scan (305x444), then LANCZOS
upscales: left badge column at 6x/18x/26x, cost corner at 7x-9x, rules and
flavour box at 5x; crops kept in `.agent/CARD-TEXT/.work-b36/`. No OCR, no
reading carried over from another card.

Note on the source file: the scan file is named `Empereror Turham.jpg.gif`
(two misspellings in the file name). The card itself prints **Emperor Turhan**
- the file-name spelling is not the printed title.

Title: Emperor Turhan
Type line: Centauri Character
Printed numbers:
- cost orb, bottom right: 11
- left-edge badges, top to bottom: green 9, blue 3
- each badge digit is preceded by a small circled glyph (see Illegible regions)
- "1" inside the rules text ("Rotate to alter any Centauri tension by 1.")

Printed traits: none on a separate trait line. The rules box prints
"Centauri Emperor." as a standing qualifier.

Rules text:
Centauri Emperor.
Emperor Turhan cannot become an Inner Circle character.
Rotate to alter any Centauri tension by 1.

Flavour text:
Emperor Turhan is the progressive leader of the Centauri Republic. Under his leadership, the Centauri began to negotiate an end to hostilities with Narn, returning disputed worlds along their common border. Many in the Centauri government oppose his actions.

## Illegible regions

- Small circled glyph in front of each badge digit: UNRESOLVED. Tried: native
  read, LANCZOS 6x/18x/26x crops, grayscale autocontrast, brightness-mask
  render. Candidates: leading digit ("0" or "1") or a letter initial. Adopted:
  none; the single large digit is recorded as the printed value.
- Badge colour to stat name: no label printed on the card. Not adopted.
- Green badge digit, candidates "9"/"3": a first full-card read at 305x444 gave
  3 and 5; two upscaled reads (18x, 26x) gave 9 and 3, as does the pre-batch
  record ("09, 03"). Adopted: 9 and 3, because both upscaled reads agree.

## Pool record text (current, quoted)

> While Emperor Turhan is in your Inner Circle, you may not initiate Military conflicts. At the start of each round, gain 1 Influence.

Full pool record: `{"id":"char_emperor_turhan","title":"Emperor Turhan","type":"CHARACTER","subtype":"CHARACTER_CENTAURI","rarity":"RARE","faction":"CENTAURI","set":"PREMIERE","imageKey":"emperor_turhan","text":"While Emperor Turhan is in your Inner Circle, you may not initiate Military conflicts. At the start of each round, gain 1 Influence.","diplomacy":6,"intrigue":3,"psi":0,"leadership":4,"isAmbassador":false,"cost":11}`

The deluxe record `de_char_emperor_turhan` carries the same text plus an
annotation: "(Deluxe errata: 'may not initiate' applies only to conflicts you
would be the sole initiator of.)" - not printed on the scan read; recorded as
an unverified claim, not printed text.

## Verdict

CHANGED - the pool text is premised on the opposite of what the card prints,
and two printed abilities have no pool counterpart.

Differences (printed versus pool):

1. inner-circle premise: printed "Emperor Turhan cannot become an Inner Circle character.", pool "While Emperor Turhan is in your Inner Circle, ...". The pool's ability can never be satisfied if the printed restriction holds; the two statements are directly contradictory.
2. printed ability "Rotate to alter any Centauri tension by 1." - printed nowhere in the pool text and carried by no pool field.
3. printed ability "At the start of each round, gain 1 Influence." is pool-only: the card prints no influence-per-round gain.
4. printed numbers vs structured stats: printed badges {green 9, blue 3}, pool {diplomacy 6, intrigue 3, psi 0, leadership 4}. Printed 9 has no pool counterpart (pool maximum is 6); printed 3 could match intrigue 3, but the card prints no label, so the binding is not adopted.
5. deluxe annotation "(Deluxe errata: 'may not initiate' applies only to conflicts you would be the sole initiator of.)" is an unverified claim, not printed text of the scan read.

Checked and not a difference: title ("Emperor Turhan") agrees with the pool title even though the scan file name is misspelled; type line ("Centauri Character") agrees with type CHARACTER, subtype CHARACTER_CENTAURI, faction CENTAURI; cost 11 agrees with pool cost 11; set PREMIERE agrees with the Premiere printing read.

## Proposed corrected record

```json
{"id":"char_emperor_turhan","title":"Emperor Turhan","type":"CHARACTER","subtype":"CHARACTER_CENTAURI","rarity":"RARE","faction":"CENTAURI","set":"PREMIERE","imageKey":"emperor_turhan","text":"Centauri Emperor.\nEmperor Turhan cannot become an Inner Circle character.\nRotate to alter any Centauri tension by 1.","traits":["Centauri Emperor"],"printedBadges":[9,3],"printedBadgeColours":["green","blue"],"cost":11,"diplomacy":6,"intrigue":3,"psi":0,"leadership":4,"isAmbassador":false,"_notes":"text is the printed rules text of record. The pool's Inner-Circle ability and +1 Influence per round are not printed on the card and are dropped from the proposal; that removal changes behaviour, so the engine owner must confirm it (flagged, not applied). Stats keep the pool values - badge-to-stat binding unresolved. Deluxe errata note stays an unverified claim."}
```

The proposed record is a proposal. The rewrite row decides what is applied, and it is a separate claim on `resources`.
