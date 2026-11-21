---
document:
  title: "Printed text of group_isn read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Big Pickle)", version: "big-pickle-2026-10-24-01"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\ISN.jpg.gif"
  pool_record: {id: "group_isn", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-24"
  reading_method: "Windows.Media.Ocr (WinRT, en-GB), 4x HighQualityBicubic upscale, whole-scan OCR; permitted by B5-0115"
---

# ISN

## Printed text (transcribed verbatim)

Reading method: Windows.Media.Ocr (WinRT, en-GB), 4x upscale, whole-scan OCR; permitted by B5-0115

Title: ISN
Type line: Group
Printed numbers: (none)
Printed traits: Media.
Rules text:
Media. Rotate this group to reverse a tension change which occurred since your last action.

Flavour text:
Tre News Netem s tie reos Earth Alarr.e rc?tcm b the it a mwe,ful organ 8

## Illegible regions

- Flavour block (y >= 374): ILLEGIBLE. OCR produces garbled text; not adopted.

## Pool record text (current, quoted)

> Rotate this Group any time. Force one opponent to reveal their hand to all players.

## Verdict

CHANGED - the printed card has the "Media" trait and reverses a recent tension change; the pool invents a hand-reveal effect.

Differences (printed versus pool):

1. text: printed "Media. Rotate this group to reverse a tension change which occurred since your last action.", pool "Rotate this Group any time. Force one opponent to reveal their hand to all players."
2. Printed traits: printed "Media.", pool (no traits field).

Checked and not a difference: title "ISN" agrees; type "Group" agrees; cost 8 (from pool) not printed on card but agrees with pool record.

## Proposed corrected record

```json
{
  "id": "group_isn",
  "title": "ISN",
  "type": "GROUP",
  "subtype": "GROUP",
  "rarity": "UNCOMMON",
  "faction": "ANY",
  "set": "PREMIERE",
  "imageKey": "isn",
  "text": "Media. Rotate this group to reverse a tension change which occurred since your last action.",
  "cost": 8
}
```