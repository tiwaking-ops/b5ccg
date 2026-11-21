---
document:
  title: "Printed text of aftermath_under_pressure read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "hermes-beam-03", version: "reflection-beam-1.0-501b-a23b-free"}
  last_modified_by_llm: {name: "Hermes (LongCat)", version: "meituan/longcat-2.5-preview:free"}
  created_date: "2026-10-23"
  last_modified_date: "2026-10-26"
  assessor_llm:
    - {name: "Hermes (LongCat)", version: "meituan/longcat-2.5-preview:free", passes: 1, date: "2026-10-26", note: "Independent re-read of the scan under B5-0084 confirming the rules text, flavour text, type line and printed numbers, and correcting three defects: the type line was recorded as a printed trait (no trait line exists on an Aftermath card); the differences section named only the text field and omitted the structured fields; the proposed corrected record invented a type value instead of the pool's type+subtype pair. Different model family (LongCat) from the author (Beam), so the assessment is independent under AGENTS.md section 1."}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Under Pressure.jpg.gif"
  pool_record: {id: "aftermath_under_pressure", file: "b5ccg/resources/cards/premiere.json"}
  deluxe_pool_record: {id: "de_am_under_pressure", file: "b5ccg/resources/cards/deluxe.json"}
  extracted_date: "2026-10-26"
---

# Under Pressure

## Printed text (transcribed verbatim)

Reading method: native vision read of the full scan at 300x458, then cropped and upscaled re-reads of the rules-text band (6x-18x LANCZOS, autocontrast, unsharp) and the flavour band to confirm each line. Mechanical OCR (easyocr) used as corroboration on the type line and the first rules line only.

Title: Under Pressure
Type line: Lost Intrigue Aftermath
Printed numbers: 3 (loses 3 Intrigue), 1 (to a minimum of 1)
Printed traits: none — no trait line is printed on this card

Rules text:
Target participant character loses 3 Intrigue (to a minimum of 1).
Discard this aftermath when his faction wins an Intrigue conflict.

Flavour text:
Security Chief Garibaldi is empowered to arrest anyone on the station who breaks the law, even ambassadors.
The Babylon 5 Ombuds review each case to determine guilt or innocence.
The guilty are imprisoned in Babylon 5's jail ward.

## Illegible regions

- none

## Pool record text (current, quoted)

premiere.json:
> {"id": "aftermath_under_pressure", "title": "Under Pressure", "type": "AFTERMATH", "subtype": "AFTERMATH_LOST_INTRIGUE", "rarity": "UNCOMMON", "faction": "ANY", "set": "PREMIERE", "imageKey": "under_pressure", "text": "Play after losing an Intrigue conflict. Gain 1 Influence.", "triggerCondition": "LOST_INTRIGUE"}

deluxe.json:
> {"id": "de_am_under_pressure", "title": "Under Pressure", "type": "AFTERMATH", "subtype": "AFTERMATH_LOST_INTRIGUE", "rarity": "UNCOMMON", "faction": "ANY", "set": "DELUXE", "imageKey": "under_pressure", "text": "Play after losing an Intrigue conflict. Gain 1 Influence.", "triggerCondition": "LOST_INTRIGUE"}

No deluxe annotation is carried on this record. The scan read here is the Premiere printing.

## Verdict

CHANGED - the printed text differs from the pool text: the printed card reduces a participant character's Intrigue by 3 and is discarded when his faction next wins an Intrigue conflict, while the pool plays after a lost Intrigue conflict and grants 1 Influence.

Differences (printed versus pool):

1. text: printed "Target participant character loses 3 Intrigue (to a minimum of 1). Discard this aftermath when his faction wins an Intrigue conflict.", pool "Play after losing an Intrigue conflict. Gain 1 Influence.". DIFFERS.
2. subtype: printed type line "Lost Intrigue Aftermath", pool subtype "AFTERMATH_LOST_INTRIGUE". AGREES.
3. triggerCondition: printed type line "Lost Intrigue Aftermath", pool "LOST_INTRIGUE". AGREES.
4. flavour: the pool record carries no flavour field at all; the printed flavour text exists only on the card. MISSING IN POOL.
5. traits: the pool record carries no traits field (0 of 446 records do); no trait is printed on this card either. NO DIFFERENCE, and the pool cannot currently carry a trait.

Checked and not a difference: title ("Under Pressure") agrees; type ("AFTERMATH") agrees; cost (none printed, none in pool) agrees; printed numbers — the printed 3 and 1 appear in the printed rules text and in no pool field; subtype and triggerCondition agree.

## Proposed corrected record

```json
{
  "id": "aftermath_under_pressure",
  "title": "Under Pressure",
  "type": "AFTERMATH",
  "subtype": "AFTERMATH_LOST_INTRIGUE",
  "rarity": "UNCOMMON",
  "faction": "ANY",
  "set": "PREMIERE",
  "imageKey": "under_pressure",
  "text": "Target participant character loses 3 Intrigue (to a minimum of 1). Discard this aftermath when his faction wins an Intrigue conflict.",
  "triggerCondition": "LOST_INTRIGUE",
  "traits": []
}
```
