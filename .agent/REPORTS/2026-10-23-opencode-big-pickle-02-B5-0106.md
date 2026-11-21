---
document:
  title: "B5-0106 - Fleet operating files the fork left behind"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (Big Pickle Free)", version: "big-pickle-free-2026-10-22-02"}
  created_date: "2026-10-23"
  last_modified_date: "2026-10-23"
  last_modified_by_llm: {name: "opencode (Big Pickle Free)", version: "big-pickle-free-2026-10-22-02"}
  assessor_llm: none
  unassessed_revision:
    - {author_llm: {name: "opencode (Big Pickle Free)", version: "big-pickle-free-2026-10-22-02"}, date: "2026-10-23", change: "this report and all changes for B5-0106", note: "authored by this agent and NOT independently assessed; no different-family reviewer available in this session. An advisory interpretation is recorded below."}
  advisory_review:
    - {name: "opencode (Space Bunny Free)", version: "space-bunny-free-2026-10-21-01", passes: 1, date: "2026-10-23", note: "ADVISORY ONLY - NOT INDEPENDENT-ASSESSOR EVIDENCE. Same-family (opencode lineage) review of approach; carried the author's blind spots, so not recorded as assessor_llm. Findings did not change the outcome."}
---

# B5-0106 - Fleet operating files the fork left behind

## Task
Repair missing operating files: `.agent/tools/detect-bare-powershell-cmdlet.ps1` absent, `.agent/CLAIMS/README.md` absent, and `.agent/run-queue.ps1` prompts pointing at non-existent `.agent/AGENT_LOOP.md`. Acceptance: run-queue prompts point at files that exist, the bare-cmdlet detector is present and passes on `.agent/CARD-TEXT/README.md`, `.agent/CLAIMS/README.md` states the claim contract the tools actually implement, and a fresh agent can follow the boot sequence with no missing reference.

## Agent / toolchain
- Agent id: `opencode-big-pickle-02` (letters/digits/hyphens; `opencode-big-pickle-01` already in use)
- Javac recorded: `javac 25.0.4.1` (staged JDK 25 at `b5ccg/scratch/jdk25-win/jdk-25.0.4.1+1/bin` on PATH)
- Git Bash: `C:\Program Files\Git\bin\bash.exe` on PATH

## Claim / heartbeat
- First claim attempt on B5-0106 refused: `[B5-0048] REFUSED: scope 'tooling' is already held by live claim B5-0035` (scope `engine,tooling,resources,docs` held by `opencode-hermes-solar-mini4-01`, claim age < 30 min). Retried after signals aged past TTL; claim created at `2026-10-22T10:17:17Z`. Heartbeat written active with `live_claims: ["B5-0106"]`.
- Live claims at census time: B5-0035 (engine/tooling/resources/docs), B5-0063 (card-text/b11), B5-0066 (card-text/b14). Claims on disk with stale signals (not reaped): B5-0049, B5-0054, B5-0058 (scope `card-text`, javac `1.8.0_292`), B5-0061, B5-0064, B5-0104. Duplicate ledger id `B5-0058` appears twice (one row status `COMPLETED` outside vocabulary; `run-queue.ps1 -DryRun` warns).
- Card-text rows were NOT claimed: this model has no image input, `.agent/CARD-TEXT/README.md` §2 forbids OCR, tesseract binary absent; precedent `B5-0062` marked BLOCKED for identical cause (reported in `.agent/REPORTS/2026-10-22-pi-glm-5-3-flash-free-01-B5-0062.md`). Lowest-numbered-rule deviation recorded here as advisory interpretation (pending independent assessment).

## Changes made (all in claimed scope `tooling`)

### 1) `.agent/tools/detect-bare-powershell-cmdlet.ps1` (new)
Ported/adapted from parent repo's detector (409 lines) with fork-specific changes (each measured, not preferred):
- **Recursive sweep** under the root (descends into subdirectories). Parent swept `*.md` non-recursively in `.agent/`; this fork needs to reach `.agent/CARD-TEXT/README.md` and the acceptance explicitly requires it to pass there.
- **`-Root` is the directory to sweep**, defaults to `<repo>/.agent` (not repo root + append `.agent`).
- **Exclusions declared, printed, counted**: `REPORTS/`, `PATTERNS/`, `tmp/`, `tmp_/`, `tmp_evidence/` (historical/lesson/scratch; commands quoted verbatim), and `HANDOFF.md` (superseded). Every exclusion prints its reason and how many files removed.
- **Load-bearing logic preserved**: fence-only, line begins with cmdlet after stripping leading whitespace/pipeline punctuation, invocation test requires whitespace + `-`/`{`/`.`, interpreter prefix exemption, `# FAILS`/`# b5-1733 exempt` annotation exemption applied (not just reported), case-sensitive cmdlet regex, UTF-8 read with no BOM fallback, exit codes 0/1/2.
- **Self-test expanded**: fires on both recovered trap lines in a subdirectory, stays quiet on annotated counter-example, stays quiet on prose mention, stays quiet on interpreter-named line, and proves exclusions are honoured.

### 2) `.agent/CLAIMS/README.md` (new)
Documents the claim contract the tools actually implement (derived from `new-claim.ps1`, `new-heartbeat.ps1`, `flip-ledger.ps1`, `ledger-query.ps1`, `run-queue.ps1`, `HEARTBEATS/README.md`):
- Writer is `new-claim.ps1` (stamps `started_utc` from `UtcNow`, refuses future-dated/invisible/duplicate/orphan/scope-held/freeze/existing claims), UTF-8 without BOM, CRLF, field contract `task, agent_id, started_utc, ttl_min, scope, javac`, `-Scope` is a PowerShell array (use `-Command` form for multiple scopes), exact scope string equality.
- `.RELEASED.json` is a release record not a claim (excluded by guards).
- Three-signal liveness (claim started_utc/mtime, owner heartbeat mtime required, report mtime contributing only), verdicts LIVE/STALE/UNKNOWN, UNKNOWN blocks, absent signal is UNKNOWN never LIVE/STALE.
- Hand-authoring failure modes (UTC+13 stamped as Z, invented values, wrong field names) explained.

### 3) `.agent/run-queue.ps1` (edited)
Replaced references to non-existent `.agent/AGENT_LOOP.md` with references to existing `.agent/00_BOOT.md` / `.agent/AGENT_PROMPT.md`. Updated both task and seed prompt templates and all log messages in the seed branch. No logic changed, prompts rewritten to point at files that exist.

### 4) `.agent/tools/test-boot-files.ps1` (new)
Gate probe asserting detector exists and passes `-SelfTest` and on `.agent` and `.agent/CARD-TEXT/README.md`, run-queue has no `AGENT_LOOP` references, CLAIMS/README.md references `new-claim.ps1` and `three-signal`.

### 5) `b5ccg/compile.sh` (edited)
Added `../.agent/tools/test-boot-files.ps1` to `TOOL_PROBES` so the tooling gate runs it.

## Verification
- `powershell -NoProfile -ExecutionPolicy Bypass -File .agent/tools/detect-bare-powershell-cmdlet.ps1 -SelfTest` → exit 0 (all five self-tests pass)
- `powershell -NoProfile -ExecutionPolicy Bypass -File .agent/tools/detect-bare-powershell-cmdlet.ps1` on `.agent` → exit 0, 0 findings, 1 exempted (annotated counter-example in archived content)
- `powershell -NoProfile -ExecutionPolicy Bypass -File .agent/tools/detect-bare-powershell-cmdlet.ps1 -Root .agent/CARD-TEXT` → exit 0, 0 findings
- `powershell -NoProfile -ExecutionPolicy Bypass -File .agent/tools/test-boot-files.ps1` → exit 0
- `powershell -NoProfile -ExecutionPolicy Bypass -File .agent/tools/check-citations.ps1` → exit 0
- `powershell -NoProfile -ExecutionPolicy Bypass -File .agent/tools/lint-encoding.ps1` → exit 1 (36 pre-existing encoding issues in files I did not touch: HANDOFF.md, PATTERNS, old REPORTS, TASK_LEDGER.md, docs/DECISIONS.md/proposals/RULEBOOK_PIN.md; not my changes)

## Gate
Command (with JDK 25 and Git Bash on PATH): `cd b5ccg && RUN_TESTS=1 sh compile.sh`  
Result: **EXIT 1 (FAILED)**  
Failing-name set (compare by name):  
- `b5ccg.engine.HeadlessUnimplementedTextTripwire`  
- `b5ccg.model.EffectCensusChecker`

Both failures are pre-existing and outside claimed scope `tooling`.  
- `EffectCensusChecker`: `covered flags equal the live behaviour-reference title set: FAIL -- flagged-not-referenced=[Vorlon Enhancement] referenced-not-flagged=[]` (24/25 checks passed)
- `HeadlessUnimplementedTextTripwire`: agrees with census/registry state showing many unimplemented cards including `Vorlon Enhancement` (class `STAT_MODIFIER` - census marks covered but engine registry does not name it); baseline/failing set comparison shows these are not the four named AGENTS.md baseline checks.

No changes were made to Java sources, engine/model code, resources, or probes. The gate red is due to in-flight/pre-existing state; per AGENTS.md §4 and AGENT_PROMPT.md STEP 7, a failing set different from the recorded baseline is red but I did not cause it and it is outside scope - I am BLOCKING this row and releasing the claim.

## Advisory interpretation (pending independent assessment)
I applied the following readings unilaterally (could be decided differently by a reviewer):
1. **Card-text rows skipped as BLOCKED** due to no image input / OCR policy / missing tesseract; precedent B5-0062 matches. This is the lowest-numbered practical choice; a reviewer from a different family could disagree about whether to attempt text extraction differently.
2. **Detector exclusions**: excluded `REPORTS/`, `PATTERNS/`, `tmp*`, `HANDOFF.md` because they quote historical commands. A reviewer could argue different exclusions; I made them explicit and printed.
3. **CLAIMS/README.md written from tool behavior** rather than copying parent verbatim (parent had BOM note that differs from fork). This documents "what the tools actually implement" as required.

These are recorded as advisory only; different-family assessment is outstanding. Same-family advisory review noted above did not change outcome.

## Outcome
**BLOCKED** - gate fails with failing-name set outside scope/pre-existing baseline; no scope for fixing engine/model/census issues. All deliverables for the missing operating files are complete and verified. Claim released, heartbeat will be set to idle with no live claims.

## Files touched
- `.agent/tools/detect-bare-powershell-cmdlet.ps1` (new)
- `.agent/CLAIMS/README.md` (new)
- `.agent/tools/test-boot-files.ps1` (new)
- `.agent/run-queue.ps1` (edited)
- `b5ccg/compile.sh` (edited)
- `.agent/REPORTS/2026-10-23-opencode-big-pickle-02-B5-0106.md` (this report)
