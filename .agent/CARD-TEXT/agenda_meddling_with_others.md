---
document:
  title: "Printed text of agenda_meddling_with_others read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "hermes-beam-03", version: "reflection-beam-1.0-501b-a23b-free"}
  assessor_llm:
    - {name: "Hermes (longcat-2.5-preview)", version: "longcat-2-5-preview-free", passes: 1, date: "2026-10-25", note: "independent scan re-read and record repair (B5-0062). Different model family (LongCat) from the author (Reflection Beam) and a different agent id, so the pass is independent under AGENTS.md section 1. Re-read the scan and confirmed the title, type line, every printed number and the complete rules and flavour text. Repaired three acceptance gaps the original record carried: the printed-traits line listed rules-text words as traits, the pool record was quoted as a text line rather than the record, and the verdict named only the text field and omitted the structured fields (winCondition, isMajorAgenda) that the printed card does not support."}
  last_modified_date: "2026-10-25"
  last_modified_by_llm: {name: "Hermes (longcat-2.5-preview)", version: "longcat-2-5-preview-free"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Meddling with Others.jpg.gif"
  pool_record: {id: "agenda_meddling_with_others", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-23"
---

# Meddling with Others

## Printed text (transcribed verbatim)

Reading method: native vision read of the full scan. Read independently twice in this session (2026-10-25); both reads agree with each other and with the original 2026-10-23 transcription.

Title: Meddling with Others
Type line: Agenda
Printed numbers: 5 influence, 1 unrest, 1 influence, 1 sponsorship cost
Printed traits: none printed

Rules text:
Your ambassador gains a Doom Mark.
Apply 5 influence to initiate one conflict against a target race: Intrigue: If successful, the target's unrest increases by 1. Diplomacy: If successful, factions of the target race lose 1 influence. Military: If successful, the cost for all players to sponsor fleets of that race increases by 1.

Flavour text:
The skills of a crafty warship captain may be applied in different ways.
Captain Sheridan applies the tactical strategy of a feint to diplomatic situations.
He may be able to persuade the alien ambassadors to act according to his wishes.

## Illegible regions

- none

## Pool record text (current, quoted)

Premiere (`agenda_meddling_with_others`, b5ccg/resources/cards/premiere.json) - full record:

> {
>   "id": "agenda_meddling_with_others",
>   "title": "Meddling with Others",
>   "type": "AGENDA",
>   "subtype": "AGENDA",
>   "rarity": "UNCOMMON",
>   "faction": "ANY",
>   "set": "PREMIERE",
>   "imageKey": "meddling_with_others",
>   "text": "Win Condition: Reach 20 Influence. Ongoing: When an opponent wins a conflict by more than 3, gain 1 Influence.",
>   "isMajorAgenda": false,
>   "winCondition": "INFLUENCE_20"
> }

Deluxe (`de_agenda_meddling_with_others`, b5ccg/resources/cards/deluxe.json) - full record:

> {
>   "id": "de_agenda_meddling_with_others",
>   "title": "Meddling with Others",
>   "type": "AGENDA",
>   "subtype": "AGENDA",
>   "rarity": "UNCOMMON",
>   "faction": "ANY",
>   "set": "DELUXE",
>   "imageKey": "meddling_with_others",
>   "text": "Win Condition: Reach 20 Influence. Ongoing: When an opponent wins a conflict by more than 3, gain 1 Influence. (Deluxe text change: threshold reduced from 3 to 2.)",
>   "isMajorAgenda": false,
>   "winCondition": "INFLUENCE_20"
> }

The parenthesised Deluxe sentence is a **deluxe-only annotation, not printed text** - no such sentence appears on the scanned card. Per the B5-0124/B5-0126 precedent it is preserved verbatim here as an unverified claim and is not promoted into the corrected record's text.

## Verdict

CHANGED - the printed text and the structured `winCondition` field differ from the pool record; the pool describes a generic influence-threshold agenda while the printed card describes a specific ongoing ability.

Differences (printed versus pool):

1. Text: printed "Your ambassador gains a Doom Mark. Apply 5 influence to initiate one conflict against a target race: Intrigue: If successful, the target's unrest increases by 1. Diplomacy: If successful, factions of the target race lose 1 influence. Military: If successful, the cost for all players to sponsor fleets of that race increases by 1.", pool "Win Condition: Reach 20 Influence. Ongoing: When an opponent wins a conflict by more than 3, gain 1 Influence." - the pool text is a generic agenda template and does not describe the printed card; CHANGED.
2. Structured field `winCondition`: pool carries `winCondition: INFLUENCE_20`; the printed card states no win condition of any kind, so the field has no printed support - CHANGED.
3. Structured field `isMajorAgenda`: pool carries `isMajorAgenda: false`; the printed type line reads "Agenda", which carries no Major qualifier - agrees.
4. Structured field `subtype`: pool `AGENDA` is a machine value; the printed type line "Agenda" names the same type. Not counted as a difference.

Checked and not a difference: title ("Meddling with Others" - printed; pool "Meddling with Others"); type (`AGENDA`); rarity (`UNCOMMON`); faction (`ANY`); imageKey (`meddling_with_others`).

## Proposed corrected record

The Premiere record with the printed values, preserving the pool's real field shape. The original 2026-10-23 draft of this section carried only `id`, `type` and `text`, which would have dropped `title`, `subtype`, `rarity`, `faction`, `set` and `imageKey` if the rewrite row had applied it. `winCondition` is removed because the printed card states no win condition; `isMajorAgenda` is set from the printed type line.

```json
{
  "id": "agenda_meddling_with_others",
  "title": "Meddling with Others",
  "type": "AGENDA",
  "subtype": "AGENDA",
  "rarity": "UNCOMMON",
  "faction": "ANY",
  "set": "PREMIERE",
  "imageKey": "meddling_with_others",
  "text": "Your ambassador gains a Doom Mark. Apply 5 influence to initiate one conflict against a target race: Intrigue: If successful, the target's unrest increases by 1. Diplomacy: If successful, factions of the target race lose 1 influence. Military: If successful, the cost for all players to sponsor fleets of that race increases by 1.",
  "isMajorAgenda": false
}
```

Deluxe counterpart (`de_agenda_meddling_with_others`) is the same record with `"set": "DELUXE"`; the deluxe annotation is left as an unverified claim rather than written into `text`.

The proposed record is a **proposal**. The rewrite row decides what is applied, and it is a separate claim on `resources`.
