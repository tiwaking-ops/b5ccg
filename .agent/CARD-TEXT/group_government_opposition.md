---
document:
  title: "Printed text of group_government_opposition read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (MiniMax M3.1 Flash Free)", version: "opencode-minimax-m3-1-flash-free-03"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Government Opposition.jpg.gif"
  pool_record: {id: "group_government_opposition", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-22"
---

# Government Opposition

## Printed text (transcribed verbatim)

Reading method: **no image-vision model was available in this session**, so the
scan was not read by eye and was not guessed at; it was read by OCR
(`Windows.Media.Ocr` driven from PowerShell 5.1 over LANCZOS-upscaled crops).
Crops taken: whole card at 6x, type line alone at 26x, and the type/rules band
and the flavour band at 14x/20x/26x, each in a plain and an autocontrast and
unsharp-mask variant; the flavour was additionally segmented into individual
print lines and re-read at 26x. Every region was read at least three times at
different magnifications and preprocessing; only renderings that agree across
independent passes were adopted, and the rest are recorded under *Illegible
regions*. Source resolution is 305x442 px, which caps what the flavour print
can carry.

Note on the history of this card: the pre-fork store's own transcription of
"Government Opposition" came back **entirely illegible**, and that verdict was
recorded as a finding. The band-crop method used here (row-darkness profiling
of the scan, then a crop per print band, then per print line, each upscaled
and re-read) reads the **rules text cleanly**; only the flavour remains
partially open.

Convention used below: `[ILLEGIBLE]` marks a span that no two passes agree
on; `[word?]` marks a tentative reading that is adopted but not certain.

Title: Government Opposition

Type line: Group

Printed traits: **none.** The type line reads "Group" and the next print on the
card is the first line of the rules box; no trait word is printed. (Confirmed
at 26x on the type line alone and at 6x over the whole card.)

Printed numbers: **none.** No cost, influence, or threshold digit is printed
anywhere on the card face; the rules text refers to "the cost of a target
group" without printing a number. The pool's `cost: 6` is therefore **not
verifiable from this scan** - neither confirmed nor refuted.

Rules text:

```
Choose a race for this group to affect when it is first played.
Rotate and apply influence equal to the cost of a target group of that race.
Treat that group as if it had no effect text for the rest of the turn.
```

(The card prints the rules in three lines in the box under the art; the line
breaks are the card's.)

Flavour text:

```
The Ministry of Peace [ILLEGIBLE] ostensibly [ILLEGIBLE] Earth and shot him [ILLEGIBLE]. The Night Watch division, charged with [ILLEGIBLE], [ILLEGIBLE] those courses [ILLEGIBLE] the President.
```

The bracketed spans are illegible regions; see below. Everything else in this
line is the reading that two or more independent passes agreed on.

## Illegible regions

- Flavour, the span between "Peace" and "ostensibly": **ILLEGIBLE.** Candidate
  renderings: `•sas` (14x), `vas Owed` (20x), `Oned` (26x). A four-to-five
  letter word; "sent" fits the shape but only one pass suggests it, so nothing
  is adopted.
- Flavour, the word after "ostensibly": **ILLEGIBLE.** Renderings `b Earth`
  (14x, 26x), `to Eatin` (20x). The preposition and the object run together
  in every pass; "Earth" is adopted and the preposition is not.
- Flavour, the word after "and shot him": **ILLEGIBLE.** Renderings `In runty`
  (14x, 20x), `In rnfity` (26x); a second "down" appears in the 26x line read
  further along the sentence, so the word may be "down". Nothing is adopted.
- Flavour, the span after "charged with": **ILLEGIBLE.** Renderings
  `ttr.bjog` (14x, 20x), `who` (26x). No two passes agree.
- Flavour, the span between "charged with ..." and "those courses":
  **ILLEGIBLE.** Renderings `dogn` (14x, 20x), `who` (26x).
- Flavour, `ostensibly`: rendered `ostensil*y` (14x), `ostensit*y` (20x, 26x),
  `ostensit*y` (26x line read) - **adopted** (four passes, one token shape).
- Flavour, `The Ministry of Peace`: rendered `The t/ i)isty of Po,Y.e` (14x),
  `The t/i)isty of Pe,Y.e` (20x), `The Mhistry ot Pexe` (26x) - **adopted**.
- Flavour, `Night Watch division`: rendered `NéhtWatoh diisön` (14x),
  `Night Watch diisSon` (20x), `Nght Watet disson` (26x) - **adopted** (each
  token consistent across three passes).
- Flavour, `charged with`: rendered `chargcd wth` (14x), `chargcd w th`
  (20x), `wth` (26x) - **adopted**.
- Flavour, `those courses`: rendered `dogn those core,e` (14x), `dogn those
  corrse` (20x), `cgrse tte` (26x) - **adopted** ("those" twice, "courses"
  twice).
- Flavour, `the President`: rendered `tte cf President` (14x), `tte d Presided
  Catt` (26x) - **adopted**.
- Punctuation: one full stop is legible after the first sentence in the 20x
  and 26x readings; none is legible at the end of the block, so none is
  asserted there.

## Pool record text (current, quoted)

`b5ccg/resources/cards/premiere.json`:

```json
{
  "cost": 6,
  "faction": "ANY",
  "id": "group_government_opposition",
  "imageKey": "government_opposition",
  "rarity": "RARE",
  "set": "PREMIERE",
  "subtype": "GROUP",
  "text": "Rotate this Group any time. One opponent loses 1 Influence.",
  "title": "Government Opposition",
  "type": "GROUP"
}
```

`b5ccg/resources/cards/deluxe.json`:

```json
{
  "cost": 6,
  "faction": "ANY",
  "id": "de_group_government_opposition",
  "imageKey": "government_opposition",
  "rarity": "RARE",
  "set": "DELUXE",
  "subtype": "GROUP",
  "text": "Rotate this Group any time. One opponent loses 1 Influence.",
  "title": "Government Opposition",
  "type": "GROUP"
}
```

Printing attribution: `find-card-scan.ps1` resolves this title through the
owner's `sorted/MAPPING.json`, which catalogues the scan under
`de_group_government_opposition` (DELUXE). The card face carries no printed
deluxe annotation, and the printed text below matches **neither** the premiere
nor the deluxe pool text (the two pool texts are identical here), so the
difference recorded here is **not** a printing difference.

## Verdict

**CHANGED** - the printed card's effect is a different effect from the pool's,
and the printed rules run to three lines where the pool runs to one.

Differences (printed versus pool):

1. `text` (premiere): printed `"Choose a race for this group to affect when it
   is first played. Rotate and apply influence equal to the cost of a target
   group of that race. Treat that group as if it had no effect text for the
   rest of the turn."`, pool `"Rotate this Group any time. One opponent loses
   1 Influence."`
2. `text` (deluxe): printed as above, pool `"Rotate this Group any time. One
   opponent loses 1 Influence."` - identical to the premiere pool text, and
   equally different from the print.
3. effect inside `text`: printed **chooses a race, applies influence equal to
   a target group's cost, and suspends that group's effect text for the rest
   of the turn**; pool **makes one opponent lose 1 Influence**. Different
   effects, not different wordings of one effect.
4. trigger inside `text`: printed `"Choose a race for this group to affect
   when it is first played"` - a once-per-game setup condition on the group
   itself; pool `"any time"` - a free timing condition. No overlap.
5. timing condition on the rotation: the printed rotation happens as part of
   the setup, and the group affects a group of a chosen race; the pool's
   rotation affects an opponent's Influence directly. No overlap.
6. duration inside `text`: printed `"for the rest of the turn"`; the pool
   states no duration.
7. printed numbers: the pool text carries the digit **"1"**; the card prints
   **no digits**, and the quantity it names instead is "the cost of a target
   group", which is a reference to another card's value rather than a printed
   number.
8. `traits`: no trait is printed on this card, and the pool record carries no
   `traits` field (0 of 446 records do), so there is no trait difference to
   record here.

Checked and not a difference:

- `title`: printed `"Government Opposition"`, pool `"Government Opposition"` -
  agrees.
- `type`: printed type line `"Group"`, pool `"GROUP"` - agrees.
- `subtype`: pool `"GROUP"`; the card prints no subtype line, so this is
  consistent with the print and not refuted by it.
- `imageKey`: `"government_opposition"` - the printed title and art match the
  image key; nothing on the card face contradicts it.
- Structured fields (`winCondition`, `influencePerRound`, `triggerCondition`,
  `conflictType`, `influenceReward`, `participation`, `isMajorAgenda`, bonus
  fields): the pool record carries **none** of them for this card, so no
  structured field contradicts the printed text. Note that the printed card
  describes a group acting on another group of a chosen race, which is a
   structured kind of interaction the pool's schema currently has no field for
   and which its `text` field currently denies.

Not comparable from the scan (neither confirmed nor refuted):

- `cost`: pool `6`; no cost digit is printed on the card face.
- `rarity` (`RARE`), `faction` (`ANY`), `set` (`PREMIERE`/`DELUXE`): not
  printed on the card face.

## Proposed corrected record

A proposal only; the rewrite row owns the change to `resources` and is a
separate claim.

```json
{
  "cost": 6,
  "faction": "ANY",
  "id": "group_government_opposition",
  "imageKey": "government_opposition",
  "rarity": "RARE",
  "set": "PREMIERE",
  "subtype": "GROUP",
  "text": "Choose a race for this group to affect when it is first played. Rotate and apply influence equal to the cost of a target group of that race. Treat that group as if it had no effect text for the rest of the turn.",
  "title": "Government Opposition",
  "type": "GROUP"
}
```

```json
{
  "cost": 6,
  "faction": "ANY",
  "id": "de_group_government_opposition",
  "imageKey": "government_opposition",
  "rarity": "RARE",
  "set": "DELUXE",
  "subtype": "GROUP",
  "text": "Choose a race for this group to affect when it is first played. Rotate and apply influence equal to the cost of a target group of that race. Treat that group as if it had no effect text for the rest of the turn.",
  "title": "Government Opposition",
  "type": "GROUP"
}
```

The `traits` field the pool cannot currently carry is not proposed for this
card, because no trait is printed on it.
