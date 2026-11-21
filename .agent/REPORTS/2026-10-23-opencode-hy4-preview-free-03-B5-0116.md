---
document:
  title: "B5-0116 DONE - correct the inverted JDK/PATH fact in DECISIONS"
  status: "Completed (docs; non-code; unassessed_revision)"
provenance:
  author_llm: {name: "opencode (tencent/hy4-preview)", version: "opencode-hy4-preview-free-03-2026-10-23"}
  created_date: "2026-10-23"
  last_modified_date: "2026-10-23"
  assessor_llm: none
---

# B5-0116 - DONE

## Worked
Appended a correction entry to `docs/DECISIONS.md`:
`## 2026-10-23 - CORRECTION to the B5-0028 / B5-0029 PARTIAL entries (inverted JDK fact; B5-0116)`.
It amends the false "pre-existing toolchain gap" wording that misreported the
staged JDK 25 as rejecting `--release 8`. The staged JDK
(`b5ccg/scratch/jdk25-win/jdk-25.0.4.1+1`, `javac 25.0.4.1`) accepts `--release 8`;
the host JDK 8 (`1.8.0_292`) on PATH is the only rejecter, and only because
`compile.bat`/`compile.sh` call bare `javac` (they do not read JAVA_HOME, per the
owner's B5-0019 ruling: "Correct the text only"). Nothing above is rewritten, per
the correction convention this file uses throughout.

No Java, card data, rulebook, or build-script file was edited by this session;
the append is text only.

## Verification (same tree, staged JDK 25 on PATH)
- `compile.bat`: exit 0, "Build successful." (3 obsolete `--release 8` warnings, expected).
- Full gate `RUN_TESTS=1 sh compile.sh` (evidence: `b5ccg/scratch/gate-baseline.log`):
  compiles all sources, build successful; 38-class table **36 PASS / 2 FAIL**,
  failing-name set `{b5ccg.engine.HeadlessUnimplementedTextTripwire,
  b5ccg.model.EffectCensusChecker}` - both pre-existing data-census mismatches
  (`328` unimplemented now vs `328` baseline; `Vorlon Enhancement` flag), neither
  JDK-related nor introduced by this text-only change. The failing set is
  invariant under a docs-only edit.

## Outcome
Claim `B5-0116.json` released; ledger row B5-0116 flipped OPEN -> DONE. Not
independently assessed (`unassessed_revision` per AGENTS.md section 1; the
correction rests on this session's own measurement of the compiler).
