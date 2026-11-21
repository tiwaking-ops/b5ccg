---
document:
  title: "Proposal: make the JDK 8 stop-condition actionable (AGENTS.md §2 + 00_BOOT step 2)"
  status: "Merged per owner approval (2026-10-23). Wording applied verbatim to AGENTS.md section 2 and .agent/00_BOOT.md step 2; this file retained as the approved draft record."
provenance:
  author_llm: {name: "opencode (tencent/hy4-preview)", version: "opencode-hy4-preview-free-03-2026-10-23"}
  created_date: "2026-10-23"
  last_modified_date: "2026-10-23"
  assessor_llm: none
---

# Proposal: actionable JDK 8 stop-condition

## Motivation
`compile.bat`/`compile.sh` call bare `javac` off `PATH` and do not read `JAVA_HOME`
(owner-ruling in the B5-0019 entry: *Correct the text only* on the toolchain
mechanism). The host default `PATH` leads with JDK 8 (`1.8.0_292`), which rejects
`--release` and is recorded as a **stop condition** in `AGENTS.md` §2 and
`00_BOOT.md` step 2. That wording was then read as terminal by four Cline-family
sessions, which concluded "the staged JDK is absent / JDK 9+ not available" and
stopped (see `b5ccg/.agent/REPORTS/2026-10-23-opencode-hy4-preview-free-03-jdk-path-blocker-locate.md`
and the `B5-0028/B5-0029` DECISIONS correction). The staged JDK 25
(`b5ccg/scratch/jdk25-win/jdk-25.0.4.1+1`, `javac 25.0.4.1`) is present and
accepts `--release 8`; the only missing piece is making the one-line `PATH`
remediation discoverable and explicit at the exact point the rule is stated.

This proposal does **not** change `compile.sh`/`compile.bat` (out of scope per D2).
It only rewords the two owner-governed texts so the stop-condition is actionable.

## Scope
`docs` only. No runtime, card data, rulebook, or build-script behaviour changes.
Candidate tier until merged.

## Change A — `AGENTS.md` §2, **Toolchain location** bullet (lines 78-85)

**Before (lines 78-81):**
> **Toolchain location.** `compile.bat` and `compile.sh` invoke `javac` from
> `PATH` and select no JDK themselves — they do **not** read `JAVA_HOME`. Hop 1
> needs a JDK 9+ compiler, because `--release` is not accepted by JDK 8 `javac`;
> put the staged JDK named above (or another JDK 9+) on `PATH` before building.
> The staged path is stated in exactly one place (§2 above)...

**After (proposed):**
> **Toolchain location.** `compile.bat` and `compile.sh` invoke `javac` from
> `PATH` and select no JDK themselves — they do **not** read `JAVA_HOME`. Hop 1
> needs a JDK 9+ compiler, because `--release` is not accepted by JDK 8 `javac`;
> put the staged JDK named above (or another JDK 9+) on `PATH` before building.
> **If `javac -version` returns a JDK 8, the stop condition is remediable, not
> terminal** — and `JAVA_HOME` must not be used to fix it (the scripts ignore it
> by design). Prepend the staged JDK 25 bin to `PATH` and re-check until
> `javac -version` prints a 25.x line, or simply run the preflight
> `.agent/tools/check-toolchain.ps1`, which exits 1 and prints the exact prepend
> command when JDK 8 leads `PATH` and exits 0 with a buildable javac otherwise.
> The staged path remains stated in exactly one place (§2 above); other documents
> refer to "the staged JDK".

## Change B — `.agent/00_BOOT.md` step 2 (lines 17-23)

**Before (lines 17-23):**
> 2. Run `javac -version` and record it in your heartbeat. Expect JDK 9+ — in
>    practice the staged JDK 25 named in `AGENTS.md` §2 or another JDK 9+ — **on
>    `PATH`**. The scripts call bare `javac` and do not read `JAVA_HOME`, so
>    having `JAVA_HOME` set changes nothing. The project compiles with
>    `--release 8` (Hop 1) until Hop 2 is decided. A JDK 8 `javac` cannot build
>    the project and is a stop condition. Fast gate: `b5ccg/compile.bat` or
>    `compile.sh`. **Verification gate: `RUN_TESTS=1 sh compile.sh`.**

**After (proposed):**
> 2. Run `javac -version` and record it in your heartbeat. Expect JDK 9+ — in
>    practice the staged JDK 25 named in `AGENTS.md` §2 or another JDK 9+ — **on
>    `PATH`**. The scripts call bare `javac` and do not read `JAVA_HOME`, so
>    having `JAVA_HOME` set changes nothing. The project compiles with
>    `--release 8` (Hop 1) until Hop 2 is decided.
>    **A JDK 8 `javac` is a stop condition — remediable.** If you see it, the
>    staged JDK 25 is already on disk; prepend its bin to `PATH` and re-run
>    `javac -version` until it prints a 25.x line, then record that 25.x
>    `javac` (not the JDK 8) in your heartbeat. Setting `JAVA_HOME` will not fix
>    this (`compile.bat`/`compile.sh` ignore it). The preflight
>    `.agent/tools/check-toolchain.ps1` performs exactly this check and prints
>    the prepend command on a red verdict (exit 1); run it if unsure. Fast gate:
>    `b5ccg/compile.bat` or `compile.sh`. **Verification gate: `RUN_TESTS=1 sh
>    compile.sh`.**

## Acceptance (candidate, not promotable until owner says so)
- Proposed wording above applied verbatim to `AGENTS.md` §2 and `.agent/00_BOOT.md`
  step 2 — but only after an owner ruling (D2 reserve). This doc does not edit them.
- The preflight `.agent/tools/check-toolchain.ps1` (shipped in B5-0117) already
  implements the behaviour the wording points at; it is unchanged by this proposal.
- A different-family reviewer attests the wording does not weaken D2
  ("Correct the text only" — no compile-script JDK selection is introduced).

## Not done here
Editing `AGENTS.md` / `00_BOOT.md` themselves awaits the owner ruling; per
AGENTS.md §2 those are owner-governed texts and the B5-0019 entry reserved
toolchain-mechanism wording to the owner.
