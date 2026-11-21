---
document:
  title: "B5-0061 - Card-pool diff batch 9/49 (AGENDA, 10 card(s))"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  created_date: "2026-10-26"
  last_modified_date: "2026-10-26"
  last_modified_by_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  assessor_llm: none
---

## Task: B5-0061 (scope: card-text/b09)

**Acceptance:** one .agent/CARD-TEXT/<premiere-id>.md per listed card, each carrying the printed rules text transcribed verbatim with the flavour separated from it, every printed number, every printed trait, the pool record quoted, and a MATCH or CHANGED or INCONCLUSIVE verdict naming every field that differs; illegible regions recorded rather than guessed; no pool, census or effect-data file edited.

## Scope note

Vision-required row (scope card-text/b09). Vision test PASSED on scan `Utility Fleet (Human).jpg.gif` via `find-card-scan.ps1 -CardId fleet_utility_human`; route: native image read. See heartbeat Notes and `.agent/VISION.md`.

## Work performed

Resolved all 10 scan paths via `.agent/tools/find-card-scan.ps1 -CardId <premiere-id>`, read each scan, transcribed printed text verbatim, compared field-by-field against the pool record, and wrote one record file per card under `.agent/CARD-TEXT/`:

| # | Card id | Title | Verdict |
|---|---------|-------|---------|
| 1 | agenda_a_rising_power | A Rising Power | CHANGED |
| 2 | agenda_alliance_of_races | Alliance of Races | CHANGED |
| 3 | agenda_as_it_was_meant_to_be | As It Was Meant To Be | CHANGED |
| 4 | agenda_defense_in_depth | Defense in Depth | CHANGED |
| 5 | agenda_finish_the_war | Finish the War | CHANGED |
| 6 | agenda_forced_evolution | Forced Evolution | CHANGED |
| 7 | agenda_growth_in_chaos | Growth in Chaos | CHANGED |
| 8 | agenda_higher_calling | Higher Calling | CHANGED |
| 9 | agenda_imperialism | Imperialism | CHANGED |
| 10 | agenda_infiltrate_and_exploit | Infiltrate and Exploit | CHANGED |

All 10 cards are CHANGED: the pool carries paraphrase text (`Win Condition: Reach 20 Influence` + an `Ongoing` clause) while the printed cards carry substantially different rules text. Every printed number, trait, and field difference is named in each record with printed-vs-pool side-by-side values. No illegible regions; all text boxes were fully legible at native resolution.

## Files created

- `.agent/CARD-TEXT/agenda_a_rising_power.md`
- `.agent/CARD-TEXT/agenda_alliance_of_races.md`
- `.agent/CARD-TEXT/agenda_as_it_was_meant_to_be.md`
- `.agent/CARD-TEXT/agenda_defense_in_depth.md`
- `.agent/CARD-TEXT/agenda_finish_the_war.md`
- `.agent/CARD-TEXT/agenda_forced_evolution.md`
- `.agent/CARD-TEXT/agenda_growth_in_chaos.md`
- `.agent/CARD-TEXT/agenda_higher_calling.md`
- `.agent/CARD-TEXT/agenda_imperialism.md`
- `.agent/CARD-TEXT/agenda_infiltrate_and_exploit.md`

## Verification

Verification gate `RUN_TESTS=1 sh compile.sh` (JDK 25 `javac 25.0.4.1` on PATH, Git Bash): **exit 0, PASS**. 40 gate classes passed, 0 failed; 5 tooling probes passed, 0 failed. No .java files were modified (tooling-scope observation files only).

## Scope note

No `b5ccg/resources/cards/` file edited — per the hard rule, the pool rewrite is a separate gated row. No census or effect-data file edited. No DECISIONS.md entry (no rule interpretation). No pattern file (no novel lesson; followed the established CARD-TEXT method).

## Claim released

B5-0061 left DONE after report write + ledger flip. Claim file deleted, heartbeat refreshed to idle.
