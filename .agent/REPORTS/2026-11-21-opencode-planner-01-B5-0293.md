---
document:
  title: "B5-0293 - remove the R4 release-record check from test-report-required.ps1"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (grok-4.5)", version: "opencode-planner-01"}
  created_date: "2026-11-21"
  last_modified_date: "2026-11-21"
  last_modified_by_llm: {name: "opencode (grok-4.5)", version: "opencode-planner-01"}
  assessor_llm: none
---

# B5-0293 - R4 removed from test-report-required.ps1

**Task:** B5-0293 (scope `tooling`). Remove the R4 check from
`.agent/tools/test-report-required.ps1`, which treated `.RELEASED.json` records as
claims and contradicted `.agent/CLAIMS/README.md` section 4.

## What changed

`.agent/tools/test-report-required.ps1`:

- Deleted the R4 block (formerly lines 109-122), which enumerated `*.RELEASED.json`
  and failed when the named task was `OPEN` in the ledger.
- Replaced it with a comment recording why, citing `CLAIMS/README.md` section 4.
- Updated the `.DESCRIPTION` header, which still advertised the removed check.

No other file was touched. The file is **untracked** in this repo
(`git status` shows `?? .agent/tools/test-report-required.ps1`), so there is no
diff against HEAD; the change is in the working tree only. Other `.agent/tools/`
probes are tracked, so this one appears to predate the last commit of that
directory. Flagged, not fixed - committing tooling is not this row's scope.

## Why R4 was wrong

`CLAIMS/README.md` section 4 is explicit:

> `.RELEASED.json` is a RELEASE RECORD, NOT A CLAIM. A file named
> `<id>.RELEASED.json` (or `<id>-<agent-id>.RELEASED.json`) is how a holder
> recorded a release. It holds no scope, it blocks nothing, and both
> `flip-ledger.ps1` and the scope guard exclude it by name (B5-0112).

R4 asserted the opposite: that a release record must not name an `OPEN` row. A
holder who releases without closing - leaving the row for another worker - is a
legitimate state, not a defect. The check fired on **exactly one of 95** release
records (B5-0279, released 2026-11-16, row still `OPEN`), which is the signature
of a category error rather than a data problem.

Per `CLAIMS/README.md`'s own conflict rule ("where the two ever disagree, the
tool wins and this file is the defect"), the probe was authoritative and the
data was not at fault - so the probe was the defect.

## Verification

1. **Parse:** `[Parser]::ParseFile` returns zero errors.
2. **Real tree:** `test-report-required.ps1` exits 0 - `PASS (2 checks, 0 failures)`
  (R1 same-day report, R2 same-day RESCUE backup; R3 has no DECISIONS blocks to
  check).
3. **Fixture proves R1/R2 still bite.** A temp repo with a ledger stamped today,
  no same-day report and no RESCUE backup:
  ```
  FAIL  R1: same-day report exists for ledger mod (2026-11-21)
  FAIL  R2: RESCUE backup exists for ledger mod (2026-11-21)
  RESULT: FAIL (2 checks, 4 failure(s))
  exit=1
  ```
  So the probe still fails on genuine violations; only the vacuous R4 is gone.
4. **Gate:** full `RUN_TESTS=1 sh compile.sh` re-run (see gate line below).

## Gate

Two full `RUN_TESTS=1 sh compile.sh` runs on the staged JDK 25 (`javac 25.0.4.1`),
`--release 8`, private `B5CCG_OUT_DIR`:

- **Run 1 (pre-edit): exit 0** - 65/65 Java gate classes, 15/15 tooling probes,
  Data-Authority Gate PASSED (446 cards on 28 fields, 92 characters).
- **Run 2 (post-edit): exit 1** - 64/65 Java, `HeadlessMarginRewardProbe` failed
  4 checks. **Not caused by this row.** That probe file was modified at
  23:32:38, *during* run 2 (started 23:30:25), by the B5-0279/B5-0281 worker
  implementing the TARGET_RACE_INFLUENCE_LOSS surface: the check changed from
  "opposer untouched" to "opposer lost 1 (target race)". Run 2 compiled and ran
  against a mid-edit tree. `test-report-required` PASSED within run 2.

This row changes no Java. The Java gate red belongs to B5-0279/B5-0281, which is
actively being worked; a re-run once that tree is consistent should return to
65/65.

## Files changed

- `.agent/tools/test-report-required.ps1`

## Related

- B5-0294 (the concurrent-gate investigation filed alongside this row).
- B5-0186 (the report-discipline incident this probe was written for).
- B5-0112 (the change that made `.RELEASED.json` records non-blocking).