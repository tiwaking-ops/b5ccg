---
document:
  title: "Printed text of char_talon read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "freebuff-buffy-02", version: "freebuff-buffy-2026-10-25-b41"}
  prior_author_llm: {name: "hermes-beam-03", version: "reflection-beam-1.0-501b-a23b-free", extracted_date: "2026-10-23", note: "original record for this card; revised 2026-10-25 after an independent re-read of the scan by freebuff-buffy-02 (B5-0093 / card-text/b41). The original recorded the printed numbers as bare digits ('0, 4, 7') without the ability identity; corrected here. Original authorship preserved, not overwritten."}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Ta Lon.jpg.gif"
  pool_record: {id: "char_talon", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-25"
---

# Ta'Lon

## Printed text (transcribed verbatim)

Reading method: native vision read of the full scan, then LANCZOS crops re-read
independently — the left gem column at 10x/16x in colour (plus a 24x
re-crop of the single gem to settle its digit) and the text box at 4x in
greyscale with contrast+sharpen. Ability legend from the pinned rulebook
`BABYLON5_CCG_RULEBOOK.md` (Diplomacy green top, Intrigue blue upper middle,
Psi purple lower middle, Leadership orange bottom; unlisted ability = 0).

Title: Ta'Lon
Type line: Narn Character
Cost (bottom-right medallion): 7
Printed numbers: cost 7; Intrigue gem 4; the digit 4 inside the rules text ("gains +4 Intrigue"). No other digit is printed on the card.
Ability gems: ONE blue gem, digit 4, in the upper-middle position → Intrigue 4.
No green, purple or orange gem → Diplomacy 0, Psi 0, Leadership 0.
Printed trait line: none (no bold trait line on this card).

Rules text:

Rotate Ta'Lon while one of your characters is the target of an Intrigue conflict. That character gains +4 Intrigue.

Flavour text:

A Narn fighter pilot, Ta'Lon was captured by a Streib ship but freed with the help of fellow captive John Sheridan.
Assigned as a bodyguard to councilor Na'Far, he chose to stay on Babylon 5 to assist G'Kar and work for the cause of freedom.

Set symbol: an eight-point starburst symbol is printed at the bottom-left of
this scan (visible in the corner crop).

## Illegible regions

- Gem letter medallions: at the scan's resolution limit; ability identity read
  from gem colour and vertical position against the rulebook legend, digit 4
  confirmed at 24x magnification. Recorded, not guessed.

## Pool record (current, quoted)

> "While Ta'Lon is in your Inner Circle, your ambassador cannot be targeted by Intrigue conflicts."

Full pool record (premiere.json): `{"id":"char_talon","title":"Ta'Lon","type":"CHARACTER","subtype":"CHARACTER_NARN","rarity":"FIXED","faction":"NARN","set":"PREMIERE","imageKey":"talon","text":"While Ta'Lon is in your Inner Circle, your ambassador cannot be targeted by Intrigue conflicts.","diplomacy":2,"intrigue":4,"psi":0,"leadership":3,"isAmbassador":false,"cost":7}`

Deluxe twin: none (this title has no record in deluxe.json).

## Verdict

CHANGED - the printed card has an active Rotate ability (+4 Intrigue to a
targeted character) that the pool's passive ambassador-protection text does not
describe, and the pool grants two abilities the printed card does not list.

Differences (printed versus pool):

1. rules text: printed "Rotate Ta'Lon while one of your characters is the target of an Intrigue conflict. That character gains +4 Intrigue.", pool "While Ta'Lon is in your Inner Circle, your ambassador cannot be targeted by Intrigue conflicts."
2. diplomacy: printed 0 (no green gem), pool 2.
3. leadership: printed 0 (no orange gem), pool 3.

Checked and not a difference: title ("Ta'Lon") agrees; type agrees in substance
(printed "Narn Character" versus pool type CHARACTER / subtype CHARACTER_NARN /
faction NARN); cost 7 agrees; intrigue 4 agrees (the one ability the pool gets
right); psi 0 agrees.

## Proposed corrected record

```json
{"id":"char_talon","title":"Ta'Lon","type":"CHARACTER","subtype":"CHARACTER_NARN","rarity":"FIXED","faction":"NARN","set":"PREMIERE","imageKey":"talon","text":"Rotate Ta'Lon while one of your characters is the target of an Intrigue conflict. That character gains +4 Intrigue.","traits":[],"diplomacy":0,"intrigue":4,"psi":0,"leadership":0,"isAmbassador":false,"cost":7}
```

The proposed record is a proposal. The rewrite row decides what is applied, and
it is a separate claim on `resources`.
