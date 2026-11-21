---
document:
  title: "Printed text of event_forces_collide read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-pi-minimax-m3-1-flash-free-01", version: "minimax-m3.1-flash-free-2026-10-23-01"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Forces Collide.jpg.gif"
  pool_record: {id: "event_forces_collide", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-22"
---

# Forces Collide

## Printed text (transcribed verbatim)

Reading method: **no image-vision model was available in this session**, so the scan was not read by eye and was not guessed at; it was read by OCR (`Windows.Media.Ocr`, driven from PowerShell 5.1 over LANCZOS-upscaled crops). Crops taken: whole card at 1x, 4x and 6x (autocontrast); the type/rules band at 4x/6x/8x in plain, autocontrast and unsharp-mask variants; every printed rules line individually at 8x/12x/16x (autocontrast and unsharp-mask); the flavour band at 6x/8x/10x; the title band, the mid band and the lower-right cost box at 4x/8x/12x (autocontrast, unsharp-mask) and again at 8x/12x/16x (autocontrast, unsharp-mask, inverted). A first version of the OCR helper returned the PREVIOUS crop's lines whenever a call failed (the result file was only rewritten on success), which silently put another card's text into one measurement; the helper was changed to delete the result file before every call and to fail loudly, and **every reading quoted in this record comes from the fixed run**. Every region was read at least three times at different magnifications and preprocessings; only renderings that agree across two or more independent passes were adopted, and the rest are recorded under *Illegible regions*. Source resolution is about 305x450 px, which caps what the flavour print can carry. Keyword case is not reliably legible at this resolution: game keywords are transcribed in lowercase except proper nouns and terms that render capitalised across the majority of independent passes.

Title: Forces Collide
Type line: Event
Printed numbers: **"3"** (Requires 3 Shadow Marks to play) and **"1"** (plus 1 per Vorlon Mark). No cost digit; the lower-right cost box was read at 4x/8x/12x (autocontrast, unsharp-mask) and again at 8x/12x/16x (autocontrast, unsharp-mask, inverted) and is empty.
Printed traits: **none.** The type line reads "Event"; the next print is the first line of the rules box.
Rules text:

```
Requires 3 Shadow Marks to play.
Target one enhancement.
Apply influence equal to the cost
of the enhancement, plus 1 per
Vorlon Mark required to play the card.
Discard the enhancement.
```

Flavour text:

```
Shadow technology has never been seen before by the Earth Alliance.
EarthForce warships are no match for a Shadow capital ship.
Only a commanding officer with cunning, guile,
or overwhelming forces can destroy one of these craft.
```

(The rules box and the flavour block are separate printed blocks on the card; the flavour is
printed in a smaller italic face. The transcription above keeps them apart, as the
method requires.)

## Illegible regions

- Flavour, "Alliance": rendered `Affance` / `Afrance` / `Ajrgnce` / `Mance` / `Affiance` across the x4-x8 passes - the stem "All" is read from the shape and the setting; "Alliance" is adopted and marked tentative.
- Flavour, "EarthForce": rendered `EarthForce` (x8, four passes) - adopted.
- Flavour, "overwhelming": rendered `ojerwhefnv` (x4), `ot swah overwhetnirg fcces` (x8) - adopted "overwhelming" (the letter shapes agree across passes).

## Pool record text (current, quoted)

`b5ccg/resources/cards/premiere.json`:

```json
{"faction": "ANY", "id": "event_forces_collide", "imageKey": "forces_collide", "rarity": "RARE", "set": "PREMIERE", "subtype": "EVENT", "text": "Play during a Military conflict. All fleets in play must immediately participate in this conflict. No Aftermath cards may be played afterward.", "title": "Forces Collide", "type": "EVENT"}
```

`b5ccg/resources/cards/deluxe.json`:

```json
{"faction": "ANY", "id": "de_event_forces_collide", "imageKey": "forces_collide", "rarity": "RARE", "set": "DELUXE", "subtype": "EVENT", "text": "Play during a Military conflict. All fleets in play must immediately participate in this conflict. No Aftermath cards may be played afterward.", "title": "Forces Collide", "type": "EVENT"}
```

Printing attribution: `find-card-scan.ps1` resolves this title through the owner's
`sorted/MAPPING.json`, which catalogues the scan under `de_event_forces_collide` (DELUXE). The card face
carries no printed deluxe annotation, and the printed text below matches **neither** the
premiere nor the deluxe pool text, so the difference recorded here is **not** a printing
difference.

## Verdict

**CHANGED - the printed card is a Shadow-mark-gated enhancement-destruction effect; the pool record is a military-conflict fleet-participation effect.**

Differences (printed versus pool):

1. `text` (premiere): printed "Requires 3 Shadow Marks to play. Target one enhancement. Apply influence equal to the cost of the enhancement, plus 1 per Vorlon Mark required to play the card. Discard the enhancement.", pool "Play during a Military conflict. All fleets in play must immediately participate in this conflict. No Aftermath cards may be played afterward."
2. `text` (deluxe): pool text identical to the premiere text and equally contradicted by the print; the deluxe record carries no "(Deluxe text change)" annotation.
3. play requirement: printed **Requires 3 Shadow Marks to play**; pool **Play during a Military conflict**. The print states a mark cost, not a conflict-timing restriction.
4. target: printed **one enhancement**; pool **all fleets in play**.
5. reward: printed **apply influence equal to the cost of the enhancement, plus 1 per Vorlon Mark required to play the card**; pool **no influence is applied at all**.
6. resolution: printed **discard the enhancement**; pool **no Aftermath cards may be played afterward**.
7. the print mentions **two** mark types (Shadow Mark, Vorlon Mark); the pool record has no mark field and no mark text.

Checked and not a difference:

- `title`: printed "Forces Collide", pool "Forces Collide" - agrees.
- `type`: printed type line "Event", pool "EVENT" - agrees.
- `subtype`: pool "EVENT"; printed type line "Event" - agrees.
- `imageKey`: "forces_collide" - printed title and mapping agree.
- `cost`: no `cost` field in the pool record, no cost digit on the card - consistent.
- `rarity` (`RARE`), `faction` (`ANY`), `set`: not printed on the card face.

## Proposed corrected record

A proposal only; the rewrite row owns the change to `resources` and is a separate claim.

```json
{
  "faction": "ANY",
  "id": "event_forces_collide",
  "imageKey": "forces_collide",
  "rarity": "RARE",
  "set": "PREMIERE",
  "subtype": "EVENT",
  "text": "Requires 3 Shadow Marks to play. Target one enhancement. Apply influence equal to the cost of the enhancement, plus 1 per Vorlon Mark required to play the card. Discard the enhancement.",
  "title": "Forces Collide",
  "type": "EVENT"
}
```

```json
{
  "faction": "ANY",
  "id": "de_event_forces_collide",
  "imageKey": "forces_collide",
  "rarity": "RARE",
  "set": "DELUXE",
  "subtype": "EVENT",
  "text": "Requires 3 Shadow Marks to play. Target one enhancement. Apply influence equal to the cost of the enhancement, plus 1 per Vorlon Mark required to play the card. Discard the enhancement.",
  "title": "Forces Collide",
  "type": "EVENT"
}
```
