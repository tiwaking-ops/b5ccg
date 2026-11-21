---
document:
  title: "Printed text of char_vir_cotto read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "freebuff-buffy-02", version: "freebuff-buffy-2026-10-25-b41"}
  prior_author_llm: {name: "hermes-beam-03", version: "reflection-beam-1.0-501b-a23b-free", extracted_date: "2026-10-23", note: "original record for this card; revised 2026-10-25 after an independent re-read of the scan by freebuff-buffy-02 (B5-0093 / card-text/b41). The original placed the flavour quotation inside Rules text, recorded 'Flavour text: None', and its Proposed corrected record JSON was invalid (unescaped quotation marks). All three corrected here. Original authorship preserved, not overwritten."}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Vir Cotto.jpg.gif"
  pool_record: {id: "char_vir_cotto", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-25"
---

# Vir Cotto

## Printed text (transcribed verbatim)

Reading method: native vision read of the full scan, then LANCZOS crops re-read
independently — the left gem column at 10x/16x in colour and the text box at 4x
in greyscale with contrast+sharpen, plus a 12x corner crop for the set symbol.
Ability legend from the pinned rulebook `BABYLON5_CCG_RULEBOOK.md` (Diplomacy
green top, Intrigue blue upper middle, Psi purple lower middle, Leadership
orange bottom; unlisted ability = 0).

Title: Vir Cotto
Type line: Centauri Character
Cost (bottom-right medallion): 3
Printed numbers: cost 3; Diplomacy gem 2; Intrigue gem 1. No other digit is printed on the card.
Ability gems: green gem digit 2 top → Diplomacy 2; blue gem digit 1
upper-middle → Intrigue 1. No purple or orange gem → Psi 0, Leadership 0.
Printed trait line: none as a bold caste line; the card prints a single
centred qualifier line in the rules box (below).

Rules text:

Centauri Ambassador's Assistant.

Flavour text:

"Some favors come at too high a price."
– Vir Cotto

Set symbol: an eight-point starburst symbol is printed at the bottom-left of
this scan (visible in the corner region of the full scan).

## Illegible regions

- Gem letter medallions: at the scan's resolution limit; ability identity read
  from gem colour and vertical position against the rulebook legend, digits
  legible. Recorded, not guessed.

## Pool record (current, quoted)

> "Centauri character. When Vir Cotto is in your Inner Circle, your ambassador is immune to Intrigue conflicts."

Full pool record (premiere.json): `{"id":"char_vir_cotto","title":"Vir Cotto","type":"CHARACTER","subtype":"CHARACTER_CENTAURI","rarity":"FIXED","faction":"CENTAURI","set":"PREMIERE","imageKey":"vir_cotto","text":"Centauri character. When Vir Cotto is in your Inner Circle, your ambassador is immune to Intrigue conflicts.","diplomacy":3,"intrigue":1,"psi":0,"leadership":2,"isAmbassador":false,"cost":3}`

Deluxe twin: none (this title has no record in deluxe.json).

## Verdict

CHANGED - the printed card is the Centauri ambassador's assistant (a role the
pool has no field for); the pool instead invents a passive ambassador immunity
that the card does not print, and two abilities differ.

Differences (printed versus pool):

1. rules text: printed "Centauri Ambassador's Assistant.", pool "Centauri character. When Vir Cotto is in your Inner Circle, your ambassador is immune to Intrigue conflicts." The immunity effect appears nowhere on the printed card.
2. ambassador's-assistant role: printed explicitly; the rulebook gives assistants gameplay effect (rotate to give the ambassador +1 Diplomacy, Intrigue and Leadership, or to reduce a sponsorship cost). The pool has no field for the role; `isAmbassador: false` is true but does not carry it.
3. diplomacy: printed 2, pool 3.
4. leadership: printed 0 (no orange gem), pool 2.

Checked and not a difference: title ("Vir Cotto") agrees; type agrees in
substance (printed "Centauri Character" versus pool type CHARACTER / subtype
CHARACTER_CENTAURI / faction CENTAURI); cost 3 agrees; intrigue 1 agrees;
psi 0 agrees.

## Proposed corrected record

```json
{"id":"char_vir_cotto","title":"Vir Cotto","type":"CHARACTER","subtype":"CHARACTER_CENTAURI","rarity":"FIXED","faction":"CENTAURI","set":"PREMIERE","imageKey":"vir_cotto","text":"Centauri Ambassador's Assistant.","traits":["Centauri Ambassador's Assistant"],"diplomacy":2,"intrigue":1,"psi":0,"leadership":0,"isAmbassador":false,"isAmbassadorsAssistant":true,"cost":3}
```

`isAmbassadorsAssistant` is a proposed NEW field: the pool has no field that
carries the printed assistant role. The proposed record is a proposal; the
rewrite row decides what is applied, and it is a separate claim on `resources`.
