---
document:
  title: "Printed text of char_general_franklin read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "freebuff-buffy-01", version: "buffy-freebuff-2026-10-26-01"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\General Franklin.jpg.gif"
  pool_record: {id: "char_general_franklin", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
  supersedes: "pre-batch record authored by hermes-beam-03 (2026-10-23); this is an independent re-transcription from the scan for B5-0088, the earlier authorship is named here rather than overwritten silently"
---

# General Franklin

## Printed text (transcribed verbatim)

Reading method: native vision read of the full scan (305x447), then LANCZOS
upscales: left badge column at 6x/18x/26x, cost corner at 7x-9x, rules and
flavour box at 5x, and the "Known as" flavour line at 7x; crops kept in
`.agent/CARD-TEXT/.work-b36/`. No OCR, no reading carried over from another card.

Title: General Franklin
Type line: Human Character
Printed numbers:
- cost orb, bottom right: 8
- left-edge badges, top to bottom: green 3, orange-brown 3 (no blue badge on this card)
- each badge digit is preceded by a small circled glyph (see Illegible regions)
- "+5" inside the rules text

Printed traits: none on a separate trait line and none printed as a qualifier.

Rules text:
General Franklin gains +5 Leadership while leading a fleet that is supporting a Military conflict that targets a location.

Flavour text:
General Richard Franklin is a career military officer and the father of Babylon 5's doctor, Stephen Franklin. Known as "Ol Firestorm", he is an Earth Alliance war hero and fought in major conflicts such as the Dilgar invasion and the Earth-Minbari War.

## Illegible regions

- Small circled glyph in front of each badge digit: UNRESOLVED. Tried: native
  read, LANCZOS 6x/18x/26x crops, grayscale autocontrast. Candidates: leading
  digit ("0" or "1") or a letter initial. Adopted: none; the single large digit
  is recorded as the printed value.
- The apostrophe in the nickname: at 7x the flavour line reads `"Ol Firestorm"`;
  a possible `"Ol' Firestorm"` cannot be ruled out at 305x447. Adopted:
  `"Ol Firestorm"` as printed, candidate `"Ol' Firestorm"` recorded.
- Badge colour to stat name: no label printed on the card. Not adopted.

## Pool record text (current, quoted)

> While General Franklin is in your Inner Circle, all your fleets gain +1 Military.

Full pool record: `{"id":"char_general_franklin","title":"General Franklin","type":"CHARACTER","subtype":"CHARACTER_HUMAN","rarity":"UNCOMMON","faction":"HUMAN","set":"PREMIERE","imageKey":"general_franklin","text":"While General Franklin is in your Inner Circle, all your fleets gain +1 Military.","diplomacy":2,"intrigue":2,"psi":0,"leadership":5,"isAmbassador":false,"cost":8}`

The deluxe record `de_char_general_franklin` carries the same text and stats,
no deluxe annotation.

## Verdict

CHANGED - the printed conditional +5 Leadership ability and the pool's global
+1 Military Inner-Circle ability are different mechanics, and the printed
numbers do not reconcile with the pool stats.

Differences (printed versus pool):

1. rules text: printed "General Franklin gains +5 Leadership while leading a fleet that is supporting a Military conflict that targets a location.", pool "While General Franklin is in your Inner Circle, all your fleets gain +1 Military." Different magnitude (+5 vs +1), different stat (Leadership vs Military), different trigger (leading a supporting fleet in a location-targeting Military conflict vs being in the Inner Circle), different scope (Franklin vs all your fleets).
2. printed numbers vs structured stats: printed badges {green 3, orange-brown 3}, pool {diplomacy 2, intrigue 2, psi 0, leadership 5}. Printed 3 has no pool counterpart (pool has 2, 2, 0, 5); the printed "+5" is an ability modifier and is not the printed badge value, so it must not be read as leadership 5 without a label to bind it.
3. deluxe record: no annotation, same text and stats - only the text differs (item 1).

Checked and not a difference: title ("General Franklin") agrees; type line ("Human Character") agrees with type CHARACTER, subtype CHARACTER_HUMAN, faction HUMAN; cost 8 agrees with pool cost 8; set PREMIERE agrees with the Premiere printing read.

## Proposed corrected record

```json
{"id":"char_general_franklin","title":"General Franklin","type":"CHARACTER","subtype":"CHARACTER_HUMAN","rarity":"UNCOMMON","faction":"HUMAN","set":"PREMIERE","imageKey":"general_franklin","text":"General Franklin gains +5 Leadership while leading a fleet that is supporting a Military conflict that targets a location.","traits":[],"printedBadges":[3,3],"printedBadgeColours":["green","orange-brown"],"cost":8,"diplomacy":2,"intrigue":2,"psi":0,"leadership":5,"isAmbassador":false,"_notes":"text is the printed rules text of record. The pool's Inner-Circle +1 Military ability is not printed on the card and is dropped from the proposal; that removal changes behaviour, so the engine owner must confirm it (flagged, not applied). Stats keep the pool values - badge-to-stat binding unresolved; printed leadership 5 is not adopted from the +5 ability line."}
```

The proposed record is a proposal. The rewrite row decides what is applied, and it is a separate claim on `resources`.
