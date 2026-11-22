---
document:
  title: "Printed text of char_elric read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "freebuff-buffy-01", version: "buffy-freebuff-2026-10-26-01"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Elric.jpg.gif"
  pool_record: {id: "char_elric", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
  supersedes: "pre-batch record authored by hermes-beam-03 (2026-10-23); this is an independent re-transcription from the scan for B5-0088, the earlier authorship is named here rather than overwritten silently"
---

# Elric

## Printed text (transcribed verbatim)

Reading method: native vision read of the full scan (305x440), then LANCZOS
upscales of the left badge column (6x, 18x, 26x) and of the cost corner
(7x-9x) to confirm every printed number; crops kept in
`.agent/CARD-TEXT/.work-b36/`. No OCR, no reading carried over from another card.

Title: Elric
Type line: Neutral Character
Printed numbers:
- cost orb, bottom right: 7
- left-edge badges: green 4 only (one badge on this card)
- the badge digit is preceded by a small circled glyph (see Illegible regions)
- no other digit is printed on the card

Printed traits: none on a separate trait line. The rules box prints
"Techno-mage." and "Treat Elric as a Seeress." as standing qualifiers.

Rules text:
Techno-mage.
Treat Elric as a Seeress.
Discard Elric if the Shadow War has started.
Discard Elric if you have any Shadow Marks or Vorlon Marks.

Flavour text:
"Do not meddle in the affairs of wizards for they are subtle and quick to anger."
- Elric, quoting J.R.R. Tolkein

## Illegible regions

- Small circled glyph in front of the badge digit: UNRESOLVED. Tried: native
  read, LANCZOS 6x/18x/26x crops, grayscale autocontrast. Candidates: leading
  digit ("0") or a letter initial ("D"). Adopted: none; the single large digit
  is recorded as the printed value.
- Badge colour to stat name: no label printed on the card. Not adopted.

## Pool record text (current, quoted)

> Technomage. May be recruited by any faction. While in Inner Circle, once per game you may return all cards in your discard pile to your draw pile (shuffle).

Full pool record: `{"id":"char_elric","title":"Elric","type":"CHARACTER","subtype":"CHARACTER_NEUTRAL","rarity":"RARE","faction":"NEUTRAL","set":"PREMIERE","imageKey":"elric","text":"Technomage. May be recruited by any faction. While in Inner Circle, once per game you may return all cards in your discard pile to your draw pile (shuffle).","diplomacy":5,"intrigue":4,"psi":5,"leadership":3,"isAmbassador":false,"cost":7}`

The deluxe record `de_char_elric` carries the same text plus an annotation:
"(Deluxe text change: clarified this ability may only trigger once per game
even if Elric leaves and returns.)" - not printed on the scan read; recorded
as an unverified claim, not printed text.

## Verdict

CHANGED - three of the four printed rules lines have no counterpart in the
pool, and the pool's abilities are printed nowhere on the card.

Differences (printed versus pool):

1. rules text: printed "Techno-mage. / Treat Elric as a Seeress. / Discard Elric if the Shadow War has started. / Discard Elric if you have any Shadow Marks or Vorlon Marks.", pool "Technomage. May be recruited by any faction. / While in Inner Circle, once per game you may return all cards in your discard pile to your draw pile (shuffle)." The Seeress treatment, the Shadow War discard condition and the Shadow/Vorlon Marks discard condition are all missing from the pool; "May be recruited by any faction." and the discard-pile reset ability are printed nowhere on the card.
2. printed qualifier "Techno-mage." vs pool token "Technomage" - hyphenation differs (spelling, not a rules difference; recorded so the rewrite row can choose the printed form).
3. printed numbers vs structured stats: printed badge {green 4}, pool {diplomacy 5, intrigue 4, psi 5, leadership 3}. The card prints one badge where the pool carries four stats; printed 4 could match intrigue 4, but the card prints no label, so the binding is not adopted.
4. deluxe annotation "(Deluxe text change: clarified this ability may only trigger once per game even if Elric leaves and returns.)" is an unverified claim, not printed text of the scan read.

Checked and not a difference: title ("Elric") agrees; type line ("Neutral Character") agrees with type CHARACTER, subtype CHARACTER_NEUTRAL, faction NEUTRAL; cost 7 agrees with pool cost 7; set PREMIERE agrees with the Premiere printing read.

## Proposed corrected record

```json
{"id":"char_elric","title":"Elric","type":"CHARACTER","subtype":"CHARACTER_NEUTRAL","rarity":"RARE","faction":"NEUTRAL","set":"PREMIERE","imageKey":"elric","text":"Techno-mage.\nTreat Elric as a Seeress.\nDiscard Elric if the Shadow War has started.\nDiscard Elric if you have any Shadow Marks or Vorlon Marks.","traits":["Techno-mage","Seeress"],"printedBadges":[4],"printedBadgeColours":["green"],"cost":7,"diplomacy":5,"intrigue":4,"psi":5,"leadership":3,"isAmbassador":false,"_notes":"text is the printed rules text of record; the pool's 'May be recruited by any faction.' and discard-pile reset ability are not printed on the card. Stats keep the pool values - the badge-to-stat binding is unresolved and was not rewritten. traits is carried because the pool has no traits field. The deluxe once-per-game note stays an unverified claim, not text."}
```

The proposed record is a proposal. The rewrite row decides what is applied, and it is a separate claim on `resources`.
