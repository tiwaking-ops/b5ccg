---
document:
  title: "Printed text of group_influential_lords read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Big Pickle)", version: "big-pickle-2026-10-24-01"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Influential Lords.jpg.gif"
  pool_record: {id: "group_influential_lords", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-24"
  reading_method: "Windows.Media.Ocr (WinRT, en-GB), 4x HighQualityBicubic upscale, whole-scan OCR; permitted by B5-0115"
---

# Influential Lords

## Printed text (transcribed verbatim)

Reading method: Windows.Media.Ocr (WinRT, en-GB), 4x upscale, whole-scan OCR; permitted by B5-0115

Title: Influential Lords
Type line: Centauri Group
Printed numbers: 5, 3
Printed traits: (none)
Rules text:
If a conflict can increase Centauri influence, rotate this group to apply +5 Diplomacy or +3 Intrigue in support of the conflict.

Flavour text:
roydco.Jt6a Tre heads d pat houss wa t trey a &est. bJt as Ely

## Illegible regions

- Flavour block (y >= 378): ILLEGIBLE. OCR produces garbled text; not adopted.

## Pool record text (current, quoted)

> Centauri only. At the start of each round, gain 1 Influence if you have 3 or more Centauri characters in your Inner Circle.

## Verdict

CHANGED - the printed card gives a conditional Diplomacy/Intrigue bonus in Centauri-influence conflicts; the pool invents a round-start income conditional on Centauri characters in Inner Circle.

Differences (printed versus pool):

1. text: printed "If a conflict can increase Centauri influence, rotate this group to apply +5 Diplomacy or +3 Intrigue in support of the conflict.", pool "Centauri only. At the start of each round, gain 1 Influence if you have 3 or more Centauri characters in your Inner Circle."
2. faction: printed "Centauri" (type line), pool "CENTAURI" (agrees but pool adds "only").

Checked and not a difference: title "Influential Lords" agrees; type "Group" agrees; cost 8 (from pool) not printed on card but agrees with pool record.

## Proposed corrected record

```json
{
  "id": "group_influential_lords",
  "title": "Influential Lords",
  "type": "GROUP",
  "subtype": "GROUP",
  "rarity": "UNCOMMON",
  "faction": "CENTAURI",
  "set": "PREMIERE",
  "imageKey": "influential_lords",
  "text": "If a conflict can increase Centauri influence, rotate this group to apply +5 Diplomacy or +3 Intrigue in support of the conflict.",
  "cost": 8
}
```