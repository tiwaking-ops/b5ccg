---
document:
  title: "PowerShell 2>&1 stderr merge poisons a gate's exit code — run the gate under bash-native redirection"
  status: "Pattern (observation, no authority)"
provenance:
  author_llm: {name: "opencode (GLM-5.3-Flash)", version: "z-ai/glm-5.3-flash"}
  created_date: "2026-11-01"
  last_modified_date: "2026-11-01"
  last_modified_by_llm: {name: "opencode (GLM-5.3-Flash)", version: "z-ai/glm-5.3-flash"}
  assessor_llm: none
  unassessed_revision:
    - {author_llm: {name: "opencode (GLM-5.3-Flash)", version: "z-ai/glm-5.3-flash"}, date: "2026-11-01", change: "initial record, measured on this tree 2026-11-01 during B5-0175's gate runs", note: "no different-model-family reviewer available in-session; recorded as unassessed per AGENTS.md section 1"}
---

# Pattern: gate exit codes must come from bash, not from a PowerShell pipeline

## The defect class

On this host, invoking the verification gate from PowerShell with a stderr merge and a
pipeline:

```powershell
sh compile.sh 2>&1 | Tee-Object -FilePath gate.log | Select-Object -Last 1
```

makes every stderr line written by the gate an **ErrorRecord** (`NativeCommandError`,
`FullyQualifiedErrorId: NativeCommandError`) inside PowerShell's success stream. Measured
consequences during B5-0175's close-out (2026-11-01):

- A gate run whose log ended `Summary: 42 passed, 0 failed`, `Tooling probes: 6 passed,
  0 failed`, `[PASS] Data-Authority Gate PASSED` was reported by the harness as
  **"Exited with code 1"** while `$LASTEXITCODE` read 0. The exit code of the gate — the
  only thing AGENT_PROMPT STEP 8 and 00_BOOT step 7 actually accept — was unprovable.
- The reverse failure exists in principle: a pipeline that swallows or truncates the tail can
  report success on a broken gate. A green printout and a green exit code are two different
  measurements; only the second is the contract.

## The rule

1. **Run the gate with bash doing the redirection**, so PowerShell never touches the stream
   and bash's own `$?` is the verdict:

   ```bash
   sh -c 'cd /c/temp/projects/b5ccg/b5ccg && RUN_TESTS=1 ./compile.sh > ../gate.log 2>&1; echo GATE_EXIT=$?'
   ```

2. **A gate whose exit code cannot be established is not a pass**, no matter what its
   printout says. Re-run it cleanly before recording any verdict.
3. **Never record a PowerShell-pipeline exit code as the gate's exit code.** If a run's exit
   came through `Tee-Object`/`Select-Object`/`2>&1` on PowerShell, mark it a runner artifact
   and re-run.
4. Related, same family: a `Could not acquire build lock b5ccg_build.lock.dir` refusal is
   **not a gate failure** — it means another agent's gate is live. Wait until no `java`
   process runs and `out_gate/` has been idle, then re-run (the ledger's B5-0027 caveat
   documents why concurrent gate runs corrupt each other on shared `out/`).

## Evidence

- Run 1 (artifact): `b5ccg/gate-b5-0175-reverify-22.log` — all-green printout, unprovable
  exit, harness reported 1, `$LASTEXITCODE` 0; the same pipeline on a two-line `sh` command
  reproduces the `NativeCommandError` wrapping in isolation.
- Run 2 (lock refusal, not a verdict): `gate-b5-0175-run2.log` — 4 lines, refused at the
  build lock while another gate was live (java 10:23:25Z-10:28:38Z).
- Run 3 (clean, flip-authorizing): `gate-b5-0175-run3.log`, copy at
  `.agent/REPORTS/evidence/GATE-B5-0175-run3-2026-11-01.txt` — `GATE_EXIT=0`, 42/42 + 6/6 +
  Data-Authority PASSED, failing-name set empty.

## Where this generalizes

Any long-running, exit-code-bearing command on this tree (the gate, the contract tools,
probe suites) is subject to the same rule: the invoking shell's redirection machinery must
not stand between the command's stderr and the consumer. Record the exit code from the
process that actually owns it.
