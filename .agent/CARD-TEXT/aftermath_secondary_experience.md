---
document:
  title: "Printed text of aftermath_secondary_experience read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "hermes-beam-03", version: "reflection-beam-1.0-501b-a23b-free"}
  last_modified_by_llm: {name: "Hermes (LongCat)", version: "meituan/longcat-2.5-preview:free"}
  created_date: "2026-10-23"
  last_modified_date: "2026-10-26"
  assessor_llm:
    - {name: "Hermes (LongCat)", version: "meituan/longcat-2.5-preview:free", passes: 1, date: "2026-10-26", note: "Independent re-read of the scan under B5-0084 confirming the rules text, flavour text, type line and printed numbers, and correcting three defects: the type line was recorded as a printed trait (no trait line exists on an Aftermath card); the differences section named only the text field and omitted the structured fields; the proposed corrected record invented a type value instead of the pool's type+subtype pair. Different model family (LongCat) from the author (Beam), so the assessment is independent under AGENTS.md section 1."}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Secondary Experience.jpg.gif"
  pool_record: {id: "aftermath_secondary_experience", file: "b5ccg/resources/cards/premiere.json"}
  deluxe_pool_record: {id: "de_am_secondary_experience", file: "b5ccg/resources/cards/deluxe.json"}
  extracted_date: "2026-10-26"
---

# Secondary Experience

## Printed text (transcribed verbatim)

Reading method: native vision read of the full scan at 305x459, then cropped and upscaled re-reads of the rules-text band (6x-12x LANCZOS, autocontrast, unsharp) and the flavour band to confirm each line. Mechanical OCR (easyocr) used as corroboration on the type line and the first rules line only.

Title: Secondary Experience
Type line: Won Aftermath
Printed numbers: +2 (in the rules text)
Printed traits: none — no trait line is printed on this card (verified by a full-card layout read: title, art, type line, rules text, divider, flavour text; nothing between the type line and the rules text)

Rules text:
Target a participant character whose ability used in the conflict is not his highest ability.
Character gains +2 in the ability used in the conflict.

Flavour text:
Ambassador Delenn was more than she appeared to be, when she arrived on Babylon 5. She was actually a member of the Grey Council, assigned to Babylon 5 to watch Jeffrey Sinclair and determine if he is the fulfillment of ancient prophecy.

## Illegible regions

- none

## Pool record text (current, quoted)

premiere.json:
> {"id": "aftermath_secondary_experience", "title": "Secondary Experience", "type": "AFTERMATH", "subtype": "AFTERMATH_WON_PARTICIPANT", "rarity": "FIXED", "faction": "ANY", "set": "PREMIERE", "imageKey": "secondary_experience", "text": "Play after any conflict in which you participated as a supporter and the initiator won. Gain 1 Influence.", "triggerCondition": "WON_PARTICIPANT"}

deluxe.json:
> {"id": "de_am_secondary_experience", "title": "Secondary Experience", "type": "AFTERMATH", "subtype": "AFTERMATH_WON_PARTICIPANT", "rarity": "FIXED", "faction": "ANY", "set": "DELUXE", "imageKey": "secondary_experience", "text": "Play after any conflict in which you participated as a supporter and the initiator won. Gain 1 Influence. (Deluxe type change: now classified as Aftermath - Won rather than Aftermath - Won Participant.)", "triggerCondition": "WON_PARTICIPANT"}

The parenthetical "(Deluxe type change: ...)" is an unverified claim recorded in the pool, not printed text. The scan read here is the Premiere printing.

## Verdict

CHANGED - the printed text differs completely from the pool text: the printed card targets a participant character and grants +2 in the ability used in the conflict, while the pool plays after a conflict you supported and grants 1 Influence.

Differences (printed versus pool):

1. text: printed "Target a participant character whose ability used in the conflict is not his highest ability. Character gains +2 in the ability used in the conflict.", pool "Play after any conflict in which you participated as a supporter and the initiator won. Gain 1 Influence.". DIFFERS.
2. subtype: printed type line "Won Aftermath", pool subtype "AFTERMATH_WON_PARTICIPANT". PARTIAL — the pool's subtype is more specific than the printed type line; the printed rules text ("Target a participant character") is what supports the PARTICIPANT qualifier.
3. triggerCondition: printed type line "Won Aftermath" (no participant qualifier), pool "WON_PARTICIPANT". PARTIAL — same reading as item 2.
4. flavour: the pool record carries no flavour field at all; the printed flavour text exists only on the card. MISSING IN POOL.
5. traits: the pool record carries no traits field (0 of 446 records do); no trait is printed on this card either. NO DIFFERENCE, and the pool cannot currently carry a trait.

Checked and not a difference: title ("Secondary Experience") agrees; type ("AFTERMATH") agrees; cost (none printed, none in pool) agrees; printed numbers — the only printed number is +2, which appears in the printed rules text and in no pool field.

## Proposed corrected record

```json
{
  "id": "aftermath_secondary_experience",
  "title": "Secondary Experience",
  "type": "AFTERMATH",
  "subtype": "AFTERMATH_WON_PARTICIPANT",
  "rarity": "FIXED",
  "faction": "ANY",
  "set": "PREMIERE",
  "imageKey": "secondary_experience",
  "text": "Target a participant character whose ability used in the conflict is not his highest ability. Character gains +2 in the ability used in the conflict.",
  "triggerCondition": "WON_PARTICIPANT",
  "traits": []
}
```
