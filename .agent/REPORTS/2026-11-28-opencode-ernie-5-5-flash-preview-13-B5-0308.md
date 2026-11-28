---
document:
  title: "B5-0308 - correct 8 advisory CARD-TEXT proposed influenceReward values"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode-ernie-5-5-flash-preview-13", version: "opencode-ernie-5-5-flash-preview-13"}
  created_date: "2026-11-28"
  last_modified_date: "2026-11-28"
  last_modified_by_llm: {name: "opencode-ernie-5-5-flash-preview-13", version: "opencode-ernie-5-5-flash-preview-13"}
  assessor_llm: none
---

# B5-0308 - 8 advisory CARD-TEXT proposed blocks corrected

## What was wrong

Eight `.agent/CARD-TEXT/` records carried an `influenceReward` in their
"Proposed corrected record" JSON block that their own transcribed rules text does
not support. The records are **advisory, not authority** (their own front matter
says so), so no data was wrong - but the proposed blocks were internally
inconsistent and would mislead a later reader who trusted them.

Found during the B5-0276 scan-verification, and confirmed against the printed
cards supplied by the owner on 2026-11-28.

## What changed

`influenceReward` set to `0` in the proposed block of each:

| Card | Was | Now | Why 0 is correct |
|---|---|---|---|
| conf_hate_crime | 2 | 0 | Babylon 5 loses influence; no winner gain |
| conf_extreme_sanction | 2 | 0 | variable, equal to the target's cost |
| conf_humanitarian_aid | 1 | 0 | the +2 goes to Babylon 5, not the winner |
| conf_forced_impairment | 2 | 0 | no influence granted |
| conf_free_the_souls | 3 | 0 | Destiny Mark; margin tier, not flat |
| conf_hunter_prey | 1 | 0 | becomes an enhancement |
    # | conf_kidnapping | 2 | 0 | damage / Doom Mark, no influence |
| conf_gunboat_diplomacy | 2 | 0 | margin tiers paid by MARGIN_REWARD (B5-0279) |

## Method and verification

Each file was backed up before editing. The edit targeted only the
`"influenceReward"` line inside the **last** ```json fenced block (the proposed
record), leaving the transcribed rules text and the MATCH verdict untouched.

Verified mechanically: **each of the 8 files changed exactly 1 line, at line 62,
and that line is `influenceReward`.** No other line differs from the backup.

## Acceptance

- All 8 proposed blocks carry `influenceReward: 0`: met.
- Transcribed rules text byte-identical to before: met (1 line changed per file).
- No file outside `.agent/CARD-TEXT/` changes: met.
- `RUN_TESTS=1 sh compile.sh` exits 0 on JDK 25: met (78/78 gate classes, 16/16
  tooling probes, Data-Authority Gate PASS).

## Independence

Authored by `opencode-ernie-5-5-flash-preview-13`. No `assessor_llm` entry is
claimed. The printed text used to confirm the correct values was supplied by the
owner (Tiwa Pene) on 2026-11-28. Rulebook anchor: RB:I/anatomy-of-a-card.
Related: B5-0276, B5-0285.