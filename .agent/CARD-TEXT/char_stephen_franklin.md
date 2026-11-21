---
document:
  title: "Printed text of char_stephen_franklin read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "freebuff-buffy-02", version: "freebuff-buffy-2026-10-25-b41"}
  prior_author_llm: {name: "hermes-beam-03", version: "reflection-beam-1.0-501b-a23b-free", extracted_date: "2026-10-23", note: "original record for this card; revised 2026-10-25 after an independent re-read of the scan by freebuff-buffy-02 (B5-0093 / card-text/b41). Original authorship preserved, not overwritten."}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Stephen Franklin.jpg.gif"
  pool_record: {id: "char_stephen_franklin", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-25"
---

# Stephen Franklin

## Printed text (transcribed verbatim)

Reading method: native vision read of the full scan, then LANCZOS crops re-read
independently — the left gem column at 10x/16x in colour and the text box at 4x
in greyscale with contrast+sharpen. Ability legend from the pinned rulebook
`BABYLON5_CCG_RULEBOOK.md` (Diplomacy green top, Intrigue blue upper middle,
Psi purple lower middle, Leadership orange bottom; unlisted ability = 0).

Title: Stephen Franklin
Type line: Human Character
Cost (bottom-right medallion): 5
Printed numbers: cost 5; Intrigue gem 3. No other digit is printed on the card (the rules text spells "two severe damage tokens" in words).
Ability gems: ONE blue gem, digit 3, in the upper-middle position → Intrigue 3.
No green, purple or orange gem → Diplomacy 0, Psi 0, Leadership 0.
Printed trait line: none (the card prints no bold trait line).

Rules text:

Rotate to remove all damage tokens from a character who has not been neutralized, or up to two severe damage tokens from a neutralized character.
Any player may rotate Stephen Franklin as an action to heal the player's ambassador (as above) if the ambassador is injured.

Flavour text:

Dr. Stephen Franklin is a specialist in xenobiology, which is what attracted him to Babylon 5.
During the Earth-Minbari War, he destroyed his notes on Minbari biology rather than let them be used for biological warfare.

Set symbol: not visible on this scan in the corner region read; printing not
established by the image. `find-card-scan.ps1` maps this title to the Premiere
id only (no Deluxe record exists).

## Illegible regions

- Gem letter medallions: at the scan's resolution limit; ability identity read
  from gem colour and vertical position against the rulebook legend, digit
  legible. Recorded, not guessed.

## Pool record (current, quoted)

> "While Stephen Franklin is in your Inner Circle, once per round you may heal one face-down character in your Inner Circle for free."

Full pool record (premiere.json): `{"id":"char_stephen_franklin","title":"Stephen Franklin","type":"CHARACTER","subtype":"CHARACTER_HUMAN","rarity":"FIXED","faction":"HUMAN","set":"PREMIERE","imageKey":"stephen_franklin","text":"While Stephen Franklin is in your Inner Circle, once per round you may heal one face-down character in your Inner Circle for free.","diplomacy":3,"intrigue":2,"psi":0,"leadership":3,"isAmbassador":false,"cost":5}`

Deluxe twin: none (this title has no record in deluxe.json).

## Verdict

CHANGED - the pool describes a different healing effect (a free once-per-round
heal of a face-down character) than the printed card (a rotation that removes
damage tokens, plus an ambassador-healing action usable by ANY player), and the
pool grants two abilities the printed card does not list.

Differences (printed versus pool):

1. rules text: printed "Rotate to remove all damage tokens from a character who has not been neutralized, or up to two severe damage tokens from a neutralized character. Any player may rotate Stephen Franklin as an action to heal the player's ambassador (as above) if the ambassador is injured.", pool "While Stephen Franklin is in your Inner Circle, once per round you may heal one face-down character in your Inner Circle for free."
2. diplomacy: printed 0 (no green gem), pool 3.
3. intrigue: printed 3, pool 2.
4. leadership: printed 0 (no orange gem), pool 3.

Checked and not a difference: title ("Stephen Franklin") agrees; type agrees in
substance (printed "Human Character" versus pool type CHARACTER / subtype
CHARACTER_HUMAN / faction HUMAN); cost 5 agrees; psi 0 agrees.

## Proposed corrected record

```json
{"id":"char_stephen_franklin","title":"Stephen Franklin","type":"CHARACTER","subtype":"CHARACTER_HUMAN","rarity":"FIXED","faction":"HUMAN","set":"PREMIERE","imageKey":"stephen_franklin","text":"Rotate to remove all damage tokens from a character who has not been neutralized, or up to two severe damage tokens from a neutralized character. Any player may rotate Stephen Franklin as an action to heal the player's ambassador (as above) if the ambassador is injured.","traits":[],"diplomacy":0,"intrigue":3,"psi":0,"leadership":0,"isAmbassador":false,"cost":5}
```

The proposed record is a proposal. The rewrite row decides what is applied, and
it is a separate claim on `resources`.
