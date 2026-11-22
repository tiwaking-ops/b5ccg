---
document:
  title: "Printed text of char_durog read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "freebuff-buffy-01", version: "buffy-freebuff-2026-10-26-01"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Du Rog.jpg.gif"
  pool_record: {id: "char_durog", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
  supersedes: "pre-batch record authored by hermes-beam-03 (2026-10-23); this is an independent re-transcription from the scan for B5-0088, the earlier authorship is named here rather than overwritten silently"
---

# Du'Rog

## Printed text (transcribed verbatim)

Reading method: native vision read of the full scan (305x441), then LANCZOS
upscales of the left badge column (6x, 18x, 26x) and of the cost corner
(7x-9x) to confirm every printed number; crops kept in
`.agent/CARD-TEXT/.work-b36/`. No OCR, no reading carried over from another card.

Title: Du'Rog
Type line: Narn Character
Printed numbers:
- cost orb, bottom right: 8
- left-edge badges, top to bottom: green 4, blue 3
- each badge digit is preceded by a small circled glyph (see Illegible regions)

Printed traits: none on a separate trait line and none printed as a qualifier.

Rules text:
If Du'Rog is discarded from play, you may cause 4 points of damage to any Narn character.

Flavour text:
Du'Rog was an old enemy of G'Kar, and blamed G'Kar for humiliating him and ruining his family name.

## Illegible regions

- Small circled glyph in front of each badge digit: UNRESOLVED. Tried: native
  read, LANCZOS 6x/18x/26x crops, grayscale autocontrast. Candidates: leading
  digit ("0") or a letter initial. Adopted: none; the single large digit is
  recorded as the printed value.
- Badge colour to stat name: no label printed on the card. Not adopted.

## Pool record text (current, quoted)

> Narn character. Supporting role only. Du'Rog may join Intrigue conflicts.

Full pool record: `{"id":"char_durog","title":"Du'Rog","type":"CHARACTER","subtype":"CHARACTER_NARN","rarity":"COMMON","faction":"NARN","set":"PREMIERE","imageKey":"durog","text":"Narn character. Supporting role only. Du'Rog may join Intrigue conflicts.","diplomacy":1,"intrigue":3,"psi":0,"leadership":1,"isAmbassador":false,"cost":8}`

The deluxe record `de_char_durog` carries the same text plus an annotation:
"(Deluxe text change: Du'Rog may now also join Diplomacy conflicts.)" - that
annotation is not printed on the scan read and is recorded here as an
unverified claim, not as printed text.

## Verdict

CHANGED - the printed card's discard-damage ability is absent from the pool,
and the pool's participation rules are printed nowhere on the card.

Differences (printed versus pool):

1. rules text: printed "If Du'Rog is discarded from play, you may cause 4 points of damage to any Narn character.", pool "Narn character. Supporting role only. Du'Rog may join Intrigue conflicts." The printed discard ability is missing from the pool; "Supporting role only." and "Du'Rog may join Intrigue conflicts." are printed nowhere on the card.
2. printed number 4 inside the rules text ("4 points of damage") - the pool text carries no such number and no field holds it.
3. printed numbers vs structured stats: printed badges {green 4, blue 3}, pool {diplomacy 1, intrigue 3, psi 0, leadership 1}. Printed 4 has no pool counterpart (pool maximum is 3); printed 3 could match intrigue 3, but the card prints no label, so the binding is not adopted.
4. deluxe annotation "(Deluxe text change: Du'Rog may now also join Diplomacy conflicts.)" is an unverified claim, not printed text of the scan read.

Checked and not a difference: title ("Du'Rog") agrees; type line ("Narn Character") agrees with type CHARACTER, subtype CHARACTER_NARN, faction NARN; cost 8 agrees with pool cost 8; set PREMIERE agrees with the Premiere printing read.

## Proposed corrected record

```json
{"id":"char_durog","title":"Du'Rog","type":"CHARACTER","subtype":"CHARACTER_NARN","rarity":"COMMON","faction":"NARN","set":"PREMIERE","imageKey":"durog","text":"If Du'Rog is discarded from play, you may cause 4 points of damage to any Narn character.","traits":[],"printedBadges":[4,3],"printedBadgeColours":["green","blue"],"cost":8,"diplomacy":1,"intrigue":3,"psi":0,"leadership":1,"isAmbassador":false,"_notes":"text is the printed rules text of record; the pool's 'Supporting role only.' and 'Du'Rog may join Intrigue conflicts.' are not printed on the card. Stats keep the pool values - the badge-to-stat binding is unresolved and was not rewritten (see Illegible regions). The deluxe Diplomacy-join note stays an unverified claim, not text."}
```

The proposed record is a proposal. The rewrite row decides what is applied, and it is a separate claim on `resources`.
