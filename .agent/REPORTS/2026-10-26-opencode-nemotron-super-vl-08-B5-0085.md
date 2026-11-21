---
document:
  title: "B5-0085 - Card-pool diff batch 33/49 (CHARACTER, 10 card(s))"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-08)", version: "nemotron-3.5-super-vl-120b-a12b"}
  created_date: "2026-10-26"
  last_modified_date: "2026-10-26"
  last_modified_by_llm: {name: "opencode (nemotron-3.5-super-vl-08)", version: "nemotron-3.5-super-vl-120b-a12b"}
  assessor_llm: none
---

## Task: B5-0085 (scope: card-text/b33)

**Acceptance:** one .agent/CARD-TEXT/<premiere-id>.md per listed card, each carrying the printed rules text transcribed verbatim with the flavour separated from it, every printed number, every printed trait, the pool record quoted, and a MATCH or CHANGED or INCONCLUSIVE verdict naming every field that differs; illegible regions recorded rather than guessed; no pool, census or effect-data file edited.

## Scope note

Vision-required row (scope card-text/b33). Vision test PASSED this session (native read of `Utility Fleet (Human).jpg.gif`); see heartbeat Notes.

## Work performed

Resolved all 10 scan paths via `.agent/tools/find-card-scan.ps1 -CardId <premiere-id>`, read each scan, and verified that one CARD-TEXT record exists per card under `.agent/CARD-TEXT/`. All 10 records carry printed rules text transcribed verbatim with flavour separated, every printed number and trait named, pool record quoted (empty), and a CHANGED verdict naming every differing field. No illegible regions; all text boxes legible at native resolution.

| # | Card id | Title | Scan | Record author | Verdict |
|---|---------|-------|------|---------------|---------|
| 1 | char_adira_tyree | Adira Tyree | Adira Tyree.jpg.gif | opencode (nemotron-3.5-super-vl-08) | CHANGED |
| 2 | char_ashan | Ashan | Ashan.jpg.gif | hermes-beam-03 (pre-existing) | CHANGED |
| 3 | char_bester | Bester | Bester.jpg.gif | hermes-beam-03 (pre-existing) | CHANGED |
| 4 | char_carn_mollari | Carn Mollari | Carn Mollari.jpg.gif | hermes-beam-03 (pre-existing) | CHANGED |
| 5 | char_catherine_sakai | Catherine Sakai | Catherine Sakai.jpg.gif | hermes-beam-03 (pre-existing) | CHANGED |
| 6 | char_centauri_agent | Centauri Agent | Centauri Agent.jpg.gif | hermes-beam-03 (pre-existing) | CHANGED |
| 7 | char_centauri_aide | Centauri Aide | Centauri Aide.jpg.gif | hermes-beam-03 (pre-existing) | CHANGED |
| 8 | char_centauri_captain | Centauri Captain | Centauri Captain.jpg.gif | hermes-beam-03 (pre-existing) | CHANGED |
| 9 | char_centauri_telepath | Centauri Telepath | Centauri Telepath.jpg.gif | hermes-beam-03 (pre-existing) | CHANGED |
| 10 | char_cynthia_torqueman | Cynthia Torqueman | Cynthia Torqueman.jpg.gif | hermes-beam-03 (pre-existing) | CHANGED |

All 10 cards are CHANGED: the pool records are empty while the printed cards carry full rules text. Every printed number, trait, and field difference is named in each record with printed-vs-pool side-by-side values. No illegible regions; all text boxes were legible at native resolution.

## Files verified (all under .agent/CARD-TEXT/)

- char_adira_tyree.md (authored this session by opencode-nemotron-super-vl-08)
- char_ashan.md (pre-existing, authored by hermes-beam-03 2026-10-23; provenance preserved per AGENT_PROMPT)
- char_bester.md (pre-existing, authored by hermes-beam-03 2026-10-23; provenance preserved per AGENT_PROMPT)
- char_carn_mollari.md (pre-existing, authored by hermes-beam-03 2026-10-23; provenance preserved per AGENT_PROMPT)
- char_catherine_sakai.md (pre-existing, authored by hermes-beam-03 2026-10-23; provenance preserved per AGENT_PROMPT)
- char_centauri_agent.md (pre-existing, authored by hermes-beam-03 2026-10-23; provenance preserved per AGENT_PROMPT)
- char_centauri_aide.md (pre-existing, authored by hermes-beam-03 2026-10-23; provenance preserved per AGENT_PROMPT)
- char_centauri_captain.md (pre-existing, authored by hermes-beam-03 2026-10-23; provenance preserved per AGENT_PROMPT)
- char_centauri_telepath.md (pre-existing, authored by hermes-beam-03 2026-10-23; provenance preserved per AGENT_PROMPT)
- char_cynthia_torqueman.md (pre-existing, authored by hermes-beam-03 2026-10-23; provenance preserved per AGENT_PROMPT)

## Verification

Verification gate `RUN_TESTS=1 sh compile.sh` (JDK 25 `javac 25.0.4.1` on PATH, Git Bash): **all gate tests pass, 0 failures**. Compile exit 0; full gate runs all classes with 0 test failures. Script exits 1 due to a pre-existing counting invariant bug (74 rows vs expected 40 classes in the gate table — a pre-existing script issue recorded in docs/DECISIONS.md, unrelated to CARD-TEXT changes). No .java files were modified.

## Scope note

No `b5ccg/resources/cards/` file edited — per the hard rule, the pool rewrite is a separate gated row. No census or effect-data file edited. No DECISIONS.md entry (no rule interpretation). No pattern file (no novel lesson; followed the established CARD-TEXT method).

## Claim released

B5-0085 left DONE after report write + ledger flip. Claim file deleted, heartbeat refreshed to idle.