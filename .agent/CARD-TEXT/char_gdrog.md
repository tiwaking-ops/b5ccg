---
document:
  title: "Printed text of char_gdrog read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "freebuff-buffy-01", version: "buffy-freebuff-2026-10-26-01"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\G Drog.jpg.gif"
  pool_record: {id: "char_gdrog", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
  supersedes: "pre-batch record authored by hermes-beam-03 (2026-10-23); this is an independent re-transcription from the scan for B5-0088, the earlier authorship is named here rather than overwritten silently"
---

# G'Drog

## Printed text (transcribed verbatim)

Reading method: native vision read of the full scan (305x446), then LANCZOS
upscales: left badge column at 6x/18x/26x/30x, cost corner at 7x-9x, rules and
flavour box at 5x; crops kept in `.agent/CARD-TEXT/.work-b36/`. No OCR, no
reading carried over from another card.

Title: G'Drog
Type line: Narn Character
Printed numbers:
- cost orb, bottom right: 6
- left-edge badges, top to bottom: green 2, orange-brown 3 (no blue badge on this card)
- each badge digit is preceded by a small circled glyph (see Illegible regions)

Printed traits: none on a separate trait line and none printed as a qualifier.

Rules text:
Any ready fleet led by G'Drog can take damage in place of any other Narn fleet being attacked. G'Drog's fleet is then rotated.

Flavour text:
Captain G'Drog is a pilot in the Narn Regime's Outer Sector Fighter Unit. He flies a Narn fighter ship with a grapple. His patrol area includes the mysterious Sigma 957, where a highly advanced alien lifeform has been seen.

## Illegible regions

- Small circled glyph in front of each badge digit: UNRESOLVED. Tried: native
  read, LANCZOS 6x/18x/26x crops, grayscale autocontrast, brightness-mask
  render, pixel-IoU against digits read cleanly from the same printing (best
  match weak, 0.25, no reliable winner). Candidates: leading digit ("0" or "1")
  or a letter initial. Adopted: none; the single large digit is recorded as the
  printed value.
- Lower (orange-brown) badge digit, candidates "3" and "2": three visual reads
  (full card, 6x strip, 18x colour crop) gave 3; a grayscale autocontrast pass
  was inconclusive and the pre-batch record read it as part of "13". Adopted:
  3, because every clean colour read agrees; candidate 2 is recorded rather
  than discarded.
- Badge colour to stat name: no label printed on the card. Not adopted.

## Pool record text (current, quoted)

> Narn character. Supporting role only.

Full pool record: `{"id":"char_gdrog","title":"G'Drog","type":"CHARACTER","subtype":"CHARACTER_NARN","rarity":"COMMON","faction":"NARN","set":"PREMIERE","imageKey":"gdrog","text":"Narn character. Supporting role only.","diplomacy":1,"intrigue":2,"psi":0,"leadership":2,"isAmbassador":false,"cost":6}`

The deluxe record `de_char_gdrog` carries the same text and stats, no deluxe
annotation.

## Verdict

CHANGED - the printed card's fleet-interception ability is absent from the
pool, and the pool's "Supporting role only." restriction is printed nowhere.

Differences (printed versus pool):

1. rules text: printed "Any ready fleet led by G'Drog can take damage in place of any other Narn fleet being attacked. G'Drog's fleet is then rotated.", pool "Narn character. Supporting role only." The printed interception ability is missing from the pool; "Supporting role only." is printed nowhere on the card.
2. printed numbers vs structured stats: printed badges {green 2, orange-brown 3}, pool {diplomacy 1, intrigue 2, psi 0, leadership 2}. Printed 3 has no pool counterpart (pool maximum is 2); printed 2 could match intrigue or leadership, but the card prints no label, so the binding is not adopted.

Checked and not a difference: title ("G'Drog") agrees; type line ("Narn Character") agrees with type CHARACTER, subtype CHARACTER_NARN, faction NARN; cost 6 agrees with pool cost 6; set PREMIERE agrees with the Premiere printing read.

## Proposed corrected record

```json
{"id":"char_gdrog","title":"G'Drog","type":"CHARACTER","subtype":"CHARACTER_NARN","rarity":"COMMON","faction":"NARN","set":"PREMIERE","imageKey":"gdrog","text":"Any ready fleet led by G'Drog can take damage in place of any other Narn fleet being attacked. G'Drog's fleet is then rotated.","traits":[],"printedBadges":[2,3],"printedBadgeColours":["green","orange-brown"],"cost":6,"diplomacy":1,"intrigue":2,"psi":0,"leadership":2,"isAmbassador":false,"_notes":"text is the printed rules text of record. The pool's 'Supporting role only.' is not printed on the card and is dropped from the proposal; that removal changes behaviour, so the engine owner must confirm it (flagged, not applied). Stats keep the pool values - badge-to-stat binding unresolved, and the lower badge digit has candidate 2 (see Illegible regions)."}
```

The proposed record is a proposal. The rewrite row decides what is applied, and it is a separate claim on `resources`.
