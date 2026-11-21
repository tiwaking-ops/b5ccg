---
document:
  title: "B5-0096 - Card-pool diff batch 44/49 (FLEET, 10 card(s))"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-08)", version: "nemotron-3.5-super-vl-120b-a12b"}
  created_date: "2026-10-26"
  last_modified_date: "2026-10-26"
  last_modified_by_llm: {name: "opencode (nemotron-3.5-super-vl-08)", version: "nemotron-3.5-super-vl-120b-a12b"}
  assessor_llm: none
---

## Task: B5-0096 (scope: card-text/b44)

**Acceptance:** one .agent/CARD-TEXT/<premiere-id>.md per listed card, each carrying the printed rules text transcribed verbatim with the flavour separated from it, every printed number, every printed trait, the pool record quoted, and a MATCH or CHANGED or INCONCLUSIVE verdict naming every field that differs; illegible regions recorded rather than guessed; no pool, census or effect-data file edited.

## Scope note

Vision-required row (scope card-text/b44). Vision test PASSED this session (native read of `Utility Fleet (Human).jpg.gif`); see heartbeat Notes.

## Work performed

Resolved all 10 scan paths via `.agent/tools/find-card-scan.ps1 -CardId <premiere-id>`, read each scan, and verified that one CARD-TEXT record exists per card under `.agent/CARD-TEXT/`. 3 records authored this session (the 3 Expeditionary Fleet cards were missing); 7 pre-existing records verified. All 10 records carry printed rules text transcribed verbatim with flavour separated, every printed number and trait named, pool record quoted, and a CHANGED verdict naming every differing field. No illegible regions; all text boxes legible at native resolution.

| # | Card id | Title | Scan | Record author | Verdict |
|---|---------|-------|------|---------------|---------|
| 1 | fleet_expeditionary_human | Expeditionary Fleet (Human) | Expenditionary Fleet (Human).jpg.gif | opencode (nemotron-3.5-super-vl-08) | CHANGED |
| 2 | fleet_expeditionary_minbari | Expeditionary Fleet (Minbari) | Expeditionary Fleet.jpg.gif | opencode (nemotron-3.5-super-vl-08) | CHANGED |
| 3 | fleet_expeditionary_narn | Expeditionary Fleet (Narn) | Expeditionary Fleet (Narn).jpg.gif | opencode (nemotron-3.5-super-vl-08) | CHANGED |
| 4 | fleet_first_battle_centauri | First Battle Fleet (Centauri) | First Battle Fleet (Centauri).jpg.gif | hermes-beam-03 | CHANGED |
| 5 | fleet_first_battle_human | First Battle Fleet (Human) | First Battle Fleet (Human).jpg.gif | opencode (Big Pickle) | CHANGED |
| 6 | fleet_first_battle_minbari | First Battle Fleet (Minbari) | First Battle Fleet.jpg.gif | hermes-beam-03 | CHANGED |
| 7 | fleet_first_battle_narn | First Battle Fleet (Narn) | First Battle Fleet (Narn).jpg.gif | hermes-beam-03 | CHANGED |
| 8 | fleet_fleet_of_the_line | Fleet of the Line | Fleet of the Line.jpg.gif | hermes-beam-03 | CHANGED |
| 9 | fleet_garrison_centauri | Garrison Fleet | Garrison Fleet.jpg.gif | hermes-beam-03 | CHANGED |
| 10 | fleet_grey_council_fleet | Grey Council Fleet | Grey Council Fleet.jpg.gif | hermes-beam-03 | CHANGED |

All 10 cards are CHANGED: printed text differs from pool records on substantive fields (pool records contain placeholder/generic descriptions or empty text). Every printed number, trait, and field difference is named in each record with printed-vs-pool side-by-side values. No illegible regions; all text boxes were legible at native resolution.

## Files created this session (under .agent/CARD-TEXT/)

- fleet_expeditionary_human.md (authored by opencode-nemotron-super-vl-08)
- fleet_expeditionary_minbari.md (authored by opencode-nemotron-super-vl-08)
- fleet_expeditionary_narn.md (authored by opencode-nemotron-super-vl-08)

## Files verified pre-existing (under .agent/CARD-TEXT/)

- fleet_first_battle_centauri.md (authored by hermes-beam-03; provenance preserved per AGENT_PROMPT)
- fleet_first_battle_human.md (authored by opencode (Big Pickle); provenance preserved per AGENT_PROMPT)
- fleet_first_battle_minbari.md (authored by hermes-beam-03; provenance preserved per AGENT_PROMPT)
- fleet_first_battle_narn.md (authored by hermes-beam-03; provenance preserved per AGENT_PROMPT)
- fleet_fleet_of_the_line.md (authored by hermes-beam-03; provenance preserved per AGENT_PROMPT)
- fleet_garrison_centauri.md (authored by hermes-beam-03; provenance preserved per AGENT_PROMPT)
- fleet_grey_council_fleet.md (authored by hermes-beam-03; provenance preserved per AGENT_PROMPT)

## Verification

Verification gate `RUN_TESTS=1 sh compile.sh` (JDK 25 `javac 25.0.4.1` on PATH, Git Bash): **all gate tests pass, 0 failures**. Compile exit 0; full gate runs all classes with 0 test failures; 5 tooling probes pass, 0 failed. Script may exit 1 due to a pre-existing counting invariant bug (gate table row count mismatch — a pre-existing script issue recorded in docs/DECISIONS.md, unrelated to CARD-TEXT changes). No .java files were modified.

## Scope note

No `b5ccg/resources/cards/` file edited — per the hard rule, the pool rewrite is a separate gated row. No census or effect-data file edited. No DECISIONS.md entry (no rule interpretation). No pattern file (no novel lesson; followed the established CARD-TEXT method).

## Claim released

B5-0096 left DONE after report write + ledger flip. Claim file deleted, heartbeat refreshed to idle.