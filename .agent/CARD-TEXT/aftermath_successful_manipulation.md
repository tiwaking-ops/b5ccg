---
document:
  title: "Printed text of aftermath_successful_manipulation read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "hermes-beam-03", version: "reflection-beam-1.0-501b-a23b-free"}
  last_modified_by_llm: {name: "Hermes (LongCat)", version: "meituan/longcat-2.5-preview:free"}
  created_date: "2026-10-23"
  last_modified_date: "2026-10-26"
  assessor_llm:
    - {name: "Hermes (LongCat)", version: "meituan/longcat-2.5-preview:free", passes: 1, date: "2026-10-26", note: "Independent re-read of the scan under B5-0084 confirming the rules text, type line and printed numbers, and correcting four defects: the type line was recorded as a printed trait (no trait line exists on an Aftermath card); the flavour quote read 'puppett' with a double-t where the card prints 'puppet'; the differences section named only the text field and omitted the structured fields; the proposed corrected record invented a type value instead of the pool's type+subtype pair. Different model family (LongCat) from the author (Beam), so the assessment is independent under AGENTS.md section 1."}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Successful Manipulation.jpg.gif"
  pool_record: {id: "aftermath_successful_manipulation", file: "b5ccg/resources/cards/premiere.json"}
  deluxe_pool_record: {id: "de_am_successful_manipulation", file: "b5ccg/resources/cards/deluxe.json"}
  extracted_date: "2026-10-26"
---

# Successful Manipulation

## Printed text (transcribed verbatim)

Reading method: native vision read of the full scan at 305x444, then cropped and upscaled re-reads of the rules-text band and the flavour band (6x-16x LANCZOS, autocontrast, unsharp) to confirm each line. Mechanical OCR (easyocr) used as corroboration on the type line and the rules line only.

Title: Successful Manipulation
Type line: Won Intrigue Aftermath
Printed numbers: +2 (in the rules text)
Printed traits: none — no trait line is printed on this card

Rules text:
Target ambassador gains +2 Intrigue.

Flavour text:
"He played me! He played me like a puppet!"
— Londo Mollari

## Illegible regions

- none

## Pool record text (current, quoted)

premiere.json:
> {"id": "aftermath_successful_manipulation", "title": "Successful Manipulation", "type": "AFTERMATH", "subtype": "AFTERMATH_WON_INTRIGUE", "rarity": "UNCOMMON", "faction": "ANY", "set": "PREMIERE", "imageKey": "successful_manipulation", "text": "Play after winning an Intrigue conflict. Draw 2 cards.", "triggerCondition": "WON_INTRIGUE"}

deluxe.json:
> {"id": "de_am_successful_manipulation", "title": "Successful Manipulation", "type": "AFTERMATH", "subtype": "AFTERMATH_WON_INTRIGUE", "rarity": "UNCOMMON", "faction": "ANY", "set": "DELUXE", "imageKey": "successful_manipulation", "text": "Play after winning an Intrigue conflict. Draw 2 cards.", "triggerCondition": "WON_INTRIGUE"}

No deluxe annotation is carried on this record. The scan read here is the Premiere printing.

## Verdict

CHANGED - the printed text differs from the pool text: the printed card gives the target ambassador +2 Intrigue, while the pool plays after a won Intrigue conflict and draws 2 cards.

Differences (printed versus pool):

1. text: printed "Target ambassador gains +2 Intrigue.", pool "Play after winning an Intrigue conflict. Draw 2 cards.". DIFFERS.
2. subtype: printed type line "Won Intrigue Aftermath", pool subtype "AFTERMATH_WON_INTRIGUE". AGREES.
3. triggerCondition: printed type line "Won Intrigue Aftermath", pool "WON_INTRIGUE". AGREES.
4. flavour: the pool record carries no flavour field at all; the printed flavour text exists only on the card. MISSING IN POOL.
5. traits: the pool record carries no traits field (0 of 446 records do); no trait is printed on this card either. NO DIFFERENCE, and the pool cannot currently carry a trait.

Checked and not a difference: title ("Successful Manipulation") agrees; type ("AFTERMATH") agrees; cost (none printed, none in pool) agrees; printed numbers — the only printed number is +2, which appears in the printed rules text and in no pool field; subtype and triggerCondition agree.

## Proposed corrected record

```json
{
  "id": "aftermath_successful_manipulation",
  "title": "Successful Manipulation",
  "type": "AFTERMATH",
  "subtype": "AFTERMATH_WON_INTRIGUE",
  "rarity": "UNCOMMON",
  "faction": "ANY",
  "set": "PREMIERE",
  "imageKey": "successful_manipulation",
  "text": "Target ambassador gains +2 Intrigue.",
  "triggerCondition": "WON_INTRIGUE",
  "traits": []
}
```
