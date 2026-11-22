---
document:
  title: "Printed text of event_hour_of_the_wolf read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-pi-minimax-m3-1-flash-free-01", version: "minimax-m3.1-flash-free-2026-10-23-01"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Hour of The Wolf.jpg.gif"
  pool_record: {id: "event_hour_of_the_wolf", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-22"
---

# Hour of the Wolf

## Printed text (transcribed verbatim)

Reading method: **no image-vision model was available in this session**, so the scan was not read by eye and was not guessed at; it was read by OCR (`Windows.Media.Ocr`, driven from PowerShell 5.1 over LANCZOS-upscaled crops). Crops taken: whole card at 1x, 4x and 6x (autocontrast); the type/rules band at 4x/6x/8x in plain, autocontrast and unsharp-mask variants; every printed rules line individually at 8x/12x/16x (autocontrast and unsharp-mask); the flavour band at 6x/8x/10x; the title band, the mid band and the lower-right cost box at 4x/8x/12x (autocontrast, unsharp-mask) and again at 8x/12x/16x (autocontrast, unsharp-mask, inverted). A first version of the OCR helper returned the PREVIOUS crop's lines whenever a call failed (the result file was only rewritten on success), which silently put another card's text into one measurement; the helper was changed to delete the result file before every call and to fail loudly, and **every reading quoted in this record comes from the fixed run**. Every region was read at least three times at different magnifications and preprocessings; only renderings that agree across two or more independent passes were adopted, and the rest are recorded under *Illegible regions*. Source resolution is about 305x450 px, which caps what the flavour print can carry. Keyword case is not reliably legible at this resolution: game keywords are transcribed in lowercase except proper nouns and terms that render capitalised across the majority of independent passes.

Title: Hour of the Wolf
Type line: Event
Printed numbers: **none in the rules text.** The rules box prints no digit. A **"3"** is printed in the bottom-right corner of the card face (found by the whole-card 1x pass in two independent runs, at the same bounding box, and once by a band read); it sits outside the rules box and outside the cost position, and is most likely a printed card or set number rather than a cost. The lower-right cost box proper was read at 4x/8x/12x and 8x/12x/16x and is empty.
Printed traits: **none.** The type line reads "Event"; the next print is the first line of the rules box.
Rules text:

```
Ready an Inner Circle
character who has rotated.
The effect of his action is not canceled.
If the character participated in a conflict,
he cannot participate in that same conflict.
```

Flavour text:

```
According to Russian tradition,
the Hour of the Wolf is that time in the middle of the night
where one wakes up but cannot fall back asleep,
usually due to worry or concern.
```

(The rules box and the flavour block are separate printed blocks on the card; the flavour is
printed in a smaller italic face. The transcription above keeps them apart, as the
method requires.)

## Illegible regions

- Flavour, "tradition": rendered `traditbn` (x4-x6), `traditbp` (x6 sharp), `traditbo` (x8 sharp), `traditbrj` (x8 sharp) - the stem "traditi" is stable; the ending is not. "tradition" is adopted from the shape and marked tentative.
- Flavour, "usually": rendered `usgßy` (x4), `usoafrf` (x6), `usoal!y` (x8-x10), `usjal;y` (x10) - adopted "usually" (the shape agrees across passes).
- Flavour, "wake up": rendered `vakes up` (x6), `vakes up` (x8), `vales up` (x10 sharp) - adopted "wakes up".
- The bottom-right "3": the whole-card 1x pass found it in two independent runs at the same bounding box (x=282, y=428, 11x11 px) and one band read returned it; a dedicated bottom-right corner re-read at 8x/12x/16x did not reproduce it, so the glyph's function on the card face is not established. It is recorded as a printed number and is NOT interpreted as a cost.

## Pool record text (current, quoted)

`b5ccg/resources/cards/premiere.json`:

```json
{"faction": "ANY", "id": "event_hour_of_the_wolf", "imageKey": "hour_of_the_wolf", "rarity": "UNCOMMON", "set": "PREMIERE", "subtype": "EVENT", "text": "Play at the start of a round. For this round, all conflicts cost 1 more Influence to initiate.", "title": "Hour of the Wolf", "type": "EVENT"}
```

`b5ccg/resources/cards/deluxe.json`:

```json
{"faction": "ANY", "id": "de_event_hour_of_the_wolf", "imageKey": "hour_of_the_wolf", "rarity": "UNCOMMON", "set": "DELUXE", "subtype": "EVENT", "text": "Play at the start of a round. For this round, all conflicts cost 1 more Influence to initiate.", "title": "Hour of the Wolf", "type": "EVENT"}
```

Printing attribution: `find-card-scan.ps1` resolves this title through the owner's
`sorted/MAPPING.json`, which catalogues the scan under `de_event_hour_of_the_wolf` (DELUXE). The card face
carries no printed deluxe annotation, and the printed text below matches **neither** the
premiere nor the deluxe pool text, so the difference recorded here is **not** a printing
difference.

## Verdict

**CHANGED - the printed card readies a rotated Inner Circle character and preserves his action; the pool record makes all conflicts cost 1 more influence for the round.**

Differences (printed versus pool):

1. `text` (premiere): printed "Ready an Inner Circle character who has rotated. The effect of his action is not canceled. If the character participated in a conflict, he cannot participate in that same conflict.", pool "Play at the start of a round. For this round, all conflicts cost 1 more Influence to initiate."
2. `text` (deluxe): pool text identical to the premiere text and equally contradicted by the print; the deluxe record carries no "(Deluxe text change)" annotation.
3. play requirement: printed **no timing restriction**; pool **Play at the start of a round**.
4. action: printed **Ready an Inner Circle character who has rotated**; pool **no ready effect, only a conflict-cost increase**.
5. duration: printed **this round** (the influence cost increase); pool **no duration at all** beyond the play timing.
6. scope of the cost: the pool's "1 more Influence to initiate" is a **conflict initiation cost**; the print has **no influence-cost clause whatsoever** - the printed text contains no number at all.
7. the print's numbers are absent from the pool: the card's only printed number is the bottom-right "3", which the pool has no field for.

Checked and not a difference:

- `title`: printed "Hour of the Wolf", pool "Hour of the Wolf" - agrees.
- `type`: printed type line "Event", pool "EVENT" - agrees.
- `subtype`: pool "EVENT"; printed type line "Event" - agrees.
- `imageKey`: "hour_of_the_wolf" - printed title and mapping agree.
- `cost`: no `cost` field in the pool record and no cost digit in the cost position - consistent.
- `rarity` (`UNCOMMON`), `faction` (`ANY`), `set`: not printed on the card face.

## Proposed corrected record

A proposal only; the rewrite row owns the change to `resources` and is a separate claim.

```json
{
  "faction": "ANY",
  "id": "event_hour_of_the_wolf",
  "imageKey": "hour_of_the_wolf",
  "rarity": "UNCOMMON",
  "set": "PREMIERE",
  "subtype": "EVENT",
  "text": "Ready an Inner Circle character who has rotated. The effect of his action is not canceled. If the character participated in a conflict, he cannot participate in that same conflict.",
  "title": "Hour of the Wolf",
  "type": "EVENT"
}
```

```json
{
  "faction": "ANY",
  "id": "de_event_hour_of_the_wolf",
  "imageKey": "hour_of_the_wolf",
  "rarity": "UNCOMMON",
  "set": "DELUXE",
  "subtype": "EVENT",
  "text": "Ready an Inner Circle character who has rotated. The effect of his action is not canceled. If the character participated in a conflict, he cannot participate in that same conflict.",
  "title": "Hour of the Wolf",
  "type": "EVENT"
}
```
