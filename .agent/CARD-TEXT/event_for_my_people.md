---
document:
  title: "Printed text of event_for_my_people read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-pi-minimax-m3-1-flash-free-01", version: "minimax-m3.1-flash-free-2026-10-23-01"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\For My People.jpg.gif"
  pool_record: {id: "event_for_my_people", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-22"
---

# For My People

## Printed text (transcribed verbatim)

Reading method: **no image-vision model was available in this session**, so the scan was not read by eye and was not guessed at; it was read by OCR (`Windows.Media.Ocr`, driven from PowerShell 5.1 over LANCZOS-upscaled crops). Crops taken: whole card at 1x, 4x and 6x (autocontrast); the type/rules band at 4x/6x/8x in plain, autocontrast and unsharp-mask variants; every printed rules line individually at 8x/12x/16x (autocontrast and unsharp-mask); the flavour band at 6x/8x/10x; the title band, the mid band and the lower-right cost box at 4x/8x/12x (autocontrast, unsharp-mask) and again at 8x/12x/16x (autocontrast, unsharp-mask, inverted). A first version of the OCR helper returned the PREVIOUS crop's lines whenever a call failed (the result file was only rewritten on success), which silently put another card's text into one measurement; the helper was changed to delete the result file before every call and to fail loudly, and **every reading quoted in this record comes from the fixed run**. Every region was read at least three times at different magnifications and preprocessings; only renderings that agree across two or more independent passes were adopted, and the rest are recorded under *Illegible regions*. Source resolution is about 305x450 px, which caps what the flavour print can carry. Keyword case is not reliably legible at this resolution: game keywords are transcribed in lowercase except proper nouns and terms that render capitalised across the majority of independent passes.

Title: For My People
Type line: Event
Printed numbers: **none.** The rules box prints no digit at all - no cost, no threshold, no mark count. (The lower-right cost box was read at 4x/8x/12x (autocontrast, unsharp-mask) and again at 8x/12x/16x (autocontrast, unsharp-mask, inverted) and is empty.)
Printed traits: **none.** The type line reads "Event" and the next print on the card is the first line of the rules box; no trait word is printed.
Rules text:

```
Rotate and neutralize your ambassador.
Your ambassador gains a Destiny Mark.
```

Flavour text:

```
Ambassador [Delenn?]'s greatest concern is for the future peace
and stability of the galaxy. She is willing to sacrifice her own life
if it bring[s] lasting peace. Delenn is driven by the belief
that she is fulfilling ancient prophecy.
```

(The rules box and the flavour block are separate printed blocks on the card; the flavour is
printed in a smaller italic face. The transcription above keeps them apart, as the
method requires.)

## Illegible regions

- Flavour, the ambassador's name: rendered `Cekn#` (1x), `Ce}em` (x8), `Celennjs` (x4 sharp), `Cekmis` (x6) - no pass renders a clean "Delenn". Adopted as `[Delenn?]` (tentative): the renderings are letter-consistent with "Delenn", and the card's own flavour names Delenn again in the third line ("Delenn is driven by the belief"), which is read cleanly. The name is NOT asserted as fact.
- Flavour, "if it bring[s] lasting peace": rendered `if bring lasting æCe_` (1x), `if itiji)ii bring lasing pace.` (x8 sharp), `if it bring lasting peace. Detenn is driven by the' b31ief` (x12 auto). "bring" is what every pass renders; a final "s" would be lost in this rendering, so the reading is `bring[s]`.
- Flavour, "willing": rendered `wiltrg` (1x), `w•Ärg` (x4 auto), `vdtng` (x8), `v/Æing` (x4 sharp), `v/Æing` (x6 sharp), `wÆing` (x12 auto) - adopted "willing" (the "willing to sacrifice" idiom, unanimous shape across passes).
- Flavour, "peace" in the third line: rendered `æCe_` (1x), `pace.` (x8 sharp), `lasting peace.` (x12 auto) - adopted.

## Pool record text (current, quoted)

`b5ccg/resources/cards/premiere.json`:

```json
{"faction": "ANY", "id": "event_for_my_people", "imageKey": "for_my_people", "rarity": "COMMON", "set": "PREMIERE", "subtype": "EVENT", "text": "Play any time. One of your faction characters who is in Supporting Role immediately moves to Inner Circle for free.", "title": "For My People", "type": "EVENT"}
```

`b5ccg/resources/cards/deluxe.json`:

```json
{"faction": "ANY", "id": "de_event_for_my_people", "imageKey": "for_my_people", "rarity": "COMMON", "set": "DELUXE", "subtype": "EVENT", "text": "Play any time. One of your faction characters who is in Supporting Role immediately moves to Inner Circle for free. (Deluxe text change: also draw 1 card when this effect triggers.)", "title": "For My People", "type": "EVENT"}
```

Printing attribution: `find-card-scan.ps1` resolves this title through the owner's
`sorted/MAPPING.json`, which catalogues the scan under `de_event_for_my_people` (DELUXE). The card face
carries no printed deluxe annotation, and the printed text below matches **neither** the
premiere nor the deluxe pool text, so the difference recorded here is **not** a printing
difference.

## Verdict

**CHANGED - the printed card is a different effect from the pool's: it rotates and neutralizes the ambassador and grants a Destiny Mark, while the pool record moves a Supporting Role character to Inner Circle.**

Differences (printed versus pool):

1. `text` (premiere): printed "Rotate and neutralize your ambassador. Your ambassador gains a Destiny Mark.", pool "Play any time. One of your faction characters who is in Supporting Role immediately moves to Inner Circle for free."
2. `text` (deluxe): printed as above, pool "Play any time. One of your faction characters who is in Supporting Role immediately moves to Inner Circle for free. (Deluxe text change: also draw 1 card when this effect triggers.)" - the deluxe annotation describes a *draw*, and no draw is printed; the annotation also describes the pool's inner-circle move, which the card does not print either.
3. effect family: printed **rotate and neutralize the ambassador + grant a Destiny Mark**; pool **move a character from Supporting Role to Inner Circle for free**. Different effects, not different wordings of one effect.
4. play-timing: the print states **no play restriction** (no "Play any time", no phase, no conflict type); the pool text opens with "Play any time", a timing the card does not print.
5. print carries a **Destiny Mark grant**; the pool record has no mark field and no text mentioning a mark.
6. print carries a **neutralize** effect; the pool record has no field and no text mentioning neutralization.

Checked and not a difference:

- `title`: printed "For My People", pool "For My People" - agrees.
- `type`: printed type line "Event", pool "EVENT" - agrees.
- `subtype`: pool "EVENT"; the printed type line reads "Event" - agrees.
- `imageKey`: "for_my_people" - the printed title and the mapping agree.
- `cost`: the pool EVENT record carries no `cost` field and the card prints no cost digit - consistent, not a difference.
- `rarity` (`COMMON`), `faction` (`ANY`), `set` (`PREMIERE`/`DELUXE`): not printed on the card face, so neither confirmed nor refuted.

## Proposed corrected record

A proposal only; the rewrite row owns the change to `resources` and is a separate claim.

```json
{
  "faction": "ANY",
  "id": "event_for_my_people",
  "imageKey": "for_my_people",
  "rarity": "COMMON",
  "set": "PREMIERE",
  "subtype": "EVENT",
  "text": "Rotate and neutralize your ambassador. Your ambassador gains a Destiny Mark.",
  "title": "For My People",
  "type": "EVENT"
}
```

```json
{
  "faction": "ANY",
  "id": "de_event_for_my_people",
  "imageKey": "for_my_people",
  "rarity": "COMMON",
  "set": "DELUXE",
  "subtype": "EVENT",
  "text": "Rotate and neutralize your ambassador. Your ambassador gains a Destiny Mark.",
  "title": "For My People",
  "type": "EVENT"
}
```
