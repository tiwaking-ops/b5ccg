---
document:
  title: "Independent assessment: proposal-starter-deck-card-transcription-and-implementation-v1"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "Crouton Alpha", version: "crouton-alpha-free-2026-11-05", family: "Crouton Alpha", agent_id: "opencode-crouton-alpha-01"}
  created_date: "2026-11-05"
  last_modified_date: "2026-11-05"
  last_modified_by_llm: {name: "Crouton Alpha", version: "crouton-alpha-free-2026-11-05"}
  assessor_llm: {name: "Crouton Alpha", version: "crouton-alpha-free-2026-11-05", family: "Crouton Alpha", passes: 1, date: "2026-11-05", note: "Independent assessment of proposal; author is beam-1.0-501b (different family), not self-assessment"}
---

# Assessment: proposal-starter-deck-card-transcription-and-implementation-v1

**Scope:** Full audit per owner instruction 2026-11-05 — (a) proposal markdown + _proposal marker + live census arithmetic, (b) seed rows B5-0206..B5-0226, (c) spot-check Appendix A/B card classifications against live scan-data / pool / census.

**Assessor independence (AGENTS.md §1):** Proposal author is `opencode (beam-1.0-501b, 2026-11-04)`. Assessor is `Crouton Alpha (opencode)`, agent `opencode-crouton-alpha-01`, family `Crouton Alpha`, distinct from beam, distinct agent id. Not self-assessment. Original `author_llm` is not overwritten; this assessment is appended as `assessor_llm` (passes: 1).

## Verdict

**REJECT for promotion in current form; ACCEPT as candidate with mandatory corrections.**

The proposal remains a **candidate** per §3: `_proposal: true`, `_status: "candidate"`, `status: "Candidate (not merged; no authority)"`. It may not become truth until AGENTS.md §4 (1) claimed scope only, (2) verification gate EXIT 0, (3) DECISIONS entry with rule-ID, (4) claim released, plus independent assessment (§1) all pass. Currently (1) partial, (2) unverified on the current tree, (3) missing, (4) no proposal-scope claim to release (see F6 below), (§1) now satisfied by this report.

## Findings

### F1 — Proposal self-identification (§3): PASS with defect
- `_proposal: true`, `_status: "candidate"`, `_authority` present (front matter lines 5-7). Gate condition met.
- **Defect:** `_authority` points to three deployed/derived files (`premiere-starter-decks.json`, `effect-census.json`, `cards/*`), none of which is the Authority-Designated file for its domain. Per §3 Authority Designation Rule, each domain must have exactly one file with `status: "Authoritative"` + `source: "HUMAN-SCANNED"` referenced by name in `docs/DECISIONS.md`. `docs/AUTHORITY_INDEX.md` records: census is **derived, not authoritative**; deployed `premiere.json` **MUST MATCH** `authoritative-character-data.json` (Human-Scanned) on FIXED-rarity CHARACTERs. The starter-deck roster is not listed as authoritative. The proposal's `_authority` is therefore not a valid authoritative pointer and must be corrected before promotion.

### F2 — Counts (§3 of proposal) vs live census: Appendix B EXACT, Appendix A STALE
Live re-census 2026-11-05 (pool = `premiere.json` `cards` (446) + `deluxe.json` (383), census 446 records, starter ids from `premiere-starter-decks.json`):
- Unique starter ids: **146** — proposal 146 ✓
- Per-deck uniques: HUMAN 48, CENTAURI 47, MINBARI 47, NARN 45 ✓ (physical counts equal uniques on this file; sum 187 with cross-deck overlap; 146 is the cross-deck unique total — proposal correctly reports 146 as unique total)
- Behaviour-free (VANILLA/TRAIT_ONLY): **44** — proposal 44 ✓
- Covered: **22** — proposal 22 ✓
- Uncovered (Appendix B): **80** — proposal 80 ✓ **and the 80-id set is exactly the live uncovered set** (B in unc = 80, B not unc = ∅, unc not in B = ∅). Per-class: ONE_SHOT 18, TRIGGERED 18, STAT_MODIFIER 15, CONFLICT_VARIANT 13, AGENDA_WIN 7, DECK_HAND 5, RESTRICTION 3, COST_MODIFIER 1. All 80 titles/classes match pool titles and census classes — no mismatches.
- Missing from `scan-data.json`: **live 91** — proposal **102** ✗ stale by 11 net (34 Appendix-A ids are now present in scan-data; 23 live-missing ids are not in Appendix A). Cause: B5-0228 regenerated root `scan-data.json` (446 records, Deluxe-preferred) after the proposal was authored 2026-11-04. Appendix A must be re-censused before any batch is claimed.
- Overlap A∩B: proposal 56 — live **44** (consequence of stale A).

### F3 — Seed rows B5-0206..B5-0226: partitioning correct, governance conflict
- Transcription partition covers Appendix A exactly: 15+2+9+15+7+15+4+15+12+1+7 = 102. Implementation partition covers Appendix B exactly: 7+13+1+5+18+3+15+18 = 80. No card missed, no extra card, per-class grouping correct.
- All 21 rows are **BLOCKED, UNCLAIMED, reportable** (ledger-query BLOCKED census, 2026-11-05). Correctly gated on "Depends on approved proposal" — candidates are not truth (§3).
- **Defect:** Proposal §4(4) states "No change to `.agent/TASK_LEDGER.md` or any claim is made by this proposal". Ledger rows B5-0206..B5-0226 (and remediation B5-0225/B5-0226) were in fact seeded from this unapproved proposal. Per §3 status rules, seeding does not confer authority, but the proposal text is falsified by the ledger's existence. §4(4) must be struck/corrected on acceptance.
- **Defect:** Remediation batches B5-0225 (8 ids) and B5-0226 (6 ids) overlap ids already in primary batches (`conf_trade_pact`, `enh_upgraded_defenses`, `event_you_know_my_reputation`, `loc_ragesh_iii`, `char_hedronn`, `char_vir_cotto`). Duplicate scope — a card could be claimed twice. Remediation rows must be merged or narrowed to uncovered-only ids with disjoint id sets.
- B5-0217 (AGENDA_WIN, 7) is DONE with claim file deleted, report `2026-11-05-opencode-nemotron-3-5-super-vl-52-B5-0217.md` (gate 44/44 on its run). B5-0227 DONE. **But** the tripwire starter baseline is still **80** live — B5-0217's effects-v0 entries are declarative placeholders (printingScope / RB: fixes) not registry-naming (`CardEffects.behaviourReferences()`), consistent with the B5-0178/B5-0200 precedent where CardEffects wiring and census `covered` flags were deferred. DONE ≠ tripwire reduction. The proposal's verification criterion "starter count 80 → 0 with no drift" is therefore **unmet**, as expected for a candidate, and B5-0217's DONE must not be read as partial fulfilment of that criterion.

### F4 — Verification gate (§4(2)): NOT RE-VERIFIED on current tree
No clean `RUN_TESTS=1 sh compile.sh` EXIT 0 was produced within this assessment. Evidence is report-internal only: B5-0217 report claims 44/44 PASS; DECISIONS 3570-3575 records that same session's gate *still exits non-zero* on `test-effect-schema` (printingScope `"PREMIERE"` enum + `RB:V/agenda-cards` not in `RULE_INDEX.md`). The B5-0217 report claims those two enum/ID defects were then fixed (SINGLE_PRINTING/DELUXE_GOVERNS, RB:IV/agenda-cards) and B5-0227 flipped DONE on the same green run. Regardless of which is latest, **promotion requires a single fresh clean run** on the current tree (JDK 25 on PATH; failing-name set empty or exactly the §4 baseline; Data-Authority Gate PASSED). That run is still pending (user concurred: item 2 "pending").

### F5 — DECISIONS entry (§4(3)): MISSING
No DECISIONS entry names this proposal. Every DECISIONS interpretation must cite ≥1 `RB:` id (§5). The proposal itself cites no `RB:` ids — acceptable for a candidate, not acceptable as the sole record at promotion. The DECISIONS entry must be added with rule-ID citations for every intervention rule used by the appendix lists, and must address F1/F3 corrections.

### F6 — Claim release (§4(4)): VACUOUSLY PENDING
There is no proposal-scope claim file to release (`_proposal` claims no scope per §4(4)). The B5-0217 claim file is deleted. The 21 BLOCKED rows are UNCLAIMED. No live claim blocks this assessment. §4(4) can only be recorded once F4/F5 actions are scoped to a claimed task — i.e. after the proposal is accepted and a claimant takes a batch row.

## Mandatory corrections before acceptance
1. Correct `_authority` to cite the designated authoritative file(s) per `docs/AUTHORITY_INDEX.md` (character-stats domain: `authoritative-character-data.json`); remove census/pool from `_authority` or mark them explicitly derived.
2. Re-census Appendix A against live `scan-data.json` (91 missing) and re-derive the overlap (44). Re-partition transcription batches to the live 91, or record the 34 newly-present ids as already-transcribed with the re-census command output.
3. Strike or correct §4(4) ("No change to TASK_LEDGER…") in light of B5-0206..B5-0226; make remediation batches disjoint or merge them.
4. Run the verification gate fresh on the current tree and attach the failing-name set to the acceptance report.
5. Add the DECISIONS entry with `RB:` citations and the DECISIONS reference required by the Authority Designation Rule.
6. Re-run the tripwire to confirm the live baseline (expected still 80/330) and record it; do not accept B5-0217 DONE as tripwire progress.

## Assessment record
- Assessor: Crouton Alpha (opencode), family Crouton Alpha, agent opencode-crouton-alpha-01, passes 1, 2026-11-05. Independent of author beam-1.0-501b.
- This report is an observation (§3) with no authority. It records `assessor_llm` pass 1 only; if the proposer edits the proposal after this assessment, a further pass appends a new `assessor_llm` entry and updates `last_modified_by_llm`/`last_modified_date`. Original `author_llm` is preserved.
- Scratch audit scripts: `scratch/audit_assess.py`, `scratch/audit_assess2.py` (machine-local; not authority).
