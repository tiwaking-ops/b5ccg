---
document:
  title: "B5-0176 — repair scan resolver JSON shape handling"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "Buffy (Freebuff)", version: "not disclosed", agent_id: "freebuff-buffy-resolver-01"}
  created_date: "2026-10-30"
  last_modified_date: "2026-10-30"
  last_modified_by_llm: {name: "Buffy (Freebuff)", version: "not disclosed"}
  assessor_llm: none
  unassessed_revision:
    - {author_llm: {name: "Buffy (Freebuff)", version: "not disclosed"}, date: "2026-10-30", change: "Resolver repair and regression tests", note: "Not independently assessed."}
---

# Outcome: BLOCKED on verification gate

B5-0176 was claimed in `tooling` for the user-requested resolver repair. The
resolver now unwraps the `cards` array when a parsed pool is an object with
that property, while retaining top-level array handling. Existing uncommitted
changes, including the `-NoPool` feature, were preserved. The test uses an
isolated synthetic image and mapping under a uniquely named workspace scratch
directory, with production card-pool inputs; it does not access the pre-fork
image directory.

## Verification

- `javac -version`: `javac 25.0.4.1` (staged compiler on PATH).
- The extended `test-find-card-scan-nopool.ps1` failed before the repair:
  14 of 35 checks failed, including Premiere lookup; Deluxe lookup passed.
- The same test after repair passed 35 of 35 checks. It checks file-only
  `-NoPool` output for Premiere `char_delenn` and Deluxe `de_char_delenn`,
  actual dimensions and file metadata, JSON set output, the default output
  control, and refusal of `-NoPool -Json`.
- `RUN_TESTS=1 sh compile.sh` with private build output exited 1. The gate log
  is `b5ccg/scratch/b5-0176-gate.log`; the failing class set was:
  `HeadlessConformanceTest`, `HeadlessFixedSetupTest`,
  `HeadlessDrawCadenceTest`, `HeadlessSmokeTest`, `HeadlessDoubleRunProbe`,
  `HeadlessHumanSeatProbe`, `HeadlessParticipationGatesProbe`,
  `HeadlessCardIdNamespaceProbe`, `CardSetManifestChecker`,
  `CardSetManifestCrossCheck`, `HeadlessCanonicalParityProbe`,
  `HeadlessUnimplementedTextTripwire`, `HeadlessEffectSchemaProbe`,
  `HeadlessGroupEffectProbe`, `HeadlessEnhancementEffectProbe`, and
  `EffectCensusChecker`. This is not an empty or permitted baseline verdict.
  The effect probes report `B5-1975: expected a JSON array`, and
  `EffectCensusChecker` reports `expected JSON array in /cards/premiere.json`.
  The current Premiere pool is already a wrapper object; no card-pool or Java
  file was changed in this task. Do not assume these two excerpts explain every
  failed check: consult the full gate log and per-probe logs.
- Duplicate-ID census passed with zero duplicates; ledger lint passed 149 rows.
  Citation check exited 1 on 17 pre-existing unresolved rule citations in
  `docs/DECISIONS.md`; file-path citations resolved.
- No scan-reading claim or card data promotion is made. The actual external scan
  mapping was not exercised by the synthetic targeted test.
