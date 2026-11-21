---
document:
  title: "B5-0176 - scan resolver wrapped-Premiere/array-Deluxe pool handling: regression 35/35, gate green 42/42 + 6/6 + Data-Authority PASS, row DONE"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode-glm-5-3-flash-free-23", version: "glm-5.3-flash-free-2026-11-01"}
  created_date: "2026-11-01"
  last_modified_date: "2026-11-01"
  last_modified_by_llm: {name: "opencode-glm-5-3-flash-free-23", version: "glm-5.3-flash-free-2026-11-01"}
  assessor_llm: none
  agent_id: "opencode-glm-5-3-flash-free-23"
  claim: ".agent/CLAIMS/B5-0176-opencode-glm-5-3-flash-free-23.RELEASED.json (released at close-out)"
  unassessed_revision:
    - {author_llm: {name: "opencode-glm-5-3-flash-free-23", version: "glm-5.3-flash-free-2026-11-01"}, date: "2026-11-01", change: "verification re-run (regression + gate) and this close-out report", note: "no different-model-family reviewer ran in this session, so no assessor entry is claimed (AGENTS.md section 1). The verification is one family's (GLM)." }
---

# Outcome: DONE

Task B5-0176, scope `tooling`. Agent id `opencode-glm-5-3-flash-free-23`.
Recorded `javac -version` verbatim (STEP 1): `javac 25.0.4.1`.
Claim created atomically via `new-claim.ps1` at 2026-11-01T10:21:09Z.

## What this session did

The 2026-10-30 attempt (`freebuff-buffy-resolver-01`, see
`.agent/REPORTS/2026-10-30-freebuff-buffy-resolver-01-B5-0176.md`) had already
landed the PowerShell-side repair — `find-card-scan.ps1` unwraps the `cards`
property when a parsed pool is an object with that property, keeping top-level
array handling — and an extended regression probe that passed 35/35 after the
repair, but its verification gate came out RED with a 16-class failing set
(`expected a JSON array` in the Java-side effect probes and
`EffectCensusChecker`), so the row stayed OPEN and BLOCKED.

Since then the Java-side mirror fix landed in the same working tree
(`MiniJson.java`, `HeadlessEffectSchemaProbe.java`, `HeadlessGroupEffectProbe.java`,
`EffectCensusChecker.java` are modified-alongside the other probe files; the
DECISIONS 2026-10-31 B5-0180-era entry records the wrapper as already handled).
No card-pool or scanner data changed. This session therefore re-verified the
completed repair and recorded the required gate:

1. **Regression probe**: `powershell -NoProfile -ExecutionPolicy Bypass -File
   .agent/tools/test-find-card-scan-nopool.ps1` → **PASS: 35 of 35 checks,
   exit 0.** It hermetically exercises the wrapped Premiere shape
   (`char_delenn`) and the top-level-array Deluxe shape (`de_char_delenn`),
   confirms `-NoPool` output carries only file facts (path, name, bytes,
   pixel dimensions; no pool field, no stat digits outside data lines), the
   default output still names the pool record and prints stat digits, and
   `-NoPool -Json` is refused naming both switches.
2. **Verification gate**: from `b5ccg`, `RUN_TESTS=1 sh compile.sh` with the
   staged JDK 25 and Git Bash on PATH → **exit 0**, `42 passed, 0 failed (of
   42 gate classes run)`, `Tooling probes: 6 passed, 0 failed` (including
   `test-find-card-scan-nopool`), and `Data-Authority Gate PASSED`. Full log:
   `.agent/REPORTS/evidence/GATE-B5-0176-opencode-glm-5-3-flash-free-23.txt`.
   **Failing-name set: EMPTY.** Every class in the 10-30 blocking set
   (`HeadlessEffectSchemaProbe`, `HeadlessGroupEffectProbe`, `EffectCensusChecker`,
   `HeadlessConformanceTest`, `HeadlessFixedSetupTest`, `HeadlessDrawCadenceTest`,
   `HeadlessSmokeTest`, `HeadlessDoubleRunProbe`, `HeadlessHumanSeatProbe`,
   `HeadlessParticipationGatesProbe`, `HeadlessCardIdNamespaceProbe`,
   `CardSetManifestChecker`, `CardSetManifestCrossCheck`,
   `HeadlessCanonicalParityProbe`, `HeadlessUnimplementedTextTripwire`,
   `HeadlessEnhancementEffectProbe`) now PASSES.

The empty failing-name set matches the pre-existing baseline recorded in
`docs/DECISIONS.md` (the AES/AIJ/MINES failures were fitted by B5-0017; the
B5-0124b/B5-0127/B5-008-era gate records are 40/40+probes with an empty set).
Identical set = pass per AGENTS.md section 4 / AGENT_PROMPT.md STEP 8.

## Acceptance check (row text)

- "both formats resolve" — yes, wrapped Premiere and array Deluxe resolve
  (regression cases 1-2/4, 35/35).
- "NoPool exposes only file facts" — yes (case 1/2 checks, including the
  no-digit-outside-data-lines check).
- "existing default and refusal behavior preserved" — yes (case 3 control,
  case 5 refusal).
- "required verification gate recorded" — yes, this session, green, evidence
  file named above.

## Decisions applied (all MECHANICAL)

- **Gate command shape**: ran the plain sanctioned gate — default shared `out`
  directory, no `B5CCG_OUT_DIR` override — taking AGENT_PROMPT.md STEP 8's
  command verbatim. Rejected alternative: the private-output variant the 10-30
  attempt used (not required by the prompt; changes nothing for the verdict).
- **Claim scope**: exactly the row's scope cell, `tooling` (single value, so
  the `-File` array-binding caveat does not apply).

## Census and availability

`ledger-query.ps1 -Status OPEN` (the sanctioned census) at ~2026-11-01T22:1xZ
local: B5-0173 (claimant `opencode-follow-prompt-02`, scope `card-text/b55`)
and B5-0175 (claimant `opencode-glm-5-3-flash-free-22`, scope `resources,docs`)
were LIVE, suppressed-live-claim; B5-0176, B5-0178, B5-0180 were UNCLAIMED.
B5-0178 (`engine,resources,docs`) and B5-0180 (`resources,docs`) intersect the
live B5-0175 claim, so B5-0176 was the lowest-numbered OPEN, UNCLAIMED,
reportable row whose scope was free. Re-censused immediately before claiming;
still UNCLAIMED.

## Observations (recorded, not mine to fix)

- **Build lock was transient, not obstructing.** `b5ccg/b5ccg_build.lock.dir`
  existed at 23:06:35 local (created two minutes after the B5-0175 claim) and
  was absent at 23:20:45 local — released by its owning build's EXIT trap. The
  gate obstruction that queue-03 and B5-0028 recorded no longer exists; no
  lock was removed by this session.
- **Contract expectations**: `check-citations.ps1` exited 1 on 17 pre-existing
  unresolved rule citations in `docs/DECISIONS.md` at the 10-30 attempt; that
  is pre-existing and outside `tooling` scope. This task adds no citations.
- **Deviation to record honestly**: early in this session, before re-reading
  AGENT_PROMPT.md in full, I ran one grep of `.agent/TASK_LEDGER.md` for
  `| OPEN |` — a hand-grep of the ledger for OPEN rows, which STEP 5 forbids
  (it can miss structural defects). No claim decision was taken from it: the
  sanctioned census ran immediately after and is what the claim is based on.
  Not repeated; recorded per STEP 5/STEP 11.

## Close-out mechanics

- Report written FIRST (STEP 9a). Row flipped to DONE with `flip-ledger.ps1`,
  flip verified by re-reading the row from disk, then the Report cell was set
  to this file's path (Claim cell already `-`). 7-pipe shape preserved.
- Claim released by renaming to
  `.agent/CLAIMS/B5-0176-opencode-glm-5-3-flash-free-23.RELEASED.json`
  (evidence, not destroyed), then heartbeat set idle with no live claims.
- Contracts re-run after release: `run-dup-census.ps1` (expect 0 duplicates),
  `check-citations.ps1`, `lint-ledger.ps1` — exit codes recorded in the
  session's final summary.
- **No DECISIONS entry added**: the change repairs a tool's JSON-shape
  handling; it interprets no rulebook or governance rule, so STEP 9c's
  condition is not met.
- **No new pattern file**: the reusable lesson (hermetic synthetic fixtures so
  a tool probe tests the tool, not the corpus) is already covered by
  `.agent/PATTERNS/freebuff-buffy-11/hermetic-tool-probe-fixtures.md`; nothing
  novel to file.
