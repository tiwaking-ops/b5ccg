---
document:
  title: "B5-0283 - Close the Narn OCR repair row - DONE"
  status: "Report"
provenance:
  author_llm: {name: "opencode (Hy4 flash Free)", version: "hy4-flash-free-2026-11-22"}
  created_date: "2026-11-22"
  last_modified_date: "2026-11-22"
  last_modified_by_llm: {name: "opencode (Hy4 flash Free)", version: "hy4-flash-free-2026-11-22"}
  assessor_llm: none
  note: "Author-written and NOT independently assessed. No assessor entry is claimed."
---

# B5-0283 - Close the Narn OCR repair row - DONE

## 1. State at reopening

B5-0283 was BLOCKED because the gate was red from an in-flight `RulesEngine.java`
change (the D1 null-card NPE, owned by B5-0279). B5-0279 is now DONE and the gate
is green. The Planner reopened B5-0283 to OPEN on 2026-11-22 and the row was
claimed under scope `engine, resources, docs` by `opencode-hy4-flash-free-r05-01`.

## 2. Work already applied (verified, not repeated)

`.agent/REPORTS/2026-11-16-hermes-longcat-2-5-free-02-B5-0283.md` records three
whole-word repairs made under this row, and no others:

- `b5ccg/src/b5ccg/engine/CardEffects.java`: 2 replacements in
  `conf_euphrates_treaty` (`TENSION_DELTA` and `PARTICIPANT_DIPLOMACY_MODIFIER`
  clause text), `Nam` to `Narn`.
- `b5ccg/resources/cards/deluxe.json`: 1 replacement in `de_fleet_strike_fleet`
  text, `Nam` to `Narn`.

This session verified the repairs are still present; it made no further file
edits. The owner ruling (2026-11-14, generalising the 2026-11-13 Euphrates
ruling) is that the race name is always `Narn` and any whole-word `Nam`/`Narm`
in a live layer is an OCR misread.

## 3. Independent sweep (this session)

A whole-word case-sensitive `\b(Nam|Narm)\b` sweep over `b5ccg/src`,
`b5ccg/resources/cards/*.json`, `b5ccg/resources/effects/*.json`,
`b5ccg/resources/census/*.json` and the Source of Truth found:

- **Zero hits in live layers.** 13 text hits remain, all in files the row's
  B5-0047 evidence-layer rule keeps as read: `premiere - Copy.json` (3),
  `premiere-tiwa-edit.json` (3), and four Source-of-Truth hits in `rejected[]`
  evidence values and `source`/`notes` provenance (the `conf_euphrates_treaty`
  rejected scan reading and the `conf_gunboat_diplomacy` ruling record). None is
  in a `chosen` or `text` field.
- Pool/Source-of-Truth parity: 446 titles on each side, title sets identical.

## 4. Verification

`RUN_TESTS=1 sh compile.sh` on staged JDK 25 (`javac 25.0.4.1`), session-private
output dir: **exit 0**, 75/75 gate classes, 16/16 tooling probes, Data-Authority
Gate PASS, failing-name set empty. Evidence: `gate_r05_final.log`. An earlier run
was red only on `test-encoding-guard` from mixed EOLs introduced by a decision
append; the file was repaired and the re-run was green.

## 5. Close-out

A `docs/DECISIONS.md` entry records the owner ruling and the per-file fix counts
(`CardEffects.java` 2, `deluxe.json` 1), satisfying the row's last open
acceptance item. The row is flipped DONE, the claim released and the heartbeat
refreshed to idle.
