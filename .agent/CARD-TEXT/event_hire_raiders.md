---
document:
  title: "Printed text of event_hire_raiders read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-pi-minimax-m3-1-flash-free-01", version: "minimax-m3.1-flash-free-2026-10-23-01"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Hire Raiders.jpg.gif"
  pool_record: {id: "event_hire_raiders", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-22"
---

# Hire Raiders

## Printed text (transcribed verbatim)

Reading method: **no image-vision model was available in this session**, so the scan was not read by eye and was not guessed at; it was read by OCR (`Windows.Media.Ocr`, driven from PowerShell 5.1 over LANCZOS-upscaled crops). Crops taken: whole card at 1x, 4x and 6x (autocontrast); the type/rules band at 4x/6x/8x in plain, autocontrast and unsharp-mask variants; every printed rules line individually at 8x/12x/16x (autocontrast and unsharp-mask); the flavour band at 6x/8x/10x; the title band, the mid band and the lower-right cost box at 4x/8x/12x (autocontrast, unsharp-mask) and again at 8x/12x/16x (autocontrast, unsharp-mask, inverted). A first version of the OCR helper returned the PREVIOUS crop's lines whenever a call failed (the result file was only rewritten on success), which silently put another card's text into one measurement; the helper was changed to delete the result file before every call and to fail loudly, and **every reading quoted in this record comes from the fixed run**. Every region was read at least three times at different magnifications and preprocessings; only renderings that agree across two or more independent passes were adopted, and the rest are recorded under *Illegible regions*. Source resolution is about 305x450 px, which caps what the flavour print can carry. Keyword case is not reliably legible at this resolution: game keywords are transcribed in lowercase except proper nouns and terms that render capitalised across the majority of independent passes.

Title: Hire Raiders
Type line: Event
Printed numbers: **"1"** (do 1 point of damage to a target fleet). No cost digit and no other number is printed; the lower-right cost box was read at 4x/8x/12x (autocontrast, unsharp-mask) and again at 8x/12x/16x (autocontrast, unsharp-mask, inverted) and is empty.
Printed traits: **none.** The type line reads "Event"; the next print is the first line of the rules box.
Rules text:

```
Rotate one of your characters with Intrigue.
For each influence you apply, up to a
maximum of the character's Intrigue,
do 1 point of damage to a target fleet.
Your character gains a Doom Mark.
```

Flavour text:

```
The Raiders are galactic pirates.
They attack transport ships to steal the cargo.
The lives of others are meaningless to them.
The Raiders will hire out for special work, but they ...
```

(The rules box and the flavour block are separate printed blocks on the card; the flavour is
printed in a smaller italic face. The transcription above keeps them apart, as the
method requires.)

## Illegible regions

- Flavour, final line: rendered `The Raiders will hire cut fot speciatwo«but they` (x6 sharp), `The Raiders will hire out forspeciatwo«but they` (x6 sharp), `Tte Raiders will hire cut tpy` (x4) - the tail after "but they" is not legible. The gap is recorded; the legible stem is transcribed and the rest is not guessed.
- Flavour, "galactic": rendered `galactu` (x4), `galactu #ates` (x6), `galactu piates` (x4) - "galactic" adopted from the shape; the following word reads "pirates".
- Flavour, "The lives of others": rendered `Eves cf others are rearing)ess to thegn` (x4), `Toe roves cf others are rearingtess to thern` (x8), `The lives of others are meaningless to them` (x6 sharp) - the x6 sharp rendering is complete and is adopted, with the other passes as support.

## Pool record text (current, quoted)

`b5ccg/resources/cards/premiere.json`:

```json
{"faction": "ANY", "id": "event_hire_raiders", "imageKey": "hire_raiders", "rarity": "COMMON", "set": "PREMIERE", "subtype": "EVENT", "text": "Play during a Military conflict. Add 2 to your Military total. Discard this card.", "title": "Hire Raiders", "type": "EVENT"}
```

`b5ccg/resources/cards/deluxe.json`:

```json
{"faction": "ANY", "id": "de_event_hire_raiders", "imageKey": "hire_raiders", "rarity": "COMMON", "set": "DELUXE", "subtype": "EVENT", "text": "Play during a Military conflict. Add 2 to your Military total. Discard this card.", "title": "Hire Raiders", "type": "EVENT"}
```

Printing attribution: `find-card-scan.ps1` resolves this title through the owner's
`sorted/MAPPING.json`, which catalogues the scan under `de_event_hire_raiders` (DELUXE). The card face
carries no printed deluxe annotation, and the printed text below matches **neither** the
premiere nor the deluxe pool text, so the difference recorded here is **not** a printing
difference.

## Verdict

**CHANGED - the printed card rotates a character with Intrigue, deals damage with the influence applied and grants a Doom Mark; the pool record adds 2 to a Military total.**

Differences (printed versus pool):

1. `text` (premiere): printed "Rotate one of your characters with Intrigue. For each influence you apply, up to a maximum of the character's Intrigue, do 1 point of damage to a target fleet. Your character gains a Doom Mark.", pool "Play during a Military conflict. Add 2 to your Military total. Discard this card."
2. `text` (deluxe): pool text identical to the premiere text and equally contradicted by the print; the deluxe record carries no "(Deluxe text change)" annotation.
3. play requirement: printed **no timing restriction** (the card prints no "Play during ..."); pool **Play during a Military conflict**.
4. action: printed **rotate a character with Intrigue**; pool **add 2 to your Military total**. The print's whole engine is Intrigue spent as damage, not a flat Military bonus.
5. damage: printed **1 point of damage to a target fleet** per influence applied, capped at the character's Intrigue; the pool record mentions **no damage** at all.
6. reward: printed **your character gains a Doom Mark**; the pool record has no mark field and no mark text.
7. resolution: printed **no discard is printed**; pool **Discard this card**. (A whole-card x6 pass renders the rules as five lines with no discard line, so the pool's discard is not on the card.)
8. the pool's "2" is not printed anywhere on the card; the card's only digit is "1".

Checked and not a difference:

- `title`: printed "Hire Raiders", pool "Hire Raiders" - agrees.
- `type`: printed type line "Event", pool "EVENT" - agrees.
- `subtype`: pool "EVENT"; printed type line "Event" - agrees.
- `imageKey`: "hire_raiders" - printed title and mapping agree.
- `cost`: no `cost` field in the pool record, no cost digit on the card - consistent.
- `rarity` (`COMMON`), `faction` (`ANY`), `set`: not printed on the card face.

## Proposed corrected record

A proposal only; the rewrite row owns the change to `resources` and is a separate claim.

```json
{
  "faction": "ANY",
  "id": "event_hire_raiders",
  "imageKey": "hire_raiders",
  "rarity": "COMMON",
  "set": "PREMIERE",
  "subtype": "EVENT",
  "text": "Rotate one of your characters with Intrigue. For each influence you apply, up to a maximum of the character's Intrigue, do 1 point of damage to a target fleet. Your character gains a Doom Mark.",
  "title": "Hire Raiders",
  "type": "EVENT"
}
```

```json
{
  "faction": "ANY",
  "id": "de_event_hire_raiders",
  "imageKey": "hire_raiders",
  "rarity": "COMMON",
  "set": "DELUXE",
  "subtype": "EVENT",
  "text": "Rotate one of your characters with Intrigue. For each influence you apply, up to a maximum of the character's Intrigue, do 1 point of damage to a target fleet. Your character gains a Doom Mark.",
  "title": "Hire Raiders",
  "type": "EVENT"
}
```
