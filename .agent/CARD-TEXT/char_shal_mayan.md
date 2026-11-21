---
document:
  title: "Printed text of char_shal_mayan read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "freebuff-buffy-02", version: "freebuff-buffy-2026-10-25-b41"}
  prior_author_llm: {name: "hermes-beam-03", version: "reflection-beam-1.0-501b-a23b-free", extracted_date: "2026-10-23", note: "original record for this card; revised 2026-10-25 after an independent re-read of the scan by freebuff-buffy-02 (B5-0093 / card-text/b41). Original authorship preserved, not overwritten."}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Shal Mayan.jpg.gif"
  pool_record: {id: "char_shal_mayan", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-25"
---

# Shal Mayan

## Printed text (transcribed verbatim)

Reading method: native vision read of the full scan, then LANCZOS crops re-read
independently — the left gem column at 10x/16x in colour and the text box at 4x
in greyscale with contrast+sharpen. Ability legend taken from the pinned
rulebook `BABYLON5_CCG_RULEBOOK.md` ("Abilities" paragraph: Diplomacy is Green
(Top), Intrigue is Blue (Upper Middle), Psi is Purple (Lower Middle),
Leadership is Orange at the Bottom); the rulebook also states a character with
no listed rating in an ability has 0 in that ability.

Title: Shal Mayan
Type line: Minbari Character
Cost (bottom-right medallion): 5
Printed numbers: cost 5; Diplomacy gem 1; the digit 5 inside the rules text ("apply 5 influence"). No other digit is printed on the card.
Ability gems: ONE green gem, digit 1, in the top position → Diplomacy 1.
No blue, purple or orange gem is present → Intrigue 0, Psi 0, Leadership 0.
Printed trait line (bold, its own line under the type line): Religious Caste.

Rules text:

Rotate Shal and apply 5 influence to ready a rotated Inner Circle character. The effect of that character's action is not cancelled.
If the character participated in a conflict, he cannot participate in that same conflict.

Flavour text:

Shal Mayan is a famous Minbari poet and writer of Ti'Lar.
She has travelled widely, and believes that all sentient beings are best defined by their capacity and need for love.

Set symbol: the bottom-left corner of this scan is blank; no Premiere/Deluxe set
symbol is visible, so the printing this scan shows is not established by the
image. (The scan resolves through `find-card-scan.ps1` to `de_char_shal_mayan`,
a Deluxe mapping, but that is a filename mapping, not a reading of the card.)

## Illegible regions

- Gem letter medallions: the small letter disc to the left of each ability gem
  is at the resolution limit of the 305-px scan and could not be read as a
  letter. Ability identity is established by gem COLOUR plus vertical position
  against the rulebook legend, and the digit is legible. Recorded, not guessed.
- Set symbol: ABSENT/blank as noted above; recorded rather than inferred.

## Pool record (current, quoted)

> "Minbari character. Supporting role only."

Full pool record (premiere.json): `{"id":"char_shal_mayan","title":"Shal Mayan","type":"CHARACTER","subtype":"CHARACTER_MINBARI","rarity":"FIXED","faction":"MINBARI","set":"PREMIERE","imageKey":"shal_mayan","text":"Minbari character. Supporting role only.","diplomacy":3,"intrigue":2,"psi":2,"leadership":1,"isAmbassador":false,"cost":5}`

Deluxe twin `de_char_shal_mayan` differs only in `set` and in an annotation
carried inside its text: "(Deluxe text change: Shal Mayan now also adds 1 to
your Diplomacy when in Supporting Role.)" with `diplomacy: 4`. That annotation
is an UNVERIFIED CLAIM recorded in the pool, not printed text read from any
scan; nothing on this scan supports or contradicts it.

## Verdict

CHANGED - the pool text is a paraphrase of a different effect, the pool grants
three abilities the printed card does not list, and the printed trait has no
pool field.

Differences (printed versus pool):

1. rules text: printed "Religious Caste. Rotate Shal and apply 5 influence to ready a rotated Inner Circle character. The effect of that character's action is not cancelled. If the character participated in a conflict, he cannot participate in that same conflict.", pool "Minbari character. Supporting role only."
2. diplomacy: printed 1, pool 3.
3. intrigue: printed 0 (no blue gem), pool 2.
4. psi: printed 0 (no purple gem), pool 2.
5. leadership: printed 0 (no orange gem), pool 1.
6. printed trait: printed bold trait line "Religious Caste."; the pool has no `traits` field at all (0 of 446 records carry one — .agent/CARD-TEXT/README.md section 3), so the trait is unrepresented.

Checked and not a difference: title ("Shal Mayan") agrees; type agrees in
substance (printed "Minbari Character" versus pool type CHARACTER /
subtype CHARACTER_MINBARI / faction MINBARI); cost 5 agrees; `isAmbassador`
false is consistent with the card printing no ambassador role; rarity and set
are not readable from the scan.

## Proposed corrected record

```json
{"id":"char_shal_mayan","title":"Shal Mayan","type":"CHARACTER","subtype":"CHARACTER_MINBARI","rarity":"FIXED","faction":"MINBARI","set":"PREMIERE","imageKey":"shal_mayan","text":"Religious Caste. Rotate Shal and apply 5 influence to ready a rotated Inner Circle character. The effect of that character's action is not cancelled. If the character participated in a conflict, he cannot participate in that same conflict.","traits":["Religious Caste"],"diplomacy":1,"intrigue":0,"psi":0,"leadership":0,"isAmbassador":false,"cost":5}
```

The proposed record is a proposal. The rewrite row decides what is applied, and
it is a separate claim on `resources`. The Deluxe annotation remains an
unverified claim and must not be promoted into printed text.
