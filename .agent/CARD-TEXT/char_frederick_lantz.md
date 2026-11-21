---
document:
  title: "Printed text of char_frederick_lantz read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "freebuff-buffy-01", version: "buffy-freebuff-2026-10-26-01"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Frederick Lantz.jpg.gif"
  pool_record: {id: "char_frederick_lantz", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
  supersedes: "pre-batch record authored by hermes-beam-03 (2026-10-23); this is an independent re-transcription from the scan for B5-0088, the earlier authorship is named here rather than overwritten silently"
---

# Frederick Lantz

## Printed text (transcribed verbatim)

Reading method: native vision read of the full scan (305x447), then LANCZOS
upscales: left badge column at 6x/18x/26x, cost corner at 7x-9x, rules and
flavour box at 5x; crops kept in `.agent/CARD-TEXT/.work-b36/`. No OCR, no
reading carried over from another card.

Title: Frederick Lantz
Type line: Human Character
Printed numbers:
- cost orb, bottom right: 9
- left-edge badges: green 7 only (one badge on this card)
- the badge digit is preceded by a small circled glyph (see Illegible regions)

Printed traits: none on a separate trait line and none printed as a qualifier.

Rules text:
If there are any conflicts in play which can raise tension that Frederick Lantz can oppose, Frederick Lantz must oppose one. You cannot pass until he has done so.

Flavour text:
Frederick Lantz is a regional director of the Ministry of Peace. He believes in appeasement of an aggressor to achieve peace. His approach may undermine Babylon 5's attempts to stop aggression by other races.

## Illegible regions

- Small circled glyph in front of the badge digit: UNRESOLVED. Tried: native
  read, LANCZOS 6x/18x/26x crops, grayscale autocontrast. Candidates: leading
  digit ("0") or a letter initial. Adopted: none; the single large digit is
  recorded as the printed value.
- Badge colour to stat name: no label printed on the card. Not adopted.

## Pool record text (current, quoted)

> Human character. While in Inner Circle, gain 1 additional Influence from Diplomacy conflicts.

Full pool record: `{"id":"char_frederick_lantz","title":"Frederick Lantz","type":"CHARACTER","subtype":"CHARACTER_HUMAN","rarity":"FIXED","faction":"HUMAN","set":"PREMIERE","imageKey":"frederick_lantz","text":"Human character. While in Inner Circle, gain 1 additional Influence from Diplomacy conflicts.","diplomacy":4,"intrigue":2,"psi":0,"leadership":2,"isAmbassador":false,"cost":9}`

The deluxe record `de_char_frederick_lantz` carries the same text plus an
annotation: "(Deluxe: this bonus applies to conflicts you initiate or join as
supporter.)" - not printed on the scan read; recorded as an unverified claim,
not printed text.

## Verdict

CHANGED - the printed card is a forced-opposition restriction; the pool
replaces it with an Inner-Circle influence bonus that is printed nowhere.

Differences (printed versus pool):

1. rules text: printed "If there are any conflicts in play which can raise tension that Frederick Lantz can oppose, Frederick Lantz must oppose one. You cannot pass until he has done so.", pool "Human character. While in Inner Circle, gain 1 additional Influence from Diplomacy conflicts." The printed mandatory-opposition rule and the pass lockout are missing from the pool; the Inner-Circle influence bonus is printed nowhere on the card.
2. printed numbers vs structured stats: printed badge {green 7}, pool {diplomacy 4, intrigue 2, psi 0, leadership 2}. The card prints one badge where the pool carries four stats; printed 7 has no pool counterpart (pool maximum is 4).
3. deluxe annotation "(Deluxe: this bonus applies to conflicts you initiate or join as supporter.)" is an unverified claim, not printed text of the scan read.

Checked and not a difference: title ("Frederick Lantz") agrees; type line ("Human Character") agrees with type CHARACTER, subtype CHARACTER_HUMAN, faction HUMAN; cost 9 agrees with pool cost 9; set PREMIERE agrees with the Premiere printing read.

## Proposed corrected record

```json
{"id":"char_frederick_lantz","title":"Frederick Lantz","type":"CHARACTER","subtype":"CHARACTER_HUMAN","rarity":"FIXED","faction":"HUMAN","set":"PREMIERE","imageKey":"frederick_lantz","text":"If there are any conflicts in play which can raise tension that Frederick Lantz can oppose, Frederick Lantz must oppose one. You cannot pass until he has done so.","traits":[],"printedBadges":[7],"printedBadgeColours":["green"],"cost":9,"diplomacy":4,"intrigue":2,"psi":0,"leadership":2,"isAmbassador":false,"_notes":"text is the printed rules text of record. The pool's Inner-Circle influence bonus is not printed on the card and is dropped from the proposal; that removal changes behaviour, so the engine owner must confirm it (flagged, not applied). Stats keep the pool values - badge-to-stat binding unresolved. The deluxe supporter note stays an unverified claim."}
```

The proposed record is a proposal. The rewrite row decides what is applied, and it is a separate claim on `resources`.
