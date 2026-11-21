---
document:
  title: "Printed text of aftermath_skeletons_in_the_closet read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "hermes-beam-03", version: "reflection-beam-1.0-501b-a23b-free"}
  last_modified_by_llm: {name: "Hermes (LongCat)", version: "meituan/longcat-2.5-preview:free"}
  created_date: "2026-10-23"
  last_modified_date: "2026-10-26"
  assessor_llm:
    - {name: "Hermes (LongCat)", version: "meituan/longcat-2.5-preview:free", passes: 1, date: "2026-10-26", note: "Independent re-read of the scan under B5-0084 confirming the rules text, flavour text, type line and printed numbers, and correcting four defects: the type line was recorded as a printed trait (no trait line exists on an Aftermath card); 'Printed numbers: none visible' was wrong, the card prints two 1s; the differences section named only the text field and omitted the structured fields; the proposed corrected record invented a type value instead of the pool's type+subtype pair. Different model family (LongCat) from the author (Beam), so the assessment is independent under AGENTS.md section 1."}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Skeletons in the Closet.jpg.gif"
  pool_record: {id: "aftermath_skeletons_in_the_closet", file: "b5ccg/resources/cards/premiere.json"}
  deluxe_pool_record: {id: "de_am_skeletons_in_the_closet", file: "b5ccg/resources/cards/deluxe.json"}
  extracted_date: "2026-10-26"
---

# Skeletons in the Closet

## Printed text (transcribed verbatim)

Reading method: native vision read of the full scan at 305x458, then cropped and upscaled re-reads of the rules-text band (6x-18x LANCZOS, autocontrast, unsharp) and the flavour band to confirm each line. Mechanical OCR (easyocr) used as corroboration on the type line and the first rules line only.

Title: Skeletons in the Closet
Type line: Participant Aftermath
Printed numbers: 1 (drop by 1 per Doom Mark), 1 (to a minimum of 1)
Printed traits: none — no trait line is printed on this card (verified by a full-card layout read: title, art, type line, rules text, divider, flavour text; nothing between the type line and the rules text)

Rules text:
Target a participant character.
All of the character's abilities drop by 1 per Doom Mark he has, to a minimum of 1.
Purge all his Doom Marks.

Flavour text:
Morden, the Shadow's agent, is always accompanied by two or three Shadows who hide themselves in visible light.
Because he is never alone, they always assure that he does their bidding.

## Illegible regions

- none

## Pool record text (current, quoted)

premiere.json:
> {"id": "aftermath_skeletons_in_the_closet", "title": "Skeletons in the Closet", "type": "AFTERMATH", "subtype": "AFTERMATH_PARTICIPANT", "rarity": "RARE", "faction": "ANY", "set": "PREMIERE", "imageKey": "skeletons_in_the_closet", "text": "Play after any conflict. Look at the losing player's hand; you may discard 1 card from it.", "triggerCondition": "PARTICIPANT"}

deluxe.json:
> {"id": "de_am_skeletons_in_the_closet", "title": "Skeletons in the Closet", "type": "AFTERMATH", "subtype": "AFTERMATH_PARTICIPANT", "rarity": "RARE", "faction": "ANY", "set": "DELUXE", "imageKey": "skeletons_in_the_closet", "text": "Play after any conflict. Look at the losing player's hand; you may discard 1 card from it.", "triggerCondition": "PARTICIPANT"}

No deluxe annotation is carried on this record. The scan read here is the Premiere printing.

## Verdict

CHANGED - the printed text differs completely from the pool text: the printed card targets a participant character, reduces each ability by 1 per Doom Mark to a minimum of 1 and purges the Doom Marks, while the pool plays after any conflict and lets you look at and discard from the losing player's hand.

Differences (printed versus pool):

1. text: printed "Target a participant character. All of the character's abilities drop by 1 per Doom Mark he has, to a minimum of 1. Purge all his Doom Marks.", pool "Play after any conflict. Look at the losing player's hand; you may discard 1 card from it.". DIFFERS.
2. subtype: printed type line "Participant Aftermath", pool subtype "AFTERMATH_PARTICIPANT". AGREES.
3. triggerCondition: printed type line "Participant Aftermath", pool "PARTICIPANT". AGREES.
4. flavour: the pool record carries no flavour field at all; the printed flavour text exists only on the card. MISSING IN POOL.
5. traits: the pool record carries no traits field (0 of 446 records do); no trait is printed on this card either. NO DIFFERENCE, and the pool cannot currently carry a trait.

Checked and not a difference: title ("Skeletons in the Closet") agrees; type ("AFTERMATH") agrees; cost (none printed, none in pool) agrees; printed numbers — the two printed 1s appear in the printed rules text and in no pool field; subtype and triggerCondition agree.

## Proposed corrected record

```json
{
  "id": "aftermath_skeletons_in_the_closet",
  "title": "Skeletons in the Closet",
  "type": "AFTERMATH",
  "subtype": "AFTERMATH_PARTICIPANT",
  "rarity": "RARE",
  "faction": "ANY",
  "set": "PREMIERE",
  "imageKey": "skeletons_in_the_closet",
  "text": "Target a participant character. All of the character's abilities drop by 1 per Doom Mark he has, to a minimum of 1. Purge all his Doom Marks.",
  "triggerCondition": "PARTICIPANT",
  "traits": []
}
```
