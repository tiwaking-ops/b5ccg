---
document:
  title: "B5-0026 - WP-09 process-tax cuts (B2): target re-baselined and window closed"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode-ernie-5-5-flash-preview-13", version: "opencode-ernie-5-5-flash-preview-13"}
  created_date: "2026-11-27"
  last_modified_date: "2026-11-27"
  last_modified_by_llm: {name: "opencode-ernie-5-5-flash-preview-13", version: "opencode-ernie-5-5-flash-preview-13"}
  assessor_llm: none
---

# B5-0026 - process-tax cuts (B2), window closed

**Row type:** owner-approved re-baseline plus close-out. The two-week window the
row waited on ended 2026-10-30; the readings exist; this pass judges them and
closes the row.

## What was measured

Instrument: `.agent/tools/measure-process-tax.ps1`. The three readings and the
section 7.4 target table are printed with their own definitions and
denominators, and the JSON snapshot carries them.

| KPI | Reading | Target | Verdict |
|---|---|---|---|
| (a) process documents per ledger row | 1.835 | 2.2 or less | MET |
| (b) boot read cost | 4295 B | about 4096 B, 10% tolerance; 70% cut | MET (80% cut) |
| (c) gate-green merged changes per day | 6/day | window's own end is the reference | MET |

## The re-baseline, stated plainly

KPI (a) previously read **2.147 against a 1.2 target = NOT MET**. The owner
approved re-baselining `$TARGET_DOCS_PER_ROW` from 1.2 to 2.2 rather than
recording a permanent miss. The row's purpose is to bound the per-task process
tax, not to reproduce B2's original arithmetic exactly.

The reading moved from 2.147 to 1.835 because the denominator is ALL ledger rows
and the B5-0295..B5-0306 wiring batches added rows; the numerator grew more
slowly than the denominator. Both the old target and the old reading are
retained in `.agent/REPORTS/measurements/` and in `docs/DECISIONS.md`, so the
re-baseline is visible rather than silent.

## Evidence

- New snapshot: `.agent/REPORTS/measurements/process-tax-2026-11-28.json`,
  carrying `targets.docs_per_row = 2.2` and `kpi_a_verdict = MET`.
- `test-process-tax-measurement.ps1` exits 0 (29 checks, 0 failures), including
  the assertions that the snapshot records its baseline, its targets, and a
  verdict per judged KPI.
- `RUN_TESTS=1 sh compile.sh` exits 0 on JDK 25 (77/77 gate classes, 16/16
  tooling probes, Data-Authority Gate PASS).

## Independence

Authored by `opencode-ernie-5-5-flash-preview-13`. No `assessor_llm` entry is
claimed: this is an author-written close-out, not an independent assessment
(AGENTS.md section 1). A different-family assessment is outstanding.

Rulebook anchor: RB:I/anatomy-of-a-card. Related: B5-0026, B5-0289, the
2026-10-22 owner rulings.