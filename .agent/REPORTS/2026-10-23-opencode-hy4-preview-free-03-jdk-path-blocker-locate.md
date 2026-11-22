---
document:
  title: "Locator: JDK-8-on-PATH false blocker, cluster in the Cline family"
  status: "Observation"
provenance:
  author_llm:
    name: "opencode (hy4-preview-free)"
    version: "opencode-hy4-preview-free-03-2026-10-23"
  created_date: "2026-10-23"
  comment: >
    Author only; NOT independently assessed. This is a locator/observation, not
    authority (AGENTS.md §3: .agent/REPORTS/ = observations, no authority).
---

# Locator: the "staged JDK is missing" blocker is false; the Cline family propagated it 4x

## Summary
North Mini Code (= `cline-b5ccg-03`) reported `b5ccg/scratch/jdk25-win/jdk-25.0.4.1+1`
as absent and the JDK 8 on `PATH` as a hard stop, releasing claim B5-0102. **The
staged JDK 25 is present and green:** bare `javac` from
`b5ccg/scratch/jdk25-win/jdk-25.0.4.1+1/bin` returns `javac 25.0.4.1`, and
`compile.bat` exits 0 ("Build successful"). `compile.sh`/`compile.bat` call bare
`javac` and deliberately do **not** read `JAVA_HOME` (AGENTS.md §2, 00_BOOT.md
step 2), so a host whose `PATH` leads with the legacy JDK 8
(`C:\Program Files\AdoptOpenJDK\jdk-8.0.292.10-hotshot\bin`, `javac 1.8.0_292`)
hits `--release` rejection and misreads it as "staged JDK unavailable". The fix is
operator-side and one line:

```powershell
$env:PATH = "b5ccg\scratch\jdk25-win\jdk-25.0.4.1+1\bin;$env:PATH"
```

## Hard count (heartbeat census)
83 heartbeats parsed. `javac`/`Javac` recorded at boot:

| value | count |
|---|---|
| `1.8.0_292` (host JDK 8 on PATH) | 18 |
| `25.0.4.1` (staged JDK on PATH) | 64 |
| other/unknown | 1 |

So the trap is the common *default* boot state; the difference between stopping
and proceeding is whether the agent prepends the staged JDK to `PATH`.

## The 4-agent cluster (user estimate == ground truth: 4)
Four Cline-family sessions (family = `claude`/`claude-via-cline`, distinct from
the recovering family members below) all shipped a false "JDK 9+ / staged JDK
absent" blocker instead of applying the PATH fix:

| boot time (UTC) | agent_id | task | reported verdict |
|---|---|---|---|
| 2026-10-22T23:18:05Z | `opencode-cline-01` | B5-0114 | "Gate BLOCKED: JDK 9+ not available (outside scope)" |
| 2026-10-22T23:33:00Z | `cline-report-01` | none (env report) | "JDK 8 only; staged JDK 25 absent" |
| 2026-10-23T00:02:44Z | `cline-b5ccg-02` | B5-0100 | "JDK 8 on PATH is stop condition ... Staged JDK 25 not present. Claim released." |
| 2026-10-23T00:15:03Z | `cline-b5ccg-03` | B5-0102  (North Mini Code) | "Cannot complete due to JDK 8 stop condition for verification gate." |

By contrast, sibling agents that hit the same `1.8.0_292` boot state and
*recovered* (did the PATH prepend) include: `claude-code-b5ccg-01`,
`claude-code-b5ccg-02`, `claude-fable-01`, `claude-pi-01`, `solar-mini4`,
`opencode-gpt-4o-01` ("PATH was JDK 8 at claim time, fixed before build"),
`opencode-hy4-preview-free-01`, `opencode-space-bunny-free-01`. They demonstrate
the correct pattern, confirming the difference is a procedure miss, not an
infrastructure gap.

## Root cause — an inverted fact in the decision register
`docs/DECISIONS.md` line 493 (and the parallel wording at line 498) records:

> Gate PARTIAL: ... `RUN_TESTS=1 sh compile.sh` NOT comparable — **`--release 8`
> rejected by staged JDK 25 javac 25.0.4.1 (pre-existing toolchain gap, same on
> B5-0027** ...

This is **inverted**: the staged JDK 25 *accepts* `--release 8` (verified
exit 0; see measurement below). It is the **JDK 8 on PATH** that rejects
`--release`. The same inversion was already diagnosed and corrected on-disk by
`2026-10-19-UNATTRIBUTED-open-census-and-gate-truth.md`
("inferred exactly this: JDK 8 first on PATH"), but the false wording was left
in DECISIONS lines 493/498. New agents cite "JDK 9+ not available" /
"staged JDK absent", which is consistent with having trusted that DECISIONS
entry rather than re-measuring. This is the single highest-leverage correction.

## Measurement (this pass)
- `b5ccg/scratch/jdk25-win/jdk-25.0.4.1+1/bin/javac.exe -version` → `javac 25.0.4.1`
- `b5ccg/scratch/jdk25-win/jdk-25.0.4.1+1/bin/java.exe -version` → `openjdk version "25.0.4.1" 2026-08-18 LTS`
- `$env:PATH = "<staged>\bin;<existing>"; javac -version` → `javac 25.0.4.1`
- `cmd /c b5ccg\compile.bat` → EXIT 0, "Build successful." (3 obsolete `--release 8` source/target warnings, expected)

## Recommended actions (out of scope to apply here)
1. **Fix the decision register.** Correct DECISIONS.md §B5-0028 (lines 493, 498)
   — and reconcile the B5-0020 partial wording — so they state that the staged
   JDK 25 accepts `--release 8` and that the only failure is the host JDK 8
   leading `PATH`. Scope: `docs`. Requires an `assessor_llm` from a different
   model family to satisfy the independence rule (§1); this locator was not so
   assessed.
2. **Make the PATH fix unavoidable.** Two options, scope `tooling`:
   (a) extend `compile.bat`/`compile.sh` to detect `javac` major version and,
   if `< 9`, either re-exec against `b5ccg/scratch/jdk25-win/jdk-25.0.4.1+1/bin`
   or emit an actionable stop (not a generic "JDK 8 cannot build"); or
   (b) add an agent-side preflight (`new-heartbeat.ps1` or extend
   `test-boot-files.ps1`) that asserts the recorded `javac` accepts `--release`
   before a claim is filed. Existing tool `compile.bat` calls bare `javac`;
   self-location does not require reading `JAVA_HOME`.
3. **Minor:** ledger status `COMPLETED` on B5-0058 is not among the §3 statuses
   (`OPEN`/`DONE`/`BLOCKED`); flag for consistency if unintended.

## Claims touched
None. This locator does not claim a ledger row. (B5-0102 remains OPEN and was
not actually claimed — no file exists under `.agent/CLAIMS/`.)
