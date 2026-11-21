---
document:
  title: "Printed text of char_durlan read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "freebuff-buffy-01", version: "buffy-freebuff-2026-10-26-01"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Durlan.jpg.gif"
  pool_record: {id: "char_durlan", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
  supersedes: "pre-batch record authored by hermes-beam-03 (2026-10-23); this is an independent re-transcription from the scan for B5-0088, the earlier authorship is named here rather than overwritten silently"
---

# Durlan

## Printed text (transcribed verbatim)

Reading method: native vision read of the full scan (305x442), then LANCZOS
upscales of the left badge column (6x, 12x, 18x, 26x, 30x) and of the cost
corner (7x-9x) to confirm every printed number; crops kept in
`.agent/CARD-TEXT/.work-b36/`. No OCR, no reading carried over from another card.

Title: Durlan
Type line: Minbari Character
Printed numbers:
- cost orb, bottom right: 8
- left-edge badges, top to bottom: green 6, blue 1
- each badge digit is preceded by a small circled glyph (see Illegible regions)

Printed traits: none on a separate trait line. The rules box prints
"Grey Council Member." and "Worker Caste." as standing lines above the
ability - both are printed qualifiers the pool has no field for.

Rules text:
Grey Council Member.
Worker Caste.
Rotate to give a character +1 Leadership for the rest of the turn.

Flavour text:
Like the other castes, the worker caste holds three seats on the Minbari Grey Council. Because they tend to go about their business, their voice is not often heard on the Council. Some feel they should be heard more often.

## Illegible regions

- Small circled glyph in front of each badge digit: UNRESOLVED. Tried: native
  read, LANCZOS 6x-30x crops, grayscale autocontrast, brightness-mask render.
  Candidates: leading digit ("0") or a letter initial. Adopted: none; the
  single large digit is recorded as the printed value.
- Green badge digit, candidate "5": a first full-card read at 305x442 gave 5;
  three upscaled reads (12x, 18x, 30x) and the pre-batch record all gave 6.
  Adopted: 6, because it is the reading of every upscaled crop; candidate 5 is
  recorded rather than discarded.
- Badge colour to stat name: no label printed on the card. Not adopted.

## Pool record text (current, quoted)

> Minbari character. Supporting role only.

Full pool record: `{"id":"char_durlan","title":"Durlan","type":"CHARACTER","subtype":"CHARACTER_MINBARI","rarity":"COMMON","faction":"MINBARI","set":"PREMIERE","imageKey":"durlan","text":"Minbari character. Supporting role only.","diplomacy":2,"intrigue":2,"psi":1,"leadership":1,"isAmbassador":false,"cost":8}`

The deluxe record `de_char_durlan` carries the same text and stats, no deluxe
annotation.

## Verdict

CHANGED - the printed card has a Grey Council / Worker Caste identity and a
rotate ability; the pool replaces both with an invented "Supporting role only"
restriction, and the printed numbers do not reconcile with the pool stats.

Differences (printed versus pool):

1. rules text: printed "Grey Council Member. / Worker Caste. / Rotate to give a character +1 Leadership for the rest of the turn.", pool "Minbari character. Supporting role only." The printed ability is absent from the pool; the pool's "Supporting role only." restriction is printed nowhere on the card.
2. printed qualifier "Grey Council Member." - no pool field carries it.
3. printed qualifier "Worker Caste." - no pool field carries it.
4. printed numbers vs structured stats: printed badges {green 6, blue 1}, pool {diplomacy 2, intrigue 2, psi 1, leadership 1}. Printed 6 has no pool counterpart (pool maximum is 2); printed 1 could match psi 1 or leadership 1, but the card prints no label, so the binding is not adopted.

Checked and not a difference: title ("Durlan") agrees; type line ("Minbari Character") agrees with type CHARACTER, subtype CHARACTER_MINBARI, faction MINBARI; cost 8 agrees with pool cost 8; set PREMIERE agrees with the Premiere printing read.

## Proposed corrected record

```json
{"id":"char_durlan","title":"Durlan","type":"CHARACTER","subtype":"CHARACTER_MINBARI","rarity":"COMMON","faction":"MINBARI","set":"PREMIERE","imageKey":"durlan","text":"Grey Council Member.\nWorker Caste.\nRotate to give a character +1 Leadership for the rest of the turn.","traits":["Grey Council Member","Worker Caste"],"printedBadges":[6,1],"printedBadgeColours":["green","blue"],"cost":8,"diplomacy":2,"intrigue":2,"psi":1,"leadership":1,"isAmbassador":false,"_notes":"text is the printed rules text of record; the pool's 'Supporting role only.' is not printed on the card and is dropped from the proposal. Stats keep the pool values - the badge-to-stat binding is unresolved and was not rewritten (see Illegible regions). traits is carried because the pool has no traits field."}
```

The proposed record is a proposal. The rewrite row decides what is applied, and it is a separate claim on `resources`.
