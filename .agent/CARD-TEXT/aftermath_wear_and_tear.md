---
document:
  title: "Printed text of aftermath_wear_and_tear read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "hermes-beam-03", version: "reflection-beam-1.0-501b-a23b-free"}
  last_modified_by_llm: {name: "Hermes (LongCat)", version: "meituan/longcat-2.5-preview:free"}
  created_date: "2026-10-23"
  last_modified_date: "2026-10-26"
  assessor_llm:
    - {name: "Hermes (LongCat)", version: "meituan/longcat-2.5-preview:free", passes: 1, date: "2026-10-26", note: "Independent re-read of the scan under B5-0084 confirming the rules text, flavour text, type line and printed numbers, and correcting three defects: the type line was recorded as a printed trait (no trait line exists on an Aftermath card); the differences section named only the text field and omitted the structured fields; the proposed corrected record invented a type value instead of the pool's type+subtype pair. Different model family (LongCat) from the author (Beam), so the assessment is independent under AGENTS.md section 1."}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Wear and Tear.jpg.gif"
  pool_record: {id: "aftermath_wear_and_tear", file: "b5ccg/resources/cards/premiere.json"}
  deluxe_pool_record: {id: "de_am_wear_and_tear", file: "b5ccg/resources/cards/deluxe.json"}
  extracted_date: "2026-10-26"
---

# Wear and Tear

## Printed text (transcribed verbatim)

Reading method: native vision read of the full scan at 305x453, then cropped and upscaled re-reads of the rules-text band (6x-18x LANCZOS, autocontrast, unsharp) and the flavour band to confirm each line. Mechanical OCR (easyocr) used as corroboration on the type line and the first rules line only.

Title: Wear and Tear
Type line: Military Participant Aftermath
Printed numbers: 1 (1 point of damage)
Printed traits: none — no trait line is printed on this card

Rules text:
Inflict 1 point of damage on every fleet that participated in the conflict. (Discard this aftermath after play.)

Flavour text:
On extended campaigns of warfare, a military fleet suffers innumerable minor breakdowns. Combining the usual wear with the rigors of battle leaves nearly every ship that comes through a major engagement with the need for some kind of repairs.

## Illegible regions

- none

## Pool record text (current, quoted)

premiere.json:
> {"id": "aftermath_wear_and_tear", "title": "Wear and Tear", "type": "AFTERMATH", "subtype": "AFTERMATH_MILITARY_PARTICIPANT", "rarity": "UNCOMMON", "faction": "ANY", "set": "PREMIERE", "imageKey": "wear_and_tear", "text": "Play after a Military conflict. All fleets that participated are rotated.", "triggerCondition": "MILITARY_PARTICIPANT"}

deluxe.json:
> {"id": "de_am_wear_and_tear", "title": "Wear and Tear", "type": "AFTERMATH", "subtype": "AFTERMATH_MILITARY_PARTICIPANT", "rarity": "UNCOMMON", "faction": "ANY", "set": "DELUXE", "imageKey": "wear_and_tear", "text": "Play after a Military conflict. All fleets that participated are rotated. (Deluxe art/text change: winner may exempt one of their own fleets from rotation.)", "triggerCondition": "MILITARY_PARTICIPANT"}

The parenthetical "(Deluxe art/text change: ...)" is an unverified claim recorded in the pool, not printed text. The scan read here is the Premiere printing.

## Verdict

CHANGED - the printed text differs from the pool text: the printed card inflicts 1 point of damage on every fleet that participated in the conflict, while the pool plays after a Military conflict and rotates all participating fleets.

Differences (printed versus pool):

1. text: printed "Inflict 1 point of damage on every fleet that participated in the conflict. (Discard this aftermath after play.)", pool "Play after a Military conflict. All fleets that participated are rotated.". DIFFERS.
2. subtype: printed type line "Military Participant Aftermath", pool subtype "AFTERMATH_MILITARY_PARTICIPANT". AGREES.
3. triggerCondition: printed type line "Military Participant Aftermath", pool "MILITARY_PARTICIPANT". AGREES.
4. flavour: the pool record carries no flavour field at all; the printed flavour text exists only on the card. MISSING IN POOL.
5. traits: the pool record carries no traits field (0 of 446 records do); no trait is printed on this card either. NO DIFFERENCE, and the pool cannot currently carry a trait.

Checked and not a difference: title ("Wear and Tear") agrees; type ("AFTERMATH") agrees; cost (none printed, none in pool) agrees; printed numbers — the printed 1 appears in the printed rules text and in no pool field; subtype and triggerCondition agree.

## Proposed corrected record

```json
{
  "id": "aftermath_wear_and_tear",
  "title": "Wear and Tear",
  "type": "AFTERMATH",
  "subtype": "AFTERMATH_MILITARY_PARTICIPANT",
  "rarity": "UNCOMMON",
  "faction": "ANY",
  "set": "PREMIERE",
  "imageKey": "wear_and_tear",
  "text": "Inflict 1 point of damage on every fleet that participated in the conflict. (Discard this aftermath after play.)",
  "triggerCondition": "MILITARY_PARTICIPANT",
  "traits": []
}
```
