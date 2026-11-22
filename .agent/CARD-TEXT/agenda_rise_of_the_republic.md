---
document:
  title: "Printed text of agenda_rise_of_the_republic read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "hermes-beam-03", version: "reflection-beam-1.0-501b-a23b-free"}
  assessor_llm:
    - {name: "Hermes (longcat-2.5-preview)", version: "longcat-2-5-preview-free", passes: 1, date: "2026-10-25", note: "independent scan re-read and record repair (B5-0062). Different model family (LongCat) from the author (Reflection Beam) and a different agent id, so the pass is independent under AGENTS.md section 1. Re-read the scan and confirmed the title, type line, every printed number and the complete rules and flavour text. Repaired three acceptance gaps the original record carried: the printed-traits line listed rules-text words as traits, the pool record was quoted as a text line rather than the record, and the verdict named only the text field and omitted the structured fields (winCondition, isMajorAgenda) that the printed card does not support."}
  last_modified_date: "2026-10-25"
  last_modified_by_llm: {name: "Hermes (longcat-2.5-preview)", version: "longcat-2-5-preview-free"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Rise of the Republic.jpg.gif"
  pool_record: {id: "agenda_rise_of_the_republic", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-23"
---

# Rise of the Republic

## Printed text (transcribed verbatim)

Reading method: native vision read of the full scan. Read independently twice in this session (2026-10-25); both reads agree with each other and with the original 2026-10-23 transcription.

Title: Rise of the Republic
Type line: Centauri Agenda
Printed numbers: +1 Military, 15 Diplomacy, 1 tension
Printed traits: Centauri (from the type line "Centauri Agenda")

Rules text:
All of your fleets gain +1 Military.
Your highest tension value counts as power.
Once per turn you may apply 15 Diplomacy
to increase any of your tension values by 1.

Flavour text:
The once mighty Centauri Republic slid into decadence and decay. Thanks to Londo Mollari's association with the Shadows, the Centauri are once again on the move and are a rising power in this sector of the galaxy.

## Illegible regions

- none

## Pool record text (current, quoted)

Premiere (`agenda_rise_of_the_republic`, b5ccg/resources/cards/premiere.json) - full record:

> {
>   "id": "agenda_rise_of_the_republic",
>   "title": "Rise of the Republic",
>   "type": "AGENDA",
>   "subtype": "AGENDA_CENTAURI",
>   "rarity": "FIXED",
>   "faction": "CENTAURI",
>   "set": "PREMIERE",
>   "imageKey": "rise_of_the_republic",
>   "text": "Centauri only. Win Condition: Reach 20 Influence. Ongoing: Gain 1 Influence for each Centauri Location card you have in play.",
>   "isMajorAgenda": false,
>   "winCondition": "INFLUENCE_20"
> }

Deluxe: no `de_agenda_rise_of_the_republic` record exists in b5ccg/resources/cards/deluxe.json - this id is premiere-only.

## Verdict

CHANGED - the printed text and the structured `winCondition` field differ from the pool record; the pool describes a generic influence-threshold agenda while the printed card describes a specific ongoing ability.

Differences (printed versus pool):

1. Text: printed "All of your fleets gain +1 Military. Your highest tension value counts as power. Once per turn you may apply 15 Diplomacy to increase any of your tension values by 1.", pool "Centauri only. Win Condition: Reach 20 Influence. Ongoing: Gain 1 Influence for each Centauri Location card you have in play." - the pool text is a generic agenda template and does not describe the printed card; CHANGED.
2. Structured field `winCondition`: pool carries `winCondition: INFLUENCE_20`; the printed card states no win condition of any kind, so the field has no printed support - CHANGED.
3. Structured field `isMajorAgenda`: pool carries `isMajorAgenda: false`; the printed type line reads "Centauri Agenda", which carries no Major qualifier - agrees.
4. Structured field `subtype`: pool `AGENDA_CENTAURI` is a machine value; the printed type line "Centauri Agenda" names the same type. Not counted as a difference.

Checked and not a difference: title ("Rise of the Republic" - printed; pool "Rise of the Republic"); type (`AGENDA`); rarity (`FIXED`); faction (`CENTAURI`); imageKey (`rise_of_the_republic`).

## Proposed corrected record

The Premiere record with the printed values, preserving the pool's real field shape. The original 2026-10-23 draft of this section carried only `id`, `type` and `text`, which would have dropped `title`, `subtype`, `rarity`, `faction`, `set` and `imageKey` if the rewrite row had applied it. `winCondition` is removed because the printed card states no win condition; `isMajorAgenda` is set from the printed type line.

```json
{
  "id": "agenda_rise_of_the_republic",
  "title": "Rise of the Republic",
  "type": "AGENDA",
  "subtype": "AGENDA_CENTAURI",
  "rarity": "FIXED",
  "faction": "CENTAURI",
  "set": "PREMIERE",
  "imageKey": "rise_of_the_republic",
  "text": "All of your fleets gain +1 Military. Your highest tension value counts as power. Once per turn you may apply 15 Diplomacy to increase any of your tension values by 1.",
  "isMajorAgenda": false
}
```

No Deluxe counterpart exists, so there is no deluxe annotation to carry.

The proposed record is a **proposal**. The rewrite row decides what is applied, and it is a separate claim on `resources`.
