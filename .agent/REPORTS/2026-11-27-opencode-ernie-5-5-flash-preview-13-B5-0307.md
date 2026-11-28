---
document:
  title: "B5-0307 - move the residual-queue close-out driver into .agent/tools/"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode-ernie-5-5-flash-preview-13", version: "opencode-ernie-5-5-flash-preview-13"}
  created_date: "2026-11-27"
  last_modified_date: "2026-11-27"
  last_modified_by_llm: {name: "opencode-ernie-5-5-flash-preview-13", version: "opencode-ernie-5-5-flash-preview-13"}
  assessor_llm: none
---

# B5-0307 - close-out driver moved into .agent/tools/

## What moved

`close-residual-queue.ps1` (16,237 bytes, LF, no BOM) now lives at
`.agent/tools/close-residual-queue.ps1`. It was previously only in the session
temp directory and would not have survived a cleanup.

## What it does

For each named row: reopen `BLOCKED -> OPEN` through `flip-ledger.ps1`, write the
R1 report and R2 backup, claim with `new-claim.ps1`, run the verification gate,
rewrite the report verdict, flip `DONE` (or `BLOCKED` on red), release the claim,
refresh the heartbeat. Shipped tools only - it never edits the ledger by hand and
never writes a claim file.

**It is a driver, not an authority.** It promotes nothing; every row it touches
remains subject to the normal gate and DECISIONS rules.

## Traps documented in the header

Five, each of which was hit for real during the 2026-11-28 runs:

1. `$Args` is an automatic variable - the splat silently empties and the tool
   prompts interactively. The parameter is `$Params`.
2. Array splats bind positionally, so `-AgentId` is not honoured as a name and
   its value lands on `TtlMinutes`. A hashtable splat is required.
3. R1/R2 must be written **before** the gate, because the gate runs
   `test-report-required.ps1` and would otherwise fail on its own precondition.
4. The release sits in a `finally` so a failed flip cannot orphan a claim.
5. `$LASTEXITCODE` is reset before each call, because `flip-ledger.ps1` ends with
   `Write-Output` and no `exit 0`, so a stale code could fail a success.

## Fix made during the move

`-Only B5-0277,B5-0263` bound as **one** string and matched nothing, so the run
exited 0 having done no work - a silent no-op. The filter now splits on commas
and trims. Verified after the change: the comma form selects both rows.

## Acceptance

- Script lives at `.agent/tools/close-residual-queue.ps1`: met.
- Parses clean (`Parser::ParseFile` returns no errors): met.
- `-DryRun` against the live queue exits 0 and writes nothing: met (0 dirty
  files, 0 live claims after the run).
- Header documents the traps and the R1/R2 ordering rule: met.
- `RUN_TESTS=1 sh compile.sh` exits 0 on JDK 25: met (78/78 gate classes, 16/16
  tooling probes, Data-Authority Gate PASS).

## Independence

Authored by `opencode-ernie-5-5-flash-preview-13`. No `assessor_llm` entry is
claimed. Rulebook anchor: RB:I/anatomy-of-a-card. Related: B5-0289, B5-0044.