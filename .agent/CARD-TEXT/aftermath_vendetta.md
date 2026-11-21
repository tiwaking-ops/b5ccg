---
document:
  title: "Printed text of aftermath_vendetta read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "hermes-beam-03", version: "reflection-beam-1.0-501b-a23b-free"}
  last_modified_by_llm: {name: "Hermes (LongCat)", version: "meituan/longcat-2.5-preview:free"}
  created_date: "2026-10-23"
  last_modified_date: "2026-10-26"
  assessor_llm:
    - {name: "Hermes (LongCat)", version: "meituan/longcat-2.5-preview:free", passes: 1, date: "2026-10-26", note: "Independent re-read of the scan under B5-0084 confirming the rules text, flavour text, type line and printed numbers, and correcting three defects: the type line was recorded as a printed trait (no trait line exists on an Aftermath card); the differences section named only the text field and omitted the structured fields; the proposed corrected record invented a type value instead of the pool's type+subtype pair. Different model family (LongCat) from the author (Beam), so the assessment is independent under AGENTS.md section 1."}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Vendetta.jpg.gif"
  pool_record: {id: "aftermath_vendetta", file: "b5ccg/resources/cards/premiere.json"}
  deluxe_pool_record: {id: "de_am_vendetta", file: "b5ccg/resources/cards/deluxe.json"}
  extracted_date: "2026-10-26"
---

# Vendetta

## Printed text (transcribed verbatim)

Reading method: native vision read of the full scan at 305x446, then cropped and upscaled re-reads of the rules-text band (6x-14x LANCZOS, autocontrast, unsharp) and the flavour band to confirm each line. Mechanical OCR (easyocr) used as corroboration on the type line and the first rules line only.

Title: Vendetta
Type line: Lost Aftermath
Printed numbers: none — no digit is printed anywhere on the card (verified across the rules text and the flavour text)
Printed traits: none — no trait line is printed on this card

Rules text:
Target one of your characters. Play only after another player has neutralized one of your supporting characters in an attack. Your target character gains a Strife Mark whenever attacking the neutralized character's attacker.

Flavour text:
Unlike the Narn and Centauri, who are famous for their vendettas, the Markab have no such reported inclinations.

## Illegible regions

- none

## Pool record text (current, quoted)

premiere.json:
> {"id": "aftermath_vendetta", "title": "Vendetta", "type": "AFTERMATH", "subtype": "AFTERMATH_LOST", "rarity": "RARE", "faction": "ANY", "set": "PREMIERE", "imageKey": "vendetta", "text": "Play after losing any conflict. The winner's next conflict gain is reduced by 2.", "triggerCondition": "LOST"}

deluxe.json:
> {"id": "de_am_vendetta", "title": "Vendetta", "type": "AFTERMATH", "subtype": "AFTERMATH_LOST", "rarity": "RARE", "faction": "ANY", "set": "DELUXE", "imageKey": "vendetta", "text": "Play after losing any conflict. The winner's next conflict gain is reduced by 2.", "triggerCondition": "LOST"}

No deluxe annotation is carried on this record. The scan read here is the Premiere printing.

## Verdict

CHANGED - the printed text differs completely from the pool text: the printed card targets one of your own characters and grants it a Strife Mark when attacking the neutralizer's attacker, while the pool plays after losing any conflict and reduces the winner's next conflict gain by 2.

Differences (printed versus pool):

1. text: printed "Target one of your characters. Play only after another player has neutralized one of your supporting characters in an attack. Your target character gains a Strife Mark whenever attacking the neutralized character's attacker.", pool "Play after losing any conflict. The winner's next conflict gain is reduced by 2.". DIFFERS.
2. subtype: printed type line "Lost Aftermath", pool subtype "AFTERMATH_LOST". AGREES.
3. triggerCondition: printed type line "Lost Aftermath", pool "LOST". AGREES.
4. flavour: the pool record carries no flavour field at all; the printed flavour text exists only on the card. MISSING IN POOL.
5. traits: the pool record carries no traits field (0 of 446 records do); no trait is printed on this card either. NO DIFFERENCE, and the pool cannot currently carry a trait.

Checked and not a difference: title ("Vendetta") agrees; type ("AFTERMATH") agrees; cost (none printed, none in pool) agrees; printed numbers — no digit is printed on the card, and the pool text carries a 2 that has no printed counterpart (see item 1); subtype and triggerCondition agree.

## Proposed corrected record

```json
{
  "id": "aftermath_vendetta",
  "title": "Vendetta",
  "type": "AFTERMATH",
  "subtype": "AFTERMATH_LOST",
  "rarity": "RARE",
  "faction": "ANY",
  "set": "PREMIERE",
  "imageKey": "vendetta",
  "text": "Target one of your characters. Play only after another player has neutralized one of your supporting characters in an attack. Your target character gains a Strife Mark whenever attacking the neutralized character's attacker.",
  "triggerCondition": "LOST",
  "traits": []
}
```
