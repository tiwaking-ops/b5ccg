---
document:
  title: "B5-0083 - Card-pool diff batch 31/49 (AFTERMATH, 10 card(s))"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-08)", version: "nemotron-3.5-super-vl-120b-a12b"}
  created_date: "2026-10-26"
  last_modified_date: "2026-10-26"
  last_modified_by_llm: {name: "opencode (nemotron-3.5-super-vl-08)", version: "nemotron-3.5-super-vl-120b-a12b"}
  assessor_llm: none
---

## Task: B5-0083 (scope: card-text/b31)

**Acceptance:** one .agent/CARD-TEXT/<premiere-id>.md per listed card, each carrying the printed rules text transcribed verbatim with the flavour separated from it, every printed number, every printed trait, the pool record quoted, and a MATCH or CHANGED or INCONCLUSIVE verdict naming every field that differs; illegible regions recorded rather than guessed; no pool, census or effect-data file edited.

## Scope note

Vision-required row (scope card-text/b31). Vision test PASSED this session (native read of `Utility Fleet (Human).jpg.gif`); see heartbeat Notes and `.agent/VISION.md`.

## Work performed

Resolved all 10 scan paths via `.agent/tools/find-card-scan.ps1 -CardId <premiere-id>`, read each scan, transcribed printed text verbatim, compared field-by-field against the pool record, and wrote one record file per card under `.agent/CARD-TEXT/`:

| # | Card id | Title | Scan | Verdict |
|---|---------|-------|------|---------|
| 1 | aftermath_public_apology | Public Apology | Public Apology.jpg.gif | CHANGED |
| 2 | aftermath_racial_hatred | Racial Hatred | Racial Hatred.jpg.gif | CHANGED |
| 3 | aftermath_refugees | Refugees | Refugees.jpg.gif | CHANGED |
| 4 | aftermath_renowned_victory | Renowned Victory | Renowned Victory.jpg.gif | CHANGED |
| 5 | aftermath_repairing_the_past | Repairing the Past | Repairing the Past.jpg.gif | CHANGED |
| 6 | aftermath_rescue | Rescue | Rescue.jpg.gif | CHANGED |
| 7 | aftermath_retribution | Retribution | Retribution.jpg.gif | CHANGED |
| 8 | aftermath_reverse_advances | Reverse Advances | Reverse Advances.jpg.gif | CHANGED |
| 9 | aftermath_rise_to_power | Rise to Power | Rise to Power.jpg.gif | CHANGED |
| 10 | aftermath_rivalry | Rivalry | Rivalry.jpg.gif | CHANGED |

All 10 cards are CHANGED: the pool records are empty while the printed cards carry full rules text. Every printed number, trait, and field difference is named in each record with printed-vs-pool side-by-side values. No illegible regions; all text boxes were legible at native resolution.

## Files created

- `.agent/CARD-TEXT/aftermath_public_apology.md`
- `.agent/CARD-TEXT/aftermath_racial_hatred.md`
- `.agent/CARD-TEXT/aftermath_refugees.md`
- `.agent/CARD-TEXT/aftermath_renowned_victory.md`
- `.agent/CARD-TEXT/aftermath_repairing_the_past.md`
- `.agent/CARD-TEXT/aftermath_rescue.md`
- `.agent/CARD-TEXT/aftermath_retribution.md`
- `.agent/CARD-TEXT/aftermath_reverse_advances.md`
- `.agent/CARD-TEXT/aftermath_rise_to_power.md`
- `.agent/CARD-TEXT/aftermath_rivalry.md`

## Verification

Verification gate `RUN_TESTS=1 sh compile.sh` (JDK 25 `javac 25.0.4.1` on PATH, Git Bash): **exit 0, PASS**. 40 gate classes passed, 0 failed; 5 tooling probes passed, 0 failed. No .java files were modified (tooling-scope observation files only).

## Scope note

No `b5ccg/resources/cards/` file edited — per the hard rule, the pool rewrite is a separate gated row. No census or effect-data file edited. No DECISIONS.md entry (no rule interpretation). No pattern file (no novel lesson; followed the established CARD-TEXT method).

## Claim released

B5-0083 left DONE after report write + ledger flip. Claim file deleted, heartbeat refreshed to idle.
