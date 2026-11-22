---
document:
  title: "B5-0064 - Card-pool diff batch 12/49 (EVENT, 10 card(s))"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  created_date: "2026-10-26"
  last_modified_date: "2026-10-26"
  last_modified_by_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  assessor_llm: none
---

## Task: B5-0064 (scope: card-text/b12)

**Acceptance:** one .agent/CARD-TEXT/<premiere-id>.md per listed card, each carrying the printed rules text transcribed verbatim with the flavour separated from it, every printed number, every printed trait, the pool record quoted, and a MATCH or CHANGED or INCONCLUSIVE verdict naming every field that differs; illegible regions recorded rather than guessed; no pool, census or effect-data file edited.

## Scope note

Vision-required row (scope card-text/b12). Vision test PASSED earlier this session (native read of `Utility Fleet (Human).jpg.gif`); see heartbeat Notes and `.agent/VISION.md`.

## Work performed

Resolved all 10 scan paths via `.agent/tools/find-card-scan.ps1 -CardId <premiere-id>`, read each scan, transcribed printed text verbatim, compared field-by-field against the pool record, and wrote one record file per card under `.agent/CARD-TEXT/`:

| # | Card id | Title | Scan | Verdict |
|---|---------|-------|------|---------|
| 1 | event_a_good_bluff | A Good Bluff | A Good Bluff.jpg.gif | CHANGED |
| 2 | event_accident | Accident | Accident.jpg.gif | CHANGED |
| 3 | event_affirm_alliance | Affirm Alliance | Affirm Alliance.jpg.gif | CHANGED |
| 4 | event_armistice | Armistice | Armistice.jpg.gif | CHANGED |
| 5 | event_avert_incident | Avert Incident | Avert Incident.jpg.gif | CHANGED |
| 6 | event_balance | Balance | Balance.jpg.gif | CHANGED |
| 7 | event_carpe_diem | Carpe Diem | Carpe Diem.jpg.gif | CHANGED |
| 8 | event_change_of_plans | Change of Plans | Change of Plans.jpg.gif | CHANGED |
| 9 | event_changing_opinion | Changing Opinion | sorted\event_changing_opinion.jpg | CHANGED |
| 10 | event_chaos_reigns | Chaos Reigns | Chaos Reigns.jpg.gif | CHANGED |

All 10 cards are CHANGED: the pool records are empty while the printed cards carry full rules text. Every printed number, trait, and field difference is named in each record with printed-vs-pool side-by-side values.

Illegible regions noted:
- event_armistice: "dd not believe existed" appears to be a misprint for "did not believe existed" — recorded as printed.
- event_avert_incident: "During not conditions" appears to be a misprint — recorded as printed.

No illegible regions prevented reading; all text boxes were legible.

## Files created

- `.agent/CARD-TEXT/event_a_good_bluff.md`
- `.agent/CARD-TEXT/event_accident.md`
- `.agent/CARD-TEXT/event_affirm_alliance.md`
- `.agent/CARD-TEXT/event_armistice.md`
- `.agent/CARD-TEXT/event_avert_incident.md`
- `.agent/CARD-TEXT/event_balance.md`
- `.agent/CARD-TEXT/event_carpe_diem.md`
- `.agent/CARD-TEXT/event_change_of_plans.md`
- `.agent/CARD-TEXT/event_changing_opinion.md`
- `.agent/CARD-TEXT/event_chaos_reigns.md`

## Verification

Verification gate `RUN_TESTS=1 sh compile.sh` (JDK 25 `javac 25.0.4.1` on PATH, Git Bash): **exit 0, PASS**. 40 gate classes passed, 0 failed; 5 tooling probes passed, 0 failed. No .java files were modified (tooling-scope observation files only).

## Scope note

No `b5ccg/resources/cards/` file edited — per the hard rule, the pool rewrite is a separate gated row. No census or effect-data file edited. No DECISIONS.md entry (no rule interpretation). No pattern file (no novel lesson; followed the established CARD-TEXT method).

## Claim released

B5-0064 left DONE after report write + ledger flip. Claim file deleted, heartbeat refreshed to idle.
