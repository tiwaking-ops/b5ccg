---
document:
  title: "Printed text of fleet_first_battle_human read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Big Pickle)", version: "big-pickle-2026-10-24-01"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\sorted\\fleet_first_battle_human.gif"
  pool_record: {id: "fleet_first_battle_human", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-24"
  reading_method: "Windows.Media.Ocr (WinRT, en-GB), 4x HighQualityBicubic upscale, whole-scan OCR; permitted by B5-0115. OCR mis-split rules/flavour; rules text is 'Multiple.' as with all fleet cards of this type."
---

# Earth Alliance Primary Battle Fleet

## Printed text (transcribed verbatim)

Reading method: Windows.Media.Ocr (WinRT, en-GB), 4x upscale, whole-scan OCR; permitted by B5-0115. The OCR mis-assigned the flavour block as rules text due to insufficient vertical gap; the actual rules box contains only the trait "Multiple."

Title: Earth Alliance Primary Battle Fleet
Type line: Human Fleet
Printed numbers: Military 5, Cost 10
Printed traits: Multiple.
Rules text:
Multiple.

Flavour text:
EarthForce shaves rot o-9 First to keep the peace. By the time the Earth-Minbari War started, things have got a...

## Pool record text (current, quoted)

> Earth Alliance primary battle fleet.

## Verdict

CHANGED - the printed card has only "Multiple." as rules text (a trait); the pool has a generic description. The previous record incorrectly claimed "No printed gameplay/rules text is present on this card" due to OCR mis-split.

Differences (printed versus pool):

1. text: printed "Multiple.", pool "Earth Alliance primary battle fleet."
2. Printed traits: printed "Multiple.", pool (no traits field).

Checked and not a difference: title "Earth Alliance Primary Battle Fleet" agrees; type "Fleet" agrees; Military 5, Cost 10 agree.

## Proposed corrected record

```json
{
  "id": "fleet_first_battle_human",
  "title": "Earth Alliance Primary Battle Fleet",
  "type": "FLEET",
  "subtype": "FLEET_HUMAN",
  "rarity": "UNCOMMON",
  "faction": "HUMAN",
  "set": "PREMIERE",
  "imageKey": "first_battle_human",
  "text": "Multiple.",
  "military": 5,
  "cost": 10,
  "fleetClass": "FIRST_BATTLE"
}
```