---
document:
  title: "Printed text of group_interstellar_corporation read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Big Pickle)", version: "big-pickle-2026-10-24-01"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Interstellar Corporation.jpg.gif"
  pool_record: {id: "group_interstellar_corporation", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-24"
  reading_method: "Windows.Media.Ocr (WinRT, en-GB), 4x HighQualityBicubic upscale, whole-scan OCR; permitted by B5-0115"
---

# Interstellar Corporation

## Printed text (transcribed verbatim)

Reading method: Windows.Media.Ocr (WinRT, en-GB), 4x upscale, whole-scan OCR; permitted by B5-0115

Title: Interstellar Corporation
Type line: Group
Printed numbers: (none)
Printed traits: Multiple.
Rules text:
Multiple. Any other voting player may apply influence for you on your turn, with your permission. That player may require you to apply the same amount of influence for him during any of his actions on a future turn.

Flavour text:
Many cancerc?l in htet*tar ttvougFout kroen b.sress wd reach ay?rerS wren n

## Illegible regions

- Flavour block (y >= 375): ILLEGIBLE. OCR produces garbled text; not adopted.

## Pool record text (current, quoted)

> At the start of each round, gain 1 Influence.

## Verdict

CHANGED - the printed card is a "Multiple" trait card that lets another player apply influence for you with a reciprocal obligation; the pool invents a flat round-start income.

Differences (printed versus pool):

1. text: printed "Multiple. Any other voting player may apply influence for you on your turn, with your permission. That player may require you to apply the same amount of influence for him during any of his actions on a future turn.", pool "At the start of each round, gain 1 Influence."
2. Printed traits: printed "Multiple.", pool (no traits field).

Checked and not a difference: title "Interstellar Corporation" agrees; type "Group" agrees; cost 8 (from pool) not printed on card but agrees with pool record.

## Proposed corrected record

```json
{
  "id": "group_interstellar_corporation",
  "title": "Interstellar Corporation",
  "type": "GROUP",
  "subtype": "GROUP",
  "rarity": "UNCOMMON",
  "faction": "ANY",
  "set": "PREMIERE",
  "imageKey": "interstellar_corporation",
  "text": "Multiple. Any other voting player may apply influence for you on your turn, with your permission. That player may require you to apply the same amount of influence for him during any of his actions on a future turn.",
  "cost": 8
}
```