---
document:
  title: "Printed text of agenda_leading_the_races read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "hermes-beam-03", version: "reflection-beam-1.0-501b-a23b-free"}
  assessor_llm:
    - {name: "Hermes (longcat-2.5-preview)", version: "longcat-2-5-preview-free", passes: 1, date: "2026-10-25", note: "independent scan re-read and record repair (B5-0062). Different model family (LongCat) from the author (Reflection Beam) and a different agent id, so the pass is independent under AGENTS.md section 1. Re-read the scan and confirmed the title, type line, every printed number and the complete rules and flavour text. Repaired three acceptance gaps the original record carried: the printed-traits line listed rules-text words as traits, the pool record was quoted as a text line rather than the record, and the verdict named only the text field and omitted the structured fields (winCondition, isMajorAgenda) that the printed card does not support."}
  last_modified_date: "2026-10-25"
  last_modified_by_llm: {name: "Hermes (longcat-2.5-preview)", version: "longcat-2-5-preview-free"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Leading the Races.jpg.gif"
  pool_record: {id: "agenda_leading_the_races", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-23"
---

# Leading the Races

## Printed text (transcribed verbatim)

Reading method: native vision read of the full scan. Read independently twice in this session (2026-10-25); both reads agree with each other and with the original 2026-10-23 transcription.

Title: Leading the Races
Type line: Human Agenda
Printed numbers: 1 (sponsorship cost reduction), 1 (power per racial type)
Printed traits: Human (from the type line "Human Agenda")

Rules text:
For each Destiny Mark your ambassador has, the cost for you to sponsor any character is reduced by 1.
Count each racial type (including Neutral characters and Non-Aligned) represented by a character in your Inner Circle as 1 power.

Flavour text:
The lesser star powers look to the ambassadors on the Babylon 5 Advisory Council to provide leadership. Without strong leadership, they might fight among themselves and wars could break out.

## Illegible regions

- none

## Pool record text (current, quoted)

Premiere (`agenda_leading_the_races`, b5ccg/resources/cards/premiere.json) - full record:

> {
>   "id": "agenda_leading_the_races",
>   "title": "Leading the Races",
>   "type": "AGENDA",
>   "subtype": "AGENDA_HUMAN",
>   "rarity": "COMMON",
>   "faction": "HUMAN",
>   "set": "PREMIERE",
>   "imageKey": "leading_the_races",
>   "text": "Human only. Win Condition: Reach 20 Influence. Ongoing: Gain 1 Influence whenever you initiate a conflict that another player joins as a supporter.",
>   "isMajorAgenda": false,
>   "winCondition": "INFLUENCE_20"
> }

Deluxe (`de_agenda_leading_the_races`, b5ccg/resources/cards/deluxe.json) - full record:

> {
>   "id": "de_agenda_leading_the_races",
>   "title": "Leading the Races",
>   "type": "AGENDA",
>   "subtype": "AGENDA_HUMAN",
>   "rarity": "COMMON",
>   "faction": "HUMAN",
>   "set": "DELUXE",
>   "imageKey": "leading_the_races",
>   "text": "Human only. Win Condition: Reach 20 Influence. Ongoing: Gain 1 Influence whenever you initiate a conflict that another player joins as a supporter. (Deluxe text change: gain 2 Influence if 2 or more players join.)",
>   "isMajorAgenda": false,
>   "winCondition": "INFLUENCE_20"
> }

The parenthesised Deluxe sentence is a **deluxe-only annotation, not printed text** - no such sentence appears on the scanned card. Per the B5-0124/B5-0126 precedent it is preserved verbatim here as an unverified claim and is not promoted into the corrected record's text.

## Verdict

CHANGED - the printed text and the structured `winCondition` field differ from the pool record; the pool describes a generic influence-threshold agenda while the printed card describes a specific ongoing ability.

Differences (printed versus pool):

1. Text: printed "For each Destiny Mark your ambassador has, the cost for you to sponsor any character is reduced by 1. Count each racial type (including Neutral characters and Non-Aligned) represented by a character in your Inner Circle as 1 power.", pool "Human only. Win Condition: Reach 20 Influence. Ongoing: Gain 1 Influence whenever you initiate a conflict that another player joins as a supporter." - the pool text is a generic agenda template and does not describe the printed card; CHANGED.
2. Structured field `winCondition`: pool carries `winCondition: INFLUENCE_20`; the printed card states no win condition of any kind, so the field has no printed support - CHANGED.
3. Structured field `isMajorAgenda`: pool carries `isMajorAgenda: false`; the printed type line reads "Human Agenda", which carries no Major qualifier - agrees.
4. Structured field `subtype`: pool `AGENDA_HUMAN` is a machine value; the printed type line "Human Agenda" names the same type. Not counted as a difference.

Checked and not a difference: title ("Leading the Races" - printed; pool "Leading the Races"); type (`AGENDA`); rarity (`COMMON`); faction (`HUMAN`); imageKey (`leading_the_races`).

## Proposed corrected record

The Premiere record with the printed values, preserving the pool's real field shape. The original 2026-10-23 draft of this section carried only `id`, `type` and `text`, which would have dropped `title`, `subtype`, `rarity`, `faction`, `set` and `imageKey` if the rewrite row had applied it. `winCondition` is removed because the printed card states no win condition; `isMajorAgenda` is set from the printed type line.

```json
{
  "id": "agenda_leading_the_races",
  "title": "Leading the Races",
  "type": "AGENDA",
  "subtype": "AGENDA_HUMAN",
  "rarity": "COMMON",
  "faction": "HUMAN",
  "set": "PREMIERE",
  "imageKey": "leading_the_races",
  "text": "For each Destiny Mark your ambassador has, the cost for you to sponsor any character is reduced by 1. Count each racial type (including Neutral characters and Non-Aligned) represented by a character in your Inner Circle as 1 power.",
  "isMajorAgenda": false
}
```

Deluxe counterpart (`de_agenda_leading_the_races`) is the same record with `"set": "DELUXE"`; the deluxe annotation is left as an unverified claim rather than written into `text`.

The proposed record is a **proposal**. The rewrite row decides what is applied, and it is a separate claim on `resources`.
