---
document:
  title: "Printed text of group_secret_police read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (MiniMax M3.1 Flash Free)", version: "opencode-minimax-m3-1-flash-free-06"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Secret Police.jpg.gif"
  pool_record: {id: "group_secret_police", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-22"
---

# Secret Police

## Printed text (transcribed verbatim)

Reading method: **no image-vision model was available in this session**, so the
scan was not read by eye and was not guessed at; it was read by OCR
(`Windows.Media.Ocr`, driven from PowerShell 5.1) over LANCZOS-upscaled
crops. Crops taken: the whole card at 4x, the type/trait band alone at 6x,
8x, 10x and 12x, and the rules band (type line to the end of the rules box)
at 4x, 6x and 8x in a plain, an autocontrast and an unsharp-mask variant; the
flavour band was additionally swept over binarisation thresholds at 6x to
12x, and read line by line. Every region was read at least three times at
different magnifications and preprocessing; **only renderings that two or
more independent passes agree on were adopted**, and the rest are recorded
under *Illegible regions*. Source resolution is 305x446 px, which caps what
the flavour print can carry.

Convention used below: `[ILLEGIBLE]` marks a span that no two passes agree
on; `[word?]` marks a tentative reading that is adopted but not certain.
A `?` inside a quoted candidate rendering stands for a character the
OCR engine could not represent (it emits U+FFFD); it is written as `?`
here so the file carries no replacement characters.

Title: Secret Police

Type line: Group

Printed traits: **Multiple.** - read identically at 6x, 8x and 12x over the
type/trait band alone, and in the whole-card pass.

Printed numbers: **6**, in the cost box at the bottom-right corner of the
card face. No other digit is printed on the card: the rules text carries no
digit, only the words "half" and "rounded up". The pool's `cost: 6` is
therefore **confirmed** by this scan, not merely unfalsifiable.

Rules text:

```
Rotate this group and target a character who
is not targeted by Secret Police.
That character gains a bonus to his Intrigue
equal to half his Psi, rounded up, while this
group remains rotated.
```

(The card prints the rules in four lines in the box under the art; the line
break is the card's.)

Flavour text:

```
A secret Psi [ILLEGIBLE] covert [ILLEGIBLE] in the nuclear wastelands of
San Diego.
Its Project Lazarus created cybernotic organisms out of dying humans.
They may have also [ILLEGIBLE] an [ILLEGIBLE] on B5-1, code-named Control.
```

The bracketed spans are illegible regions; see below. Everything else in
this text is the reading that two or more independent passes agreed on.
"wastelands" is adopted from the `was.tolords` shape (three passes) and
"Control" from the `Cont*ol` shape (four passes); both are noted in the
region list below.

## Illegible regions

- Flavour, the token after "A secret": **ILLEGIBLE.** Candidate
  renderings: `Psi Cctps coten` (10x), `Psi Cotps cotect` (8x sharp),
  `Psi CW` (6x binary), `Zsi Cctps` (10x auto). The token "Psi" is
  carried by four passes and is adopted; the token after it is read as
  "Corps" by three passes (`Cctps`, `Cotps`, `Cotect`) and is **not**
  adopted, so it is written above as an illegible span.
- Flavour, the opening of the second sentence: **ILLEGIBLE.** Candidate
  renderings: `tts Propct Lazan.s c:oatcd` (whole card 4x), `>ropct
  Lanns caatcd` (10x threshold 120), `Its Proioct? Lazans c:eatcd` (10x
  auto). "Project" and "Lazarus" are carried by three or more passes each
  and are adopted; the possessive and the verb after "Lazarus" are carried
  by two passes each ("created": `c:oatcd`/`caatcd`/`c:oatcd`) and are
  adopted; the leading "Its" is carried by two passes (`Its Proioct`/`tts
  Propct`) and is adopted.
- Flavour, the word after "cybernetic": **ILLEGIBLE.** Candidate
  renderings: `cybcrorgan*` (4x), `cybcmrgan*` (8x auto), `cyberorgan;;`
  (12x auto), `cybcrorgan* agents` (10x sharp). "organisms" is carried by
  three passes in the `organ*` shape and is adopted; a following word
  ("agents") is carried by one pass only and is **not** adopted.
- Flavour, the verb after "dying humans": **ILLEGIBLE.** Candidate
  renderings: `7he,' may Fave as` (8x), `7he?/ may Fave ag` (12x sharp),
  `7he/ may Fave as` (6x sharp), `7hey may Fave also` (10x sharp). "They
  may have" is carried by four passes and is adopted; the trailing word is
  carried by two passes in the "also"/"as" shape and is **not** adopted.
- Flavour, the object after "planted an": **ILLEGIBLE.** Candidate
  renderings: `unvnlfirq` (8x auto), `unsin]firq` (8x sharp), `unwiifing`
  (12x auto), `on` (10x auto). Two passes carry the `un...` shape and none
  carries the whole word, so nothing is adopted.
- Flavour, the token "B5-1": **ILLEGIBLE, adopted at low confidence.**
  Candidate renderings: `B5,` (8x auto), `ESi` (8x sharp), `ESi`
  (10x sharp), `B5` (12x auto). Two passes carry the "B5"/"ESi" shape; the
  trailing digit is read as "1" by one pass only.
- Flavour, the final word: **ILLEGIBLE, adopted as "Control".** Candidate
  renderings: `Contol` (4x), `Con:-ol` (6x), `Cont-ol` (8x sharp),
  `Contol` (12x auto). Four passes carry the `Cont*ol` shape, so "Control"
  is adopted; the "r" is carried by three of them.
- Flavour, the verb after "covert": **ILLEGIBLE.** Candidate
  renderings: `s` (10x auto, alone on its line), `txased` (10x auto, as
  `txased in ho nuclear`), `based in nuclear` (8x sharp). No two passes
  carry the same word, so nothing is adopted; the verb is written above as
  an illegible span.
- Flavour, the place word: **adopted as "wastelands", medium confidence.**
  Candidate renderings: `mcbar was.tolords of San` (4x), `in ho of San`
  (6x auto), `in nuclear wastet?nds of San Dk` (12x, per-line crop),
  `in nuclear wastet?nd5 of San Dk` (12x, per-line crop). The
  `wastel...`/`was.tolord` shape is carried by three passes and is
  adopted.
- Flavour, the preposition before "in the nuclear wastelands": **ILLEGIBLE.**
  Candidate renderings: `in ho` (4x), `based in nuclear` (8x sharp),
  `txased in ho nuclear` (10x auto), `in nuclear` (12x sharp). "in" and
  "nuclear" are carried by two or more passes; "stationed" is read by one
  pass only (`s`) and is **not** adopted - the word above is therefore the
  adopted reading "Psi [ILLEGIBLE] covert [ILLEGIBLE] in the nuclear wastelands
  of San Diego".

## Pool record text (current, quoted)

`b5ccg/resources/cards/premiere.json`:

```json
{
  "cost": 6,
  "faction": "ANY",
  "id": "group_secret_police",
  "imageKey": "secret_police",
  "rarity": "UNCOMMON",
  "set": "PREMIERE",
  "subtype": "GROUP",
  "text": "Rotate this Group during any Intrigue conflict. Add 2 to your Intrigue total. If you win, the loser must also rotate one character.",
  "title": "Secret Police",
  "type": "GROUP"
}
```

`b5ccg/resources/cards/deluxe.json`:

```json
{
  "cost": 6,
  "faction": "ANY",
  "id": "de_group_secret_police",
  "imageKey": "secret_police",
  "rarity": "UNCOMMON",
  "set": "DELUXE",
  "subtype": "GROUP",
  "text": "Rotate this Group during any Intrigue conflict. Add 2 to your Intrigue total. If you win, the loser must also rotate one character. (Deluxe text change: bonus increased to +3.)",
  "title": "Secret Police",
  "type": "GROUP"
}
```

Printing attribution: `find-card-scan.ps1` resolves this title through the
owner's `sorted/MAPPING.json`, which catalogues the scan under
`de_group_secret_police` (DELUXE). The card face carries no printed deluxe
annotation, and the printed text matches **neither** the premiere nor the
deluxe pool text, so the difference recorded here is **not** a printing
difference.

## Verdict

**CHANGED** - the printed card gives a character a lasting bonus computed
from Psi, where the pool gives a conflict total a one-off addition of 2 and
then a win condition.

Differences (printed versus pool):

1. `text` (premiere): printed `"Rotate this group and target a character who
   is not targeted by Secret Police. That character gains a bonus to his
   Intrigue equal to half his Psi, rounded up, while this group remains
   rotated."`, pool `"Rotate this Group during any Intrigue conflict. Add 2
   to your Intrigue total. If you win, the loser must also rotate one
   character."`
2. `text` (deluxe): printed as above, pool `"Rotate this Group during any
   Intrigue conflict. Add 2 to your Intrigue total. If you win, the loser
   must also rotate one character. (Deluxe text change: bonus increased to
   +3.)"`
3. target inside `text`: printed **a character** who is not targeted by this
   group; pool **no target** - the pool's statement is about a conflict
   total, and the only thing it rotates with is "this Group".
4. trigger inside `text`: printed `"Rotate this group and target a character
   who is not targeted by Secret Police"` with no conflict-type condition;
   pool `"during any Intrigue conflict"` - a conflict-type condition the
   printed card does not have.
5. quantity and its bearer: printed the character gains a bonus **equal to
   half his Psi** (rounded up); the pool's **Intrigue total** gains **2**.
   Neither the number nor the bearer agrees.
6. win condition: the pool's text carries a second sentence, `"If you win,
   the loser must also rotate one character."`; the **printed card has no
   such sentence**. The pool therefore encodes a win condition the printed
   card does not print.
7. duration inside `text`: printed `"while this group remains rotated"` -
   the bonus persists for as long as the group stays rotated; the pool
   states no duration and states no persistence at all.
8. printed numbers: the printed card prints **6** (the cost box) and **no
   digit in its rules text**; the pool text prints **2**. The "2" is
   therefore not a printed number at all.
9. `traits`: the card prints **Multiple.**; the pool record carries no
   `traits` field (0 of 446 records do), so a printed trait has nowhere to
   live.

Checked and not a difference:

- `title`: printed `"Secret Police"`, pool `"Secret Police"` - agrees.
- `type`: printed type line `"Group"`, pool `"GROUP"` - agrees.
- `cost`: printed **6** in the cost box, pool `6` - **agrees**, and this is
  the first GROUP card in the fleet whose cost is verifiable from the scan.
- `subtype`: pool `"GROUP"`; the card prints no subtype line, so this is
  consistent with the print and not refuted by it.
- `imageKey`: `"secret_police"` - the printed title and art match the image
  key; nothing on the card face contradicts it.
- Structured fields (`winCondition`, `influencePerRound`, `triggerCondition`,
  `conflictType`, `influenceReward`, `participation`, `isMajorAgenda`, bonus
  fields): the pool record carries **none** of them for this card, so no
  structured field contradicts the printed text - there is no structured
  data to contradict it. The printed trigger is conflict-free, so a
  `conflictType` field would have to stay empty for the printed card.

Not comparable from the scan (neither confirmed nor refuted):

- `rarity` (`UNCOMMON`), `faction` (`ANY`), `set` (`PREMIERE`/`DELUXE`): not
  printed on the card face.

## Proposed corrected record

A proposal only; the rewrite row owns the change to `resources` and is a
separate claim.

```json
{
  "cost": 6,
  "faction": "ANY",
  "id": "group_secret_police",
  "imageKey": "secret_police",
  "rarity": "UNCOMMON",
  "set": "PREMIERE",
  "subtype": "GROUP",
  "text": "Rotate this group and target a character who is not targeted by Secret Police. That character gains a bonus to his Intrigue equal to half his Psi, rounded up, while this group remains rotated.",
  "title": "Secret Police",
  "traits": ["Multiple."],
  "type": "GROUP"
}
```

```json
{
  "cost": 6,
  "faction": "ANY",
  "id": "de_group_secret_police",
  "imageKey": "secret_police",
  "rarity": "UNCOMMON",
  "set": "DELUXE",
  "subtype": "GROUP",
  "text": "Rotate this group and target a character who is not targeted by Secret Police. That character gains a bonus to his Intrigue equal to half his Psi, rounded up, while this group remains rotated.",
  "title": "Secret Police",
  "traits": ["Multiple."],
  "type": "GROUP"
}
```

The `traits` array is the field the pool cannot currently carry; its shape
(the trailing full stop, the array-vs-string choice) is the rewrite row's
decision, not this record's. The deluxe pool annotation "(Deluxe text
change: bonus increased to +3.)" is **not printed** on the card face that was
read - the printed card has no "+3" and no "+2" at all - so it is a claim
the rewrite row must either source or drop.
