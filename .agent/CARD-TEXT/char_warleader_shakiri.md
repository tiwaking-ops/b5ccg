---
document:
  title: "Printed text of char_warleader_shakiri read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "freebuff-buffy-02", version: "freebuff-buffy-2026-10-25-b41"}
  prior_author_llm: {name: "hermes-beam-03", version: "reflection-beam-1.0-501b-a23b-free", extracted_date: "2026-10-23", note: "original record for this card; revised 2026-10-25 after an independent re-read of the scan by freebuff-buffy-02 (B5-0093 / card-text/b41). The original recorded the printed numbers as bare digits ('06, 01, 05, 11') without the ability identity; corrected here. Original authorship preserved, not overwritten."}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Warleader Shakiri.jpg.gif"
  pool_record: {id: "char_warleader_shakiri", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-25"
---

# Warleader Shakiri

## Printed text (transcribed verbatim)

Reading method: native vision read of the full scan, then LANCZOS crops re-read
independently — the left gem column at 10x/16x in colour and the text box at 4x
in greyscale with contrast+sharpen. Ability legend from the pinned rulebook
`BABYLON5_CCG_RULEBOOK.md` (Diplomacy green top, Intrigue blue upper middle,
Psi purple lower middle, Leadership orange bottom; unlisted ability = 0).

Title: Warleader Shakiri
Type line: Minbari Character
Cost (bottom-right medallion): 11
Printed numbers: cost 11; Diplomacy gem 5; Intrigue gem 1; Leadership gem 5; the digit 1 inside the rules text ("gains +1 Leadership"). No other digit is printed on the card.
Ability gems: green gem digit 5 top → Diplomacy 5; blue gem digit 1
upper-middle → Intrigue 1; orange gem digit 5 at the bottom → Leadership 5.
No purple gem → Psi 0.
Printed trait lines (bold, their own lines under the type line): Minbari
Warleader. / Warrior Caste.

Rules text:

Warleader Shakiri gains +1 Leadership while leading the Warleader's Fleet.

Flavour text:

Shakiri is the leader of the Minbari warrior caste. He deeply resents the religious caste for orchestrating the surrender at the Battle of the Line.
If given enough power, he is prepared to start a civil war to place the warrior caste in control of Minbar.

Set symbol: not readable on this scan — the bottom-left region is occupied by
the long flavour block; no set symbol could be identified there. Printing not
established by the image.

## Illegible regions

- Gem letter medallions: at the scan's resolution limit; ability identity read
  from gem colour and vertical position against the rulebook legend, digits
  legible. Recorded, not guessed.
- Set symbol: not present in the readable corner region (covered by flavour
  text); recorded as not established rather than guessed.

## Pool record (current, quoted)

> "Warrior Caste. While Warleader Shakiri is in your Ambassador Zone, all your Military conflicts gain +3. Shakiri may not move to Inner Circle."

Full pool record (premiere.json): `{"id":"char_warleader_shakiri","title":"Warleader Shakiri","type":"CHARACTER","subtype":"CHARACTER_MINBARI","rarity":"RARE","faction":"MINBARI","set":"PREMIERE","imageKey":"warleader_shakiri","text":"Warrior Caste. While Warleader Shakiri is in your Ambassador Zone, all your Military conflicts gain +3. Shakiri may not move to Inner Circle.","diplomacy":2,"intrigue":2,"psi":0,"leadership":7,"isAmbassador":false,"cost":11}`

Deluxe twin `de_char_warleader_shakiri` is identical except `set: "DELUXE"`
(no text-change annotation).

## Verdict

CHANGED - the printed card grants +1 Leadership only while leading a specific
fleet; the pool describes a +3-to-all-Military-conflicts bonus and a
move restriction that the printed card does not print, and all three abilities
differ.

Differences (printed versus pool):

1. rules text: printed "Minbari Warleader. Warrior Caste. Warleader Shakiri gains +1 Leadership while leading the Warleader's Fleet.", pool "Warrior Caste. While Warleader Shakiri is in your Ambassador Zone, all your Military conflicts gain +3. Shakiri may not move to Inner Circle." The pool's +3 Military bonus and its "may not move to Inner Circle" restriction appear nowhere on the printed card.
2. diplomacy: printed 5, pool 2.
3. intrigue: printed 1, pool 2.
4. leadership: printed 5 (base gem), pool 7. The printed card's conditional +1 Leadership while leading the Warleader's Fleet is a printed ability, not a base rating; whether the pool's 7 was derived from a different source cannot be determined from the scan.

Checked and not a difference: title ("Warleader Shakiri") agrees; type agrees in
substance (printed "Minbari Character" versus pool type CHARACTER / subtype
CHARACTER_MINBARI / faction MINBARI); cost 11 agrees; psi 0 agrees; the printed
trait line "Warrior Caste." agrees with the opening sentence of the pool text.

## Proposed corrected record

```json
{"id":"char_warleader_shakiri","title":"Warleader Shakiri","type":"CHARACTER","subtype":"CHARACTER_MINBARI","rarity":"RARE","faction":"MINBARI","set":"PREMIERE","imageKey":"warleader_shakiri","text":"Minbari Warleader. Warrior Caste. Warleader Shakiri gains +1 Leadership while leading the Warleader's Fleet.","traits":["Minbari Warleader","Warrior Caste"],"diplomacy":5,"intrigue":1,"psi":0,"leadership":5,"isAmbassador":false,"cost":11}
```

The proposed record is a proposal. The rewrite row decides what is applied, and
it is a separate claim on `resources`.
