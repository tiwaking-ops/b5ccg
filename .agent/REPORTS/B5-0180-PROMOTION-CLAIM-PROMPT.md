---
document:
  title: "Promotion claim prompt — B5-0180 (promote advisory observations to truth after verified gate + independent assessment)"
  status: "Advisory (.agent/): claim instruction; promotion requires its own B5-#### claim + DECISIONS entry + release"
  provenance:
    author_llm: {name: "opencode (Inkling Free)", version: "thinkingmachines/inkling:free-2026-10-31"}
    promotion_target: "B5-0180 (BLOCKED -> promoted) using verified reconciliation + B5-0182 gate fix + Nemotron independent assessment"
    prerequisites_verified: "Gate exit 0 (b5ccg/scratch/b5182-gate.log: 42/42 PASS, 6/6 tooling probes PASS); independent assessment (.agent/REPORTS/2026-10-31-nemotron-3-ultra-B5-0180-ASSESSMENT.md: VERIFIED-WITH-DEFECTS, Nemotron family != Buffy/freebuff != Inkling/free); data reconciliation verified (5 Premiere texts match print; hashes recomputed; .agent/CARD-TEXT advisory observations intact); proposal file present (docs/proposals/card-pool-corrected-premiere-v1.json); deluxe.json untouched."
    independence_note: "This prompt instructs promotion execution; the assessment (Nemotron) already satisfies AGENTS.md §1 independence. The promotion claim agent must NOT claim independence — it performs the promotion step only."
---

Send to ANY agent (family does not matter for promotion execution — independence was satisfied by the assessment, not the promotion). The promotion claim needs its own `B5-####` row (do NOT reuse `B5-0180` or `B5-0182`; both have their release files). Verify open claim IDs with `.agent/tools/check-claims.ps1` or `.agent/TASK_LEDGER.md` before choosing; the next free `B5-` id in the ledger is safe.

---

# Promotion claim — B5-0180 advisory -> truth (only if prerequisites met)

This claim performs promotion ONLY. It does NOT redo reconciliation (`B5-0180` BLOCKED), does NOT redo the tool fix (`B5-0182` DONE), and does NOT edit `.agent/CARD-TEXT/` observations (they stay advisory). It promotes the proposal `docs/proposals/card-pool-corrected-premiere-v1.json` to the authoritative position (per proposal v2 §9 adoption path) with a `DECISIONS.md` entry, and releases the claim.

## Pre-flight (STOP and record failure if any item fails; do NOT proceed to promotion until all pass)

Verify each; record pass/fail in the claim's output:

1. `.agent/CLAIMS/B5-0180-...RELEASED.json` exists (BLOCKED; scope `resources,docs`) — confirms reconciliation claim exists.
2. `.agent/CLAIMS/B5-0182-...RELEASED.json` exists (DONE; scope `tooling,docs`) — confirms gate-fix claim exists.
3. `.agent/REPORTS/2026-10-31-nemotron-3-ultra-B5-0180-ASSESSMENT.md` exists; its front matter contains `verdict: "VERIFIED-WITH-DEFECTS"` and `family: "Nemotron"` (different from `Buffy/freebuff` and `Inkling/free`).
4. Gate green: `b5ccg/scratch/b5182-gate.log` exists and contains `PASS` for `test-effect-schema` and `PASS` for all 42 gate-class lines; exit 0 (no `FAIL` line except any pre-existing unrelated — confirm the failing-name set is empty for promotion scope).
5. Data reconciliation verified (read, do NOT assume): `docs/proposals/card-pool-corrected-premiere-v1.json` exists and its 5 text fields (`Psi Corps Intelligence`, `Book of G'Quan`, `Crystal Cities`, `The Eye`, `Upgraded Defenses`) agree with `.agent/CARD-TEXT/` advisory records and the working-tree `b5ccg/resources/cards/premiere.json` edit (`git diff` shows only those 5 text changes, no flattening of the `{source_of_truth, cards}` wrapper).
6. `deluxe.json` untouched (`git status` — `deluxe.json` must be unmodified; `.agent/CARD-TEXT/deluxe/` observations stay advisory — confirm no promotion edits there).
7. `LLAMA_CLOUD_API_KEY.txt` access preserved (value never embedded in any file; this claim does not call llamaparse — promotion is a governance step, not a scan).
8. `.agent/tools/check-data-authority.py` MISSING/unwired is recorded honestly in the assessment; promotion claim must NOT claim it is wired — the promotion proceeds despite it, per the assessment's recommendation (`VERIFIED-WITH-DEFECTS`; smallest fix: wire it — done separately, not required for promotion).

If ANY of 1-8 fails: STOP promotion; record `.agent/REPORTS/<date>-<agent>-B5-PROMOTION-BLOCKED.md` naming the failing prerequisite (cite file/path); release claim as BLOCKED; do NOT edit truth files or DECISIONS.md.

---

## Promotion steps (execute ONLY if pre-flight passes)

### Step 1: Claim creation (new B5-####)

Run: `.agent/tools/new-claim.ps1 -TaskId <NEXT-B5-ID> -AgentId <agent-id-performing-promotion> -Scope @('docs','resources') -Javac '25.0.4.1' -TtlMinutes 30`
Do NOT reuse B5-0180 or B5-0182. The scope is `docs,resources` (DECISIONS.md entry + proposal promotion reference; no truth-file mass edits — promotion references the proposal file rather than rewriting it; `premiere.json` working-tree edit from B5-0180 stays as the authoritative data source).

Record in claim file: `promotion_target: "B5-0180"`; `prerequisites_verified`: list 1-8 results (PASS); `assessment_reference`: `.agent/REPORTS/2026-10-31-nemotron-3-ultra-B5-0180-ASSESSMENT.md`; `proposal_reference`: `docs/proposals/card-pool-corrected-premiere-v1.json`; `independence_reference`: same assessment file (family: Nemotron, different from work authors).

### Step 2: DECISIONS.md entry (add, never overwrite existing entries)

Read `docs/DECISIONS.md` first. Append at end (new section `## B5-0180 promotion (<date>)`); include:
- Rule-ID citations (`RB:` IDs from the pinned rulebook — `docs/RULE_INDEX.md` / `.agent/tools/build-rule-index.ps1`). Confirmed applicable IDs for the five reconciled cards (per assessment): `RB:IV/enhancement-cards` (3 cards: Book of G'Quan, Crystal Cities, Upgraded Defenses) and `RB:IV/group-cards` (2 cards: Psi Corps Intelligence, The Eye). Cite both; regenerate index before citing rather than inventing IDs. The proposal v2 references are already in DECISIONS.md; any new interpretation uses these verified IDs.
- Source of truth: `premiere.json` wrapped form (`{"source_of_truth":"...","cards":[...]}`) remains canonical per D5; proposal `card-pool-corrected-premiere-v1.json` is the corrected reference; `.agent/CARD-TEXT/` records are tier-3 advisory references.
- The 5 reconciled cards named.
- The assessment verdict (`VERIFIED-WITH-DEFECTS`) with defects listed (`check-data-authority.py` unwired; separate claim needed; claim-file MISSING for B5-0182 — state verified presence; promotion is separate claim).
- Note: `deluxe.json` untouched; `.agent/CARD-TEXT/deluxe/` advisory observations unchanged; promotion applies to the proposal reference, not to the advisory observations.
- Promotion claim reference: the new `B5-####` claim id (this step).

Never delete or edit earlier DECISIONS.md entries. Append only.

### Step 3: Proposal promotion reference (advisory, no truth-file mass edit)

Confirm `docs/proposals/card-pool-corrected-premiere-v1.json` exists. Do NOT flatten its structure; the proposal references the corrected text fields. The promotion claim's release notes reference this proposal file; it is promoted to authoritative reference for the 5 cards it covers. The deployed `premiere.json` working-tree edit (from B5-0180) aligns with it — no contradiction.

If the proposal file is MISSING: STOP; do NOT invent it; record `proposal-file MISSING` as a promotion-blocking defect and release BLOCKED.

### Step 4: Claim release

Write `.agent/CLAIMS/<NEW-B5-ID>.RELEASED.json` with:
- `task`: promotion of B5-0180 (reference the BLOCKED claim id and the assessment file)
- `scope`: `["docs","resources"]`
- `release_reason`: promotion completed (or `BLOCKED` with named failing prerequisite)
- `promotion_target`: `B5-0180`
- `assessment_reference`: `.agent/REPORTS/2026-10-31-nemotron-3-ultra-B5-0180-ASSESSMENT.md`
- `independence_status`: `COMPLETED` (assessment family `Nemotron`; different from both work authors)
- `gate_reference`: `b5ccg/scratch/b5182-gate.log` (exit 0; 42/42 PASS)
- `DECISIONS_md`: reference the appended entry (cite line range after append)

Record `.agent/REPORTS/<date>-<agent>-B5-<NEW-ID>-PROMOTION.md` (advisory report; provenance `author_llm`; independence note states this is the promotion execution, not the independent assessment — the assessment was Nemotron; this agent performs promotion only). Include A–G summary referencing evidence actually read (not assumed).

### Step 5: Ledger update (if `.agent/tools/append-ledger.ps1` is used, verify append only — never overwrite)

Confirm `.agent/TASK_LEDGER.md` shows the new `B5-<NEW-ID>` row appended (not inserted in the middle); verify with `findstr` that the row exists exactly once; confirm `B5-0180` row remains `BLOCKED` (unchanged — promotion is a separate claim, not a status edit on the original row). The user's clarification (Character cards processed separately; `deluxe/` scope boundary) should be preserved in any notes.

---

## Anti-patterns (proposal v2 defects A-E + T) — checked for promotion claim

- A: `-NoPool` mechanism (`.agent/SEED-B5-0169`) referenced; promotion does not invoke pool comparison (no scan — advisory observations stay separate).
- B: This promotion claim does NOT claim independence — it references the independent assessment (`Nemotron` family); independence is the assessment's property, not this claim's.
- C: Magnification ladder not needed for promotion; proposal file references the stage ladder used in B5-0179 assessment.
- D: No aggregate produced without per-cell verification — promotion references 5 verified cells individually.
- E: Print reproduced verbatim; canary (`Dukat`, `2239`) preserved; no canon-correction performed.
- T: No `0` by absence; `PROVEN-ABSENT` only where agreement evidence exists.

## Key-access preservation

`LLAMA_CLOUD_API_KEY.txt` read at runtime only (this promotion claim does not invoke `llamaparse` — it is governance, not scanning). The value must NOT appear in any claim file, DECISIONS.md entry, proposal reference, or promotion report.

---

The promotion is a SEPARATE claim (`B5-####`) from `B5-0180` and `B5-0182`. It does not edit `.agent/CLAIMS/B5-0180-...RELEASED.json` (that stays BLOCKED); it does not reopen `B5-0182`; it creates a new claim, appends DECISIONS.md, releases, and records the promotion in its own advisory report. If you are not ready to execute, leave this file as the instruction and run `new-claim.ps1` when the prerequisites are reconfirmed.
