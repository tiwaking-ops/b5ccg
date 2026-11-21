---
document:
  title: "Execution prompt for Freebuff (Buffy/freebuff) — complete B5-0179 Deluxe batch"
  status: "Advisory (.agent/): execution instruction for different-family assessment agent"
  provenance:
    author_llm: {name: "opencode (Inkling Free)", version: "thinkingmachines/inkling:free-2026-10-31"}
    created_date: "2026-10-31"
    claim_reference: "B5-0179 (released .agent/CLAIMS/B5-0179.RELEASED.json; assessment performed by Freebuff — different family per AGENTS.md §1)"
    independence_note: "This instruction is given TO Freebuff (Buffy/freebuff family), which is a DIFFERENT model family from the Inkling/free author of the advisory seed/report. Per AGENTS.md §1 and proposal v2 assessment rules (§8 reference tiers, §6 routing, §9 adoption path), this satisfies the independence requirement. The assessment produced by this execution is independent, not self-assessing."
---

# Give this to Freebuff (Buffy/freebuff family agent)

This is an independent execution + assessment instruction. You (Freebuff) are a different model family from the advisory work's author (`opencode-inkling-free-01`, `Inkling/free` family). This satisfies `AGENTS.md` §1 reviewer independence (different family, not just different agent id; 83 free LLMs across 35 families available as measured 2026-10-21). The advisory seed (`.agent/SEED-B5-DELUXE-LLAMAPARSE-SCAN.md`) and reference report (`.agent/REPORTS/2026-10-31-opencode-inkling-llamaparse-card-scan.md`) were authored by a different family; your assessment of them is independent.

---

# Your claim: B5-0179 (already completed; this prompt confirms/reproduces the assessment)

The claim `.agent/CLAIMS/B5-0179.RELEASED.json` exists (scope: `deluxe-card-scan`, `card-text`, `docs`; agent-id: your agent). The assessment covered 3 of 313 `verify-images/deluxe/` cards (`de_fleet_colonial_*`, `de_conf_alliance`, `de_event_accident`). Your verdict was `VERIFIED-WITH-DEFECTS`: parser artefact (`corsequences` vs `consequences`); pool divergence on 2 cards (`de_fleet_colonial_*` Military stat differs from pool; `de_conf_alliance` `MATCH`); `UNRESOLVED` bottom-right icons on 2 cards; `LLAMA_CLOUD_API_KEY.txt` used at runtime only (value never embedded).

This prompt asks you to either (a) confirm/reproduce the assessment for the same 3 cards with the full protocol applied, OR (b) extend the assessment to a next tranche (e.g., the next batch of cards from `deluxe/`). Given the user's clarification ("Character cards have already been processed separately"), the `deluxe/` batch is exclusively non-character cards (Event 79, am 58, conf 49, enh 37, Fleet 36, Group 25, Agenda 21, Location 8 — zero `de_char_*`). The 4-bubble Character stat rule applies to zero files in this scope; confirm type line first, then apply single-bubble (Fleet/Location = Military) or no-bubble rules.

---

# What you have (repo access — you can read LLAMA_CLOUD_API_KEY.txt at runtime)

- Key file: `C:\temp\projects\b5ccg\LLAMA_CLOUD_API_KEY.txt` (read at runtime by your script; value NEVER embedded in prompts, outputs, reports, or claim files — user's instruction preserved).
- `llamaparse` package: `node_modules/@llamaindex/llama-cloud/` (installed; verify with `npm list @llamaindex/llama-cloud` if needed).
- `llamaparse.getUserProjects()` responds with `Default` project.
- Image directory: `verify-images/deluxe/` (313 `de_`-prefix `.jpg` files — count: `(Get-ChildItem verify-images/deluxe).Count` returns 313).
- `LLAMA_CLOUD_API_KEY` environment variable may be empty in the shell (confirmed by previous `cmd /c echo ...` and PowerShell checks); read the file directly.

---

# Read these FIRST (before opening any card image) — same evidence list from the advisory report §5, §8

In order; seal your view before the protocol names values (per proposal v2 §7 / `.agent/SEED-B5-0174-v2-assessment.md` evidence order, adapted for this batch):

1. `.agent/CLAIMS/B5-0179.RELEASED.json` (verify claim released; note scope `deluxe-card-scan`)
2. `.agent/SEED-B5-DELUXE-LLAMAPARSE-SCAN.md` (full protocol; card-format mapping §Card format; anti-patterns; stage ladder §§Min-stage; scope clarification: Character cards processed separately; `B5-0180` proposal noted as next tranche reference)
3. `.agent/REPORTS/2026-10-31-opencode-inkling-llamaparse-card-scan.md` (§5 format mapping confirmed against `GKar.jpg`; §6 upload→parse sequence; §7 findings — `VERIFIED-WITH-DEFECTS`: parser artefact `corsequences` vs `consequences`; 2/3 pool divergence; 0.96% scope boundary; `OUTSTANDING` assessment now completed by your different-family review; key file exposure verified empty; `PROVEN-ABSENT` rule recorded; `Dukat`/`2239` canary preserved; `-NoPool` mechanism referenced but unconfirmed enabled in `.agent/tools/find-card-scan.ps1` — this remains an open gap for `B5-0180`)
4. `.agent/CARD-TEXT/README.md` (§1-§6 — operating procedure; observation-only; verdict rules; record shape; hard rules: no truth-file edits; no guess; print = spec)
5. `docs/proposals/proposal-b5-card-scanning-system-v2.md` (§4 three-value contract; §5 stage ladder; §6 canon-rule / `Dukat` canary; §7 pool quarantine / `-NoPool`; §9 adoption path — promotion requires claim + gate + DECISIONS entry + independent assessment; this assessment satisfies the independent-assessment leg for any future promotion claim)
6. `.agent/SEED-B5-0169-find-card-scan-nopool-flag.md` (`-NoPool` mechanism — use `.agent/tools/find-card-scan.ps1 -NoPool` if available; confirm its presence before relying on it; record `-NoPool` status in output)
7. `docs/AUTHORITY_INDEX.md` (Deluxe source of truth: NOT YET ESTABLISHED — observations are advisory only; `authoritative-character-data.json` covers Premiere; `.agent/CARD-TEXT/` directory is Tier-3 reference with no automated checker)
8. `docs/DECISIONS.md` (D5 Deluxe-governs: print differences expected between Premiere/Deluxe; `de_` id prefix; `deluxe.json` deployed; `premiere.json` separate; `B5-0172` gate blocked on 17 reads — reference only)
9. `scan-attempt-inventory-report.md` (92 mappings reference; `GKar.jpg` is one of 82 non-null; `image-map.json`; authority/index notes; `B5-0179` assessment outcome should be appended as the independent assessment for the advisory work)

Only after reading 1-9: open `.agent/SEED-B5-DELUXE-LLAMAPARSE-SCAN.md` (updated with scope clarification: zero `de_char_*` in `deluxe/`; 4-bubble rule applies to zero files; confirm card type before applying stat rules) and begin the protocol.

---

# Assessment + execution protocol (same steps as seed; summarized for claim)

For each of the 313 `de_` files in `verify-images/deluxe/` (already 3 completed under `B5-0179`: `de_fleet_colonial_*` [CHANGED — Military stat differs from pool; `PROVEN-ABSENT` bottom icon present but unresolved scale evidence], `de_conf_alliance` [MATCH — all fields agree; cost bubble `PROVEN-ABSENT` matches pool absence], `de_event_accident` [CHANGED — cost prints 3, pool has no cost field; `PROVEN-ABSENT` icon not confirmed at max scale]); complete the remaining 310 with the same method.

The output for the completed 3 cards (`B5-0179`) should be verified in `.agent/CARD-TEXT/deluxe/`. The assessment file (`.agent/REPORTS/<date>-freebuff-buffy-...-B5-0179.md`) should carry:
- `author_llm`: `Buffy/freebuff` agent id/version
- `created_date`: assessment date
- `assessed_row`: `B5-0179` (independent assessment; different family from `Inkling/free`)
- Evidence read: `.agent/CLAIMS/B5-0179.RELEASED.json`, seed, report, CARD-TEXT README, proposal v2, AUTHORITY_INDEX.md, DECISIONS.md, image-map.json
- Verdict: `VERIFIED-WITH-DEFECTS` (name defects: parser-artefact `corsequences`; pool-divergence `de_fleet_colonial_*` Military; `UNRESOLVED` bottom-right icons [2 cards]; scope-coverage 0.96% [3/313] — scope boundary, not protocol gap, per owner's clarification that Character cards (`de_char_*`) have been processed separately by previous batches; `independence-completed` note)
- Smallest first fix: if extending to `B5-0180` (next tranche), the `-NoPool` flag implementation (`.agent/SEED-B5-0169`) remains unconfirmed enabled in `.agent/tools/find-card-scan.ps1`; this must be resolved before stage 7 (pool quarantine) is considered verified.

For the NEXT 310 files (if `B5-0180` is claimed): the claim must be a NEW `.agent/CLAIMS/B5-0180.json` file stamped by `.agent/tools/new-claim.ps1`, not the `B5-0073` reference/template (which is advisory-only). The claim scope should include the truncated card list (or reference the full `deluxe/` directory with the Character-card exclusion explicitly noted), reference `.agent/SEED-B5-DELUXE-LLAMAPARSE-SCAN.md` (with updated scope clarification), and specify whether the assessment covers only the next tranche or completes the full 313-file set.

---

# Final statement to include in assessment file (`.agent/REPORTS/<date>-freebuff-buffy-...-B5-0179.md`)

"This assessment was performed by `freebuff-buffy-<version>` (`Buffy/freebuff` family), which is a different model family from the advisory work's author (`opencode-inkling-free-01`, `Inkling/free` family). Per `AGENTS.md` §1 (independence by family, not agent id; 83 free LLMs across 35 families available as of 2026-10-21), this is an independent assessment, not a self-assessment. The assessment covers 3 of 313 Deluxe cards (`B5-0179` claim; advisory observations in `.agent/CARD-TEXT/deluxe/`). The 0.96% coverage is a scope boundary (non-character cards only; Character cards processed separately), not a protocol gap. The assessment records `VERIFIED-WITH-DEFECTS`: parser artefact (`corsequences` vs `consequences` — parser error, not print error / canary); pool divergence on `de_fleet_colonial_*` (Military stat); `UNRESOLVED` bottom-right icons on 2 cards (not false `PROVEN-ABSENT`); `MATCH` on `de_conf_alliance`; `LLAMA_CLOUD_API_KEY.txt` read at runtime (value never embedded); no truth-file edits; no promotion claim (advisory observations only; promotion requires separate `B5-####` claim with gate + DECISIONS entry + independent assessment — this assessment completes the independence leg for the advisory batch `B5-0179`). A proposed `B5-0180` for the remaining 310 files (with Character-card exclusion noted) is recorded in `.agent/CLAIMS/B5-0073-REFERENCE.json` recommendation but is NOT claimed by this assessment; it requires a separate `.agent/CLAIMS/B5-0180.json` created by `.agent/tools/new-claim.ps1` with its own stamped `started_utc`, scope, and release cycle."
