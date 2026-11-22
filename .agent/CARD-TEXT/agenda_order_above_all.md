---
document:
  title: "Printed text of agenda_order_above_all read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "hermes-beam-03", version: "reflection-beam-1.0-501b-a23b-free"}
  assessor_llm:
    - {name: "Hermes (longcat-2.5-preview)", version: "longcat-2-5-preview-free", passes: 1, date: "2026-10-25", note: "independent scan re-read and record repair (B5-0062). Different model family (LongCat) from the author (Reflection Beam) and a different agent id, so the pass is independent under AGENTS.md section 1. Re-read the scan and confirmed the title, type line, every printed number and the complete rules and flavour text. Repaired three acceptance gaps the original record carried: the printed-traits line listed rules-text words as traits, the pool record was quoted as a text line rather than the record, and the verdict named only the text field and omitted the structured fields (winCondition, isMajorAgenda) that the printed card does not support."}
  last_modified_date: "2026-10-25"
  last_modified_by_llm: {name: "Hermes (longcat-2.5-preview)", version: "longcat-2-5-preview-free"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Order Above All.jpg.gif"
  pool_record: {id: "agenda_order_above_all", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-23"
---

# Order Above All

## Printed text (transcribed verbatim)

Reading method: native vision read of the full scan. Read independently twice in this session (2026-10-25); both reads agree with each other and with the original 2026-10-23 transcription.

Title: Order Above All
Type line: Major Agenda
Printed numbers: 5 Vorlon Marks, 1 influence, 1 Vorlon Mark, 1 war conflict
Printed traits: Major (from the type line "Major Agenda")

Rules text:
Requires 5 Vorlon Marks. Count the Vorlon's influence minus the Shadow's influence as power. You may transfer 1 influence per turn to the Vorlons. Rotate and purge 1 Vorlon Mark from your faction to cancel one war conflict or one conflict card. Any combination of players may apply influence equal to Vorlon Influence to negate this effect.

Flavour text:
The Vorlon Planet Killer is an ultimate killing machine. As the name implies, it is capable of destroying entire planets. Only the Shadows have the might to stop it — unless another powerful race can be found as an ally.

## Illegible regions

- none

## Pool record text (current, quoted)

Premiere (`agenda_order_above_all`, b5ccg/resources/cards/premiere.json) - full record:

> {
>   "id": "agenda_order_above_all",
>   "title": "Order Above All",
>   "type": "AGENDA",
>   "subtype": "AGENDA_MAJOR",
>   "rarity": "RARE",
>   "faction": "ANY",
>   "set": "PREMIERE",
>   "imageKey": "order_above_all",
>   "text": "Major Agenda. Win Condition: Have more total Military strength than any other player. Ongoing: Your fleets gain +1 Military.",
>   "isMajorAgenda": true,
>   "winCondition": "MILITARY_SUPREMACY"
> }

Deluxe (`de_agenda_order_above_all`, b5ccg/resources/cards/deluxe.json) - full record:

> {
>   "id": "de_agenda_order_above_all",
>   "title": "Order Above All",
>   "type": "AGENDA",
>   "subtype": "AGENDA_MAJOR",
>   "rarity": "RARE",
>   "faction": "ANY",
>   "set": "DELUXE",
>   "imageKey": "order_above_all",
>   "text": "Major Agenda. Win Condition: Have more total Military strength than any other player. Ongoing: Your fleets gain +1 Military.",
>   "isMajorAgenda": true,
>   "winCondition": "MILITARY_SUPREMACY"
> }

## Verdict

CHANGED - the printed text and the structured `winCondition` field differ from the pool record; the pool describes a generic influence-threshold agenda while the printed card describes a specific ongoing ability.

Differences (printed versus pool):

1. Text: printed "Requires 5 Vorlon Marks. Count the Vorlon's influence minus the Shadow's influence as power. You may transfer 1 influence per turn to the Vorlons. Rotate and purge 1 Vorlon Mark from your faction to cancel one war conflict or one conflict card. Any combination of players may apply influence equal to Vorlon Influence to negate this effect.", pool "Major Agenda. Win Condition: Have more total Military strength than any other player. Ongoing: Your fleets gain +1 Military." - the pool text is a generic agenda template and does not describe the printed card; CHANGED.
2. Structured field `winCondition`: pool carries `winCondition: MILITARY_SUPREMACY`; the printed card states no win condition of any kind, so the field has no printed support - CHANGED.
3. Structured field `isMajorAgenda`: pool carries `isMajorAgenda: true`; the printed type line reads "Major Agenda", which carries the Major qualifier - agrees.
4. Structured field `subtype`: pool `AGENDA_MAJOR` is a machine value; the printed type line "Major Agenda" names the same type. Not counted as a difference.

Checked and not a difference: title ("Order Above All" - printed; pool "Order Above All"); type (`AGENDA`); rarity (`RARE`); faction (`ANY`); imageKey (`order_above_all`).

## Proposed corrected record

The Premiere record with the printed values, preserving the pool's real field shape. The original 2026-10-23 draft of this section carried only `id`, `type` and `text`, which would have dropped `title`, `subtype`, `rarity`, `faction`, `set` and `imageKey` if the rewrite row had applied it. `winCondition` is removed because the printed card states no win condition; `isMajorAgenda` is set from the printed type line.

```json
{
  "id": "agenda_order_above_all",
  "title": "Order Above All",
  "type": "AGENDA",
  "subtype": "AGENDA_MAJOR",
  "rarity": "RARE",
  "faction": "ANY",
  "set": "PREMIERE",
  "imageKey": "order_above_all",
  "text": "Requires 5 Vorlon Marks. Count the Vorlon's influence minus the Shadow's influence as power. You may transfer 1 influence per turn to the Vorlons. Rotate and purge 1 Vorlon Mark from your faction to cancel one war conflict or one conflict card. Any combination of players may apply influence equal to Vorlon Influence to negate this effect.",
  "isMajorAgenda": true
}
```

Deluxe counterpart (`de_agenda_order_above_all`) is the same record with `"set": "DELUXE"`; the deluxe annotation is left as an unverified claim rather than written into `text`.

The proposed record is a **proposal**. The rewrite row decides what is applied, and it is a separate claim on `resources`.
