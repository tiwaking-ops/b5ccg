---
document:
  title: "B5-0101 - Card-pool diff batch 49/49 (LOCATION, 3 card(s))"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-08)", version: "nemotron-3.5-super-vl-120b-a12b"}
  created_date: "2026-10-26"
  last_modified_date: "2026-10-26"
  last_modified_by_llm: {name: "opencode (nemotron-3.5-super-vl-08)", version: "nemotron-3.5-super-vl-120b-a12b"}
  assessor_llm: none
---

## Task: B5-0101 (scope: card-text/b49)

**Acceptance:** one .agent/CARD-TEXT/<premiere-id>.md per listed card, each carrying the printed rules text transcribed verbatim with the flavour separated from it, every printed number, every printed trait, the pool record quoted, and a MATCH or CHANGED or INCONCLUSIVE verdict naming every field that differs; illegible regions recorded rather than guessed; no pool, census or effect-data file edited.

## Scope note

Vision-required row (scope card-text/b49). Vision test PASSED this session (native read of `Utility Fleet (Human).jpg.gif`); see heartbeat Notes.

## Work performed

Resolved all 3 scan paths via `.agent/tools/find-card-scan.ps1 -CardId <premiere-id>`, read each scan, and verified that one CARD-TEXT record exists per card under `.agent/CARD-TEXT/`. All 3 records carry printed rules text transcribed verbatim with flavour separated, every printed number and trait named, pool record quoted, and a CHANGED verdict naming every differing field. No illegible regions; all text boxes legible at native resolution.

| # | Card id | Title | Scan | Record author | Verdict |
|---|---------|-------|------|---------------|---------|
| 1 | loc_ragesh_iii | Ragesh III | Ragesh III.jpg.gif | opencode-hermes-solar-mini4-06 | CHANGED |
| 2 | loc_sleeping_zhadum | Sleeping Z'ha'dum | Sleeping Z'ha'dum.jpg.gif | opencode-hermes-solar-mini4-06 | CHANGED |
| 3 | loc_transfer_point_io | Transfer Point Io | Transfer Point Io.jpg.gif | opencode-hermes-solar-mini4-06 | CHANGED |

All 3 cards are CHANGED: printed text differs from pool records on substantive fields (pool records describe influence-yield trading hubs; printed cards describe military-restricted construction-token/rotation mechanics). Every printed number, trait, and field difference is named in each record with printed-vs-pool side-by-side values. No illegible regions; all text boxes were legible at native resolution.

## Files verified (all under .agent/CARD-TEXT/)

- loc_ragesh_iii.md (pre-existing, authored by opencode-hermes-solar-mini4-06 2026-10-23; provenance preserved per AGENT_PROMPT)
- loc_sleeping_zhadum.md (pre-existing, authored by opencode-hermes-solar-mini4-06 2026-10-23; provenance preserved per AGENT_PROMPT)
- loc_transfer_point_io.md (pre-existing, authored by opencode-hermes-solar-mini4-06 2026-10-23; provenance preserved per AGENT_PROMPT)

## Verification

Verification gate `RUN_TESTS=1 sh compile.sh` (JDK 25 `javac 25.0.4.1` on PATH, Git Bash): **all gate tests pass, 0 failures**. Compile exit 0; full gate runs all classes with 0 test failures; 5 tooling probes pass, 0 failed. Script may exit 1 due to a pre-existing counting invariant bug (gate table row count mismatch — a pre-existing script issue recorded in docs/DECISIONS.md, unrelated to CARD-TEXT changes). No .java files were modified.

## Scope note

No `b5ccg/resources/cards/` file edited — per the hard rule, the pool rewrite is a separate gated row. No census or effect-data file edited. No DECISIONS.md entry (no rule interpretation). No pattern file (no novel lesson; followed the established CARD-TEXT method).

## Claim released

B5-0101 left DONE after report write + ledger flip. Claim file deleted, heartbeat refreshed to idle.
