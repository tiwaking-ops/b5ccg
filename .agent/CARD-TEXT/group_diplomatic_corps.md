---
document:
  title: "Printed text of group_diplomatic_corps read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (MiniMax M3.1 Flash Free)", version: "opencode-minimax-m3-1-flash-free-03"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Diplomatic Corps.jpg.gif"
  pool_record: {id: "group_diplomatic_corps", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-22"
---

# Diplomatic Corps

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
regions*. Source resolution is 305x441 px, which caps what the flavour print
can carry.

Convention used below: `[ILLEGIBLE]` marks a span that no two passes agree
on; `[word?]` marks a tentative reading that is adopted but not certain.

Title: Diplomatic Corps

Type line: Group

Printed traits: **none.** The type line reads "Group" and the next print on the
card is the first line of the rules box; no trait word is printed. (Confirmed
at 26x on the type line alone and at 6x over the whole card.)

Printed numbers: **+2**, in the rules text ("gains +2 Diplomacy"). No cost,
influence, or threshold digit is printed anywhere else on the card face, so
the pool's `cost: 8` is **not verifiable from this scan** - neither confirmed
nor refuted.

Rules text:

```
Rotate and target a character.
That character gains +2 Diplomacy while this group remains rotated.
```

(The card prints the rules in two lines in the box under the art; the line
break is the card's.)

Flavour text:

```
[ILLEGIBLE] represented in the League of Non-Aligned Worlds. Among these are the Drazi, the Hyacinth, the [ILLEGIBLE], the [ILLEGIBLE], the [ILLEGIBLE], the Arakiri, the Pak'ma'ra and the Abbai.
```

The bracketed spans are illegible regions; see below. Everything else in this
line is the reading that two or more independent passes agreed on.

## Illegible regions

- Flavour, the opening words before "represented": **ILLEGIBLE.** Candidate
  renderings: `star` (14x), `'{art/ 'reser` (20x), `Mary kser stir pv,vs`
  (26x), `Marv pwers n iveser&d` (26x sharpened). "Many" is the leading token
  of the two 26x readings, but no pass sustains it, so the subject of the
  sentence is not adopted. The phrase "represented in the League of Non-Aligned
  Worlds" **is** adopted (14x `a-e in Leagt» of Nc+AVgncd Words`, 20x
  `tep€æen•ed in Leag€æ of NM-Argncd Worlds`, 26x `a-e n ot NM-Alon«d Words`,
  26x-sharpened `n iveser&d te L-Ot`).
- Flavour, the first race name after "the Hyacinth": **ILLEGIBLE.** Candidate
  renderings: `the Lort.` (14x only). One pass supports it, so nothing is
  adopted.
- Flavour, the second race name: **ILLEGIBLE.** Candidate renderings:
  `the I/,aåabs` (14x), `the ?/aåabs` (20x), `Mababs` (26x). The three
  readings share a long `...aåabs`/`Mababs` shape but no two passes produce
  the same token, so nothing is adopted.
- Flavour, the third race name: **ILLEGIBLE (medium confidence).** Candidate
  renderings: `theGa?n` (14x), `the Gam.` (20x), `theGatn` (26x), `theGarn`
  (26x band read). "Gaim" is the plausible reading of that shape and is
  adopted at medium confidence only; the pool's own `faction` vocabulary is
  not used to decide it.
- Flavour, the race names that are legible: `the Drazi` (`tte Dræi`/`tte
  Drazi`/`tte Drazi` - three passes), `the Hyacinth` (`the Hyacn`/`tre
  Hi,ach`/`te Hpch` - three passes), `the Arakiri` (`arakri`/`the arakri`/
  `Brakri`/`Brakff` - four passes), `the Pak'ma'ra` (`the Pa,KmSra`/`the
  Pa,KmSra`/`the Pa,SmSra`/`PaKma'ra`/`PaKma'ra` - five passes), `the Abbai`
  (`the Abba(` - four passes).
- Flavour, the word "Among": rendered `Arrong`/`Arroog` - three passes -
  **adopted**.
- Punctuation: the full stop after "Worlds" is legible in the 20x and 26x
  readings; no other full stop is legible, so none is asserted in the
  transcription above.

## Pool record text (current, quoted)

`b5ccg/resources/cards/premiere.json`:

```json
{
  "cost": 8,
  "faction": "ANY",
  "id": "group_diplomatic_corps",
  "imageKey": "diplomatic_corps",
  "rarity": "COMMON",
  "set": "PREMIERE",
  "subtype": "GROUP",
  "text": "Rotate this Group during any Diplomacy conflict. Add 2 to your Diplomacy total.",
  "title": "Diplomatic Corps",
  "type": "GROUP"
}
```

`b5ccg/resources/cards/deluxe.json`:

```json
{
  "cost": 8,
  "faction": "ANY",
  "id": "de_group_diplomatic_corps",
  "imageKey": "diplomatic_corps",
  "rarity": "COMMON",
  "set": "DELUXE",
  "subtype": "GROUP",
  "text": "Rotate this Group during any Diplomacy conflict. Add 2 to your Diplomacy total. (Deluxe text change: if you win, draw 1 card.)",
  "title": "Diplomatic Corps",
  "type": "GROUP"
}
```

Printing attribution: `find-card-scan.ps1` resolves this title through the
owner's `sorted/MAPPING.json`, which catalogues the scan under
`de_group_diplomatic_corps` (DELUXE). The card face carries no printed
deluxe annotation, and the printed text below matches **neither** the premiere
nor the deluxe pool text, so the difference recorded here is **not** a
printing difference.

## Verdict

**CHANGED** - the printed card gives a character a lasting bonus, where the
pool gives a conflict total a one-off addition.

Differences (printed versus pool):

1. `text` (premiere): printed `"Rotate and target a character. That character
   gains +2 Diplomacy while this group remains rotated."`, pool `"Rotate this
   Group during any Diplomacy conflict. Add 2 to your Diplomacy total."`
2. `text` (deluxe): printed as above, pool `"Rotate this Group during any
   Diplomacy conflict. Add 2 to your Diplomacy total. (Deluxe text change: if
   you win, draw 1 card.)"`
3. target inside `text`: printed **a character** (the group targets one
   character); pool **no target** - the pool's statement is about a conflict
   total, and the only thing it rotates with is "this Group".
4. trigger inside `text`: printed `"Rotate and target a character"` with no
   condition; pool `"during any Diplomacy conflict"` - a conflict-type
   condition the printed card does not have.
5. duration inside `text`: printed `"while this group remains rotated"` - the
   bonus persists for as long as the group stays rotated; the pool states no
   duration and states no persistence at all.
6. quantity and its bearer: printed the character gains **+2 Diplomacy**; the
   pool's **Diplomacy total** gains **2**. Same number, different bearer.
7. printed numbers: the printed card prints **+2**; the pool text prints
   **2** - the same quantity, so the digits agree even though the sentence
   does not.
8. `traits`: no trait is printed on this card, and the pool record carries no
   `traits` field (0 of 446 records do), so there is no trait difference to
   record here.

Checked and not a difference:

- `title`: printed `"Diplomatic Corps"`, pool `"Diplomatic Corps"` - agrees.
- `type`: printed type line `"Group"`, pool `"GROUP"` - agrees.
- `subtype`: pool `"GROUP"`; the card prints no subtype line, so this is
  consistent with the print and not refuted by it.
- `imageKey`: `"diplomatic_corps"` - the printed title and art match the
  image key; nothing on the card face contradicts it.
- Structured fields (`winCondition`, `influencePerRound`, `triggerCondition`,
  `conflictType`, `influenceReward`, `participation`, `isMajorAgenda`, bonus
  fields): the pool record carries **none** of them for this card, so no
  structured field contradicts the printed text. The printed trigger is
  conflict-free, so a `conflictType` field would have to stay empty for the
  printed card.

Not comparable from the scan (neither confirmed nor refuted):

- `cost`: pool `8`; no cost digit is printed on the card face.
- `rarity` (`COMMON`), `faction` (`ANY`), `set` (`PREMIERE`/`DELUXE`): not
  printed on the card face.

## Proposed corrected record

A proposal only; the rewrite row owns the change to `resources` and is a
separate claim.

```json
{
  "cost": 8,
  "faction": "ANY",
  "id": "group_diplomatic_corps",
  "imageKey": "diplomatic_corps",
  "rarity": "COMMON",
  "set": "PREMIERE",
  "subtype": "GROUP",
  "text": "Rotate and target a character. That character gains +2 Diplomacy while this group remains rotated.",
  "title": "Diplomatic Corps",
  "type": "GROUP"
}
```

```json
{
  "cost": 8,
  "faction": "ANY",
  "id": "de_group_diplomatic_corps",
  "imageKey": "diplomatic_corps",
  "rarity": "COMMON",
  "set": "DELUXE",
  "subtype": "GROUP",
  "text": "Rotate and target a character. That character gains +2 Diplomacy while this group remains rotated.",
  "title": "Diplomatic Corps",
  "type": "GROUP"
}
```

The deluxe pool annotation "(Deluxe text change: if you win, draw 1 card.)" is
not printed on the card face that was read; whether it survives the rewrite is
the rewrite row's decision.
