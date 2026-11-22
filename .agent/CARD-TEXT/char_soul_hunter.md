---
document:
  title: "Printed text of char_soul_hunter read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "freebuff-buffy-02", version: "freebuff-buffy-2026-10-25-b41"}
  prior_author_llm: {name: "hermes-beam-03", version: "reflection-beam-1.0-501b-a23b-free", extracted_date: "2026-10-23", note: "original record for this card; revised 2026-10-25 after an independent re-read of the scan by freebuff-buffy-02 (B5-0093 / card-text/b41). Original authorship preserved, not overwritten."}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Soul Hunter.jpg.gif"
  pool_record: {id: "char_soul_hunter", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-25"
---

# Soul Hunter

## Printed text (transcribed verbatim)

Reading method: native vision read of the full scan, then LANCZOS crops re-read
independently — the left gem column at 10x/16x in colour and the text box at 4x
in greyscale with contrast+sharpen. Ability legend from the pinned rulebook
`BABYLON5_CCG_RULEBOOK.md` (Diplomacy green top, Intrigue blue upper middle,
Psi purple lower middle, Leadership orange bottom; unlisted ability = 0).

Title: Soul Hunter
Type line: Neutral Character
Cost (bottom-right medallion): 9
Printed numbers: cost 9; Diplomacy gem 2. No other digit is printed on the card (the rules text spells out its quantities in words).
Ability gems: ONE green gem, digit 2, top position → Diplomacy 2.
No blue, purple or orange gem → Intrigue 0, Psi 0, Leadership 0.
Printed trait line: the bold "**Soul Hunter**." that opens the rules text is
the character's own name used as the standard bold lead-in, not a trait; the
card prints no separate trait line.

Rules text:

**Soul Hunter.** Cannot be sponsored by the Minbari faction. Rotate to cause the top character in another player's discard pile to become a supporting character for you for the rest of the turn. At the end of the turn, return him to the same discard pile. If the character is Limited, no other copy of that character may be in play.

Flavour text:

The Soul Hunters were present at the death of the great Minbari leader, Dukhat.
They were prevented from reaching him only because the Minbari erected a wall of bodies to keep them out.

Set symbol: the bottom-left corner of this scan is blank; no set symbol is
visible, so the printing this scan shows is not established by the image.

## Illegible regions

- Gem letter medallions: at the scan's resolution limit; ability identity read
  from gem colour and vertical position against the rulebook legend, digit
  legible. Recorded, not guessed.
- Set symbol: ABSENT/blank as noted above.

## Pool record (current, quoted)

> "May be recruited by any faction. While in Inner Circle, Aftermath cards cost your opponents 1 extra Influence."

Full pool record (premiere.json): `{"id":"char_soul_hunter","title":"Soul Hunter","type":"CHARACTER","subtype":"CHARACTER_NEUTRAL","rarity":"UNCOMMON","faction":"NEUTRAL","set":"PREMIERE","imageKey":"soul_hunter","text":"May be recruited by any faction. While in Inner Circle, Aftermath cards cost your opponents 1 extra Influence.","diplomacy":2,"intrigue":3,"psi":4,"leadership":1,"isAmbassador":false,"cost":9}`

Deluxe twin `de_char_soul_hunter` is identical except `set: "DELUXE"` (no
text-change annotation).

## Verdict

CHANGED - the pool describes a different and contradictory effect (it says the
card may be recruited by ANY faction; the printed card says it CANNOT be
sponsored by the Minbari), and the pool grants three abilities the printed card
does not list.

Differences (printed versus pool):

1. rules text: printed "Soul Hunter. Cannot be sponsored by the Minbari faction. Rotate to cause the top character in another player's discard pile to become a supporting character for you for the rest of the turn. At the end of the turn, return him to the same discard pile. If the character is Limited, no other copy of that character may be in play.", pool "May be recruited by any faction. While in Inner Circle, Aftermath cards cost your opponents 1 extra Influence." The pool's first sentence directly contradicts the printed card's sponsorship restriction, and the pool's Aftermath-cost effect appears nowhere on the printed card.
2. intrigue: printed 0 (no blue gem), pool 3.
3. psi: printed 0 (no purple gem), pool 4.
4. leadership: printed 0 (no orange gem), pool 1.

Checked and not a difference: title ("Soul Hunter") agrees; type agrees in
substance (printed "Neutral Character" versus pool type CHARACTER / subtype
CHARACTER_NEUTRAL / faction NEUTRAL); cost 9 agrees; diplomacy 2 agrees; the
printed text references the "Limited" trait as a keyword for other cards, which
is not a trait of this card.

## Proposed corrected record

```json
{"id":"char_soul_hunter","title":"Soul Hunter","type":"CHARACTER","subtype":"CHARACTER_NEUTRAL","rarity":"UNCOMMON","faction":"NEUTRAL","set":"PREMIERE","imageKey":"soul_hunter","text":"Cannot be sponsored by the Minbari faction. Rotate to cause the top character in another player's discard pile to become a supporting character for you for the rest of the turn. At the end of the turn, return him to the same discard pile. If the character is Limited, no other copy of that character may be in play.","traits":[],"diplomacy":2,"intrigue":0,"psi":0,"leadership":0,"isAmbassador":false,"cost":9}
```

The proposed record is a proposal. The rewrite row decides what is applied, and
it is a separate claim on `resources`.
