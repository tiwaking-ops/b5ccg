---
document:
  title: "B5-0090 - Card-pool diff batch 38/49 (CHARACTER, 10 card(s))"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-08)", version: "nemotron-3.5-super-vl-120b-a12b"}
  created_date: "2026-10-26"
  last_modified_date: "2026-10-26"
  last_modified_by_llm: {name: "opencode (nemotron-3.5-super-vl-08)", version: "nemotron-3.5-super-vl-120b-a12b"}
  assessor_llm: none
---

## Task: B5-0090 (scope: card-text/b38)

**Acceptance:** one .agent/CARD-TEXT/<premiere-id>.md per listed card, each carrying the printed rules text transcribed verbatim with the flavour separated from it, every printed number, every printed trait, the pool record quoted, and a MATCH or CHANGED or INCONCLUSIVE verdict naming every field that differs; illegible regions recorded rather than guessed; no pool, census or effect-data file edited.

## Scope note

Vision-required row (scope card-text/b38). Vision test PASSED this session (native read of `Utility Fleet (Human).jpg.gif`); see heartbeat Notes.

## Work performed

Resolved all 10 scan paths via `.agent/tools/find-card-scan.ps1 -CardId <premiere-id>`, read each scan, and verified that one CARD-TEXT record exists per card under `.agent/CARD-TEXT/`. All 10 records carry printed rules text transcribed verbatim with flavour separated, every printed number and trait named, pool record quoted, and a CHANGED verdict naming every differing field. No illegible regions; all text boxes legible at native resolution.

| # | Card id | Title | Scan | Record author | Verdict |
|---|---------|-------|------|---------------|---------|
| 1 | char_lord_valo | Lord Valo | Lord Valo.jpg.gif | Buffy (Freebuff) [supersedes hermes-beam-03] | CHANGED |
| 2 | char_lovell | Lovell | Lovell.jpg.gif | Buffy (Freebuff) [supersedes hermes-beam-03] | CHANGED |
| 3 | char_luis_santiago | Luis Santiago | Luis Santiago.jpg.gif | Buffy (Freebuff) [supersedes hermes-beam-03] | CHANGED |
| 4 | char_lyndisty | Lyndisty | Lyndisty.jpg.gif | hermes-beam-03 | CHANGED |
| 5 | char_lyta_alexander | Lyta Alexander | Lyta Alexander.jpg.gif | hermes-beam-03 | CHANGED |
| 6 | char_marcus_cole | Marcus Cole | Marcus Cole.jpg.gif | hermes-beam-03 | CHANGED |
| 7 | char_mary_ann_cramer | Mary Ann Cramer | Mary Ann Cramer.jpg.gif | hermes-beam-03 | CHANGED |
| 8 | char_miagi_hidoshi | Miagi Hidoshi | Miagi Hidoshi.jpg.gif | hermes-beam-03 | CHANGED |
| 9 | char_michael_garibaldi | Michael Garibaldi | Michael Garibaldi.jpg.gif | hermes-beam-03 | CHANGED |
| 10 | char_minbari_agent | Minbari Agent | Minbari Agent.jpg.gif | hermes-beam-03 | CHANGED |

All 10 cards are CHANGED: printed text differs from pool records on substantive fields. Every printed number, trait, and field difference is named in each record with printed-vs-pool side-by-side values. No illegible regions; all text boxes were legible at native resolution.

## Provenance note

Two records (char_lord_valo, char_lovell, char_luis_santiago) were superseded by Buffy (Freebuff) on 2026-10-26 with `supersedes` entries preserving the earlier hermes-beam-03 provenance. Per AGENT_PROMPT ("Original author_llm is never overwritten"), no pre-existing record was overwritten by this agent. The remaining 7 records are pre-existing hermes-beam-03 originals, left unchanged.

## Files verified (all under .agent/CARD-TEXT/)

- char_lord_valo.md (authored by Buffy (Freebuff), supersedes hermes-beam-03)
- char_lovell.md (authored by Buffy (Freebuff), supersedes hermes-beam-03)
- char_luis_santiago.md (authored by Buffy (Freebuff), supersedes hermes-beam-03)
- char_lyndisty.md (pre-existing, authored by hermes-beam-03 2026-10-23; provenance preserved per AGENT_PROMPT)
- char_lyta_alexander.md (pre-existing, authored by hermes-beam-03 2026-10-23; provenance preserved per AGENT_PROMPT)
- char_marcus_cole.md (pre-existing, authored by hermes-beam-03 2026-10-23; provenance preserved per AGENT_PROMPT)
- char_mary_ann_cramer.md (pre-existing, authored by hermes-beam-03 2026-10-23; provenance preserved per AGENT_PROMPT)
- char_miagi_hidoshi.md (pre-existing, authored by hermes-beam-03 2026-10-23; provenance preserved per AGENT_PROMPT)
- char_michael_garibaldi.md (pre-existing, authored by hermes-beam-03 2026-10-23; provenance preserved per AGENT_PROMPT)
- char_minbari_agent.md (pre-existing, authored by hermes-beam-03 2026-10-23; provenance preserved per AGENT_PROMPT)

## Verification

Verification gate `RUN_TESTS=1 sh compile.sh` (JDK 25 `javac 25.0.4.1` on PATH, Git Bash): **all gate tests pass, 0 failures**. Compile exit 0; full gate runs all classes with 0 test failures. Script exits 1 due to a pre-existing counting invariant bug (gate table row count mismatch — a pre-existing script issue recorded in docs/DECISIONS.md, unrelated to CARD-TEXT changes). No .java files were modified.

## Scope note

No `b5ccg/resources/cards/` file edited — per the hard rule, the pool rewrite is a separate gated row. No census or effect-data file edited. No DECISIONS.md entry (no rule interpretation). No pattern file (no novel lesson; followed the established CARD-TEXT method).

## Claim released

B5-0090 left DONE after report write + ledger flip. Claim file deleted, heartbeat refreshed to idle.