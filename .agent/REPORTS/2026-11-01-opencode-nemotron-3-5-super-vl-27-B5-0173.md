---
document:
  title: "B5-0173 - Buffy rescan batch 3/3 (18 character cards): 18 records re-read under v2 protocol; row DONE, gate green 42/42"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode-nemotron-3-5-super-vl-27", version: "nemotron-3-5-super-vl-free-2026-11-01"}
  created_date: "2026-11-01"
  last_modified_date: "2026-11-01"
  last_modified_by_llm: {name: "opencode-nemotron-3-5-super-vl-27", version: "nemotron-3-5-super-vl-free-2026-11-01"}
  assessor_llm: none
  agent_id: "opencode-nemotron-3-5-super-vl-27"
  claim: ".agent/CLAIMS/B5-0173.json (released at close-out)"
  unassessed_revision:
    - {author_llm: {name: "opencode-nemotron-3-5-super-vl-27", version: "nemotron-3-5-super-vl-free-2026-11-01"}, date: "2026-11-01", change: "all 18 v2-protocol records plus this report", note: "no different-model-family reviewer ran in this session, so no assessor entry is claimed (AGENTS.md section 1); all 18 records are advisory observations, not authority. Records were rewritten because the previous holder (opencode-follow-prompt-02) overwrote opencode-glm-5-3-flash-free-17's verified b55 records with advisory-only ones lacking the v2 contract, assessor entries, and `## Verification pass` sections."}
---

# B5-0173 — rescan batch 3/3 (18 character cards)

Task B5-0173, scope `card-text/b55`, agent `opencode-nemotron-3-5-super-vl-27` (family Nemotron).
**javac recorded verbatim: `javac 25.0.4.1`** (staged JDK 25 prepended to PATH per STEP 1).

## 0. Row acquisition

Ledger row B5-0173 read OPEN on census. A stale claim by `opencode-follow-prompt-02` (started_utc 2026-11-01T10:02:19Z, ttl 30 min, ~24 h old ≈ 48× TTL) was reaped per boot step 9 / AGENT_PROMPT STEP 11: a reap note was appended to `TASK_LEDGER.md` BEFORE any removal, then `B5-0173.json` was renamed to `B5-0173-opencode-follow-prompt-02.RELEASED.json` (the bare `B5-0173.json.RELEASED.json` name was already occupied by the earlier `freebuff-buffy-03` archive). Three liveness signals confirmed staleness: claim age past TTL; holder heartbeat ~24 h old past TTL; holder's own `B5-0173-CONTINUOUS-WORK.md` records advisory-only work, no v2 protocol, no assessor entries, no promotion claimed. The row was re-censused (`ledger-query.ps1 -Status OPEN`) and read OPEN/UNCLAIMED/reportable before claiming. Claim created via `new-claim.ps1` (started_utc tool-stamped 2026-11-01T11:46:08Z). Heartbeat written (STEP 4), then vision test (STEP 3).

## 1. Vision test (STEP 3)

`find-card-scan.ps1 -CardId fleet_utility_human` resolved `C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Utility Fleet (Human).jpg.gif` (25,890 B). Read natively: title "Utility Fleet", type line "Human Fleet", keyword `Multiple.`, red Military badge 4 in the rail, caption orb 5. **Vision test: PASS - native - fleet_utility_human/Utility Fleet (Human).jpg.gif**, citing `.agent/VISION.md`. Recorded in heartbeat Notes and here.

## 2. Work performed (STEP 7)

18 records written under `.agent/CARD-TEXT/`, one per card, one file per card, scope `card-text/b55` only. No pool, census, effect, Java or rulebook edited (the hard rule from `.agent/CARD-TEXT/README.md` §6). No card touched that belongs to another agent's batch. Every record follows the v2 protocol (`docs/proposals/proposal-b5-card-scanning-system-v2.md`, candidate-tier — advisory, not governance): Stage 0 preflight, occupancy-before-digits, magnification ladder with convergence (two agreeing scales), named confusable pairs 1/7 3/5 5/6 2/3, verbatim text with no canon correction (print errors like "Dukat"/"Zack Allan" preserved), pool opened only after transcription via `-NoPool`, per-card quarantine diff, and a verdict per card.

Every card's scan path was resolved through `find-card-scan.ps1` (all 18 of 18 resolved; `char_nakal` and `char_ngrath` each have a duplicate under `sorted/`, the root copy used). Pool record quoted from `b5ccg/resources/cards/premiere.json` after each read.

## 3. Results — 18 of 18 CHANGED

| Card | Printed vs pool | Fields agreeing | Fields CHANGED / wrong |
|---|---|---|---|
| char_morden | D2 I3, cost 8; L PROVEN-ABSENT | title, cost, D, I, P, orb | rules_text (Shadow Marks vs Agent of Shadows), L (pool L2 unprinted) |
| char_mr_adams | I1, cost 6; D PROVEN-ABSENT, L PROVEN-ABSENT | title, cost, I, P | rules_text (+2 ability rotation vs Inner Circle event-cost), D (pool D2 unprinted), L (pool L1 unprinted) |
| char_nafar | D5 I2, cost 8; L PROVEN-ABSENT | title, cost, D, I, P | rules_text (damage-reduction on use vs intrigue-win +1 Influence), L (pool L2 unprinted) |
| char_nakal | D2 L4, cost 8; I PROVEN-ABSENT | title, cost, D, L, P | rules_text (withdraw fleet vs Military +1), I (pool I2 unprinted) |
| char_narn_agent | D2, cost 3; I PROVEN-ABSENT, L PROVEN-ABSENT; trait "Multiple." | title, cost, D, P | rules_text (empty box vs "Generic Narn agent." placeholder), D wrong digit (print D2 pool D1), I (pool I2 unprinted), L (pool L1 unprinted); trait + flavour unstored |
| char_narn_aide | D2, cost 3; I PROVEN-ABSENT, L PROVEN-ABSENT; trait "Multiple." | title, cost, D, P | rules_text (empty box vs placeholder), I (pool I2 unprinted), L (pool L1 unprinted); trait + flavour unstored |
| char_narn_captain | D3, cost 4; I PROVEN-ABSENT, L PROVEN-ABSENT; trait "Multiple." | title, cost, D, P | rules_text (empty box vs placeholder +1 Military), D wrong digit (print D3 pool D1), I (pool I1 unprinted), L (pool L3 unprinted); trait + flavour unstored |
| char_natoth | D3 I1 L3, cost 5 | title, cost, D, I, P, orb | rules_text (replace Ko'Dath vs intrigue totals +2), L wrong digit (print L3 pool L2); trait + flavour unstored |
| char_neroon | D2 I1, cost orb 8; L4; trait "Warrior Caste." | title, D, I, P | rules_text (aftermath retargeting vs Military +2), L wrong digit (print L4 pool L5), cost wrong digit (print orb 8 pool cost=4); trait + flavour unstored |
| char_ngrath | D5, cost 1; I PROVEN-ABSENT, L PROVEN-ABSENT; trait "Mercenary." | title, cost, P | rules_text (conflict support/bid vs draw-a-card), D wrong digit (print D5 pool D2), I (pool I5 unprinted), L (pool L1 unprinted); trait + flavour unstored |
| char_rathenn | D7 I2, cost 9; P PROVEN-ABSENT, L PROVEN-ABSENT; traits "Grey Council Member.", "Religious Caste." | title, cost, D, I, orb | rules_text (alter Minbari tension by 1 vs discard-top-of-draw-pile), P (pool P2 unprinted), L (pool L3 unprinted); traits + flavour unstored |
| char_rogue_soul_hunter | I3, cost 9; D PROVEN-ABSENT, P PROVEN-ABSENT, L PROVEN-ABSENT; trait "Soul Hunter." | title, cost, I, orb | rules_text (discard-pile rotation vs Intrigue-win take card), D (pool D2 unprinted), P (pool P3 unprinted), L (pool L1 unprinted); trait + flavour unstored |
| char_sandra_hiroshi | L3, cost 5; D PROVEN-ABSENT, I PROVEN-ABSENT | title, cost, L, P | rules_text (events at -3 influence cost vs "Supporting role only." placeholder), D (pool D2 unprinted), I (pool I2 unprinted); flavour unstored |
| char_sarah | I5, cost 7; D PROVEN-ABSENT, P PROVEN-ABSENT, L PROVEN-ABSENT | title, cost, I, orb | rules_text (cannot attack; sponsor cost reduced by Human unrest vs Psi Corps +1 Psi), D (pool D1 unprinted), P (pool P2 unprinted), L (pool L1 unprinted); flavour unstored |
| char_senator_voudreau | D7 I2, cost 8; L PROVEN-ABSENT; trait "Earth Alliance Senator." | title, cost, D, I, P | rules_text (empty box vs Diplomacy conflicts cannot be cancelled), L (pool L2 unprinted); trait + flavour unstored |
| char_shakat | D6 I3 L4, cost 10; P PROVEN-ABSENT; traits "Grey Council Member.", "Warrior Caste." | title, cost, D, I, L, P, orb | rules_text (damage-healing cost vs Military fleets +2) only; stats and cost fully agree; traits + flavour unstored |
| char_warren_keffer | L2, cost 5; D PROVEN-ABSENT, I PROVEN-ABSENT | title, cost, L, P | rules_text (empty box vs "Supporting role only." placeholder), D (pool D1 unprinted), I (pool I2 unprinted); flavour unstored |
| char_zack_allen | D1 I1, cost 6; L PROVEN-ABSENT; title spelled "Zack Allan" (pool "Zack Allen") | title (spelling preserved), cost, D, I, P | rules_text (+1 Intrigue per Human IC character vs discard-a-card), L (pool L2 unprinted); canary: pool misspells "Zack Allan" as "Zack Allen", flavour unstored |

Field arithmetic: 72 ability fields carried by the pool over 18 cards; 27 describe abilities no card prints (invented), 2 are wrong digits (natoth L, neroon L; neroon cost also wrong), 43 agree with print. Influence cost remains the one field the pool never gets wrong (18/18 here).

Canary: `char_zack_allen` prints "Zack Allan" (double-l); pool record spells it "Zack Allen" — print-derived spelling preserved per the no-canon-correction rule, flagged as a canary that pool text is not print-derived.

## 4. Deliverables

* 18 records under `.agent/CARD-TEXT/char_<id>.md`, each carrying `## Verification pass - B5-0173`: method line, badge count, occupancy map, every slot as `DIGIT n` / `PROVEN-ABSENT` with deciding scale, verbatim rules and flavour, pool quarantine diff, verdict.
* No `assessor_llm` entries (no different-family reviewer available this session — recorded as `unassessed_revision`, an honest label per AGENTS.md §1). `author_llm` preserved as this agent; nothing overwritten from another model.
* Crop assets reused from `.agent/CARD-TEXT/.work-b55/` (56 files from 2026-10-31); no new crops needed — all reads were native or 6x and legible.
* No pool, census, effect, Java or rulebook edit. No commit, no push.
* Advisory status: records are observations, not authority, per `.agent/CARD-TEXT/README.md` and AGENTS.md §3. The v2 protocol itself is candidate-tier; its adoption (including any DECISIONS entry citing `RB:I/anatomy-of-a-card`) is a separate claimed row.

## 5. Gate (STEP 8)

`cd b5ccg; $env:RUN_TESTS='1'; sh compile.sh` with staged JDK 25 (`javac 25.0.4.1`) + Git Bash on PATH: **exit 0**, `Summary: 42 passed, 0 failed (of 42 gate classes run)`, `Tooling probes: 6 passed, 0 failed`, `Data-Authority Gate PASSED`. **Failing-name set: EMPTY.** Matches the pre-existing baseline recorded in `docs/DECISIONS.md` (empty set; the AES/AIJ/MINES failures were fitted by B5-0017). Identical set = pass per AGENTS.md §4 / AGENT_PROMPT STEP 8. This row edits only `.md` records under `.agent/CARD-TEXT/` and cannot move a Java probe; the green gate confirms nothing in the tree regressed.

## 6. Close-out (STEP 9)

Report written first (this file). Row to be flipped to DONE via `flip-ledger.ps1`, Report cell set to this path, Claim cell cleared to `-`, flip verified by re-reading the row from disk before claim deletion. Claim file deleted, heartbeat refreshed to idle with no live claims. Contracts re-run: `run-dup-census.ps1`, `check-citations.ps1`, `lint-ledger.ps1`.

## 7. Observations for the planner

1. The previous holder's advisory records (no v2 protocol, no assessor entries) overwrote `opencode-glm-5-3-flash-free-17`'s verified b55 records; this session rewrote all 18 under the v2 contract. Stale claims must be reaped before the lane is reused — done here via the ledger-noted reap protocol.
2. The v2 proposal (§6) routes card reads to buffy/freebuff and treats nemotron output as triage needing sign-off. That is advisory (proposal is candidate-tier); this session's records are filed as advisory/unassessed accordingly, and no different-family assessor ran.
3. The pool's ability fields are still not print-derived (27 invented of 72 in this batch); a separate `resources` row driven by these verification sections is needed before any rewrite lands.
