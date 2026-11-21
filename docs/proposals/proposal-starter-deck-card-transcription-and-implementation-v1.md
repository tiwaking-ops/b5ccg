---
document:
  title: "Proposal: Starter-deck card transcription and implementation batch (approved)"
  status: "Approved by owner (2026-11-07); not yet promoted"
_proposal: true
_status: "approved"
_authority: "authoritative-premiere-card-data.json"
_authority_note: "Premiere pool SoT (text and stats) is authoritative-premiere-card-data.json, designated by owner decision on 2026-11-13 (B5-0262), superseding authoritative-character-data.json (scan provenance retained there as evidence) and the B5-0232 'no designated authority' position on card text. The effect census is derived and the card pool is a deployed projection; neither is authoritative over content. This proposal's authority reference was repointed 2026-11-13."
owner_approval:
  approved_by: "Tiwa Pene (owner)"
  approved_date: "2026-11-07"
  note: "Owner approved this proposal on 2026-11-07, un-gating B5-0209 ('Depends on approved proposal') and the starter-deck pool rewrite. Approval does not promote it: the verification gate, a DECISIONS entry that agrees with the partition, and claim release are still required before it becomes truth (AGENTS.md §4)."
provenance:
  author_llm: {name: "opencode", version: "beam-1.0-501b (2026-11-04)"}
  created_date: "2026-11-04"
  last_modified_date: "2026-11-07"
  last_modified_by_llm: {name: "opencode (DeepSeek V4 Flash Free)", version: "deepseek-v4-flash-free", family: "DeepSeek"}
  assessor_llm:
    - {name: "Crouton Alpha", version: "crouton-alpha-free-2026-11-05", family: "Crouton Alpha", agent_id: "opencode-crouton-alpha-01", passes: 1, date: "2026-11-05", note: "Independent full audit (proposal + seed rows + spot-checks). Appendix B exact (80), Appendix A stale (102 vs live 91 after B5-0228). REJECT for promotion; ACCEPT as candidate with 6 mandatory corrections. See .agent/REPORTS/2026-11-05-opencode-crouton-alpha-01-assessment-starter-deck-proposal-v1.md"}
    - {name: "opencode (DeepSeek V4.1 Flash Free)", version: "deepseek-v4.1-flash-free", family: "DeepSeek", agent_id: "opencode-deepseek-v4-1-flash-04", passes: 1, date: "2026-11-06", note: "Assessment pass 2, family DeepSeek (distinct from beam, Crouton Alpha and Nemotron). Verified _authority, Appendix A 91, Appendix B 80, overlap 44, remediation disjointness, tripwire 80/330; FAILED section 4(4) (21 rows not 23, B5-0217 DONE) and 7 of 8 RB citations absent from RULE_INDEX. Findings repaired under B5-0232 on 2026-11-06. See .agent/REPORTS/2026-11-06-opencode-deepseek-v4-1-flash-04-assessment-starter-deck-proposal-v2.md"}
  editorial_passes:
    - {name: "Nemotron 3 Ultra", version: "nemotron-3-ultra-2026-11-05", family: "Nemotron", agent_id: "opencode-nemotron-3-ultra-01", date: "2026-11-05", note: "Editorial repair pass, NOT an assessment: corrected _authority, regenerated Appendix A to the live 91, updated counts and overlap, rewrote section 4(4), drafted remediation batches, added the DECISIONS entry. Moved here from assessor_llm on 2026-11-06 (B5-0232) so that assessor_llm lists only independent reviews."}
    - {name: "opencode (DeepSeek V4 Flash Free)", version: "deepseek-v4-flash-free", family: "DeepSeek", agent_id: "opencode-deepseek-v4-flash-free-02", date: "2026-11-07", note: "Editorial/record pass, NOT an assessment: recorded the owner approval (status/_status -> approved, owner_approval block added, last_modified updated). No assessor_llm entry is claimed for this pass."}
---

# Proposal: starter-deck card transcription and implementation batch

## 1. Motivation

Recent playtests report that the live game loop, win/loss conditions, and a
single human player versus three computer players can already reach game
completion once action points are raised to an arbitrarily large value, with
only minor bugs. The remaining practical blocker to the **Playable Slice**
milestone is card coverage: starter decks still contain behaviour-bearing
cards whose printed text has no implementation behind it. This proposal scopes
the next task seeds to **starter-deck cards only**, so implementation and
transcription work directly reduce the unimplemented-starter baseline to zero.

Current unimplemented-text tripwire baseline (starter decks): **80** behaviour-bearing
titles. Implementing the list in Appendix B removes that baseline if each card gains
an engine registry reference and a matching census `covered: true` flag, with no drift.

## 2. Definitions used (candidate data conventions)

- **Starter roster**: unique card ids in `b5ccg/resources/decks/premiere-starter-decks.json`.
  Four starter decks: HUMAN 48 cards, CENTAURI 47, MINBARI 47, NARN 45, totalling **146 unique ids**.
- **Scanned**: a card id present in `scan-data.json` (printed-text record).
- **Behaviour-bearing**: census class not `VANILLA` and not `TRAIT_ONLY`. These classes
  have nothing to implement and are not counted.
- **Logic added**: census `covered: true` AND the card is named by `CardEffects.behaviourReferences()`.
  Census `covered` alone is used here as the proxy for “logic added”; final promotion
  must also verify the registry contains the card.
- **Transcription needed**: starter card absent from `scan-data.json`. This does not imply the
  card has no text in `b5ccg/resources/cards/` or `.agent/CARD-TEXT/`; it means no scan-data
  record is available for authority reconciliation.

## 3. Counts

| Metric | Count |
|---|---:|
| Unique starter-deck cards | 146 |
| Behaviour-free (`VANILLA` + `TRAIT_ONLY`) | 44 |
| Behaviour-bearing, already covered | 22 |
| Behaviour-bearing, currently uncovered (Appendix B) | 80 |
| Missing from `scan-data.json` (Appendix A) | 35 |
| Behaviour-free not applicable | 0 |

Overlap: 44 cards appear in both Appendix A and Appendix B (live re-census 2026-11-05); sequence transcription before
implementation for those where printed text authority is still needed.

> **Note:** Counts updated 2026-11-05 after B5-0228 regenerated `scan-data.json` (446 records, Deluxe-preferred). Previous Appendix A (102) was stale: 34 IDs now present in scan-data, 23 live-missing IDs absent from old Appendix A. Overlap corrected from 56 → 44.

> **Note (2026-11-06):** the seed rows were re-partitioned to this 91 (see §4.1). The ledger previously
> encoded the stale 102, so its transcription ids shared 56 with Appendix B; after re-partition the two
> sets share exactly the 44 above, and the 23 `char_*` ids that the old appendix never listed now have rows.

## 4. Proposed task seeding

1. **Starter transcription batch (candidate)**: create one task row per 10-15 cards from
   Appendix A. For each card, reconcile `scan-data.json` with pool text / `.agent/CARD-TEXT/`
   and, where the pool is empty or differs, add or correct the `text` field via the normal
   card-pool proposal process (no edits to authoritative data without a separate claim).
2. **Starter implementation batch (candidate)**: create one task row per ~10 cards from
   Appendix B, grouped by census class. For each card:
   - wire dispatch/data in `CardEffects` and/or `effects-v0.json` per printed text,
   - extend or add a batch probe,
   - set census `covered: true` only when the registry names the card,
   - keep `RUN_TESTS=1 sh compile.sh` (JDK 25) green.
3. **Verification gate**: `HeadlessUnimplementedTextTripwire` starter count must move from 80 to 0
   with no drift findings; full gate remains green on the recorded baseline exception set.
4. **Correction (2026-11-05, corrected again 2026-11-06):** This proposal seeded **21** task rows
   (`B5-0206..B5-0226`) in `.agent/TASK_LEDGER.md`. None is claimed. Twenty are `BLOCKED`;
   **`B5-0217` (AGENDA_WIN) is `DONE`** on declarative `effects-v0` placeholders that name no card in
   `CardEffects.behaviourReferences()`, so the starter tripwire baseline is unchanged at **80**. The
   transcription rows `B5-0206..B5-0216` carry a `Depends on approved proposal` note in their task text;
   the implementation rows `B5-0218..B5-0224` do not. `B5-0225`/`B5-0226` are remediation rows merged
   into the primary batches and hold no unique scope. Candidates are not truth (§3). Promotion follows
   AGENTS.md §4 after independent assessment.

### 4.1 Batch partition (live 91, re-partitioned 2026-11-06)

Each row below is the exact id set of one `BLOCKED` row in `.agent/TASK_LEDGER.md`. The union is
the live 91; no id appears in two rows; 44 of these ids also appear in Appendix B, and transcription
precedes implementation for those. `B5-0215` and `B5-0216` are retired with no unique scope.

| Row | Families | Count | Card ids |
|---|---|---:|---|
| B5-0206 | aftermath (part 1) | 10 | `aftermath_approval_of_the_grey` `aftermath_exploit_opportunities` `aftermath_hidden_agent` `aftermath_hunted` `aftermath_lamentations` `aftermath_personal_involvement` `aftermath_personal_sacrifice` `aftermath_refugees` `aftermath_renowned_victory` `aftermath_repairing_the_past` |
| B5-0207 | aftermath (part 2) + loc | 8 | `aftermath_retribution` `aftermath_rise_to_power` `aftermath_rivalry` `aftermath_secondary_experience` `aftermath_united_front` `aftermath_war_hero` `loc_quadrant_14` `loc_ragesh_iii` |
| B5-0208 | agenda + enh | 8 | `agenda_finish_the_war` `agenda_knowledge_is_power` `agenda_peace_in_our_time` `agenda_servants_of_order` `enh_energy_mines` `enh_fleet_support_base` `enh_prophecy` `enh_psi_bodyguard` |
| B5-0209 | conf | 9 | `conf_affirmation_of_power` `conf_border_raid` `conf_gunboat_diplomacy` `conf_sabotage` `conf_sleeper_personality` `conf_stop_hostilities` `conf_telepathic_scan` `conf_test_their_mettle` `conf_trade_pact` |
| B5-0210 | char (part 1, scan verification) | 0 | retired: all 12 char scan-data records added under B5-0210 |
| B5-0211 | char (part 2, scan verification) | 0 | retired: all 11 char scan-data records added under B5-0211 |
| B5-0212 | event | 0 | retired: all 14 event scan-data records added under B5-0212 |
| B5-0213 | fleet (part 1) | 0 | retired: all 10 fleet scan-data records added under B5-0213 |
| B5-0214 | fleet (part 2) | 0 | retired: all 9 fleet scan-data records added under B5-0214 |
| B5-0215 | group | 0 | retired: no group-family starter card is missing |
| B5-0216 | loc | 0 | retired: the 2 live-missing loc cards moved to B5-0207 |


## 5. Scope and authority

- Candidate only. No runtime, card-data, rulebook, or deployed resource changes are proposed here.
- This list is generated from current tree data and may need re-census after each batch.
- Promotion authority: same as other proposals (verification gate, DECISIONS entry, claim release, different-family assessment).

## 6. Remediation corrections (2026-11-05)

Per assessment F3, the original remediation batches B5-0225 (transcription) and B5-0226 (implementation)
contained duplicate IDs already covered by primary batches. After the 2026-11-06 re-partition:

| Duplicate ID | Primary batch | Remediation batch |
|---|---|---|
| `conf_trade_pact` | B5-0209 (conf transcription), B5-0218 (CONFLICT_VARIANT impl) | B5-0225, B5-0226 |
| `event_you_know_my_reputation` | B5-0212 (event transcription), B5-0221 (ONE_SHOT impl) | B5-0225, B5-0226 |
| `loc_ragesh_iii` | B5-0207 (loc transcription), B5-0224 (TRIGGERED impl) | B5-0225, B5-0226 |
| `enh_upgraded_defenses` | B5-0223 (STAT_MODIFIER impl) | B5-0226 |
| `char_hedronn` | B5-0219 (COST_MODIFIER impl) | B5-0226 |
| `char_vir_cotto` | B5-0222 (RESTRICTION impl) | B5-0226 |
| `aftermath_war_hero` | B5-0207 (aftermath transcription) | B5-0225 |
| `agenda_servants_of_order` | B5-0208 (agenda transcription) | B5-0225 |
| `fleet_first_battle_narn` | B5-0213 (fleet transcription) | B5-0225 |
| `fleet_second_battle_narn` | B5-0214 (fleet transcription) | B5-0225 |

`enh_upgraded_defenses` left the transcription set when `scan-data.json` gained its record; only its
implementation duplicate remains.

**Correction (applied 2026-11-06):** the remediation rows are merged into the primary batches and carry
no unique scope — `B5-0225` retains 7 transcription ids, `B5-0226` 6 implementation ids. Both stay
`BLOCKED` as audit rows rather than being deleted.

## 7. DECISIONS entry

A `docs/DECISIONS.md` entry exists: **2026-11-05 — Starter-deck transcription & implementation proposal
corrections (B5-0206..B5-0226)**, rewritten 2026-11-06 under B5-0232. It cites only rule-IDs that
resolve in `docs/RULE_INDEX.md`; the census-to-rulebook mapping is recorded in
`docs/CENSUS_TO_RULE_MAP.md`, and each implementation batch must cite the specific paragraph its own
cards interpret when that batch promotes.

**Owner-approved 2026-11-07** (see the `owner_approval` block in the front matter). Approval un-gates
B5-0209 ("Depends on approved proposal") and the starter-deck pool rewrite; it does not promote this
proposal.

Before promotion the entry must still agree with the partition in §4.1 and with the `_authority`
position recorded in the front matter.


## Appendix A - starter cards missing from `scan-data.json` (35)

### A.aftermath

| Card id |
|---|
| `aftermath_approval_of_the_grey` |
| `aftermath_exploit_opportunities` |
| `aftermath_hidden_agent` |
| `aftermath_hunted` |
| `aftermath_lamentations` |
| `aftermath_personal_involvement` |
| `aftermath_personal_sacrifice` |
| `aftermath_refugees` |
| `aftermath_renowned_victory` |
| `aftermath_repairing_the_past` |
| `aftermath_retribution` |
| `aftermath_rise_to_power` |
| `aftermath_rivalry` |
| `aftermath_secondary_experience` |
| `aftermath_united_front` |
| `aftermath_war_hero` |

### A.agenda

| Card id |
|---|
| `agenda_finish_the_war` |
| `agenda_knowledge_is_power` |
| `agenda_peace_in_our_time` |
| `agenda_servants_of_order` |

### A.char

| Card id |
|---|

### A.conf

| Card id |
|---|
| `conf_affirmation_of_power` |
| `conf_border_raid` |
| `conf_gunboat_diplomacy` |
| `conf_sabotage` |
| `conf_sleeper_personality` |
| `conf_stop_hostilities` |
| `conf_telepathic_scan` |
| `conf_test_their_mettle` |
| `conf_trade_pact` |

### A.enh

| Card id |
|---|
| `enh_energy_mines` |
| `enh_fleet_support_base` |
| `enh_prophecy` |
| `enh_psi_bodyguard` |

### A.event

| Card id |
|---|

### A.fleet

| Card id |
|---|

### A.loc

| Card id |
|---|
| `loc_quadrant_14` |
| `loc_ragesh_iii` |

## Appendix B - starter behaviour-bearing cards currently uncovered (0)

### B.aftermath

|---|---|---|

### B.agenda

|---|---|---|

### B.char

|---|---|---|

### B.conf

|---|---|---|

### B.enh

|---|---|---|

### B.event

|---|---|---|

### B.group

|---|---|---|

### B.loc

|---|---|---|

---
End of proposal.
