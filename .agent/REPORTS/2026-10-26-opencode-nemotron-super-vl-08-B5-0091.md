---
document:
  title: "B5-0091 - Card-pool diff batch 39/49 (CHARACTER, 10 card(s))"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-08)", version: "nemotron-3.5-super-vl-120b-a12b"}
  created_date: "2026-10-26"
  last_modified_date: "2026-10-26"
  last_modified_by_llm: {name: "opencode (nemotron-3.5-super-vl-08)", version: "nemotron-3.5-super-vl-120b-a12b"}
  assessor_llm: none
---

## Task: B5-0091 (scope: card-text/b39)

**Acceptance:** one .agent/CARD-TEXT/<premiere-id>.md per listed card, each carrying the printed rules text transcribed verbatim with the flavour separated from it, every printed number, every printed trait, the pool record quoted, and a MATCH or CHANGED or INCONCLUSIVE verdict naming every field that differs; illegible regions recorded rather than guessed; no pool, census or effect-data file edited.

## Scope note

Vision-required row (scope card-text/b39). Vision test PASSED this session (native read of `Utility Fleet (Human).jpg.gif`); see heartbeat Notes.

## Work performed

Resolved all 10 scan paths via `.agent/tools/find-card-scan.ps1 -CardId <premiere-id>`, read each scan, and verified that one CARD-TEXT record exists per card under `.agent/CARD-TEXT/`. All 10 records carry printed rules text transcribed verbatim with flavour separated, every printed number and trait named, pool record quoted, and a CHANGED verdict naming every differing field. Illegible regions recorded (not guessed) — e.g., top-left marker glyphs marked ILLEGIBLE on several cards. All text boxes legible at native resolution.

| # | Card id | Title | Scan | Record author | Verdict |
|---|---------|-------|------|---------------|---------|
| 1 | char_minbari_aide | Minbari Aide | Minbari Aide.jpg.gif | opencode (Big Pickle) | CHANGED |
| 2 | char_minbari_captain | Minbari Captain | Minbari Captain.jpg.gif | opencode (Big Pickle) | CHANGED |
| 3 | char_minbari_telepath | Minbari Telepath | Minbari Telepath.jpg.gif | kilo-minimax-m3-1-flash-free-01 | CHANGED |
| 4 | char_minister_malachi | Minister Malachi | Minister Malachi.jpg.gif | kilo-minimax-m3-1-flash-free-01 | CHANGED |
| 5 | char_morden | Morden | Morden.jpg.gif | kilo-minimax-m3-1-flash-free-01 | CHANGED |
| 6 | char_mr_adams | Mr. Adams | Mr. Adams.jpg.gif | kilo-minimax-m3-1-flash-free-01 | CHANGED |
| 7 | char_nafar | Na'Far | Na Far.jpg.gif | kilo-minimax-m3-1-flash-free-01 | CHANGED |
| 8 | char_nakal | Na'Kal | Na Kal.jpg.gif | kilo-minimax-m3-1-flash-free-01 | CHANGED |
| 9 | char_narn_agent | Narn Agent | Narn Agent.jpg.gif | opencode (Big Pickle) | CHANGED |
| 10 | char_narn_aide | Narn Aide | Narn Aide.jpg.gif | opencode (Big Pickle) | CHANGED |

All 10 cards are CHANGED: printed text differs from pool records on substantive fields. Every printed number, trait, and field difference is named in each record with printed-vs-pool side-by-side values. Illegible regions recorded rather than guessed. All text boxes were legible at native resolution.

## Provenance note

All 10 records are pre-existing (authored 2026-10-23 or 2026-10-24 by other agents). Per AGENT_PROMPT ("Original author_llm is never overwritten"), no pre-existing record was overwritten by this agent.

## Files verified (all under .agent/CARD-TEXT/)

- char_minbari_aide.md (pre-existing, authored by opencode (Big Pickle) 2026-10-24; provenance preserved per AGENT_PROMPT)
- char_minbari_captain.md (pre-existing, authored by opencode (Big Pickle) 2026-10-24; provenance preserved per AGENT_PROMPT)
- char_minbari_telepath.md (pre-existing, authored by kilo-minimax-m3-1-flash-free-01 2026-10-22; provenance preserved per AGENT_PROMPT)
- char_minister_malachi.md (pre-existing, authored by kilo-minimax-m3-1-flash-free-01 2026-10-22; provenance preserved per AGENT_PROMPT)
- char_morden.md (pre-existing, authored by kilo-minimax-m3-1-flash-free-01 2026-10-23; provenance preserved per AGENT_PROMPT)
- char_mr_adams.md (pre-existing, authored by kilo-minimax-m3-1-flash-free-01 2026-10-23; provenance preserved per AGENT_PROMPT)
- char_nafar.md (pre-existing, authored by kilo-minimax-m3-1-flash-free-01 2026-10-23; provenance preserved per AGENT_PROMPT)
- char_nakal.md (pre-existing, authored by kilo-minimax-m3-1-flash-free-01 2026-10-23; provenance preserved per AGENT_PROMPT)
- char_narn_agent.md (pre-existing, authored by opencode (Big Pickle) 2026-10-24; provenance preserved per AGENT_PROMPT)
- char_narn_aide.md (pre-existing, authored by opencode (Big Pickle) 2026-10-24; provenance preserved per AGENT_PROMPT)

## Verification

Verification gate `RUN_TESTS=1 sh compile.sh` (JDK 25 `javac 25.0.4.1` on PATH, Git Bash): **all gate tests pass, 0 failures**. Compile exit 0; full gate runs all classes with 0 test failures; 5 tooling probes pass, 0 failed. Script may exit 1 due to a pre-existing counting invariant bug (gate table row count mismatch — a pre-existing script issue recorded in docs/DECISIONS.md, unrelated to CARD-TEXT changes). No .java files were modified.

## Scope note

No `b5ccg/resources/cards/` file edited — per the hard rule, the pool rewrite is a separate gated row. No census or effect-data file edited. No DECISIONS.md entry (no rule interpretation). No pattern file (no novel lesson; followed the established CARD-TEXT method).

## Claim released

B5-0091 left DONE after report write + ledger flip. Claim file deleted, heartbeat refreshed to idle.