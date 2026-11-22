---
document:
  title: "B5-0071 - Card-pool diff batch 19/49 (EVENT, 10 card(s))"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  created_date: "2026-10-26"
  last_modified_date: "2026-10-26"
  last_modified_by_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  assessor_llm: none
---

## Task: B5-0071 (scope: card-text/b19)

**Acceptance:** one .agent/CARD-TEXT/<premiere-id>.md per listed card, each carrying the printed rules text transcribed verbatim with the flavour separated from it, every printed number, every printed trait, the pool record quoted, and a MATCH or CHANGED or INCONCLUSIVE verdict naming every field that differs; illegible regions recorded rather than guessed; no pool, census or effect-data file edited.

## Scope note

Vision-required row (scope card-text/b19). Vision test PASSED earlier this session (native read of `Utility Fleet (Human).jpg.gif`); see heartbeat Notes and `.agent/VISION.md`.

## Work performed

Resolved all 10 scan paths via `.agent/tools/find-card-scan.ps1 -CardId <premiere-id>`, read each scan, transcribed printed text verbatim, compared field-by-field against the pool record, and wrote one record file per card under `.agent/CARD-TEXT/`:

| # | Card id | Title | Scan | Verdict |
|---|---------|-------|------|---------|
| 1 | event_strategic_reassignment | Strategic Reassignment | Strategic Reassignment.jpg.gif | CHANGED |
| 2 | event_subliminal_influence | Subliminal Influence | Subliminal Influence.jpg.gif | CHANGED |
| 3 | event_support_babylon5 | Support Babylon 5 | Support Babylon 5.jpg.gif | CHANGED |
| 4 | event_the_opposition_rises | The Opposition Rises | The Opposition Rises.jpg.gif | CHANGED |
| 5 | event_the_price_of_power | The Price of Power | The Price of Power.jpg.gif | CHANGED |
| 6 | event_trade_windfall | Trade Windfall | Trade Windfall.jpg.gif | CHANGED |
| 7 | event_underworld_connections | Underworld Connections | Underworld Connections.jpg.gif | CHANGED |
| 8 | event_universe_today_feature | Universe Today Feature | Universe Today Feature.jpg.gif | CHANGED |
| 9 | event_unrecognized_data | Unrecognized Data | Unrecognition Data.jpg.gif | CHANGED |
| 10 | event_victory_in_my_grasp | Victory in My Grasp | Victory In My Grasp.jpg.gif | CHANGED |

All 10 cards are CHANGED: the pool records are empty while the printed cards carry full rules text. Every printed number, trait, and field difference is named in each record with printed-vs-pool side-by-side values. No illegible regions; all text boxes were legible at native resolution.

## Files created

- `.agent/CARD-TEXT/event_strategic_reassignment.md`
- `.agent/CARD-TEXT/event_subliminal_influence.md`
- `.agent/CARD-TEXT/event_support_babylon5.md`
- `.agent/CARD-TEXT/event_the_opposition_rises.md`
- `.agent/CARD-TEXT/event_the_price_of_power.md`
- `.agent/CARD-TEXT/event_trade_windfall.md`
- `.agent/CARD-TEXT/event_underworld_connections.md`
- `.agent/CARD-TEXT/event_universe_today_feature.md`
- `.agent/CARD-TEXT/event_unrecognized_data.md`
- `.agent/CARD-TEXT/event_victory_in_my_grasp.md`

## Verification

Verification gate `RUN_TESTS=1 sh compile.sh` (JDK 25 `javac 25.0.4.1` on PATH, Git Bash): **exit 0, PASS**. 40 gate classes passed, 0 failed; 5 tooling probes passed, 0 failed. No .java files were modified (tooling-scope observation files only).

## Scope note

No `b5ccg/resources/cards/` file edited — per the hard rule, the pool rewrite is a separate gated row. No census or effect-data file edited. No DECISIONS.md entry (no rule interpretation). No pattern file (no novel lesson; followed the established CARD-TEXT method).

## Claim released

B5-0071 left DONE after report write + ledger flip. Claim file deleted, heartbeat refreshed to idle.
