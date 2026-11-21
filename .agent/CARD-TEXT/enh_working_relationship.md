---
document:
  title: "Printed text of enh_working_relationship read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL 120B)", version: "nemotron-3.5-super-vl-120b-a12b"}
  assessor_llm:
    - {name: "Hermes (longcat-2.5-preview)", version: "longcat-2-5-preview-free", passes: 1, date: "2026-10-25", note: "independent verification (B5-0060). Different model family (LongCat) from the author (Nemotron) and a different agent id, so the pass is independent under AGENTS.md section 1. Re-read the scan at native resolution and confirmed the title, the type line, the cost, the complete rules text and the complete flavour text; the pool transcription of both printings is verbatim; the CHANGED verdict and its three named differences are correct. The printed-traits line already read 'none printed', which is right - no trait line appears on the card."}
  last_modified_date: "2026-10-25"
  last_modified_by_llm: {name: "Hermes (longcat-2.5-preview)", version: "longcat-2-5-preview-free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Working Relationship.jpg.gif"
  pool_record: {id: "enh_working_relationship", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-25"
---

# Working Relationship

## Printed text (transcribed verbatim)

Reading method: native image read; full card legible, no cropping or upscaling required.

Title: Working Relationship
Type line: Character Enhancement
Printed numbers: cost 4 (bottom-right circle)
Printed traits: none printed on the card
Rules text:
Target your ambassador, and choose a race other than your own. Your ambassador can sponsor characters of that race at -2 influence cost. You may play this card once for each race.

Flavour text:
For Babylon 5 to function smoothly, it is important that the various races not just work with each other but trust one another. Failure to do so may have lethal consequences.

## Illegible regions

None.

## Pool record text (current, quoted)

Premiere (b5ccg/resources/cards/premiere.json):
> {"id":"enh_working_relationship","title":"Working Relationship","type":"ENHANCEMENT","subtype":"ENHANCEMENT_CHARACTER","rarity":"UNCOMMON","faction":"ANY","set":"PREMIERE","imageKey":"working_relationship","text":"Attach to a Character. That character gains +2 Diplomacy. Once per round you may use this character's Diplomacy to support another player's Diplomacy conflict.","diplomacyBonus":2,"intrigueBonus":0,"psiBonus":0,"militaryBonus":0,"leadershipBonus":0,"cost":4}

Deluxe (b5ccg/resources/cards/deluxe.json):
> {"id":"de_enh_working_relationship","title":"Working Relationship","type":"ENHANCEMENT","subtype":"ENHANCEMENT_CHARACTER","rarity":"UNCOMMON","faction":"ANY","set":"DELUXE","imageKey":"working_relationship","text":"Attach to a Character. That character gains +2 Diplomacy. Once per round you may use this character's Diplomacy to support another player's Diplomacy conflict. (Deluxe text change: may now also use their Intrigue in Intrigue conflicts.)","diplomacyBonus":2,"intrigueBonus":0,"psiBonus":0,"militaryBonus":0,"leadershipBonus":0,"cost":4}

## Verdict

CHANGED - the printed rules text differs from the pool record on every substantive field (title agrees, cost agrees, rules text is a different card entirely).

Differences (printed versus pool):

1. Rules text: printed "Target your ambassador, and choose a race other than your own. Your ambassador can sponsor characters of that race at -2 influence cost. You may play this card once for each race.", pool premiere "Attach to a Character. That character gains +2 Diplomacy. Once per round you may use this character's Diplomacy to support another player's Diplomacy conflict." (deluxe adds: "(Deluxe text change: may now also use their Intrigue in Intrigue conflicts.)")
2. Flavour text: printed has a flavour block ("For Babylon 5 to function smoothly..."), pool carries no flavour field.
3. Behaviour field: pool carries diplomacyBonus=2, but the printed card grants -2 influence cost for sponsoring characters of a chosen race, not +2 Diplomacy to an attached character.

Checked and not a difference:
- Title: printed "Working Relationship" agrees with pool "Working Relationship".
- Cost: printed 4 agrees with pool cost 4.
- Type: printed "Character Enhancement" agrees with pool type ENHANCEMENT / subtype ENHANCEMENT_CHARACTER.
- Printed traits: none printed; pool has no traits field (pool carries no traits field for any record, per the README).

## Proposed corrected record

```json
{
  "id": "enh_working_relationship",
  "title": "Working Relationship",
  "type": "ENHANCEMENT",
  "subtype": "ENHANCEMENT_CHARACTER",
  "rarity": "UNCOMMON",
  "faction": "ANY",
  "set": "PREMIERE",
  "imageKey": "working_relationship",
  "text": "Target your ambassador, and choose a race other than your own. Your ambassador can sponsor characters of that race at -2 influence cost. You may play this card once for each race.",
  "flavour": "For Babylon 5 to function smoothly, it is important that the various races not just work with each other but trust one another. Failure to do so may have lethal consequences.",
  "diplomacyBonus": 0,
  "intrigueBonus": 0,
  "psiBonus": 0,
  "militaryBonus": 0,
  "leadershipBonus": 0,
  "cost": 4
}
```

The proposed record is a **proposal**. The rewrite row decides what is applied, and it is a separate claim on `resources`.
