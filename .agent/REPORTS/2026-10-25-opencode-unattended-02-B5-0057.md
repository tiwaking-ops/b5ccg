---
document:
  title: "B5-0057 - Card-pool diff batch 5/49 (ENHANCEMENT, 10 cards)"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (Nemotron)", version: "nemotron-3.5-super-vl-120b-a12b"}
  created_date: "2026-10-25"
  last_modified_date: "2026-10-25"
  last_modified_by_llm: {name: "opencode (Nemotron)", version: "nemotron-3.5-super-vl-120b-a12b"}
  assessor_llm: none
---

# B5-0057 — Card-pool diff batch 5/49 (ENHANCEMENT, 10 cards)

## Summary

Claimed B5-0057 (scope: card-text/b05) and transcribed the PRINTED text of all 10 ENHANCEMENT cards from their scans, filing one record per card under `.agent/CARD-TEXT/<premiere-id>.md`, comparing each against the pool record per `.agent/CARD-TEXT/README.md`. No pool, census, or effect-data file was edited.

## Cards processed (all 10, all CHANGED)

| # | Card id | Printed title | Pool title | Verdict |
|---|---------|---------------|------------|---------|
| 1 | enh_draft | Draft | Draft | CHANGED |
| 2 | enh_energy_mines | Energy Mines | Energy Mines | CHANGED |
| 3 | enh_exploitation | Exploitation | Exploitation | CHANGED |
| 4 | enh_fixed_in_their_ways | Fixed in Their Ways | Fixed in Their Ways | CHANGED |
| 5 | enh_fleet_support_base | Fleet Support Base | Fleet Support Base | CHANGED |
| 6 | enh_forced_commitment | Forced Commitment | Forced Commitment | CHANGED |
| 7 | enh_isolated | Isolated | Isolated | CHANGED |
| 8 | enh_isolationism | Isolationism | Isolationism | CHANGED |
| 9 | enh_judgment_by_success | Judgement by Success | Judgment by Success (id spelling) | CHANGED |
| 10 | enh_latent_telepath | Latent Telepath | Latent Telepath | CHANGED |

## Method

- Vision test: PASS — native image input resolved `fleet_utility_human` scan at `C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Utility Fleet (Human).jpg.gif` (cited `.agent/VISION.md`).
- Each scan resolved via `.agent/tools/find-card-scan.ps1 -CardId <premiere-id>` (per README §1 — never construct paths by hand).
- Each scan read directly at native resolution; rules text box legible at 1x for all 10 cards; no cropping/upscaling needed.
- Each record carries: title, type line, printed numbers, printed traits, rules text (separate from flavour), flavour text, illegible regions (none), pool record quoted verbatim, verdict, field-by-field differences, checked-and-agrees fields, and a proposed corrected record (JSON).
- `.agent/CARD-TEXT/` not edited for other cards; `b5ccg/resources/cards/` not edited (pool rewrite is a separate gated row).

## Notable findings

- All 10 cards are CHANGED: printed rules text differs from the pool paraphrase on every card. The printed text is the specification (A3 principle 3), so these diffs are the deliverable for the rewrite row (B5-0103).
- `enh_fixed_in_their_ways` prints a Vorlon trait (sunburst icon bottom-left); the pool has no `traits` field at all (0 of 446 records). A visible trait is a finding per README §3.
- `enh_judgment_by_success`: card prints "Judgement" (British spelling) while the pool id uses US spelling "judgment". Title spelling recorded as a difference.
- `enh_latent_telepath`: printed card conditionally sets Psi to 3 (Non-Narn, Psi 0, not ambassador) vs pool's unconditional +2 Psi with Psi-conflict participation; printed card also carries an ambassador exclusion the pool lacks.
- No illegible regions on any of the 10 cards.

## Gate verdict

`RUN_TESTS=1 sh compile.sh` on JDK 25 (`javac 25.0.4.1`): **PASS** — 40 passed, 0 failed (of 40 gate classes); 4 tooling probes passed, 0 failed. No Java sources changed; gate result matches the pre-existing baseline (no new failures).

## Provenance / reviewer independence

This report is author-written only (`assessor_llm: none`). No different-family reviewer was available in this unattended session, so this revision is recorded as `unassessed_revision` — not independently assessed. That is an honest label, not a failure (AGENTS.md §1 / STEP 10).

## Files created

- `.agent/CARD-TEXT/enh_draft.md`
- `.agent/CARD-TEXT/enh_energy_mines.md`
- `.agent/CARD-TEXT/enh_exploitation.md`
- `.agent/CARD-TEXT/enh_fixed_in_their_ways.md`
- `.agent/CARD-TEXT/enh_fleet_support_base.md`
- `.agent/CARD-TEXT/enh_forced_commitment.md`
- `.agent/CARD-TEXT/enh_isolated.md`
- `.agent/CARD-TEXT/enh_isolationism.md`
- `.agent/CARD-TEXT/enh_judgment_by_success.md`
- `.agent/CARD-TEXT/enh_latent_telepath.md`
- `.agent/REPORTS/2026-10-25-opencode-unattended-02-B5-0057.md` (this file)

## Final state / ledger outcome

The row could NOT be flipped to DONE. `.agent/tools/flip-ledger.ps1` (B5-0048 scope-overlap guard, lines 142-183) refused the flip: it treats any OTHER live claim holding a core scope (engine/tooling/resources/docs/ai/ui) as a conflict, without checking whether that scope overlaps the caller's own scope. Live claims B5-0026 (docs,tooling) and B5-0123 (engine) hold core scopes, so the guard refused even though my scope `card-text/b05` overlaps none of them. The guard bug is at flip-ledger.ps1 line 155: it checks `$existingScope -in @('engine','tooling','resources','docs','ai','ui')` but never checks `$Scope -contains $existingScope`.

This defect is outside my scope (card-text/b05), so I did not fix it. Per AGENTS.md §1 / STEP 0, it is recorded here as an observation, not fixed.

The flip guard also blocks a BLOCKED flip (it applies before any write regardless of NewStatus), so the row cannot be flipped to either terminal state through this tool. My claim file was deleted and my heartbeat refreshed to idle. The row B5-0057 remains OPEN and unclaimed. All 10 CARD-TEXT record files are written and the gate is green; the only undelivered step is the ledger flip, blocked by the flip-ledger defect.

## Contract results (STEP 9f)

- run-dup-census.ps1: PASS — 0 duplicate task IDs
- lint-ledger.ps1: PASS — 125 rows in table, 7 pipes, ascending IDs
- check-citations.ps1: FAIL — 6 unresolved RB: citations, all pre-existing in docs/DECISIONS.md (lines 2997, 3003, 3061, 3076, 3151, 3166): RB:IV/targeting-conflicts and RB:III/conflict-participation, neither present in docs/RULE_INDEX.md. My report cites no RB: IDs, so these are not from my changes. Pre-existing defect outside my scope (card-text/b05); recorded as observation, not fixed.

No `docs/DECISIONS.md` entry (no rule interpretation; pure observation). No `.agent/PATTERNS/` file (no novel lesson family — standard card-text transcription per existing README procedure).
