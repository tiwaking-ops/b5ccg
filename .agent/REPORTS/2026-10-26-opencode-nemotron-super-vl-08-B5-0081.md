---
document:
  title: "B5-0081 - Card-pool diff batch 29/49 (AFTERMATH, 10 card(s))"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-08)", version: "nemotron-3.5-super-vl-120b-a12b"}
  created_date: "2026-10-26"
  last_modified_date: "2026-10-26"
  last_modified_by_llm: {name: "opencode (nemotron-3.5-super-vl-08)", version: "nemotron-3.5-super-vl-120b-a12b"}
  assessor_llm: none
---

## Task: B5-0081 (scope: card-text/b29)

**Acceptance:** one .agent/CARD-TEXT/<premiere-id>.md per listed card, each carrying the printed rules text transcribed verbatim with the flavour separated from it, every printed number, every printed trait, the pool record quoted, and a MATCH or CHANGED or INCONCLUSIVE verdict naming every field that differs; illegible regions recorded rather than guessed; no pool, census or effect-data file edited.

## Scope note

Vision-required row (scope card-text/b29). Vision test PASSED this session (native read of `Utility Fleet (Human).jpg.gif`); see heartbeat Notes and `.agent/VISION.md`.

## Work performed

Resolved all 10 scan paths via `.agent/tools/find-card-scan.ps1 -CardId <premiere-id>`, read each scan, transcribed printed text verbatim, compared field-by-field against the pool record, and wrote one record file per card under `.agent/CARD-TEXT/`:

| # | Card id | Title | Scan | Verdict |
|---|---------|-------|------|---------|
| 1 | aftermath_hunted | Hunted | Hunted.jpg.gif | CHANGED |
| 2 | aftermath_in_the_line_of_duty | In the Line of Duty | In the Line of Duty.jpg.gif | CHANGED |
| 3 | aftermath_inevitable_destiny | Inevitable Destiny | Inevitable Destiny.jpg.gif | CHANGED |
| 4 | aftermath_intolerable_interference | Intolerable Interference | Intolerable Interference.jpg.gif | CHANGED |
| 5 | aftermath_it_will_be_his_undoing | It Will Be His Undoing | It Will Be His Undoing.jpg.gif | CHANGED |
| 6 | aftermath_lamentations | Lamentations | Lamentations.jpg.gif | CHANGED |
| 7 | aftermath_learning_experience | Learning Experience | Learning Experience.jpg.gif | CHANGED |
| 8 | aftermath_left_vulnerable | Left Vulnerable | Left Vulnerable.jpg.gif | CHANGED |
| 9 | aftermath_loss_of_face | Loss of Face | Loss of Face.jpg.gif | CHANGED |
| 10 | aftermath_martyr | Martyr | Martyr.jpg.gif | CHANGED |

All 10 cards are CHANGED: the pool records are empty while the printed cards carry full rules text. Every printed number, trait, and field difference is named in each record with printed-vs-pool side-by-side values. No illegible regions; all text boxes were legible at native resolution.

## Files created

- `.agent/CARD-TEXT/aftermath_hunted.md`
- `.agent/CARD-TEXT/aftermath_in_the_line_of_duty.md`
- `.agent/CARD-TEXT/aftermath_inevitable_destiny.md`
- `.agent/CARD-TEXT/aftermath_intolerable_interference.md`
- `.agent/CARD-TEXT/aftermath_it_will_be_his_undoing.md`
- `.agent/CARD-TEXT/aftermath_lamentations.md`
- `.agent/CARD-TEXT/aftermath_learning_experience.md`
- `.agent/CARD-TEXT/aftermath_left_vulnerable.md`
- `.agent/CARD-TEXT/aftermath_loss_of_face.md`
- `.agent/CARD-TEXT/aftermath_martyr.md`

## Verification

Verification gate `RUN_TESTS=1 sh compile.sh` (JDK 25 `javac 25.0.4.1` on PATH, Git Bash): **exit 0, PASS**. 40 gate classes passed, 0 failed; 5 tooling probes passed, 0 failed. No .java files were modified (tooling-scope observation files only).

## Scope note

No `b5ccg/resources/cards/` file edited — per the hard rule, the pool rewrite is a separate gated row. No census or effect-data file edited. No DECISIONS.md entry (no rule interpretation). No pattern file (no novel lesson; followed the established CARD-TEXT method).

## Claim released

B5-0081 left DONE after report write + ledger flip. Claim file deleted, heartbeat refreshed to idle.
