---
document:
  title: "Independent assessment prompt — send to a DIFFERENT model family"
  status: "Advisory (.agent/): assessment instruction; promotion gate for B5-0180"
  provenance:
    author_llm: {name: "opencode (Inkling Free)", version: "thinkingmachines/inkling:free-2026-10-31"}
    assessment_target: "B5-0180 promotion eligibility (BLOCKED -> promoted only after this)"
    independence_requirement: "AGENTS.md §1: assessing agent MUST be a different model family from both (a) B5-0180 reconciliation author (Buffy/freebuff family, agent freebuff-buffy-20261031-b5180-01) and (b) B5-0182 tool-fix author (same Buffy/freebuff family, agent freebuff-buffy-20261031-b5182-01). A different agent id within the same family is NOT independence."
---

Send the block below to an LLM from a DIFFERENT family. The 83 free LLMs across 35 families (measured 2026-10-21, AGENTS.md §1) include families such as Claude, GPT, Gemini, Gemma, Llama, Qwen, GLM, Kimi, DeepSeek, Mistral, Grok, Nemotron, Step, MiniMax, Mimo, etc. — any one different from Buffy/freebuff and from Inkling/free satisfies independence.

---

# Independent assessment — promotion eligibility of B5-0180

This is NOT a redo of the work. The work is performed: B5-0180 (BLOCKED, data reconciliation — 5 card texts + hashes reconciled to print) and B5-0182 (DONE, .agent/tools/test-effect-schema.ps1 conditional-unwrap fix). The gate is green (b5ccg/scratch/b5182-gate.log: 42/42 PASS, exit 0, test-effect-schema 1498ms PASS). You are being asked only to INDEPENDENTLY VERIFY the promotion prerequisites and provide the assessor_llm entry AGENTS.md §1 and proposal v2 §8 require before promotion can occur.

## Read first (evidence-order, proposal v2 §7)

1. .agent/CLAIMS/B5-0180-...RELEASED.json (BLOCKED; scope resources,docs)
2. .agent/CLAIMS/B5-0182-...RELEASED.json (verify claim release; if MISSING, record that gap; do NOT fabricate it)
3. .agent/REPORTS/2026-10-31-freebuff-buffy-...B5-0180.md (reconciliation: 5 cards: Psi Corps Intelligence, Book of G'Quan, Crystal Cities, The Eye, Upgraded Defenses)
4. .agent/REPORTS/2026-10-31-freebuff-buffy-...B5-0182.md (tool fix: conditional unwrap; red-then-green verified in sandbox mirror at <tmp>)
5. .agent/SEED-B5-DELUXE-LLAMAPARSE-SCAN.md (scope clarification: zero de_char_* in deluxe/; Character cards processed separately)
6. .agent/SEED-B5-0174-v2-assessment.md (assessment format A-G)
7. docs/proposals/proposal-b5-card-scanning-system-v2.md (§4 contract; §5 stage ladder; §6 canary; §7 -NoPool; §8 references; §9 adoption path)
8. docs/proposals/card-pool-corrected-premiere-v1.json (promotion proposal — verify it exists; compare its 5 text values to premiere.json working-tree edit)
9. docs/AUTHORITY_INDEX.md (Deluxe source: .agent/CARD-TEXT/ tier-3, no automated checker; authoritative-character-data.json covers Premiere only; deluxe.json is deployed truth for Deluxe but this row does NOT edit it — confirm untouched)
10. docs/DECISIONS.md (D5 Deluxe-governs; B5-0039 gate basis; de_ id prefix)
11. AGENTS.md (§1 independence by family; §3 proposal markers; §4 promotion prerequisites; §5 shared-files protocol)

Only after 1-11: open .agent/tools/test-effect-schema.ps1, read the conditional-unwrap section (§4 fix); confirm the 3 assertions (cards.Count -gt 0; distinct-id union > 400) are present; verify premiere.json wrapper {"source_of_truth":"...","cards":[...]} is intact (NOT flattened); check git status shows only the expected working-tree edits ( M b5ccg/resources/cards/premiere.json for B5-0180; the fix file for B5-0182 should be in the working tree or committed — verify).

## What to assess (not redo) — proposal v2 §8 format A-G

A. Evidence read — name the files from 1-11 above that you actually read; list any you skipped honestly.
B. Claim state — B5-0180 BLOCKED confirmed; B5-0182 claim-file presence verified (present / MISSING — state which); ledger row verified; heartbeat idle.
C. Gate verification — read b5ccg/scratch/b5182-gate.log (or rerun RUN_TESTS=1 sh compile.sh yourself if log absent); confirm exit 0; confirm 42/42 PASS; confirm test-effect-schema PASS; confirm HeadlessGroupEffectProbe / HeadlessEnhancementEffectProbe PASS (hash-related); confirm HeadlessEffectSchemaProbe PASS. Do NOT rerun the gate unless you have the staged JDK 25 (javac 25.0.4.1) on PATH.
D. Data-authority gate (AGENTS.md §4) — .agent/tools/check-data-authority.py is named but NOT invoked by compile.sh (verified MISSING from the gate path); record this honestly (not hidden). Confirm premiere.json wrapper intact; confirm 5 reconciled texts agree with proposal; confirm deluxe.json untouched; confirm .agent/CARD-TEXT/ observations (if any for Deluxe) are advisory only (_scan.md files) with source_of_truth references pointing to proposal v2, not to any deployed authoritative file (since Deluxe authoritative source is deluxe.json, which was NOT edited by this batch).
E. Anti-pattern check (proposal v2 §6, defects A-E + T):
   A (contamination) — -NoPool mechanism .agent/SEED-B5-0169 referenced; confirm the protocol uses it.
   B (false independence) — this assessment must be by a DIFFERENT family; name your family/version.
   C (magnification false claim) — stage ladder (§5) used where needed; native + crop evidence recorded.
   D (table/sheet mismatch) — no aggregate/table produced without per-cell verification.
   E (pool coincidence / canary contamination) — print reproduced verbatim (Dukat stays Dukat; 2239 stays 2239 — these are the canary misspellings that detect false correction); no canon-correction performed.
   T (0 by absence / PROVEN-ABSENT) — PROVEN-ABSENT or UNRESOLVED only; 0 never emitted without agreement evidence.
F. Smallest first fix — if anything fails: the smallest change (do not propose mass rewrites) that makes promotion eligible. If everything is verified: the next step is the promotion claim (docs/proposals/card-pool-corrected-premiere-v1.json promoted to truth with DECISIONS.md entry + claim release).
G. Promotion recommendation (yes / no / deferred) — state clearly whether B5-0180 promotion should proceed (requires: this assessment VERIFIED or VERIFIED-WITH-DEFECTS with defects named + smallest fix; gate 0 verified; proposal file present; DECISIONS.md entry added by promotion claim, not by you). Do NOT edit DECISIONS.md, deluxe.json, premiere.json, or any truth file — that is the promotion claim's work.

## Assessment output contract

Write .agent/REPORTS/<date>-<agent-id>-B5-0180-ASSESSMENT.md (advisory file; no truth-file edits). Front matter must include:
- author_llm: {name: "...", version: "...", family: "..."} — your family must differ from Buffy/freebuff; if it does not, the file must state NOT-INDEPENDENT: same family; advisory only.
- assessed_rows: B5-0180 (BLOCKED, data reconciliation) + B5-0182 (DONE, tool fix, claim-file verified/missing — state which).
- independence_note: "Independent assessment by different family from both B5-0180 reconciliation (Buffy/freebuff) and B5-0182 tool fix (Buffy/freebuff); this family is <your-family>. Per AGENTS.md §1 this is independent, not advisory-review."
- Verdict: VERIFIED / VERIFIED-WITH-DEFECTS / NOT-VERIFIED / UNABLE-TO-ASSESS. If VERIFIED-WITH-DEFECTS, name each defect (e.g., claim-file MISSING; check-data-authority.py not invoked by gate; promotion claim still requires DECISIONS.md entry; promotion claim requires separate B5-#### row).
- Evidence A-G above, each answered with the file/path you actually read (not assumed).
- Key access (LLAMA_CLOUD_API_KEY.txt): state it was read at runtime only (value never embedded/exposed); value must NOT appear anywhere in your output.

If you are the SAME family as Buffy/freebuff or Inkling/free, do NOT claim independence; write NOT-INDEPENDENT: advisory review only (same family as work's author/assessor) and stop at G (defer promotion recommendation). A real promotion requires a genuinely different-family agent.
