---
document:
  title: "Printed text of char_tupari read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "freebuff-buffy-02", version: "freebuff-buffy-2026-10-25-b41"}
  prior_author_llm: {name: "hermes-beam-03", version: "reflection-beam-1.0-501b-a23b-free", extracted_date: "2026-10-23", note: "original record for this card; revised 2026-10-25 after an independent re-read of the scan by freebuff-buffy-02 (B5-0093 / card-text/b41). Original authorship preserved, not overwritten."}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Tu Pari.jpg.gif"
  pool_record: {id: "char_tupari", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-25"
---

# Tu'Pari

## Printed text (transcribed verbatim)

Reading method: native vision read of the full scan, then LANCZOS crops re-read
independently — the left gem column at 10x/16x in colour and the text box at 4x
in greyscale with contrast+sharpen, plus a 12x corner crop for the set symbol.
Ability legend from the pinned rulebook `BABYLON5_CCG_RULEBOOK.md` (Diplomacy
green top, Intrigue blue upper middle, Psi purple lower middle, Leadership
orange bottom; unlisted ability = 0).

Title: Tu'Pari
Type line: Narn Character
Cost (bottom-right medallion): 9
Printed numbers: cost 9; Diplomacy gem 3; Intrigue gem 6; the digit 8 inside the rules text ("apply 8 influence"). No other digit is printed on the card.
Ability gems: green gem digit 3 top position → Diplomacy 3; blue gem digit 6
upper-middle → Intrigue 6. No purple or orange gem → Psi 0, Leadership 0.
Printed trait line: none (no bold caste/trait line; the pool's "Thenta Makur
assassin" appears only in the flavour).

Rules text:

Rotate Tu'Pari and apply 8 influence to attack any character using whichever of the target's abilities is highest (target's choice if there is a tie).
Any character in the target character's faction may attack Tu'Pari in return.

Flavour text:

Tu'Pari is a member of the Thenta Makur assassin's guild on Nam.
He sometimes travels under the guise of a diplomatic courier.
He kills on commission from the guild.

Set symbol: an eight-point starburst symbol is printed at the bottom-left of
this scan (visible in the corner crop).

## Illegible regions

- Gem letter medallions: at the scan's resolution limit; ability identity read
  from gem colour and vertical position against the rulebook legend, digits
  legible. Recorded, not guessed.
- Note on a printed word: the flavour prints "guild on NAM" (two letters, "Nam"),
  not "Narn". Recorded as printed; it may be a printing error on the physical
  card, but it is what the scan shows.

## Pool record (current, quoted)

> "Thenta Makur assassin. When Tu'Pari participates in an Intrigue conflict, if you win, the losing player must discard one character from their Inner Circle."

Full pool record (premiere.json): `{"id":"char_tupari","title":"Tu'Pari","type":"CHARACTER","subtype":"CHARACTER_NARN","rarity":"RARE","faction":"NARN","set":"PREMIERE","imageKey":"tupari","text":"Thenta Makur assassin. When Tu'Pari participates in an Intrigue conflict, if you win, the losing player must discard one character from their Inner Circle.","diplomacy":1,"intrigue":6,"psi":0,"leadership":2,"isAmbassador":false,"cost":9}`

Deluxe twin `de_char_tupari` carries an annotation inside its text: "(Deluxe
text change: the discarded character may be chosen by the winner, not the
loser.)". That annotation is an UNVERIFIED CLAIM recorded in the pool, not
printed text read from any scan; nothing on this scan supports or contradicts
it.

## Verdict

CHANGED - the printed card is a paid Rotate attack action; the pool describes a
win-triggered discard. Diplomacy and Leadership also differ.

Differences (printed versus pool):

1. rules text: printed "Rotate Tu'Pari and apply 8 influence to attack any character using whichever of the target's abilities is highest (target's choice if there is a tie). Any character in the target character's faction may attack Tu'Pari in return.", pool "Thenta Makur assassin. When Tu'Pari participates in an Intrigue conflict, if you win, the losing player must discard one character from their Inner Circle."
2. diplomacy: printed 3, pool 1.
3. leadership: printed 0 (no orange gem), pool 2.
4. printed trait/lore line: the pool's opening "Thenta Makur assassin." is printed only in the flavour of the card, not as a rules trait line; the pool has no `traits` field to carry such a line anyway.

Checked and not a difference: title ("Tu'Pari") agrees; type agrees in substance
(printed "Narn Character" versus pool type CHARACTER / subtype CHARACTER_NARN /
faction NARN); cost 9 agrees; intrigue 6 agrees; psi 0 agrees; rarity RARE and
faction are unverifiable from the scan but not contradicted.

## Proposed corrected record

```json
{"id":"char_tupari","title":"Tu'Pari","type":"CHARACTER","subtype":"CHARACTER_NARN","rarity":"RARE","faction":"NARN","set":"PREMIERE","imageKey":"tupari","text":"Rotate Tu'Pari and apply 8 influence to attack any character using whichever of the target's abilities is highest (target's choice if there is a tie). Any character in the target character's faction may attack Tu'Pari in return.","traits":[],"diplomacy":3,"intrigue":6,"psi":0,"leadership":0,"isAmbassador":false,"cost":9}
```

The proposed record is a proposal. The rewrite row decides what is applied, and
it is a separate claim on `resources`. The Deluxe annotation stays an
unverified claim and must not be promoted into printed text.
