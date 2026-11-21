---
document:
  title: "Printed text of char_talia_winters read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "freebuff-buffy-02", version: "freebuff-buffy-2026-10-25-b41"}
  prior_author_llm: {name: "hermes-beam-03", version: "reflection-beam-1.0-501b-a23b-free", extracted_date: "2026-10-23", note: "original record for this card; revised 2026-10-25 after an independent re-read of the scan by freebuff-buffy-02 (B5-0093 / card-text/b41). Original authorship preserved, not overwritten."}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Talia Winters.jpg.gif"
  pool_record: {id: "char_talia_winters", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-25"
---

# Talia Winters

## Printed text (transcribed verbatim)

Reading method: native vision read of the full scan, then LANCZOS crops re-read
independently — the left gem column at 10x/16x in colour and the text box at 4x
in greyscale with contrast+sharpen. Ability legend from the pinned rulebook
`BABYLON5_CCG_RULEBOOK.md` (Diplomacy green top, Intrigue blue upper middle,
Psi purple lower middle, Leadership orange bottom; unlisted ability = 0).

Title: Talia Winters
Type line: Human Character
Cost (bottom-right medallion): 6
Printed numbers: cost 6; Diplomacy gem 1; Psi gem 5; the digit 5 again inside the flavour ("She has a P5 telepathic rating"). No other digit is printed on the card.
Ability gems: green gem digit 1 top position → Diplomacy 1; purple gem digit 5
in the lower-middle position (its letter medallion reads "P") → Psi 5. No blue
or orange gem → Intrigue 0, Leadership 0.
Printed trait line: none (no bold trait line; the card prints a single centred
rules line below).

Rules text:

Talia Winters cannot attack.

Flavour text:

Talia Winters was appointed Babylon 5's commercial telepath after Lyta Alexander was recalled. She has a P5 telepathic rating.
At age five, she was taken from her parents and raised by the Psi Corps.

Set symbol: not visible on this scan in the corner region read; printing not
established by the image. `find-card-scan.ps1` maps this title to the Premiere
id only (no Deluxe record exists).

## Illegible regions

- Gem letter medallions: at the scan's resolution limit except the purple gem,
  whose "P" is resolvable. Ability identity read from gem colour and vertical
  position against the rulebook legend; digits legible. Recorded, not guessed.
- The printed Psi digit is independently corroborated by the card's own flavour
  line "She has a P5 telepathic rating."

## Pool record (current, quoted)

> "Talia Winters may participate in Psi conflicts for any faction."

Full pool record (premiere.json): `{"id":"char_talia_winters","title":"Talia Winters","type":"CHARACTER","subtype":"CHARACTER_HUMAN","rarity":"FIXED","faction":"HUMAN","set":"PREMIERE","imageKey":"talia_winters","text":"Talia Winters may participate in Psi conflicts for any faction.","diplomacy":2,"intrigue":3,"psi":4,"leadership":2,"isAmbassador":false,"cost":6}`

Deluxe twin: none (this title has no record in deluxe.json).

## Verdict

CHANGED - the printed card says the opposite of the pool: the pool says she MAY
participate in Psi conflicts for any faction; the printed card says she CANNOT
ATTACK at all. Every ability except cost also differs.

Differences (printed versus pool):

1. rules text: printed "Talia Winters cannot attack.", pool "Talia Winters may participate in Psi conflicts for any faction."
2. diplomacy: printed 1, pool 2.
3. intrigue: printed 0 (no blue gem), pool 3.
4. psi: printed 5, pool 4.
5. leadership: printed 0 (no orange gem), pool 2.

Checked and not a difference: title ("Talia Winters") agrees; type agrees in
substance (printed "Human Character" versus pool type CHARACTER / subtype
CHARACTER_HUMAN / faction HUMAN); cost 6 agrees.

## Proposed corrected record

```json
{"id":"char_talia_winters","title":"Talia Winters","type":"CHARACTER","subtype":"CHARACTER_HUMAN","rarity":"FIXED","faction":"HUMAN","set":"PREMIERE","imageKey":"talia_winters","text":"Talia Winters cannot attack.","traits":[],"diplomacy":1,"intrigue":0,"psi":5,"leadership":0,"isAmbassador":false,"cost":6}
```

The proposed record is a proposal. The rewrite row decides what is applied, and
it is a separate claim on `resources`.
