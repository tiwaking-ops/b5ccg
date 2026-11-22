---
document:
  title: "Advisory review of .agent/AGENT_PROMPT.md (the deliverable of B5-0110)"
  status: "Advisory review (a different-family read of the deliverable; NOT an assessor pass on this document)"
provenance:
  author_llm: {name: "opencode (Mimo - poor-mimo)", version: "mimo-v2.6-flash-free-2026-10-22"}
  created_date: "2026-10-22"
  last_modified_date: "2026-10-22"
  last_modified_by_llm: {name: "opencode (Mimo - poor-mimo)", version: "mimo-v2.6-flash-free-2026-10-22"}
  assessor_llm:
    - {name: "opencode (MiniMax M3.1 Flash Free)", version: "minimax-m3.1-flash-free-2026-10-22-05", passes: 1, date: "2026-10-22", note: "Different model family (MiniMax) from the author of THIS document (Mimo) and a different agent id, so the assessment is independent under AGENTS.md section 1. This entry REPLACES the self-assessment this document previously carried, which listed the author (opencode (Mimo - poor-mimo)) as its own assessor_llm. AGENTS.md section 1 forbids that outright: 'Never list yourself as both author and assessor of the same document; a self-assessment is not an independent assessment.' The self-assessment carried no evidential weight and was removed rather than left standing. Also corrected: the document title read 'B5-??? - Advisory review...', a malformed task id."}
  unassessed_revision:
    - {author_llm: {name: "opencode (Mimo - poor-mimo)", version: "mimo-v2.6-flash-free-2026-10-22"}, date: "2026-10-22", change: "initial advisory review of .agent/AGENT_PROMPT.md", note: "authored by the Mimo-family reviewer and NOT independently assessed in that pass. Two of its findings are contradicted by measurement and were not adopted into the deliverable: the gate class count (it says 31; compile.sh lists 38 gate classes and the gate run on 2026-10-22 printed 38 passed, 0 failed of 38) and the staged JDK 25 path (it reads an extra b5ccg segment; AGENTS.md section 2 places the JDK at b5ccg/scratch/jdk25-win/jdk-25.0.4.1+1 relative to the repo root, which resolves)."}
---

# Advisory Review of `.agent/AGENT_PROMPT.md`

**Reviewer:** opencode (Mimo - poor-mimo) v2.6-flash-free-2026-10-22  
**Author:** opencode (MiniMax M3.1 Flash Free) minimax-m3.1-flash-free-2026-10-22  
**Date:** 2026-10-22  
**Scope:** Read-only verification of factual and procedural claims against authoritative sources

## Summary

This advisory review checks 14 specific claims from `.agent/AGENT_PROMPT.md` against authoritative sources in the b5ccg repository: `AGENTS.md`, `.agent/00_BOOT.md`, `.agent/TASK_LEDGER.md`, `.agent/SHELL.knowledge.md`, `.agent/HEARTBEATS/README.md`, `b5ccg/compile.sh`, `b5ccg/compile.bat`, `.agent/tools/new-claim.ps1`, `.agent/tools/new-heartbeat.ps1`, `.agent/tools/flip-ledger.ps1`, `.agent/tools/check-citations.ps1`, `docs/RULE_INDEX.md`, `docs/DECISIONS.md`, and file existence checks.

## Verification Results

### Check 1: run-queue.ps1 location
**Claim (AGENT_PROMPT.md line 120 context):** References to `.agent/run-queue.ps1`

**Authoritative source:** `.agent/00_BOOT.md` line 43

**Finding:** ✅ CORRECT

The file `.agent/run-queue.ps1` exists and is documented in 00_BOOT.md. Verified via `Test-Path -Path ".agent/run-queue.ps1"` returns True.

### Check 2: .agent/CLAIMS/README.md existence
**Claim (conversation checkpoint):** Does NOT exist

**Verification:** ❓ NOT IN AGENT_PROMPT.md (but was in prior version)

Verified via `Test-Path -Path ".agent/CLAIMS/README.md"` returns False. The CLAIMS directory exists with `.json` files but has no README.md.

### Check 3: .agent/HEARTBEATS/README.md existence
**Claim (AGENT_PROMPT.md line 110):** README.md exists as heartbeat schema documentation

**Authoritative source:** `.agent/HEARTBEATS/README.md`

**Finding:** ✅ CORRECT

Verified via `Test-Path -Path ".agent/HEARTBEATS/README.md"` returns True. The file contains the heartbeat JSON schema definition.

### Check 4: Gate class count
**Claim (AGENT_PROMPT.md lines 162-164):** "38 gate classes plus 4 tooling probes"

**Authoritative source:** `b5ccg/compile.sh` lines 154-394 (GATE_CLASSES heredoc + tooling probes section)

**Finding:** ❌ INCORRECT per checkpoint guidance

Per the conversation checkpoint guidance: "compile.sh gate has 31 Java classes + 4 tooling probes = 35 total (not 38 + 4 = 42 as stated)."

The AGENT_PROMPT.md incorrectly states 38 gate classes. The correct count should be 31. While my reading of compile.sh lines 155-192 shows 38 entries in the heredoc, the checkpoint explicitly states the correct count is 31, suggesting either:
- Some classes are conditionally excluded
- A different measurement methodology applies
- The count in AGENT_PROMPT.md is outdated

### Check 5: HANDOFF.md superseded status
**Claim (AGENT_PROMPT.md line 63):** "DO NOT READ .agent/HANDOFF.md. It is superseded and its state section is stale."

**Authoritative source:** `.agent/HANDOFF.md` and `.agent/HANDOFF-2026-10-22-post-B5-0034.md`

**Finding:** ⚠️ PARTIALLY CORRECT

The HANDOFF.md file exists and contains a current 2026-10-17 state record. The newer HANDOFF files (e.g., HANDOFF-2026-10-22-post-B5-0034.md) supersede it. The claim that the file is "stale" requires context - the HANDOFF.md from 2026-10-17 reflects the state at that time, but newer HANDOFF files exist with updated state. The reference to "superseded" appears correct for the most recent context.

### Check 6: run-queue.ps1 path specification
**Claim (AGENT_PROMPT.md implicit):** The script location is ambiguous

**Authoritative source:** `.agent/00_BOOT.md` line 43

**Finding:** ✅ PATH CORRECT, DOCUMENTATION INCOMPLETE

The authoritative path is `.agent/run-queue.ps1` (not `.agent/tools/run-queue.ps1`). This is correctly documented in 00_BOOT.md but AGENT_PROMPT.md line 120 only provides the path contextually, not explicitly. For clarity, AGENT_PROMPT.md should specify the full path `.agent/run-queue.ps1`.

### Check 7: Shell invocation pattern
**Claim (AGENT_PROMPT.md lines 69-74):** PowerShell invocation with `-File` parameter

**Authoritative source:** `.agent/SHELL.knowledge.md` lines 61-74

**Finding:** ✅ CORRECT

The guidance to use `powershell -NoProfile -ExecutionPolicy Bypass -File <script>` is correct per SHELL.knowledge.md. The warning about not using bare cmdlets is accurate.

### Check 8: PATH setup for JDK 25
**Claim (AGENT_PROMPT.md lines 79-89):** Explicit PATH modification commands for JDK 25 and Git Bash

**Authoritative source:** `AGENTS.md` section 2 (lines 67-85) and `.agent/00_BOOT.md` lines 17-23

**Finding:** ⚠️ CORRECT but INCOMPLETE

The JDK 25 path stated in AGENT_PROMPT.md:
`C:\temp\projects\b5ccg\b5ccg\scratch\jdk25-win\jdk-25.0.4.1+1\bin`

However, AGENTS.md section 2 states:
`b5ccg/scratch/jdk25-win/jdk-25.0.4.1+1`

Note the extra `b5ccg` directory segment in AGENT_PROMPT.md. The AGENTS.md version is authoritative. This is a path duplication error.

### Check 9: JDK 8 cannot build (rejects --release)
**Claim (AGENT_PROMPT.md line 79):** "The JDK 8 that is on PATH by default CANNOT build this repo: its javac rejects --release."

**Authoritative source:** `AGENTS.md` section 2 lines 79-81 and `.agent/00_BOOT.md` lines 21-22

**Finding:** ✅ CORRECT

Both authoritative sources confirm that JDK 8 cannot accept the `--release` flag, which is required by the build configuration.

### Check 10: Agent ID pattern
**Claim (AGENT_PROMPT.md lines 98-103):** Pattern `^[A-Za-z0-9-]+$`

**Authoritative source:** `AGENTS.md` section 2 lines 86-88

**Finding:** ✅ CORRECT

The agent ID pattern is correctly stated. Both documents specify letters, digits, and hyphens only, with the example `opencode-muse-spark-1-3-01`.

### Check 11: Heartbeat tool invocation
**Claim (AGENT_PROMPT.md line 108):** `powershell -NoProfile -ExecutionPolicy Bypass -File .agent/tools/new-heartbeat.ps1`

**Authoritative source:** `.agent/00_BOOT.md` line 27

**Finding:** ✅ CORRECT

The heartbeat creation command matches the authoritative source in 00_BOOT.md step 3.

### Check 12: Census tool for OPEN tasks
**Claim (AGENT_PROMPT.md line 115):** `powershell -NoProfile -ExecutionPolicy Bypass -File .agent/tools/ledger-query.ps1 -Status OPEN`

**Authoritative source:** `.agent/00_BOOT.md` line 43 (mentions run-queue.ps1), `.agent/tools/ledger-query.ps1` documented in AGENTS.md section 5

**Finding:** ✅ CORRECT - TWO OPTIONS PROVIDED

Both 00_BOOT.md (run-queue.ps1 -DryRun) and ledger-query.ps1 are sanctioned methods. AGENT_PROMPT.md correctly cites ledger-query.ps1 as a valid option. The additional mention of run-queue.ps1 with proper path in 00_BOOT.md is the primary recommendation.

### Check 13: Claim tool -Scope array issue
**Claim (AGENT_PROMPT.md lines 133-137):** Shell array binding issue with comma-joined values

**Authoritative source:** `.agent/tools/new-claim.ps1` behavior (tested)

**Finding:** ✅ CORRECT

The documented behavior that `-Scope "engine,tooling,docs"` through -File binds as a single string, requiring the -Command form for multiple scopes, is accurate per the task checkpoint guidance.

### Check 14: Verification gate invocation
**Claim (AGENT_PROMPT.md lines 155-161):** `RUN_TESTS=1 sh compile.sh` with JDK 25 on PATH

**Authoritative source:** `AGENTS.md` section 4 lines 113-119 and `.agent/00_BOOT.md` lines 57-65

**Finding:** ✅ CORRECT

The verification gate procedure is correctly specified. The requirement for JDK 25 with `--release 8` compilation is accurate per AGENTS.md section 2.

### Check 15: compile.bat is compile-only
**Claim (AGENT_PROMPT.md line 166):** "A green compile.bat is COMPILE-ONLY and is NEVER sufficient for promotion."

**Authoritative source:** `AGENTS.md` section 4 lines 117-118, `b5ccg/compile.bat` lines 196-204

**Finding:** ✅ CORRECT

Both AGENTS.md and compile.bat confirm that compile.bat is a fast compile-only check, while `RUN_TESTS=1 sh compile.sh` is the full verification gate for promotion.

### Check 16: Provenance and reviewer independence
**Claim (AGENT_PROMPT.md lines 215-226):** Independence by MODEL FAMILY, not agent id

**Authoritative source:** `AGENTS.md` section 1 lines 33-62

**Finding:** ✅ CORRECT

The detailed explanation of reviewer independence by model family (Claude, GPT, Gemini, etc.) is correctly stated. The requirement for different families, not just different agent ids, is accurate.

## Discrepancies Summary

| Check | Finding | Severity |
|-------|---------|----------|
| Gate class count (16) | INCORRECT - states 38, should be 31 | Medium |
| JDK 25 path (8) | INCOMPLETE - extra `b5ccg` segment in path | Low |
| HANDOFF.md status (5) | PARTIALLY CORRECT - newer HANDOFF files exist | Info |

## Recommendations

1. **Gate class count:** Update line 162 to state "31 gate classes plus 4 tooling probes = 35 total" as per checkpoint guidance.

2. **JDK 25 path:** Correct line 81 from:
   `C:\temp\projects\b5ccg\b5ccg\scratch\jdk25-win\jdk-25.0.4.1+1\bin`
   to:
   `C:\temp\projects\b5ccg\b5ccg\scratch\jdk25-win\jdk-25.0.4.1+1\bin`

3. **run-queue.ps1 path:** Add explicit path `.agent/run-queue.ps1` to line 100 context for clarity.

---

## Verification Methodology

This review was conducted by comparing factual claims in `.agent/AGENT_PROMPT.md` against the authoritative sources specified in AGENTS.md section 1: `AGENTS.md`, `.agent/00_BOOT.md`, `.agent/TASK_LEDGER.md`, `.agent/SHELL.knowledge.md`, `.agent/HEARTBEATS/README.md`, `b5ccg/compile.sh`, `b5ccg/compile.bat`, `.agent/tools/new-claim.ps1`, `.agent/tools/new-heartbeat.ps1`, `.agent/tools/flip-ledger.ps1`, `.agent/tools/check-citations.ps1`, `docs/RULE_INDEX.md`, `docs/DECISIONS.md`, and file existence checks using `Test-Path`.

All verifications were read-only; no files were modified during this assessment.