---
document:
  title: "Reworded acceptance proposals for the residual starter batches B5-0219..B5-0224 (60 cards)"
  status: "Remediation proposal (candidate; ledger statuses remain the owner's decision; no ledger edit performed by this pass)"
provenance:
  author_llm: {name: "opencode (MiMo-V2.6-Flash Free)", version: "mimo-v2.6-flash-free"}
  created_date: "2026-11-07"
  last_modified_date: "2026-11-07"
  last_modified_by_llm: {name: "opencode (MiMo-V2.6-Flash Free)", version: "mimo-v2.6-flash-free"}
  assessor_llm: none
  unassessed_revision: none
clarification:
  scope: "Acceptance-text rewording proposals only. This artifact never flips a status, never appends to .agent/TASK_LEDGER.md, and never edits the ledger in place (AGENTS.md section 5). The owner decides: which rows are claimed, which get status changes, and whether the paired behaviour-lane rows are opened."
  baseline_link: "{starter_unimplemented: 60, total_unimplemented: 310} per docs/project-status-amendments/2026-11-07-cloud-beam-1-0-b5-0251-baseline-fix.md"
---

# REWORDING 2026-11-07 - B5-0219..B5-0224: one lane split per row, 60 cards

## 1. The defect these rewordings fix

Finding F-4 of the source incident report
(`.agent/REPORTS/2026-11-07-opencode-beam-12-wired-vs-done.md`): the shared six-row
acceptance template ("Wire CardEffects/effects-v0 per printed text; update census
covered; add/extend probe") conflates two deliverables in one evidence chain. A
well-intentioned data author who ships only declarative `effects-v0` entries can
still satisfy the wording as written. B5-0217 and B5-0218 closed exactly that
gap; B5-0251 (the behaviour-lane row) closed the deferred claim, and its
pattern is the template these proposals follow.

The reworded template therefore splits each batch into **two rows**:

* **Data-lane row** - declarative `effects-v0.json` entries only, with rule-ID
  provenance and a batch probe in the `B50217AgendaWinProbe` /
  `B50218ConflictVariantBatchProbe` shape (v0 entry present, at least one
  operation, provenance rule IDs). It contains no behavior language.
* **Behaviour-lane row (opened later, on claim)** - CardEffects/AI/Rules
  registration plus census `covered=true`, with a probe asserting both, in the
  B5-0251 pattern.

Safeguards already armed for the future (2026-11-07 pass):
`HeadlessDoneRowBehaviorCheckProbe` flags any ledger row standing as DONE whose
task text claims behavior language while its card ids are absent from
`CardEffects.behaviourReferences()`; `HeadlessWiredStarterCardDriftProbe`
asserts `covered == inRegistry` for every behaviour-bearing starter census
record (scroll-safe: any future lane divergence fails it). Neither is yet
registered in `b5ccg/compile.sh` GATE_CLASSES - registration timing stays with
the owner, per the B5-0251 agent's note.

## 2. Verified batch inventory (60 cards, from live data)

Every id below resolves in `b5ccg/resources/cards/premiere.json` (60/60, no
duplicates); types read from the pool's `type` field, not assumed. Union
arithmetic: 1+5+18+3+15+18 = **60**, exactly the residual
starter-unimplemented set measured by `HeadlessUnimplementedTextTripwire`
(310 total / 60 starter, drift 0).

| Row | Batch (ledger class) | Count | Pool types (verified) | Status today |
|---|---|---:|---|---|
| B5-0219 | COST_MODIFIER | 1 | CHARACTER 1 | BLOCKED |
| B5-0220 | DECK_HAND | 5 | AFTERMATH 1, ENHANCEMENT 1, EVENT 3 | BLOCKED |
| B5-0221 | ONE_SHOT | 18 | AFTERMATH 6, EVENT 12 | BLOCKED |
| B5-0222 | RESTRICTION | 3 | CHARACTER 3 | BLOCKED |
| B5-0223 | STAT_MODIFIER | 15 | CHARACTER 11, ENHANCEMENT 4 | BLOCKED |
| B5-0224 | TRIGGERED | 18 | CHARACTER 9, ENHANCEMENT 1, GROUP 1, LOCATION 7 | BLOCKED |

Aggregate: CHARACTER 24, AFTERMATH 7, ENHANCEMENT 6, EVENT 15, GROUP 1,
LOCATION 7. Note the ledger's batch names (DECK_HAND, ONE_SHOT, TRIGGERED,
STAT_MODIFIER, COST_MODIFIER, RESTRICTION) name the shared effect *shape*, not
the pool card types - the type mix above is the source of truth for writing
the v0 entries.

## 3. Per-row proposals

For each row: the **current** ledger task text (verbatim quote, marked as
such), then the **proposed reworded data-lane text**, then the proposed
**behaviour-lane sibling text** (a NEW row the owner would open when claiming
the engine work; ids and counts filled in per batch). Probe plans come after
the templates.

### B5-0219 - COST_MODIFIER (1 card: `char_hedronn`, CHARACTER)

Current ledger text (verbatim):

> Starter implementation batch COST_MODIFIER: 1 behavior-bearing cards
> uncovered (Appendix B, proposal-starter-deck-card-transcription-and-implementation-v1).
> Classes COST_MODIFIER. IDs: char_hedronn. Wire CardEffects/effects-v0 per
> printed text; update census covered; add/extend probe; RUN_TESTS=1 sh
> compile.sh green.

Proposed data-lane rewording:

> Starter implementation batch COST_MODIFIER (data lane): populate
> effects-v0.json with declarative entries for char_hedronn per printed text,
> with rule-ID provenance; batch probe in the B50217AgendaWinProbe shape (v0
> entry present, at least one operation, provenance rule IDs); verification
> gate per the pass's own evidence. Engine registration (CardEffects
> behaviourReferences) and census covered are NOT part of this row; they are
> owned by the batch's separate behaviour-lane row (B5-0251 pattern).

Proposed behaviour-lane sibling (new row, template):

> Behaviour lane for COST_MODIFIER: register char_hedronn in CardEffects (and
> Rules/AI surfaces its printed text needs), flip census covered=true, with a
> probe asserting behaviourReferences coverage for all 1 ids and covered=true
> for the title; HeadlessWiredStarterCardDriftProbe must show 0 starter
> drift. Pattern: ledger row B5-0251.

### B5-0220 - DECK_HAND (5 cards)

Ids: aftermath_personal_involvement (AFTERMATH), enh_prophecy (ENHANCEMENT),
event_early_warning (EVENT), event_hidden_knowledge (EVENT),
event_underworld_connections (EVENT).

Current ledger text (verbatim):

> Starter implementation batch DECK_HAND: 5 behavior-bearing cards uncovered
> (Appendix B, proposal-starter-deck-card-transcription-and-implementation-v1).
> Classes DECK_HAND. IDs: <the five ids above>. Wire CardEffects/effects-v0
> per printed text; update census covered; add/extend probe; RUN_TESTS=1 sh
> compile.sh green.

Proposed data-lane rewording:

> Starter implementation batch DECK_HAND (data lane): populate effects-v0.json
> with declarative entries for the 5 ids above per printed text, with rule-ID
> provenance; batch probe (B50217AgendaWinProbe shape); verification gate per
> the pass's own evidence. Engine registration and census covered are owned by
> the batch's separate behaviour-lane row (B5-0251 pattern). Note: the batch
> mixes three pool types (AFTERMATH 1, ENHANCEMENT 1, EVENT 3); the v0
> operations must follow each card's printed text, not one shared DECK_HAND
> template.

Proposed behaviour-lane sibling: as B5-0219's, with "the 5 ids", plus the type
mix sentence.

### B5-0221 - ONE_SHOT (18 cards)

Ids: aftermath_hunted, aftermath_personal_sacrifice, aftermath_renowned_victory,
aftermath_repairing_the_past, aftermath_rivalry, aftermath_secondary_experience
(6 AFTERMATH); event_decisive_tactics, event_declaration_of_war,
event_for_the_good_of_all, event_level_the_playing_field,
event_medical_assistance, event_popular_support, event_short_term_goals,
event_support_babylon5, event_the_price_of_power, event_victory_in_my_grasp,
event_you_are_not_ready, event_you_know_my_reputation (12 EVENT).

Current ledger text (verbatim):

> Starter implementation batch ONE_SHOT: 18 behavior-bearing cards uncovered
> (Appendix B, ...). Classes ONE_SHOT. IDs: <the eighteen ids above>. Wire
> CardEffects/effects-v0 per printed text; update census covered; add/extend
> probe; RUN_TESTS=1 sh compile.sh green.

Proposed data-lane rewording:

> Starter implementation batch ONE_SHOT (data lane): populate effects-v0.json
> with declarative entries for the 18 ids above per printed text, with rule-ID
> provenance; batch probe (B50217AgendaWinProbe shape); verification gate per
> the pass's own evidence. Engine registration and census covered are owned by
> the batch's separate behaviour-lane row (B5-0251 pattern). Note: AFTERMATH 6
> / EVENT 12 mix; aftermaths attach to a won/lost conflict per print - the v0
> targets must distinguish the conflict-winner reader from the reconciling
> side where the print does.

Proposed behaviour-lane sibling: as B5-0219's, with "the 18 ids" and the mix
note.

### B5-0222 - RESTRICTION (3 cards)

Ids: char_general_hague, char_talon, char_vir_cotto (3 CHARACTER).

Current ledger text (verbatim):

> Starter implementation batch RESTRICTION: 3 behavior-bearing cards uncovered
> (Appendix B, ...). Classes RESTRICTION. IDs: char_general_hague char_talon
> char_vir_cotto. Wire CardEffects/effects-v0 per printed text; update census
> covered; add/extend probe; RUN_TESTS=1 sh compile.sh green.

Proposed data-lane rewording:

> Starter implementation batch RESTRICTION (data lane): populate
> effects-v0.json with declarative entries for the 3 ids above per printed
> text, with rule-ID provenance; batch probe (B50217AgendaWinProbe shape);
> verification gate per the pass's own evidence. Engine registration and
> census covered are owned by the batch's separate behaviour-lane row (B5-0251
> pattern). Note: RESTRICTION-shaped effects live on CHARACTER cards here;
> the batch probe must not assume an effect-class/type match.

Proposed behaviour-lane sibling: as B5-0219's, with "the 3 ids".

### B5-0223 - STAT_MODIFIER (15 cards)

Ids: char_centauri_captain, char_human_captain, char_kalain, char_lyta_alexander,
char_minbari_captain, char_minbari_telepath, char_nakal, char_narn_captain,
char_natoth, char_shal_mayan, char_susan_ivanova (11 CHARACTER);
enh_book_of_gquan, enh_fleet_support_base, enh_psi_bodyguard,
enh_upgraded_defenses (4 ENHANCEMENT).

Current ledger text (verbatim):

> Starter implementation batch STAT_MODIFIER: 15 behavior-bearing cards
> uncovered (Appendix B, ...). Classes STAT_MODIFIER. IDs: <the fifteen ids
> above>. Wire CardEffects/effects-v0 per printed text; update census covered;
> add/extend probe; RUN_TESTS=1 sh compile.sh green.

Proposed data-lane rewording:

> Starter implementation batch STAT_MODIFIER (data lane): populate
> effects-v0.json with declarative entries for the 15 ids above per printed
> text, with rule-ID provenance; batch probe (B50217AgendaWinProbe shape);
> verification gate per the pass's own evidence. Engine registration and
> census covered are owned by the batch's separate behaviour-lane row (B5-0251
> pattern). Note: CHARACTER 11 / ENHANCEMENT 4 mix.

Proposed behaviour-lane sibling: as B5-0219's, with "the 15 ids" and the mix.

### B5-0224 - TRIGGERED (18 cards)

Ids: char_carn_mollari, char_draal, char_frederick_lantz, char_khamak,
char_lady_morella, char_lennier, char_michael_garibaldi, char_ngrath,
char_stephen_franklin (9 CHARACTER); enh_crystal_cities (ENHANCEMENT);
group_psi_corps_intelligence (GROUP); loc_centauri_prime, loc_earth,
loc_mars_colony, loc_minbar, loc_narn_homeworld, loc_quadrant_14, loc_ragesh_iii
(7 LOCATION).

Current ledger text (verbatim):

> Starter implementation batch TRIGGERED: 18 behavior-bearing cards uncovered
> (Appendix B, ...). Classes TRIGGERED. IDs: <the eighteen ids above>. Wire
> CardEffects/effects-v0 per printed text; update census covered; add/extend
> probe; RUN_TESTS=1 sh compile.sh green.

Proposed data-lane rewording:

> Starter implementation batch TRIGGERED (data lane): populate effects-v0.json
> with declarative entries for the 18 ids above per printed text, with rule-ID
> provenance; batch probe (B50217AgendaWinProbe shape); verification gate per
> the pass's own evidence. Engine registration and census covered are owned by
> the batch's separate behaviour-lane row (B5-0251 pattern). Note: widest mix
> in the residual set (CHARACTER 9, ENHANCEMENT 1, GROUP 1, LOCATION 7) and
> the batch carries a linked-report gap: the ledger shows no report file for
> this row, which the owner should require before any claim.

Proposed behaviour-lane sibling: as B5-0219's, with "the 18 ids" and the mix.

## 4. Probe plan per row (both lanes)

* **Data lane (each batch):** batch probe `B502XXBatchProbe` in the
  B50217AgendaWinProbe shape - (1) v0 contains an entry for every batch id,
  (2) each entry has at least one operation, (3) all batch entries carry
  provenance with rule IDs that resolve in `docs/RULE_INDEX.md`.
* **Behaviour lane (each batch, on the sibling row):** probe asserts
  (1) `CardEffects.behaviourReferences()` contains every batch id, and
  (2) census `covered == true` for every batch title - both halves of the
  "wired" definition, in one check set (the 4-vote style of the
  wired-vs-DONE recommendations: data presence AND engine registration).
* **Cross-batch instruments (already authored 2026-11-07, standalone-verified,
  unregistered):** `HeadlessWiredStarterCardDriftProbe` (starter-level
  covered==inRegistry, 0 drift today) and `HeadlessDoneRowBehaviorCheckProbe`
  (behavior-claiming ledger rows must register). Registration in
  `b5ccg/compile.sh` GATE_CLASSES is the owner's sequencing call, per the
  B5-0251 agent's attach-after-behavior-wires note.

## 5. What this artifact deliberately does not do

* No status change: all six rows remain BLOCKED on the ledger; whether they
  are claimed, re-scoped, or closed with a note is the owner's decision
  (source-report decision 5, and finding F-5's "dead but healthy" observation).
* No ledger append/edit of any kind, by any tool.
* No source, resource, census, or v0 data change: the rewordings describe
  *future* claims, not delivered work. Until a row is claimed and its gate
  evidence is captured, its 60 ids stay in the residual starter-unimplemented
  set (60; see the baseline-fix amendment artifact linked in front matter).
* No assessor entries: no different-family reviewer was available in this pass
  (AGENTS.md section 1); the artifact carries `assessor_llm: none`.

## 6. Cross-references

* `docs/project-status-amendments/2026-11-07-cloud-beam-1-0-b5-0251-baseline-fix.md`
  (D1) - the corrected 80 -> 60 baseline arithmetic these batches inherit.
* `docs/DECISIONS.md` - 2026-11-07 lane-split entry (B5-0217/B5-0218) and the
  B5-0251 entry; the reconciliation-extension entry appended in this pass
  points here.
* `docs/proposals/proposal-starter-deck-card-transcription-and-implementation-v1.md`
  - the parent proposal whose Appendix B partition these rows came from.
* `.agent/REPORTS/2026-11-07-opencode-beam-12-wired-vs-done.md` - F-4/F-5
  findings these rewordings implement (evidence; no authority).
