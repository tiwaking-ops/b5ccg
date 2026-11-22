---
document:
  title: "Printed text of aftermath_wounded read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "hermes-beam-03", version: "reflection-beam-1.0-501b-a23b-free"}
  last_modified_by_llm: {name: "Hermes (LongCat)", version: "meituan/longcat-2.5-preview:free"}
  created_date: "2026-10-23"
  last_modified_date: "2026-10-26"
  assessor_llm:
    - {name: "Hermes (LongCat)", version: "meituan/longcat-2.5-preview:free", passes: 1, date: "2026-10-26", note: "Independent re-read of the scan under B5-0084 confirming the rules text, flavour text, type line and printed numbers, and correcting four defects: the type line was recorded as a printed trait (no trait line exists on an Aftermath card); the differences section named only the text field and omitted the structured fields; the proposed corrected record invented a type value instead of the pool's type+subtype pair; the pool subtype AFTERMATH_LOST is broader than the printed type line 'Lost Intrigue or Military Aftermath' and that divergence was not named. Different model family (LongCat) from the author (Beam), so the assessment is independent under AGENTS.md section 1."}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Wounded.jpg.gif"
  pool_record: {id: "aftermath_wounded", file: "b5ccg/resources/cards/premiere.json"}
  deluxe_pool_record: {id: "de_am_wounded", file: "b5ccg/resources/cards/deluxe.json"}
  extracted_date: "2026-10-26"
---

# Wounded

## Printed text (transcribed verbatim)

Reading method: native vision read of the full scan at 305x451, then cropped and upscaled re-reads of the rules-text band (6x-12x LANCZOS, autocontrast, unsharp) and the flavour band to confirm each line. Mechanical OCR (easyocr) used as corroboration on the first rules line only.

Title: Wounded
Type line: Lost Intrigue or Military Aftermath
Printed numbers: 1 (1 point of severe damage)
Printed traits: none — no trait line is printed on this card (verified by a full-card layout read: title, art, type line, rules text, divider, flavour text; nothing between the type line and the rules text)

Rules text:
Target participant character is neutralized, and takes 1 point of severe damage for each Doom Mark he has. (Discard this aftermath after play.)

Flavour text:
Great leaders should keep in mind that they are not immortal. They are flesh and blood just like everyone else. They should be careful about risking their lives, because the loss of a leader is traumatic to a cause.

## Illegible regions

- none

## Pool record text (current, quoted)

premiere.json:
> {"id": "aftermath_wounded", "title": "Wounded", "type": "AFTERMATH", "subtype": "AFTERMATH_LOST", "rarity": "RARE", "faction": "ANY", "set": "PREMIERE", "imageKey": "wounded", "text": "Play on an opponent after they lose an Intrigue or Military conflict. One of their Inner Circle characters is damaged.", "triggerCondition": "LOST"}

deluxe.json:
> {"id": "de_am_wounded", "title": "Wounded", "type": "AFTERMATH", "subtype": "AFTERMATH_LOST", "rarity": "RARE", "faction": "ANY", "set": "DELUXE", "imageKey": "wounded", "text": "Play on an opponent after they lose an Intrigue or Military conflict. One of their Inner Circle characters is damaged. (Deluxe text change: you choose which character is damaged.)", "triggerCondition": "LOST"}

The parenthetical "(Deluxe text change: ...)" is an unverified claim recorded in the pool, not printed text. The scan read here is the Premiere printing.

## Verdict

CHANGED - the printed text differs from the pool text: the printed card neutralizes a participant character and deals 1 point of severe damage per Doom Mark, while the pool plays on an opponent after they lose an Intrigue or Military conflict and damages one of their Inner Circle characters.

Differences (printed versus pool):

1. text: printed "Target participant character is neutralized, and takes 1 point of severe damage for each Doom Mark he has. (Discard this aftermath after play.)", pool "Play on an opponent after they lose an Intrigue or Military conflict. One of their Inner Circle characters is damaged.". DIFFERS.
2. subtype: printed type line "Lost Intrigue or Military Aftermath", pool subtype "AFTERMATH_LOST". PARTIAL — the pool's subtype is broader than the printed type line; the printed line restricts the trigger to a lost Intrigue or Military conflict, while the pool's LOST admits any lost conflict.
3. triggerCondition: printed type line "Lost Intrigue or Military Aftermath", pool "LOST". PARTIAL — same reading as item 2; the pool's trigger is broader than the printed one.
4. flavour: the pool record carries no flavour field at all; the printed flavour text exists only on the card. MISSING IN POOL.
5. traits: the pool record carries no traits field (0 of 446 records do); no trait is printed on this card either. NO DIFFERENCE, and the pool cannot currently carry a trait.

Checked and not a difference: title ("Wounded") agrees; type ("AFTERMATH") agrees; cost (none printed, none in pool) agrees; printed numbers — the printed 1 appears in the printed rules text and in no pool field.

## Proposed corrected record

```json
{
  "id": "aftermath_wounded",
  "title": "Wounded",
  "type": "AFTERMATH",
  "subtype": "AFTERMATH_LOST",
  "rarity": "RARE",
  "faction": "ANY",
  "set": "PREMIERE",
  "imageKey": "wounded",
  "text": "Target participant character is neutralized, and takes 1 point of severe damage for each Doom Mark he has. (Discard this aftermath after play.)",
  "triggerCondition": "LOST",
  "traits": []
}
```

The subtype is left at the pool's value and the divergence is recorded above rather than silently resolved: the printed type line restricts the trigger to Intrigue or Military conflicts, and the pool's `AFTERMATH_LOST` does not. Whether the pool's subtype should be narrowed is a rewrite-row decision (B5-0103), not this row's.

The proposed record is a **proposal**. The rewrite row decides what is applied, and it is a separate claim on `resources`.
