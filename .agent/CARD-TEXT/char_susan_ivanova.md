---
document:
  title: "Printed text of char_susan_ivanova read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "freebuff-buffy-02", version: "freebuff-buffy-2026-10-25-b41"}
  prior_author_llm: {name: "hermes-beam-03", version: "reflection-beam-1.0-501b-a23b-free", extracted_date: "2026-10-23", note: "original record for this card; revised 2026-10-25 after an independent re-read of the scan by freebuff-buffy-02 (B5-0093 / card-text/b41). The original placed the flavour biography inside Rules text and recorded 'Flavour text: None'; that separation defect is corrected here. Original authorship preserved, not overwritten."}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Susan Ivanova.jpg.gif"
  pool_record: {id: "char_susan_ivanova", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-25"
---

# Susan Ivanova

## Printed text (transcribed verbatim)

Reading method: native vision read of the full scan, then LANCZOS crops re-read
independently — the left gem column at 10x/16x in colour and the text box at 4x
in greyscale with contrast+sharpen. Ability legend from the pinned rulebook
`BABYLON5_CCG_RULEBOOK.md` (Diplomacy green top, Intrigue blue upper middle,
Psi purple lower middle, Leadership orange bottom; unlisted ability = 0).

Title: Susan Ivanova
Type line: Human Character
Cost (bottom-right medallion): 4
Printed numbers: cost 4; Diplomacy gem 1; Leadership gem 3. No other digit is printed on the card.
Ability gems: green gem digit 1 in the top position → Diplomacy 1; orange/red
gem digit 3 at the bottom → Leadership 3. No blue or purple gem →
Intrigue 0, Psi 0.
Printed trait line: none as a bold caste/trait line; the card instead prints a
single centred qualifier line in the rules box (below).

Rules text:

Human Ambassador's Assistant.

Flavour text:

Lt. Commander Susan Ivanova is Babylon 5's first officer.
Born in the Russian Consortium, she joined EarthForce when her brother Ganya was killed during the Earth-Minbari War.
She served at the Io Transfer Station under the command of John Sheridan.

Set symbol: not visible on this scan in the corner region read; printing not
established by the image. `find-card-scan.ps1` maps this title to the Premiere
id only (no Deluxe record exists).

## Illegible regions

- Gem letter medallions: at the scan's resolution limit; ability identity read
  from gem colour and vertical position against the rulebook legend, digits
  legible. Recorded, not guessed.

## Pool record (current, quoted)

> "While Susan Ivanova is in your Inner Circle, your fleets gain +2 Military in conflicts you initiate."

Full pool record (premiere.json): `{"id":"char_susan_ivanova","title":"Susan Ivanova","type":"CHARACTER","subtype":"CHARACTER_HUMAN","rarity":"FIXED","faction":"HUMAN","set":"PREMIERE","imageKey":"susan_ivanova","text":"While Susan Ivanova is in your Inner Circle, your fleets gain +2 Military in conflicts you initiate.","diplomacy":3,"intrigue":3,"psi":0,"leadership":5,"isAmbassador":false,"cost":4}`

Deluxe twin: none (this title has no record in deluxe.json).

## Verdict

CHANGED - the printed card grants no +2 Military fleet bonus at all; it is an
ambassador's assistant (a role the pool has no field for), and the pool grants
two abilities the printed card does not list.

Differences (printed versus pool):

1. rules text: printed "Human Ambassador's Assistant.", pool "While Susan Ivanova is in your Inner Circle, your fleets gain +2 Military in conflicts you initiate." The pool's fleet-Military bonus appears nowhere on the printed card.
2. ambassador's-assistant role: the printed card states the assistant role, which the rulebook gives gameplay effect (ambassadors' assistants may rotate to give +1 Diplomacy, Intrigue and Leadership, or to reduce a sponsorship cost — rulebook "ambassadors' assistants" section). The pool has no field for this role; `isAmbassador: false` is true but does not carry it.
3. diplomacy: printed 1, pool 3.
4. intrigue: printed 0 (no blue gem), pool 3.
5. leadership: printed 3, pool 5.

Checked and not a difference: title ("Susan Ivanova") agrees; type agrees in
substance (printed "Human Character" versus pool type CHARACTER / subtype
CHARACTER_HUMAN / faction HUMAN); cost 4 agrees; psi 0 agrees.

## Proposed corrected record

```json
{"id":"char_susan_ivanova","title":"Susan Ivanova","type":"CHARACTER","subtype":"CHARACTER_HUMAN","rarity":"FIXED","faction":"HUMAN","set":"PREMIERE","imageKey":"susan_ivanova","text":"Human Ambassador's Assistant.","traits":["Human Ambassador's Assistant"],"diplomacy":1,"intrigue":0,"psi":0,"leadership":3,"isAmbassador":false,"isAmbassadorsAssistant":true,"cost":4}
```

`isAmbassadorsAssistant` is a proposed NEW field: the pool has no field that
carries the printed assistant role. The proposed record is a proposal; the
rewrite row decides what is applied, and it is a separate claim on `resources`.
