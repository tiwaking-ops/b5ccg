---
document:
  title: "Printed text of char_dunar read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "freebuff-buffy-01", version: "buffy-freebuff-2026-10-26-01"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Du Nar.jpg.gif"
  pool_record: {id: "char_dunar", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
  supersedes: "pre-batch record authored by hermes-beam-03 (2026-10-23); this is an independent re-transcription from the scan for B5-0088, the earlier authorship is named here rather than overwritten silently"
---

# Du'Nar

## Printed text (transcribed verbatim)

Reading method: native vision read of the full scan (305x439), then LANCZOS
upscales of the left badge column (6x, 18x, 26x) and of the cost corner (7x-10x)
to confirm every printed number; crops kept in `.agent/CARD-TEXT/.work-b36/`.
No OCR, no reading carried over from another card.

Title: Du'Nar
Type line: Narn Character
Printed numbers:
- cost orb, bottom right: 11
- left-edge badges, top to bottom: green 7, blue 4, orange-brown 4
- each badge digit is preceded by a small circled glyph (see Illegible regions)

Printed traits: none on a separate trait line. The rules box opens with
"Member of the Kha'Ri." - Kha'Ri membership is printed as rules text
(.agent/CARD-TEXT/README.md lists Kha'Ri among the printed trait words).

Rules text:
Member of the Kha'Ri.
If Du'Nar is injured but not neutralized, remove 1 damage token from him during each ready round.

Flavour text:
Members of the First Circle of the Kha'Ri led the insurgency against Centauri oppression. They remain the most respected leaders of the Narn Regime.

## Illegible regions

- Small circled glyph in front of each badge digit: UNRESOLVED. Tried: native
  read at 305x439, LANCZOS 6x/18x/26x crops of the badge column, grayscale
  autocontrast, brightness-mask render, pixel-IoU against digits read cleanly
  from the same printing. Candidates: a leading digit ("0" or "1") or a letter
  initial ("D" on green, "L" on orange-brown). Adopted: none for the glyph -
  the single large digit is recorded as the printed value and the glyph is
  recorded unresolved. If the glyph is a digit, the printed ratings are
  two-digit (07 / 04 / 04); that reading is NOT adopted.
- Badge colour to stat name: the card prints no label binding green, blue or
  orange-brown to Diplomacy/Intrigue/Psi/Leadership. Not adopted; recorded as
  a finding for the rewrite row.

## Pool record text (current, quoted)

> Narn character. While in Inner Circle, your Intrigue conflicts gain +1.

Full pool record: `{"id":"char_dunar","title":"Du'Nar","type":"CHARACTER","subtype":"CHARACTER_NARN","rarity":"UNCOMMON","faction":"NARN","set":"PREMIERE","imageKey":"dunar","text":"Narn character. While in Inner Circle, your Intrigue conflicts gain +1.","diplomacy":2,"intrigue":4,"psi":0,"leadership":2,"isAmbassador":false,"cost":11}`

The deluxe record `de_char_dunar` carries the same text and stats, no deluxe
annotation.

## Verdict

CHANGED - the printed rules text and the pool text describe different cards, and the printed badges do not reconcile with the pool's four stats.

Differences (printed versus pool):

1. rules text: printed "Member of the Kha'Ri. / If Du'Nar is injured but not neutralized, remove 1 damage token from him during each ready round.", pool "Narn character. While in Inner Circle, your Intrigue conflicts gain +1." The pool's Inner-Circle Intrigue bonus appears nowhere on the card; the card's damage-removal ability and Kha'Ri membership appear nowhere in the pool.
2. printed numbers vs structured stats: printed badges {green 7, blue 4, orange-brown 4}, pool {diplomacy 2, intrigue 4, psi 0, leadership 2}. The pool carries four labelled stats; the card prints three unlabelled badges; printed 7 has no pool counterpart (pool maximum is 4). The two sets cannot be reconciled from the card alone.

Checked and not a difference: title ("Du'Nar") agrees; type line ("Narn Character") agrees with type CHARACTER, subtype CHARACTER_NARN, faction NARN; cost 11 agrees with pool cost 11; set PREMIERE agrees with the Premiere printing read.

## Proposed corrected record

```json
{"id":"char_dunar","title":"Du'Nar","type":"CHARACTER","subtype":"CHARACTER_NARN","rarity":"UNCOMMON","faction":"NARN","set":"PREMIERE","imageKey":"dunar","text":"Member of the Kha'Ri.\nIf Du'Nar is injured but not neutralized, remove 1 damage token from him during each ready round.","traits":["Kha'Ri"],"printedBadges":[7,4,4],"printedBadgeColours":["green","blue","orange-brown"],"cost":11,"diplomacy":2,"intrigue":4,"psi":0,"leadership":2,"isAmbassador":false,"_notes":"text is the printed rules text of record; stats are the pool's values - the scan does not bind any printed badge to a stat name, so the badge-to-stat mapping is unresolved and was not rewritten (see Illegible regions). traits is carried as structured data because the pool has no traits field."}
```

The proposed record is a proposal. The rewrite row decides what is applied, and it is a separate claim on `resources`.
