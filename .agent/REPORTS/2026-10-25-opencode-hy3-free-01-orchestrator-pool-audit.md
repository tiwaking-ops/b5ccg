---
document:
  title: "Orchestrator pool-wide text audit — scan-printed-text vs pool record"
  status: "Observation (read-only scan)"
provenance:
  author_llm: {name: "opencode (Laguna S 2.1)", version: "hy3-free-01"}
  created_date: "2026-10-25"
  scope: "b5ccg/resources/cards/{premiere.json,deluxe.json} vs .agent/CARD-TEXT/* (all card types)"
  methodology: "Compare each pool record's `text` (deluxe suffix stripped) against the `text` in its transcript's Proposed-corrected-record JSON (whitespace-normalised, case-folded). MATCH = identical; CONTRADICT = text diverges; UNKNOWN = transcript had no parseable proposed-text block."
---

# Orchestrator pool-wide text audit (B5-0125 method, all card types)

**Records audited: 829**  |  missing-transcript: 0  |  CONTRADICT: 789 |  UNKNOWN: 12 |  MATCH: 28

## Status by card type

| Type | Records | MATCH | CONTRADICT | UNKNOWN |
|---|---:|---:|---:|---:|
| AFTERMATH | 117 | 0 | 117 | 0 |
| AGENDA | 47 | 0 | 47 | 0 |
| CHARACTER | 161 | 0 | 155 | 6 |
| CONFLICT | 108 | 22 | 86 | 0 |
| ENHANCEMENT | 78 | 0 | 78 | 0 |
| EVENT | 166 | 0 | 164 | 2 |
| FLEET | 80 | 0 | 76 | 4 |
| GROUP | 51 | 0 | 51 | 0 |
| LOCATION | 21 | 6 | 15 | 0 |
| **TOTAL** | **829** | **28** | **789** | **12** |

## The two contaminated EVENT cards (answer to the user's direct question)

Neither has been corrected yet. Both are CONTRADICT, and their pool texts are *different wrong strings* (not a clean swap):

### `event_changing_opinion` (premiere.json)
- **Pool text:** `Play any time. Move one player from supporting to opposing (or vice versa) in an active conflict.`
- **Printed text of record:** `Move one of your own tension levels up or down 1.`
- **Verdict:** `**CHANGED** - the printed card moves one of **your own** tension level`

### `event_level_the_playing_field` (premiere.json *(no deluxe printing — Premiere only)*)
- **Pool text:** `Play any time. The player with the most Influence gives 3 Influence to the player with the least. (Errata: triggering condition is a spread of 9 or more Influence between highest and lowest.)`
- **Printed text of record:** `Target character or fleet may apply its highest ability to support or oppose one conflict `
- **Verdict:** `CHANGED - printed text differs from pool on every substantive field.`

### `de_event_changing_opinion` (deluxe.json)
- **Pool text:** `Play any time. Move one player from supporting to opposing (or vice versa) in an active conflict.`
- **Printed text of record:** `Move one of your own tension levels up or down 1.`
- **Verdict:** `**CHANGED** - the printed card moves one of **your own** tension level`

### Root cause (from `.agent/CARD-TEXT/event_changing_opinion.md`)

- `event_level_the_playing_field` scan **prints** "Target character or fleet may apply its highest ability to support or oppose one conflict of your choice..." but the pool `text` is an Influence-redistribution effect "Play any time. The player with the most Influence gives 3 Influence…" with a stale `(Errata…)` suffix and a stale title suffix `" 3+9"`. No `cost` field on the print (a 1) is present in the pool record — a structured-field gap, B5-0107.
- `event_changing_opinion` scan **prints** "Move one of your own tension levels up or down 1." but the pool `text` is "Play any time. Move one player from supporting to opposing (or vice versa)…" — a different mechanic (player-stance swap vs tension-level change), no `cost` field, and uses "tension" vocab the engine does not model. Also escalated to B5-0107 (vocab/model gap).

## B5-0126 cross-check (CONFLICT)

- CONFLICT audited: 108  (22 MATCH / 86 CONTRADICT / 0 UNKNOWN).
- The 10 templated placeholders (`Winner gains N Influence and may…`) corrected in B5-0126 are gone from the pool (0 remaining), and all 22 MATCH in CONFLICT are Border Raid (2) + the 20 fixed this pass — confirming the prior gate green holds.
- Remaining CONFLICT CONTRADICT: **86** — carryover from B5-0125's auditable remainder (108 total − 22 now MATCH = 86).

## Notes on the 12 UNKNOWN records

UNKNOWN means the transcript's `Verdict`/proposed-text block did not parse to a JSON `"text"` (commonly the older transcripts quote the printed text as a Markdown blockquote rather than a Proposed-corrected-record JSON). These are **not** presumed-correct: each needs a one-line transcript-format fix so the scan can grade it. Listing them:

| Set | id | Type |
|---|---|---|
| premiere.json | `char_ashan` | CHARACTER |
| premiere.json | `char_vir_cotto` | CHARACTER |
| premiere.json | `char_senator_voudreau` | CHARACTER |
| premiere.json | `char_natoth` | CHARACTER |
| premiere.json | `fleet_deep_space_minbari` | FLEET |
| premiere.json | `fleet_first_battle_minbari` | FLEET |
| premiere.json | `event_chrysalis` | EVENT |
| deluxe.json | `de_char_senator_voudreau` | CHARACTER |
| deluxe.json | `de_char_natoth` | CHARACTER |
| deluxe.json | `de_fleet_deep_space_minbari` | FLEET |
| deluxe.json | `de_fleet_first_battle_minbari` | FLEET |
| deluxe.json | `de_event_chrysalis` | EVENT |

## Recommendation

1. **B5-0127 (next batch):** claim `resources, docs` and apply the scan-printed `text` to a second wave of CONFLICT records (the 86 remaining CONTRADICT), following the B5-0126 precedent (text only; participation/influenceReward frozen + escalated; deluxe suffixes preserved as unverified claims).
2. **B5-0127b (the two EVENT cards above):** same treatment — correct `event_level_the_playing_field` (Premiere only) and `event_changing_opinion` (+deluxe) to printed text, escalate the `cost`/vocab gaps to B5-0107. NOTE: `event_level_the_playing_field` is **not** currently corrected — contrary to any recollection, it has **not** been batch-fixed (it is an EVENT, outside B5-0126's CONFLICT scope).
3. **B5-0128 (transcript hygiene):** normalise the 12 UNKNOWN transcripts (blockquote → Proposed-corrected-record JSON) so they drop from UNKNOWN into MATCH/CONTRADICT and become auditable.
4. **B5-0107 (schema):** the universal `influenceReward` non-derivation now spans all 789 CONTRADICT records' types, not only CONFLICT — the escalation must generalise.

