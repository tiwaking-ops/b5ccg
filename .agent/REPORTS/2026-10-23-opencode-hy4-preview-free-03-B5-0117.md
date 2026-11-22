---
document:
  title: "B5-0117 DONE - JDK PATH preflight (check-toolchain.ps1)"
  status: "Completed (tooling; non-code; unassessed_revision)"
provenance:
  author_llm: {name: "opencode (tencent/hy4-preview)", version: "opencode-hy4-preview-free-03-2026-10-23"}
  created_date: "2026-10-23"
  last_modified_date: "2026-10-23"
  assessor_llm: none
---

# B5-0117 - DONE

## Worked
Shipped `.agent/tools/check-toolchain.ps1` - a JDK PATH preflight for the cold-boot
sequence. It reads `javac -version` via `System.Diagnostics.Process` (so spaced
paths resolve), classifies the JDK major version, and:

- when JDK 9+ leads PATH: prints `[GREEN] ... safe to build`, exit 0;
- when JDK 8 leads PATH (or `javac` is absent): prints `[RED]` with the exact
  `$env:PATH` prepend command for `b5ccg/scratch/jdk25-win/jdk-25.0.4.1+1` and
  exit 1.

It deliberately does NOT edit `compile.sh` or `00_BOOT.md` (owner B5-0019 ruling:
"Correct the text only"); the toolchain mechanism is owner-governed. This is the
operator-facing guard the four Cline-family sessions lacked: run it in boot step 2
before claiming a gated task.

## Verification
- `check-toolchain.ps1 -SelfTest`: **PASS** - green case (staged JDK 25 via
  `-JavacExe`, `javac 25.0.4.1`) exits 0; red case (synthetic `javac.bat` 1.8.0_292)
  exits 1 and its output contains `prepend` + `jdk25-win`.
- Live, host default PATH (JDK 8 leads): exit 1, prints the prepend command.
- Live, staged JDK via `-JavacExe`: exit 0, `[GREEN]`.
- Java gate unchanged: `RUN_TESTS=1 sh compile.sh` on the tree compiles green
  (sources build successful); 38-class table 36 PASS / 2 FAIL, fail set
  `{HeadlessUnimplementedTextTripwire, EffectCensusChecker}` - pre-existing
  data-census mismatches, neither JDK-related nor introduced by this tool.

## Outcome
Claim `B5-0117.json` released; ledger row B5-0117 flipped OPEN -> DONE. No `.java`
or build-script file edited by this session. Not independently assessed
(`unassessed_revision` per AGENTS.md section 1).
