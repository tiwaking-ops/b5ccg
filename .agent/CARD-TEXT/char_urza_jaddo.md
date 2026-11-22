---
document:
  title: "Printed text of char_urza_jaddo read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "freebuff-buffy-02", version: "freebuff-buffy-2026-10-25-b41"}
  prior_author_llm: {name: "hermes-beam-03", version: "reflection-beam-1.0-501b-a23b-free", extracted_date: "2026-10-23", note: "original record for this card; revised 2026-10-25 after an independent re-read of the scan by freebuff-buffy-02 (B5-0093 / card-text/b41). The original recorded the printed numbers as bare digits ('06, 01, 04, 10') without the ability identity; corrected here. Original authorship preserved, not overwritten."}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Urza Jaddo.jpg.gif"
  pool_record: {id: "char_urza_jaddo", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-25"
---

# Urza Jaddo

## Printed text (transcribed verbatim)

Reading method: native vision read of the full scan, then LANCZOS crops re-read
independently — the left gem column at 10x/16x in colour and the text box at 4x
in greyscale with contrast+sharpen. Ability legend from the pinned rulebook
`BABYLON5_CCG_RULEBOOK.md` (Diplomacy green top, Intrigue blue upper middle,
Psi purple lower middle, Leadership orange bottom; unlisted ability = 0).

Title: Urza Jaddo
Type line: Centauri Character
Cost (bottom-right medallion): 10
Printed numbers: cost 10; Diplomacy gem 5; Intrigue gem 1; Leadership gem 4; the digits 1 and 3 inside the rules text ("loses 1 power for each 3 Shadow Marks"). No other digit is printed on the card.
Ability gems: green gem digit 5 top → Diplomacy 5; blue gem digit 1
upper-middle → Intrigue 1; orange gem digit 4 at the bottom (letter medallion
resolves as "L") → Leadership 4. No purple gem → Psi 0.
Printed trait line: none (no bold trait line on this card).

Rules text:

The Centauri player loses 1 power for each 3 Shadow Marks in his faction while Urza Jaddo is in play.

Flavour text:

"How fitting you should die with a song on your lips."
– Urza Jaddo, in a surprise greeting to Londo Mollari

Set symbol: not visible on this scan in the corner region read; printing not
established by the image. `find-card-scan.ps1` maps this title to the Premiere
id only (no Deluxe record exists).

## Illegible regions

- Gem letter medallions: at the scan's resolution limit; ability identity read
  from gem colour and vertical position against the rulebook legend (the
  orange/Leadership "L" was the most resolvable), digits legible. Recorded,
  not guessed.

## Pool record (current, quoted)

> "Centauri character. Supporting role only."

Full pool record (premiere.json): `{"id":"char_urza_jaddo","title":"Urza Jaddo","type":"CHARACTER","subtype":"CHARACTER_CENTAURI","rarity":"FIXED","faction":"CENTAURI","set":"PREMIERE","imageKey":"urza_jaddo","text":"Centauri character. Supporting role only.","diplomacy":3,"intrigue":3,"psi":0,"leadership":2,"isAmbassador":false,"cost":10}`

Deluxe twin: none (this title has no record in deluxe.json).

## Verdict

CHANGED - the printed card carries a continuous Shadow-Mark power drain that
the pool's "Supporting role only." paraphrase does not express, and all three
printed abilities differ from the pool.

Differences (printed versus pool):

1. rules text: printed "The Centauri player loses 1 power for each 3 Shadow Marks in his faction while Urza Jaddo is in play.", pool "Centauri character. Supporting role only."
2. diplomacy: printed 5, pool 3.
3. intrigue: printed 1, pool 3.
4. leadership: printed 4, pool 2.

Checked and not a difference: title ("Urza Jaddo") agrees; type agrees in
substance (printed "Centauri Character" versus pool type CHARACTER / subtype
CHARACTER_CENTAURI / faction CENTAURI); cost 10 agrees; psi 0 agrees.

## Proposed corrected record

```json
{"id":"char_urza_jaddo","title":"Urza Jaddo","type":"CHARACTER","subtype":"CHARACTER_CENTAURI","rarity":"FIXED","faction":"CENTAURI","set":"PREMIERE","imageKey":"urza_jaddo","text":"The Centauri player loses 1 power for each 3 Shadow Marks in his faction while Urza Jaddo is in play.","traits":[],"diplomacy":5,"intrigue":1,"psi":0,"leadership":4,"isAmbassador":false,"cost":10}
```

The proposed record is a proposal. The rewrite row decides what is applied, and
it is a separate claim on `resources`.
