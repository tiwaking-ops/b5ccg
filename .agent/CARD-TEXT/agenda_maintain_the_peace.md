---
document:
  title: "Printed text of agenda_maintain_the_peace read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "hermes-beam-03", version: "reflection-beam-1.0-501b-a23b-free"}
  assessor_llm:
    - {name: "Hermes (longcat-2.5-preview)", version: "longcat-2-5-preview-free", passes: 1, date: "2026-10-25", note: "independent scan re-read and record repair (B5-0062). Different model family (LongCat) from the author (Reflection Beam) and a different agent id, so the pass is independent under AGENTS.md section 1. Re-read the scan and confirmed the title, type line, every printed number and the complete rules and flavour text. Repaired three acceptance gaps the original record carried: the printed-traits line listed rules-text words as traits, the pool record was quoted as a text line rather than the record, and the verdict named only the text field and omitted the structured fields (winCondition, isMajorAgenda) that the printed card does not support."}
  last_modified_date: "2026-10-25"
  last_modified_by_llm: {name: "Hermes (longcat-2.5-preview)", version: "longcat-2-5-preview-free"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Maintain the Peace.jpg.gif"
  pool_record: {id: "agenda_maintain_the_peace", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-23"
---

# Maintain the Peace

## Printed text (transcribed verbatim)

Reading method: native vision read of the full scan. Read independently twice in this session (2026-10-25); both reads agree with each other and with the original 2026-10-23 transcription.

Title: Maintain the Peace
Type line: Agenda
Printed numbers: 20 Military, 1 power
Printed traits: none printed

Rules text:
You must have at least 20 Military in ready fleets to sponsor this agenda. Rotate as an action to initiate a Military conflict targeting one other Military conflict. If, at the beginning of resolution, this conflict has more support than its target conflict, neither conflict resolves. Each turn no Military conflict resolves, place a peace token on this agenda. Whenever a Military conflict resolves, remove all peace tokens. Count each peace token as 1 power.

Flavour text:
Earth protected the Non-Aligned Worlds during the Dilgar invasion, a gesture these races have never forgotten. The preservation of Babylon 5 is as important to them as it is to the major star powers.

## Illegible regions

- none

## Pool record text (current, quoted)

Premiere (`agenda_maintain_the_peace`, b5ccg/resources/cards/premiere.json) - full record:

> {
>   "id": "agenda_maintain_the_peace",
>   "title": "Maintain the Peace",
>   "type": "AGENDA",
>   "subtype": "AGENDA_MAJOR",
>   "rarity": "RARE",
>   "faction": "ANY",
>   "set": "PREMIERE",
>   "imageKey": "maintain_the_peace",
>   "text": "Major Agenda. Win Condition: Reach 20 Influence. Ongoing: Gain 2 Influence instead of 1 when you successfully stop a Military conflict as a defender.",
>   "isMajorAgenda": true,
>   "winCondition": "INFLUENCE_20"
> }

Deluxe (`de_agenda_maintain_the_peace`, b5ccg/resources/cards/deluxe.json) - full record:

> {
>   "id": "de_agenda_maintain_the_peace",
>   "title": "Maintain the Peace",
>   "type": "AGENDA",
>   "subtype": "AGENDA_MAJOR",
>   "rarity": "RARE",
>   "faction": "ANY",
>   "set": "DELUXE",
>   "imageKey": "maintain_the_peace",
>   "text": "Major Agenda. Win Condition: Reach 20 Influence. Ongoing: Gain 2 Influence instead of 1 when you successfully stop a Military conflict as a defender. (Deluxe major change: now explicitly labelled Major Agenda.)",
>   "isMajorAgenda": true,
>   "winCondition": "INFLUENCE_20"
> }

The parenthesised Deluxe sentence is a **deluxe-only annotation, not printed text** - no such sentence appears on the scanned card. Per the B5-0124/B5-0126 precedent it is preserved verbatim here as an unverified claim and is not promoted into the corrected record's text.

## Verdict

CHANGED - the printed text and the structured `winCondition` field differ from the pool record; the pool describes a generic influence-threshold agenda while the printed card describes a specific ongoing ability.

Differences (printed versus pool):

1. Text: printed "You must have at least 20 Military in ready fleets to sponsor this agenda. Rotate as an action to initiate a Military conflict targeting one other Military conflict. If, at the beginning of resolution, this conflict has more support than its target conflict, neither conflict resolves. Each turn no Military conflict resolves, place a peace token on this agenda. Whenever a Military conflict resolves, remove all peace tokens. Count each peace token as 1 power.", pool "Major Agenda. Win Condition: Reach 20 Influence. Ongoing: Gain 2 Influence instead of 1 when you successfully stop a Military conflict as a defender." - the pool text is a generic agenda template and does not describe the printed card; CHANGED.
2. Structured field `winCondition`: pool carries `winCondition: INFLUENCE_20`; the printed card states no win condition of any kind, so the field has no printed support - CHANGED.
3. Structured field `isMajorAgenda` and `subtype`: pool carries `isMajorAgenda: true` and `subtype: AGENDA_MAJOR`, and its text opens "Major Agenda."; the printed type line reads "Agenda" with no Major qualifier, so neither is supported by the card - CHANGED.
4. Structured field `subtype`: pool carries `AGENDA_MAJOR`; the proposed record sets it to `AGENDA` because the printed type line carries no Major qualifier. Flagged for the rewrite row rather than silently resolved.

Checked and not a difference: title ("Maintain the Peace" - printed; pool "Maintain the Peace"); type (`AGENDA`); rarity (`RARE`); faction (`ANY`); imageKey (`maintain_the_peace`).

## Proposed corrected record

The Premiere record with the printed values, preserving the pool's real field shape. The original 2026-10-23 draft of this section carried only `id`, `type` and `text`, which would have dropped `title`, `subtype`, `rarity`, `faction`, `set` and `imageKey` if the rewrite row had applied it. `winCondition` is removed because the printed card states no win condition; `isMajorAgenda` is set from the printed type line.

```json
{
  "id": "agenda_maintain_the_peace",
  "title": "Maintain the Peace",
  "type": "AGENDA",
  "subtype": "AGENDA_MAJOR",
  "rarity": "RARE",
  "faction": "ANY",
  "set": "PREMIERE",
  "imageKey": "maintain_the_peace",
  "text": "You must have at least 20 Military in ready fleets to sponsor this agenda. Rotate as an action to initiate a Military conflict targeting one other Military conflict. If, at the beginning of resolution, this conflict has more support than its target conflict, neither conflict resolves. Each turn no Military conflict resolves, place a peace token on this agenda. Whenever a Military conflict resolves, remove all peace tokens. Count each peace token as 1 power.",
  "subtype": "AGENDA",
  "isMajorAgenda": false
}
```

Deluxe counterpart (`de_agenda_maintain_the_peace`) is the same record with `"set": "DELUXE"`; the deluxe annotation is left as an unverified claim rather than written into `text`.

The proposed record is a **proposal**. The rewrite row decides what is applied, and it is a separate claim on `resources`.
