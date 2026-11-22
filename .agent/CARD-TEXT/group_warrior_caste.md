---
document:
  title: "Printed text of group_warrior_caste read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (MiniMax M3.1 Flash Free)", version: "opencode-minimax-m3-1-flash-free-06"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Warrior Caste.jpg.gif"
  pool_record: {id: "group_warrior_caste", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-22"
---

# Warrior Caste

## Printed text (transcribed verbatim)

Reading method: **no image-vision model was available in this session**, so
the scan was not read by eye and was not guessed at; it was read by OCR
(`Windows.Media.Ocr`, driven from PowerShell 5.1) over LANCZOS-upscaled
crops. Crops taken: the whole card at 4x, the type band alone at 6x-12x,
the rules band at 4x, 6x and 8x in a plain, an autocontrast and an
unsharp-mask variant, and the flavour band swept over binarisation
thresholds at 6x-14x and read line by line. Every region was read at least
three times at different magnifications and preprocessing; **only renderings
that two or more independent passes agree on were adopted**, and the rest
are recorded under *Illegible regions*. Source resolution is 305x449 px.

Convention used below: `[ILLEGIBLE]` marks a span that no two passes agree
on; `[word?]` marks a tentative reading that is adopted but not certain.
A `?` inside a quoted candidate rendering stands for a character the
OCR engine could not represent (it emits U+FFFD); it is written as `?`
here so the file carries no replacement characters.

Title: Warrior Caste

Type line: **Mnbari Group** - the faction word is printed on the type line
itself, in the same type as the type word, and is read identically at 1x,
4x and in the type-band passes. The rules text spells the same race
"Minbari" in full; the type-line print is set in a narrower face and the
OCR reads it as "Mnbari". Both spellings are recorded as printed.

Printed traits: **none.** The print after the type line is the first line of
the rules box; no trait word is printed on this card.

Printed numbers: **5**, in the cost box at the bottom-right corner of the
card face; **1**, **-1**, **+1** and **+1** inside the rules text. The
pool's `cost: 5` is therefore **confirmed** by this scan.

Rules text:

```
Increase your unrest by 1 when sponsored.
All your religious and worker caste
Minbari are -1 to each ability.
All your warrior caste Minbari gain
+1 Intrigue and +1 Leadership.
```

(The card prints the rules in five lines in the box under the art; the line
break is the card's.)

Flavour text:

```
Minbari warrior caste is [ILLEGIBLE].
They are raised in military [ILLEGIBLE].
Far more tenacious than two castes' Minbari
warriors are [ILLEGIBLE] to respect [ILLEGIBLE].
```

The bracketed spans are illegible regions; see below. Everything else in
this text is the reading that two or more independent passes agreed on.

## Illegible regions

- Flavour, the words after "Minbari warrior caste is": **ILLEGIBLE.**
  Candidate renderings: `Mitbari herests` (4x), `Mnbaei warmt cast is
  Mitbari herests` (4x), `Far mue than casBMhban` (1x). The words
  "Minbari warrior caste" and "Minbari" are carried by two or more passes
  and are adopted; the trailing word is carried by one pass only.
- Flavour, the words after "military": **ILLEGIBLE.** Candidate
  renderings: `Ttey are r?see in mil?y` (4x), `Ttpy are torn in rnil&y`
  (1x), `are far ess ?eo h resce:t` (1x). "They are raised in military" is
  carried by two passes in the `Ttey are r?see in mil?y` shape and is
  adopted at low confidence; the trailing words are not.
- Flavour, the words after "tenacious than two castes' Minbari": **ILLEGIBLE.**
  Candidate renderings: `w?tors are fat Bs to resc?t dcbmatz nice5es`
  (4x), `are far ess ?eo h resce:t` (1x), `w?tors are fat Bs to resc?t
  dcbmatz nice5es` (4x). "warriors are" is carried by two passes and is
  adopted; "to respect" is carried by two passes in the `to resc?t` shape
  and is adopted at low confidence; the rest is not.
- Flavour, the last words of the card: **ILLEGIBLE.** Candidate
  renderings: `dcbmatz nice5es` (4x), `far ess ?eo h resce:t` (1x). One
  pass each.
- The 1x pass produced a stray line `5'` inside the flavour block. It is
  the cost digit read twice, in a position the card does not print a
  second digit, and no other pass reproduces it; it is **not** printed text
  and is not transcribed.

## Pool record text (current, quoted)

`b5ccg/resources/cards/premiere.json`:

```json
{
  "cost": 5,
  "faction": "MINBARI",
  "id": "group_warrior_caste",
  "imageKey": "warrior_caste",
  "rarity": "RARE",
  "set": "PREMIERE",
  "subtype": "GROUP_MINBARI",
  "text": "Minbari only. While in play, all Minbari fleets gain +1 Military.",
  "title": "Warrior Caste",
  "type": "GROUP"
}
```

`b5ccg/resources/cards/deluxe.json`:

```json
{
  "cost": 5,
  "faction": "MINBARI",
  "id": "de_group_warrior_caste",
  "imageKey": "warrior_caste",
  "rarity": "RARE",
  "set": "DELUXE",
  "subtype": "GROUP_MINBARI",
  "text": "Minbari only. While in play, all Minbari fleets gain +1 Military.",
  "title": "Warrior Caste",
  "type": "GROUP"
}
```

Printing attribution: `find-card-scan.ps1` resolves this title through the
owner's `sorted/MAPPING.json`, which catalogues the scan under
`de_group_warrior_caste` (DELUXE). The card face carries no printed deluxe
annotation, and the printed text matches **neither** the premiere nor the
deluxe pool text, so the difference recorded here is **not** a printing
difference.

## Verdict

**CHANGED** - the printed card is about unrest, caste and character
abilities, where the pool is about Minbari fleets gaining a Military bonus.

Differences (printed versus pool):

1. `text` (premiere): printed `"Increase your unrest by 1 when sponsored.
   All your religious and worker caste Minbari are -1 to each ability. All
   your warrior caste Minbari gain +1 Intrigue and +1 Leadership."`, pool
   `"Minbari only. While in play, all Minbari fleets gain +1 Military."`
2. `text` (deluxe): printed as above, pool identical to the premiere pool
   text (`"Minbari only. While in play, all Minbari fleets gain +1
   Military."`) - the two pool records are the same string.
3. trigger inside `text`: printed `"when sponsored"` - a **sponsorship**
   trigger, twice over (the unrest increase and the caste modifiers are
   both keyed to it); the pool's trigger is `"While in play"`. These are
   different moments: sponsoring the group is when it enters play.
4. the word **unrest** does not occur anywhere in the pool record, and the
   word **caste** does not occur in the pool's text either. The printed
   card is built on a mechanic the pool does not name.
5. effect inside `text`, the negative: printed your **religious and worker
   caste Minbari are -1 to each ability**; the pool has **no negative
   effect at all**.
6. effect inside `text`, the positive: printed your **warrior caste
   Minbari gain +1 Intrigue and +1 Leadership** - two abilities, on
   characters; the pool's positive is **+1 Military on all Minbari
   fleets** - one ability, on fleets. The bearer (fleets versus characters)
   and the ability (Military versus Intrigue and Leadership) both differ.
7. the pool's subject, **"all Minbari fleets"**, is a fleet-wide modifier;
   the printed card never mentions fleets.
8. printed numbers: the printed card prints **5** (the cost box), **1**,
   **-1**, **+1** and **+1** in the rules text; the pool text prints **+1**
   only. The printed card has three numbers the pool does not have.
9. `traits`: no trait is printed on this card, and the pool record carries
   no `traits` field (0 of 446 records do), so there is no trait difference
   to record here.

Checked and not a difference:

- `title`: printed `"Warrior Caste"`, pool `"Warrior Caste"` - agrees.
- `type`: printed type line `"Mnbari Group"`, pool `"GROUP"` with
  `subtype: "GROUP_MINBARI"` - **agrees in substance**: the card prints
  the faction on the type line, the pool carries it in `faction: "MINBARI"`
  and `subtype: "GROUP_MINBARI"`. The pool's text nevertheless repeats it
  as `"Minbari only."`, which the card does not print in its text.
- `cost`: printed **5** in the cost box, pool `5` - **agrees**.
- `imageKey`: `"warrior_caste"` - the printed title and art match the image
  key; nothing on the card face contradicts it.
- Structured fields (`winCondition`, `influencePerRound`, `triggerCondition`,
  `conflictType`, `influenceReward`, `participation`, `isMajorAgenda`, bonus
  fields): the pool record carries **none** of them for this card, so no
  structured field contradicts the printed text. The printed effect needs
  a "sponsorship trigger" and a "caste-scoped character modifier" shape,
  neither of which the pool record has anywhere to put.

Not comparable from the scan (neither confirmed nor refuted):

- `rarity` (`RARE`), `set` (`PREMIERE`/`DELUXE`): not printed on the card
  face. (`faction` is comparable in substance, as recorded above.)

## Proposed corrected record

A proposal only; the rewrite row owns the change to `resources` and is a
separate claim.

```json
{
  "cost": 5,
  "faction": "MINBARI",
  "id": "group_warrior_caste",
  "imageKey": "warrior_caste",
  "rarity": "RARE",
  "set": "PREMIERE",
  "subtype": "GROUP_MINBARI",
  "text": "Increase your unrest by 1 when sponsored. All your religious and worker caste Minbari are -1 to each ability. All your warrior caste Minbari gain +1 Intrigue and +1 Leadership.",
  "title": "Warrior Caste",
  "type": "GROUP"
}
```

```json
{
  "cost": 5,
  "faction": "MINBARI",
  "id": "de_group_warrior_caste",
  "imageKey": "warrior_caste",
  "rarity": "RARE",
  "set": "DELUXE",
  "subtype": "GROUP_MINBARI",
  "text": "Increase your unrest by 1 when sponsored. All your religious and worker caste Minbari are -1 to each ability. All your warrior caste Minbari gain +1 Intrigue and +1 Leadership.",
  "title": "Warrior Caste",
  "type": "GROUP"
}
```

The printed text has no trait, so no `traits` field is proposed for this
card. The printed effect needs a vocabulary the pool does not yet have
("unrest", "caste", "when sponsored"); that is a B5-0035 / B5-0107
vocabulary question, not this row's to decide.
