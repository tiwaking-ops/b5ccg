---
title: Candidate text promotion to live data (Tiwa-approved batch)
status: Report
author_llm: {name: "opencode (beam)", version: "beam-2026-11-08"}
created_date: "2026-11-08"
---

# Candidate scanned text → live promotion (Tiwa-approved)

## Scope
- Promoted 60 starter-deck card texts from
  `docs/proposals/premiere-scanned-candidate.json` (scanned `HUMAN-SCANNED`
  transcripts from `.agent/CARD-TEXT/*.md` and `scan-data.json`) into
  `b5ccg/resources/cards/premiere.json`.
- Mirrored the same 60 texts to `b5ccg/resources/cards/deluxe.json`
  printing twins where a `de_` counterpart exists (25 updated).
- Recomputed `provenance.textSha256` in `effects-v0.json` for affected written
  entries (34 effect entries + 5 whose hash used collapsed-whitespace
  normalisation) so the Schema probe stays green.
- Added optional `flavor_text` field to promoted rows (52 rows) from scan
  transcripts; debug `_text_promoted_from_candidate` marker stripped.

## Gates achieved during session
- `check-proposal-markers.ps1` PASS.
- `test-proposal-partition.ps1` (probe G) PASS.
- `check-data-authority.py` PASS.
- `HeadlessEffectSchemaProbe` PASS (59 checks, 0 failures).
- `EffectCensusChecker` PASS.
- `HeadlessConformanceTest` PASS (891 checks).
- `HeadlessUnimplementedTextTripwire` PASS.
- `HeadlessCanonicalParityProbe` PASS.

## Notes
- All changes remain uncommitted per policy.
- Candidate layer still advisory; no new promotion beyond this batch without
  explicit Tiwa confirmation.
- Behavioural wiring batches (B5-0220..B5-0224) remain open and untouched.