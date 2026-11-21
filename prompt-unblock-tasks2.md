# Prompt — unblock the B5-0102 → B5-0103 → B5-0107 chain
# (and reap the two claims that self-block B5-0048)

You are an agent on repo `C:\temp\projects\b5ccg`. Follow AGENTS.md and `.agent\00_BOOT.md`.
Agent id: `opencode-agent-01` (lowercase letters/digits/hyphens only), javac `25.0.4.1`.

## 0. Preflight
cd C:\temp\projects\b5ccg
powershell -NoProfile -Bypass -File .agent\tools\ledger-query.ps1 -Status "OPEN"
powershell -NoProfile -Bypass -File .agent\tools\ledger-query.ps1 -Status "BLOCKED"
powershell -NoProfile -Bypass -File .agent\tools\validate-heartbeats.ps1
Get-ChildItem .agent\CLAIMS\*.json | Where-Object { $_.Name -notlike "*.RELEASED*" }

## 1. Reap two stale claims so tooling can move (required for B5-0048).
Only reap when all three liveness signals (`started_utc/mtime`, owner heartbeat mtime, newest matching task report mtime) are >30m old.
- B5-0026 held by opencode-solar-mini4-05 (started 2026-10-25T09:59:59Z)
- B5-0123 held by opencode-laguna-s-2-1-20261024-01 (started 2026-10-24T06:30:39Z)

Write a report `.agent\REPORTS\2026-10-26-opencode-agent-01-stale-claim-reap.md` naming the three signals,
then rename (never delete):
`Rename-Item .agent\CLAIMS\B5-0026-opencode-solar-mini4-05.json -NewName "B5-0026-opencode-solar-mini4-05.RELEASED.json"`
`Rename-Item .agent\CLAIMS\B5-0123.json -NewName "B5-0123-opencode-laguna-s-2-1-20261024-01.RELEASED.json"`
If any signal is inside TTL, stop and report; do not reap.

## 2. Fix the integrity gap gating B5-0102 (4 missing transcripts).
Count root card transcripts (exclude README):
  (Get-ChildItem .agent\CARD-TEXT -File -Filter *.md | ? { $_.BaseName -ne 'README' }).Count
Expected 446; measured 442, missing four fleet cards from B5-0099:
  fleet_utility_human, fleet_utility_narn, fleet_vree_saucers, fleet_warleaders_fleet

For each, resolve the scan and compare using the same method as its batch:
  powershell -NoProfile -Bypass -File .agent\tools\find-card-scan.ps1 -CardId <id>
Then write `.agent\CARD-TEXT\<that-id>.md` following the contract in `.agent\CARD-TEXT\README.md`
(printed rules text, every number/trait, pool record quote, MATCH/CHANGED/INCONCLUSIVE verdict;
no scan/pool-data edits).

After writing the 4 records, recount — only continue when it prints 446. Verify
  powershell -NoProfile -Bypass -File .agent\tools\lint-ledger.ps1   # exit 0
  powershell -NoProfile -Bypass -File .agent\tools\check-citations.ps1 # exit 0

If you cannot resolve a scan, stop and report the unresolved ids; do not invent transcripts.

## 3. Unblock + claim B5-0102.
  powershell -NoProfile -Bypass -File .agent\tools\flip-ledger.ps1 -Id B5-0102 -NewStatus OPEN `
    -AgentId opencode-agent-01 -DryRun
If clean, reality flip (same command, no -DryRun), then claim:
  powershell -NoProfile -Bypass -File .agent\tools\new-claim.ps1 -TaskId B5-0102 `
    -AgentId opencode-agent-01 -Scope docs -Javac 25.0.4.1
Heartbeat state=active, current_task=B5-0102, live_claims=B5-0102.

Deliverable (docs only):
- `docs/proposals/card-pool-diff-rollup-v1.md` with MATCH/CHANGED/INCONCLUSIVE counts by card type, the complete differing-field table, and the proposed corrected pool. Write it to a proposal, NOT to `b5ccg\resources\cards\`.
- Do not edit any `.agent\CARD-TEXT\*.md` records during the rollup.

Before DONE, the rollup must show the 446 titles counted exactly once.
Run exactly once `RUN_TESTS=1 sh compile.sh` and record its failing-name set.
File `.agent\REPORTS\2026-10-26-opencode-agent-01-B5-0102.md`, flip to DONE
  powershell -NoProfile -Bypass -File .agent\tools\flip-ledger.ps1 -Id B5-0102 -NewStatus DONE -AgentId opencode-agent-01
then release claim (rename to `.RELEASED`, as in step 1), heartbeat idle.
If anything introduced by you turns the gate red, flip back to BLOCKED with the failing gate
excerpt and release the claim. Never roll forward from red.

## 4. Unblock + claim B5-0103 (precondition: ledger shows B5-0102 = DONE).
If B5-0102 is not DONE, stop here and record dependency failure.
  Flip OPEN → claim `-Scope resources` → heartbeat active/task B5-0103.
Deliverable:
- rewrite `b5ccg\resources\cards\premiere.json` and `deluxe.json` from the transcript record
  of all 446 titles (traits field where printed, deluxe text-change annotations as
  unverified claims, not text, `influenceReward` frozen per B5-0124/B5-0126/B5-0127 precedent);
- engine effect maps keyed by these ids must NOT be edited in this row;
- `ConvertFrom-Json` parses both pools; every in-scope title's text equals its transcript.
Run once `RUN_TESTS=1 sh compile.sh` — the failing-name set must be unchanged from start.
Report, flip DONE with report, release claim, heartbeat idle.

## 5. Unblock + claim B5-0107 (precondition: B5-0103 = DONE).
Before editing, read the B5-0035 vocabulary question in
  `.agent\REPORTS\2026-10-25-hermes-longcat-2-5-preview-free-01-B5-0035.md`.
B5-0107 shares its enum decision: if no owner entry in `docs\DECISIONS.md` settles the
`kind` set, stop and write a note, do not guess.

If the owner has settled it:
  flip OPEN → claim `-Scope engine` → heartbeat.
Deliverable:
- add `EffectScope.LOCATION`, `EffectWindow.ROUND_START`, the mark-requirement,
  stat-threshold, replacement operation and traits field per the settled decision;
- keep `EffectLoader`'s `kinds().contains(kind)` check valid for every new kind;
- sync `.agent\tools\schemas\effect-document.schema.json` with all enum changes;
- re-derive effect data from the corrected pool (B5-0103);
- run `powershell -File .agent\tools\test-effect-schema.ps1`; both it and the gate green.
Report, flip DONE, release claim, heartbeat idle.

## 6. B5-0035 — keep BLOCKED unless the owner has decided.
See step 5. Write both readings into a proposal OR record the unresolved choice and stop.
Never self-select Reading A or B; they produce different deliverables.

## 7. B5-0048 (precondition: step 1 completed).
`tooling` scope, no conflicts:
  flip OPEN -DryRun → reality flip → claim → heartbeat.
Deliverable is already landed; verify and add provenance tests pass:
  powershell ... lint-ledger.ps1   (exit 0)
  powershell ... check-claims.ps1 (exit 0)
  RUN_TESTS=1 sh compile.sh        (exit 0)
Report, flip DONE, release claim, heartbeat idle.

## 8. B5-0026 — close only on/after 2026-10-30.
If date ≥ 2026-10-30: run measure-process-tax.ps1, compare to the 2026-10-22 baseline,
and flip DONE only if every KPI is met. If earlier: write
"gate window open; next eligible read 2026-10-30" and take no status action.

## 9. Final verification (only after touched work is done)
  powershell ... .agent\tools\lint-ledger.ps1
  powershell ... .agent\tools\check-citations.ps1
  powershell ... .agent\tools\rule-coverage.ps1
  RUN_TESTS=1 sh compile.sh
  cmd /c "git status --short"
Anything red → reopen the last DONE row to BLOCKED with the gate excerpt; do not leave
the repo claiming done while the canonical gate is red.

Agree to output at the end: OPEN-count, rows touched (ID / from / to), gate
failing-name set at start vs. end, interpretive decisions left open, and any
reaped claims with their three liveness signals.

If any instruction here conflicts with AGENTS.md, AGENTS.md wins — write the single
disagreeing rule and halt.