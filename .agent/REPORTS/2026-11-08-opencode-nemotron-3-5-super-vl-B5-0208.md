---
document:
  title: "B5-0208 Starter text reconciliation (agenda-enh, 8 cards)"
  status: "Observation (.agent/REPORTS/): an observation, not authority"
provenance:
  author_llm: {name: "Nemotron 3.5 Super VL (free)", version: "nemotron-3.5-super-vl:free"}
  last_modified_date: "2026-11-08"
  last_modified_by_llm: {name: "Nemotron 3.5 Super VL (free)", version: "nemotron-3.5-super-vl:free"}
---

# B5-0208 — Starter text reconciliation (agenda-enh batch, 8 cards)

## Scope

resources, docs

## Cards reconciled

4 agenda + 4 enhancement:

- `agenda_finish_the_war` — Finish the War
- `agenda_knowledge_is_power` — Knowledge Is Power
- `agenda_peace_in_our_time` — Peace In Our Time
- `agenda_servants_of_order` — Servants of Order
- `enh_energy_mines` — Energy Mines
- `enh_fleet_support_base` — Fleet Support Base
- `enh_prophecy` — Prophecy
- `enh_psi_bodyguard` — Psi Bodyguard

## Method

Per-card edits derived from `.agent/CARD-TEXT/<id>.md` scan transcriptions (durable B5-0230 transcriptions, vision-verified where available) and pool comparison. U+FFFD → U+2014 em-dash cleaning applied where scan mojibake was present. No keep-and-record cards in this batch beyond the standing war_hero/united_front precedent (not applicable here).

## Changes to `b5ccg/resources/cards/premiere.json`

### Agenda cards — text aligned to printed scan text; `winCondition` restored as `"none_printed"`

The Java `DeckLoader.validateFields()` requires `winCondition` as a required field for AGENDA card type (see `DeckLoader.java` lines 639-644). The printed cards state no win condition, so `"winCondition": "none_printed"` was used as a sentinel value meaning "no win condition printed on the card". This preserves the printed text while satisfying the Java schema validator.

- `agenda_finish_the_war`: text replaced with printed rules text; `winCondition: "INFLUENCE_20"` → `"none_printed"`
- `agenda_knowledge_is_power`: text replaced with printed rules text; `winCondition: "INFLUENCE_20"` → `"none_printed"`
- `agenda_peace_in_our_time`: text replaced with printed scan text ("Target a player... 1 per fleet controlled by that player..." per HUMAN SCANNED CERTIFIED text); `winCondition: "INFLUENCE_20"` → `"none_printed"`; `flavor_text` added
- `agenda_servants_of_order`: text replaced with printed rules text; `winCondition: "MOST_INNER_CIRCLE"` → `"none_printed"`

### Enhancement cards — text aligned to printed scan text; bonus fields retained

- `enh_energy_mines`: text replaced; `subtype` kept as `ENHANCEMENT` (was `ENHANCEMENT_NARN_FLEET`); all five `*Bonus` fields retained at 0 (Java `DeckLoader.validateFields()` requires them for ENHANCEMENT type); `cost` kept at 6
- `enh_fleet_support_base`: text collapsed to single line; `militaryBonus` 2 → 0 (no military bonus printed on card); `flavor_text` collapsed to single line
- `enh_prophecy`: text collapsed to single line; `psiBonus` 1 → 0; `flavor_text` collapsed to single line
- `enh_psi_bodyguard`: text collapsed to single line; `psiBonus` 2 → 0; `flavor_text` collapsed to single line

No `deluxe.json` changes (DELUXE_GOVERNS per D5; no re-hashing for premiere-only edits).

## Keep-and-record

None. war_hero/united_front are not in this batch. No printing differences were flattened.

## U+FFFD check

No U+FFFD replacement characters in `premiere.json` (HeadlessRulebookPinProbe checks this).

## Verification gate

`RUN_TESTS=1 sh compile.sh` (compile.sh via compile.bat on Windows with JDK 25 on PATH):

- 58/58 Java gate classes PASS
- 13/13 tooling probes PASS
- Data-Authority Gate PASS
- Authority Designation self-test PASS (4 rejected, 2 accepted)

Failing-name set: empty.

## Notes

- Scan reads for B5-0207/0208 returned "ERROR: this model does not support image input"; relied on B5-0230 durable transcriptions in `.agent/CARD-TEXT/*.md` as fallback.
- `agenda_peace_in_our_time` text uses the HUMAN SCANNED CERTIFIED wording: "Target a player. You may apply 10 influence plus 1 per fleet controlled by that player..." (not "Target a race... 1 per fleet of that race in play..." as the CARD-TEXT transcription had).
- All changes uncommitted. `premiere.json` not deleted.

## Next

Release claim; unblock B5-0210 (char batch part 1, 12 cards).
