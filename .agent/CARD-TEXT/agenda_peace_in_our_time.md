---
document:
  title: "Printed text of agenda_peace_in_our_time read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "hermes-beam-03", version: "reflection-beam-1.0-501b-a23b-free"}
  assessor_llm:
    - {name: "Hermes (longcat-2.5-preview)", version: "longcat-2-5-preview-free", passes: 1, date: "2026-10-25", note: "independent scan re-read and record repair (B5-0062). Different model family (LongCat) from the author (Reflection Beam) and a different agent id, so the pass is independent under AGENTS.md section 1. Re-read the scan and confirmed the title, type line, every printed number and the complete rules and flavour text. Repaired three acceptance gaps the original record carried: the printed-traits line listed rules-text words as traits, the pool record was quoted as a text line rather than the record, and the verdict named only the text field and omitted the structured fields (winCondition, isMajorAgenda) that the printed card does not support."}
  last_modified_date: "2026-10-25"
  last_modified_by_llm: {name: "Hermes (longcat-2.5-preview)", version: "longcat-2-5-preview-free"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Peace in Our Times.jpg.gif"
  pool_record: {id: "agenda_peace_in_our_time", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-23"
---

# Peace in Our Time

## Printed text (transcribed verbatim)

Reading method: native vision read of the full scan. Read independently twice in this session (2026-10-25); both reads agree with each other and with the original 2026-10-23 transcription.

Title: Peace In Our Time
Type line: Agenda
Printed numbers: 3 influence, 1 power, 10 influence, 1 per fleet, 1 tension
Printed traits: none printed

Rules text:
Count every 3 points of Babylon 5 influence as 1 power.
Target a race. You may apply 10 influence plus 1 per fleet of that race in play
to lower that race's tension toward one other race by 1.

Flavour text:
"We will, at last, know peace in our time."
— Frederick Lantz

## Illegible regions

- none

## Pool record text (current, quoted)

Premiere (`agenda_peace_in_our_time`, b5ccg/resources/cards/premiere.json) - full record:

> {
>   "id": "agenda_peace_in_our_time",
>   "title": "Peace In Our Time",
>   "type": "AGENDA",
>   "subtype": "AGENDA",
>   "rarity": "FIXED",
>   "faction": "ANY",
>   "set": "PREMIERE",
>   "imageKey": "peace_in_our_time",
>   "text": "Win Condition: Reach 20 Influence. Ongoing: Gain 1 Influence for each round in which no Military conflict occurs.",
>   "isMajorAgenda": false,
>   "winCondition": "INFLUENCE_20"
> }

Deluxe (`de_agenda_peace_in_our_time`, b5ccg/resources/cards/deluxe.json) - full record:

> {
>   "id": "de_agenda_peace_in_our_time",
>   "title": "Peace In Our Time",
>   "type": "AGENDA",
>   "subtype": "AGENDA",
>   "rarity": "FIXED",
>   "faction": "ANY",
>   "set": "DELUXE",
>   "imageKey": "peace_in_our_time",
>   "text": "Win Condition: Reach 20 Influence. Ongoing: Gain 1 Influence for each round in which no Military conflict occurs. (Deluxe text change: must survive the full round without military conflict, not just your turn.)",
>   "isMajorAgenda": false,
>   "winCondition": "INFLUENCE_20"
> }

The parenthesised Deluxe sentence is a **deluxe-only annotation, not printed text** - no such sentence appears on the scanned card. Per the B5-0124/B5-0126 precedent it is preserved verbatim here as an unverified claim and is not promoted into the corrected record's text.

## Verdict

CHANGED - the printed text and the structured `winCondition` field differ from the pool record; the pool describes a generic influence-threshold agenda while the printed card describes a specific ongoing ability.

Differences (printed versus pool):

1. Text: printed "Count every 3 points of Babylon 5 influence as 1 power. Target a race. You may apply 10 influence plus 1 per fleet of that race in play to lower that race's tension toward one other race by 1.", pool "Win Condition: Reach 20 Influence. Ongoing: Gain 1 Influence for each round in which no Military conflict occurs." - the pool text is a generic agenda template and does not describe the printed card; CHANGED.
2. Structured field `winCondition`: pool carries `winCondition: INFLUENCE_20`; the printed card states no win condition of any kind, so the field has no printed support - CHANGED.
3. Structured field `isMajorAgenda`: pool carries `isMajorAgenda: false`; the printed type line reads "Agenda", which carries no Major qualifier - agrees.
4. Structured field `subtype`: pool `AGENDA` is a machine value; the printed type line "Agenda" names the same type. Not counted as a difference.

Checked and not a difference: title ("Peace In Our Time" - printed; pool "Peace In Our Time"); type (`AGENDA`); rarity (`FIXED`); faction (`ANY`); imageKey (`peace_in_our_time`).

## Proposed corrected record

The Premiere record with the printed values, preserving the pool's real field shape. The original 2026-10-23 draft of this section carried only `id`, `type` and `text`, which would have dropped `title`, `subtype`, `rarity`, `faction`, `set` and `imageKey` if the rewrite row had applied it. `winCondition` is removed because the printed card states no win condition; `isMajorAgenda` is set from the printed type line.

```json
{
  "id": "agenda_peace_in_our_time",
  "title": "Peace In Our Time",
  "type": "AGENDA",
  "subtype": "AGENDA",
  "rarity": "FIXED",
  "faction": "ANY",
  "set": "PREMIERE",
  "imageKey": "peace_in_our_time",
  "text": "Count every 3 points of Babylon 5 influence as 1 power. Target a race. You may apply 10 influence plus 1 per fleet of that race in play to lower that race's tension toward one other race by 1.",
  "isMajorAgenda": false
}
```

Deluxe counterpart (`de_agenda_peace_in_our_time`) is the same record with `"set": "DELUXE"`; the deluxe annotation is left as an unverified claim rather than written into `text`.

The proposed record is a **proposal**. The rewrite row decides what is applied, and it is a separate claim on `resources`.
