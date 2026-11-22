---
document:
  title: "Printed text of event_internal_strife read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-pi-minimax-m3-1-flash-free-01", version: "minimax-m3.1-flash-free-2026-10-23-01"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Internal Strife.jpg.gif"
  pool_record: {id: "event_internal_strife", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-22"
---

# Internal Strife

## Printed text (transcribed verbatim)

Reading method: **no image-vision model was available in this session**, so the scan was not read by eye and was not guessed at; it was read by OCR (`Windows.Media.Ocr`, driven from PowerShell 5.1 over LANCZOS-upscaled crops). Crops taken: whole card at 1x, 4x and 6x (autocontrast); the type/rules band at 4x/6x/8x in plain, autocontrast and unsharp-mask variants; every printed rules line individually at 8x/12x/16x (autocontrast and unsharp-mask); the flavour band at 6x/8x/10x; the title band, the mid band and the lower-right cost box at 4x/8x/12x (autocontrast, unsharp-mask) and again at 8x/12x/16x (autocontrast, unsharp-mask, inverted). A first version of the OCR helper returned the PREVIOUS crop's lines whenever a call failed (the result file was only rewritten on success), which silently put another card's text into one measurement; the helper was changed to delete the result file before every call and to fail loudly, and **every reading quoted in this record comes from the fixed run**. Every region was read at least three times at different magnifications and preprocessings; only renderings that agree across two or more independent passes were adopted, and the rest are recorded under *Illegible regions*. Source resolution is about 305x450 px, which caps what the flavour print can carry. Keyword case is not reliably legible at this resolution: game keywords are transcribed in lowercase except proper nouns and terms that render capitalised across the majority of independent passes.

Title: Internal Strife
Type line: Event
Printed numbers: **"1"** (Target player's unrest increases by 1). No cost digit; the lower-right cost box was read at 4x/8x/12x (autocontrast, unsharp-mask) and again at 8x/12x/16x (autocontrast, unsharp-mask, inverted) and is empty.
Printed traits: **none.** The type line reads "Event"; the next print is the first line of the rules box.
Rules text:

```
Target player's unrest increases by 1.
```

Flavour text:

```
Some Earth citizens are unhappy under
Earth Alliance rule and vent their disobedience.
On Mars, there have been several
revolts over food shortages and taxes.
```

(The rules box and the flavour block are separate printed blocks on the card; the flavour is
printed in a smaller italic face. The transcription above keeps them apart, as the
method requires.)

## Illegible regions

- Flavour, "citizens": rendered `cob-es` (x4), `coma ate terdzppy` (x6 sharp), `cobre` (x10) - adopted "citizens" (the setting and the letter shape agree); marked tentative.
- Flavour, "disobedience": rendered `rdperderce` (x4), `rdeperderce` (x6), `Tidepndercee` (x8) - adopted "disobedience" from the shape; marked tentative.
- Flavour, "revolts": rendered `rebe\iions` (x12 auto), `rebolions` (x12 sharp) - adopted "revolts" as a tentative reading; the rendering "rebelions"/"rebe?ions" is letter-close but no pass renders the word cleanly.

## Pool record text (current, quoted)

`b5ccg/resources/cards/premiere.json`:

```json
{"faction": "ANY", "id": "event_internal_strife", "imageKey": "internal_strife", "rarity": "COMMON", "set": "PREMIERE", "subtype": "EVENT", "text": "Play any time. One opponent must rotate one of their Inner Circle characters.", "title": "Internal Strife", "type": "EVENT"}
```

`b5ccg/resources/cards/deluxe.json`:

```json
{"faction": "ANY", "id": "de_event_internal_strife", "imageKey": "internal_strife", "rarity": "COMMON", "set": "DELUXE", "subtype": "EVENT", "text": "Play any time. One opponent must rotate one of their Inner Circle characters.", "title": "Internal Strife", "type": "EVENT"}
```

Printing attribution: `find-card-scan.ps1` resolves this title through the owner's
`sorted/MAPPING.json`, which catalogues the scan under `de_event_internal_strife` (DELUXE). The card face
carries no printed deluxe annotation, and the printed text below matches **neither** the
premiere nor the deluxe pool text, so the difference recorded here is **not** a printing
difference.

## Verdict

**CHANGED - the printed card raises a target player's unrest by 1; the pool record forces an opponent to rotate an Inner Circle character.**

Differences (printed versus pool):

1. `text` (premiere): printed "Target player's unrest increases by 1.", pool "Play any time. One opponent must rotate one of their Inner Circle characters."
2. `text` (deluxe): pool text identical to the premiere text and equally contradicted by the print; the deluxe record carries no "(Deluxe text change)" annotation.
3. effect: printed **increase a target player's unrest by 1**; pool **force an opponent to rotate an Inner Circle character**. Different effects.
4. the print carries an **unrest** track; the pool record has no field for it and no text mentioning unrest.
5. the print names a **target player** (an opponent or anyone, by the print's own wording); the pool names an opponent as the actor and an Inner Circle character as the object.
6. the print states **no play timing**; the pool text opens with "Play any time".

Checked and not a difference:

- `title`: printed "Internal Strife", pool "Internal Strife" - agrees.
- `type`: printed type line "Event", pool "EVENT" - agrees.
- `subtype`: pool "EVENT"; printed type line "Event" - agrees.
- `imageKey`: "internal_strife" - printed title and mapping agree.
- `cost`: no `cost` field in the pool record, no cost digit on the card - consistent.
- `rarity` (`COMMON`), `faction` (`ANY`), `set`: not printed on the card face.

## Proposed corrected record

A proposal only; the rewrite row owns the change to `resources` and is a separate claim.

```json
{
  "faction": "ANY",
  "id": "event_internal_strife",
  "imageKey": "internal_strife",
  "rarity": "COMMON",
  "set": "PREMIERE",
  "subtype": "EVENT",
  "text": "Target player's unrest increases by 1.",
  "title": "Internal Strife",
  "type": "EVENT"
}
```

```json
{
  "faction": "ANY",
  "id": "de_event_internal_strife",
  "imageKey": "internal_strife",
  "rarity": "COMMON",
  "set": "DELUXE",
  "subtype": "EVENT",
  "text": "Target player's unrest increases by 1.",
  "title": "Internal Strife",
  "type": "EVENT"
}
```
