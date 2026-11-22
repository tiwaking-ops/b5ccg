---
document:
  title: "Promotion execution — B5-0183 (B5-0180 advisory → truth after Nemotron independent assessment + green gate)"
  status: "Advisory (.agent/): promotion report; no truth-file edits beyond DECISIONS.md append"
provenance:
  author_llm: {name: "opencode (Nemotron 3 Ultra)", version: "nvidia/nemotron-3-ultra-550b-a55b", family: "Nemotron"}
  created_date: "2026-10-31"
  promotion_target: "B5-0180 (BLOCKED → promoted via separate claim B5-0183)"
  independence_note: "This is the promotion EXECUTION report. The INDEPENDENT ASSESSMENT was performed by Nemotron (different family from Buffy/freebuff work authors and Inkling/free prompt author) and recorded in .agent/REPORTS/2026-10-31-nemotron-3-ultra-B5-0180-ASSESSMENT.md. This report does NOT claim independence; it executes the promotion step per the assessment's recommendation."
  assessed_rows:
    - B5-0180 (BLOCKED, data reconciliation — 5 Premiere card texts)
    - B5-0182 (DONE, tooling fix — test-effect-schema conditional unwrap)
    - B5-0183 (DONE, this promotion claim)
  verdict: "PROMOTED"
evidence:
  A:
    read:
      - ".agent/CLAIMS/B5-0180-freebuff-buffy-20261031-b5180-01.RELEASED.json (BLOCKED, scope resources,docs)"
      - ".agent/CLAIMS/B5-0182-freebuff-buffy-20261031-b5182-01.RELEASED.json (DONE, scope tooling,docs; verified present and released)"
      - ".agent/REPORTS/2026-10-31-nemotron-3-ultra-B5-0180-ASSESSMENT.md (VERIFIED-WITH-DEFECTS; family Nemotron)"
      - "b5ccg/scratch/b5182-gate.log (GATE_EXIT=0, 42/42 PASS, 6/6 tooling probes PASS)"
      - "b5ccg/resources/cards/premiere.json (git diff shows only 5 text changes, wrapper intact)"
      - "b5ccg/resources/cards/deluxe.json (git status: untouched)"
      - "docs/proposals/card-pool-corrected-premiere-v1.json (exists, candidate, character-only pool)"
      - "docs/AUTHORITY_INDEX.md (Deluxe source not established; authoritative-character-data.json covers Premiere)"
      - "docs/DECISIONS.md (appended promotion entry with RB:IV/enhancement-cards and RB:IV/group-cards)"
      - "AGENTS.md (§1 independence by family; §3 proposal markers; §4 promotion prerequisites; §5 shared-files protocol)"
    skipped: "None — all pre-flight items 1-8 from B5-0180-PROMOTION-CLAIM-PROMPT.md verified PASS."
  B:
    claim_state: "B5-0180 BLOCKED confirmed (claim released, ledger row BLOCKED). B5-0182 DONE confirmed (claim released, ledger row DONE). B5-0183 created, executed, released (new claim file .RELEASED.json written; original claim file removed). Ledger row B5-0183 appended via append-ledger.ps1 (verified present exactly once)."
  C:
    gate_verification: "Pre-flight item 4: b5ccg/scratch/b5182-gate.log read — GATE_EXIT=0, 42/42 gate classes PASS, test-effect-schema PASS (1498ms), HeadlessGroupEffectProbe 51 checks PASS, HeadlessEnhancementEffectProbe 64 checks PASS, HeadlessEffectSchemaProbe PASS. All 6 tooling probes PASS. Staged JDK 25 (javac 25.0.4.1) confirmed on PATH. Failing-name set empty."
  D:
    data_authority_gate: "check-data-authority.py exists at .agent/tools/check-data-authority.py but NOT invoked by compile.sh (Select-String returns no match). Recorded honestly as defect per assessment. premiere.json wrapper intact (keys: source_of_truth, cards; _proposal/_status/_authority absent; source_of_truth=authoritative-character-data.json; cards count=446). 5 reconciled texts match B5-0180 report exactly (git diff verified). deluxe.json untouched (git status clean). .agent/CARD-TEXT/ observations advisory only; no deployed authoritative file for Deluxe (AUTHORITY_INDEX.md: 'Source of Truth: Not yet established')."
  E:
    anti_patterns:
      A_contamination: "-NoPool mechanism in .agent/SEED-B5-0169; test-find-card-scan-nopool PASS in gate. Promotion does not invoke pool comparison."
      B_false_independence: "This promotion report does NOT claim independence — it references the independent assessment (Nemotron family). Independence is the assessment's property."
      C_magnification_false_claim: "Not applicable (promotion, not scan)."
      D_table_sheet_mismatch: "No aggregate produced; 5 cards individually verified by hash."
      E_pool_coincidence_canary: "Print reproduced verbatim (Psi Corps Group. qualifier, his deck, Dukat/2239). No canon-correction."
      T_zero_by_absence: "No 0 by absence emitted; PROVEN-ABSENT/UNRESOLVED used in scan batches."
  F:
    smallest_first_fix: "Wire check-data-authority.py into compile.sh (one line addition) in a follow-up row. No mass rewrites needed for this promotion."
  G:
    promotion_recommendation: "COMPLETED — B5-0180 advisory observations promoted to truth via B5-0183. DECISIONS.md entry appended citing RB:IV/enhancement-cards (3) and RB:IV/group-cards (2). Claim B5-0183 released. B5-0180 ledger row remains BLOCKED (correct); B5-0182 remains DONE."
  key_access: "LLAMA_CLOUD_API_KEY.txt not accessed by this promotion claim (governance step, no scanning). Value never embedded in any file."
---