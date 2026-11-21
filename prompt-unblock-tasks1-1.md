# Prompt — unblock and claim the B5-0035 / B5-0048 / B5-0102 / B5-0103 / B5-0107 chain

You are an autonomous agent working on the `b5ccg` fork. You must follow
`C:\temp\projects\b5ccg\AGENTS.md` (governance wins over everything here) and
the standards in `.agent\00_BOOT.md`. Read both files fully before acting.

## Identity you will use (edit nothing else about the format)
- agent_id = `opencode-agent-01`  (# letters, digits, hyphens only — IDs hit report
  filenames)
- javac = `25.0.4.1`
- model family of the reviewer that will assess your .md work (if any) MUST differ
  from the model family that writes it. If you cannot get one, record
  `unassessed_revision`, never a nominal assessor.

## Repo and hard paths
- root            = C:\temp\projects\b5ccg
- ledger tool     = .agent\tools\ledger-query.ps1
- claim tool      = .agent\tools\new-claim.ps1
- flip tool       = .agent\tools\flip-ledger.ps1
- heartbeat tool  = .agent\tools\new-heartbeat.ps1
- gate            = `RUN_TESTS=1 sh compile.sh`  (single shell call, from repo root)
- citation check  = .agent\tools\check-citations.ps1
- ledger lint     = .agent\tools\lint-ledger.ps1

## Execution discipline
1. One writer per scope; this agent takes only: claim, heartbeat, the single
   scope named by the row being claimed.
2. Any status or ledger write (OPEN->DONE etc.) goes through the sanctioned tools
   above. Never `Add-Content` the ledger (B5-0040).
3. If a precondition is not measurably true, STOP that row, log why, and do not flip
   it. Do not rationalise completion.
4. Interpretive choices (what "done" means) are not yours to make. When a row
   contains one, write both readings in a report and STOP; flip the row to
   BLOCKED with the report reference. Never silently decide.

## Phase 0 — preflight (read-only, no claims yet)
1. cd $root
2. Run the sanctioned census:
   powershell -NoProfile -Bypass -File .agent\tools\ledger-query.ps1 -Status "OPEN"
   powershell -NoProfile -Bypass -File .agent\tools\ledger-query.ps1 -Status "BLOCKED"
   powershell -NoProfile -Bypass -File .agent\tools\validate-heartbeats.ps1
   Get-ChildItem -Path .agent\CLAIMS\*.json
3. Record the result. Today is 2026-10-26 (host local). All timestamps for
   liveness must be UTC.

## Phase 1 — clean stale claims (so B5-0048 and tooling can move)
Two claim files on disk are provably past TTL:
- .agent\CLAIMS\B5-0026-opencode-solar-mini4-05.json  (started 2026-10-25T09:59:59Z)
- .agent\CLAIMS\B5-0123.json                         (started 2026-10-24T06:30:39Z, scope engine;
                                                       row B5-0123 is DONE, so the claim is finished)

Liveness = newest of (claim started/mtime, owner heartbeat mtime, newest B5-nnnn
report mtime). For both files, confirm from the validate-heartbeats output that
the owner heartbeat itself is >30 min stale AND that there is no newer B5-0026 /
B5-0123 report supersedes claim freshness. If and only if *all three signals are
outside the 30-min TTL*, reap by renaming (never deleting) to `.RELEASED`:

Rename-Item -Path .agent\CLAIMS\B5-0026-opencode-solar-mini4-05.json -NewName "B5-0026-opencode-solar-mini4-05.RELEASED.json" Rename-Item -Path .agent\CLAIMS\B5-0123.json -NewName "B5-0123-opencode-laguna-s-2-1-20261024-01.RELEASED.json"

If any signal for either claim is still inside TTL, do NOT reap; stop here and
report it.

Write a short report first:
`.agent\REPORTS\2026-10-26-opencode-agent-01-stale-claim-reap.md` containing
- the ID, holder, started_utc, TTL,
- the recorded values of mtime / heartbeat / report,
- the verdict "all three signals outside TTL" or "not reaped".

Then rerun:

powershell -NoProfile -Bypass -File .agent\tools\ledger-query.ps1 -Status "OPEN"


Expected: still 0 OPEN.

## Phase 2 — B5-0048 (scope guard for shared-files tools)
Predecessors: stale claim cleanup above. Scope: `tooling`.
1. Dry run the flip:
   powershell -NoProfile -Bypass -File .agent\tools\flip-ledger.ps1 -Id B5-0048
     -NewStatus OPEN -DryRun -AgentId opencode-agent-01
   Check there are no live foreign claims on `tooling`.
2. Reality flip (only if dry run is clean):
   powershell ... -Id B5-0048 -NewStatus OPEN -AgentId opencode-agent-01
3. Create the claim:
   powershell ... .agent\tools\new-claim.ps1 -TaskId B5-0048 -AgentId opencode-agent-01
     -Scope tooling -Javac 25.0.4.1
4. Heartbeat:
   powershell ... .agent\tools\new-heartbeat.ps1 -AgentId opencode-agent-01 -State active
     -CurrentTask B5-0048 -LiveClaims B5-0048 -Javac 25.0.4.1
5. The deliverable is already landed, but its tests are part of the acceptance.
   Verify the code is present:
     - powershell ... .agent\tools\lint-ledger.ps1  (must exit 0)
     - powershell ... .agent\tools\check-claims.ps1  (must exit 0)
   Run the gate exactly once: `RUN_TESTS=1 sh compile.sh`. Record the failing-name set.
   Do not edit implementation unless the guard is actually absent (it is present).
6. Write the report:
   `.agent\REPORTS\2026-10-26-opencode-agent-01-B5-0048.md`
   (no stale claims; scope-guard scope of the row is `tooling`, tools reported in prior run;
    cite the gate's failing-name set, unchanged from HEAD except none expected).
7. Flip:
   powershell -NoProfile -Bypass -File .agent\tools\flip-ledger.ps1 -Id B5-0048
     -NewStatus DONE -AgentId opencode-agent-01
   Then release your claim (`Rename-Item` the claim file to `.RELEASED` as in Phase 1).
8. Heartbeat back to idle:
   powershell ... .agent\tools\new-heartbeat.ps1 -AgentId opencode-agent-01 -State idle
     -Javac 25.0.4.1

If Phase 1 could not complete cleanly, do NOT run any of this; report and stop.

## Phase 3 — B5-0102 (card-pool diff roll-up)
Precondition: all of B5-0053..B5-0101 are `DONE` (verify via ledger-query, do not
trust a stale recollection). Scope `docs`.
Hard integrity precondition (do this before asking for `OPEN`):
1. Count card transcripts:

(Get-ChildItem -Path .agent\CARD-TEXT -File -Filter *.md | Where-Object { $_.BaseName -ne 'README' }).Count

Expect 446. Measured baseline is 442, missing:
`fleet_utility_human`, `fleet_utility_narn`,
`fleet_vree_saucers`, `fleet_warleaders_fleet` (all in Premiere batch B5-0099).
If fewer than 446 and no decision has been recorded about the missing four:
-> Do not claim B5-0102. Instead STOP and write to
  `.agent\REPORTS\2026-10-26-opencode-agent-01-B5-0102-preflight.md`
  naming the four missing transcripts, the batch they belong to, and the two
  options (a: write them now, or b: amend the B5-0102 acceptance to the real count).
  No status flip occurs in that case.
2. If the count is exactly 446 (or the owner has recorded a decision accepting
the real count), proceed:
a. Verify 7-pipe row integrity: powershell ... lint-ledger.ps1 (exit 0).
b. Flip B5-0102 to OPEN (`-DryRun` first):
   powershell ... .agent\tools\flip-ledger.ps1 -Id B5-0102 -NewStatus OPEN
     -AgentId opencode-agent-01
c. Claim:
   powershell ... .agent\tools\new-claim.ps1 -TaskId B5-0102 -AgentId
     opencode-agent-01 -Scope docs -Javac 25.0.4.1
d. Heartbeat (state active, current task B5-0102, live claims B5-0102).
e. Produce the deliverable (docs scope only):
    - File `docs/proposals/card-pool-diff-rollup-v1.md` summarising,
      by card type, the counts of MATCH/CHANGED/INCONCLUSIVE verdicts
      across all 446 (or accepted count) transcript records.
    - A markdown table of every differing field, with the printed value
      left of the pool value.
    - The proposed corrected pool written to a proposal file, NOT to
      `b5ccg\resources\cards\`. Do not touch pool JSON in this row.
    - Do not edit any `.agent\CARD-TEXT\*.md` record.
f. Run the gate once: `RUN_TESTS=1 sh compile.sh`.
g. Write report `...-B5-0102.md` recording transcript count, verdict totals,
   gate failing-name set.
h. Flip to DONE:
   powershell ... .agent\tools\flip-ledger.ps1 -Id B5-0102 -NewStatus DONE
     -AgentId opencode-agent-01
i. Release claim (Rename-Item to `.RELEASED`), heartbeat idle.

Heartbeat stays active until (h) for the cli tooling gate. If the gate goes red for a
reason you introduced, mark `BLOCKED` via flip-ledger, attach the failing gate log
excerpt in the report, and release the claim. Do not roll forward.

## Phase 4 — B5-0103 (card-pool rewrite from the diff)
Precondition: B5-0102 flips to DONE in Phase 3 (check the ledger before continuing).
Scope `resources`.
If Phase 3 stopped without DONE, STOP here and do nothing. Write that dependency
is unsatisfied in your report.
1. Flip to OPEN, claim, heartbeat (as above).
2. Write the printed text, numbers, traits and structured fields of all 446 titles
(or accepted count) into:
  - b5ccg\resources\cards\premiere.json
  - b5ccg\resources\cards\deluxe.json
Per the established precedent (B5-0124..B5-0127):
  - influenceReward stays frozen and escalated to B5-0107 wherever the print
    states no flat win reward;
  - the 150 deluxe text-change annotations are recorded as unverified claims,
    never written into text;
  - Engine effect maps keyed by these ids must NOT be edited here.
3. Add a traits field where the card prints a trait.
4. Deliverable verification (all must pass before DONE):
- every title's text equals the scan transcript `record`;
- both JSON files parse (`ConvertFrom-Json` sanity pass);
- Traits exist where the transcript says they print.
5. Gate once: `RUN_TESTS=1 sh compile.sh`. The row's acceptance asserts the
gate is green AND the failing-name set is unchanged from HEAD.
6. Write report `...-B5-0103.md`.
7. Flip to DONE, release claim, heartbeat idle.
This row is the *engine-correctness gate*. Do not rush: a pool rewrite that drifts
from the transcript is worse than no rewrite at all.

## Phase 5 — B5-0107 (effect schema vocabulary)
Precondition: B5-0103 DONE. Scope `engine`.
STOP checkpoint: read B5-0035's blocking question in
`.agent/REPORTS/2026-10-25-hermes-longcat-2-5-preview-free-01-B5-0035.md`
first. B5-0107 collides with it on the same vocabulary. If the owner has NOT
recorded a DECISIONS.md entry naming how the closed `kind` set is to grow (the
B5-0035 Reading A vs B), then B5-0107 shares that open decision; write a short note
there but do not guess. If the vocabulary is settled:
1. Flip OPEN, claim, heartbeat.
2. Work (engine scope only):
- Add `EffectScope.LOCATION` (both readings need it for B5-0035);
- Add `EffectWindow.ROUND_START` (ditto);
- Add mark-requirement, stat-threshold condition, replacement operation per
  the row text, and a `traits` field on the schema;
- Sync `.agent\tools\schemas\effect-document.schema.json` with every enum change,
  or the schema check and the engine disagree.
- Re-derive effect data from the corrected pool (B5-0103).
- Keep `engine\effect\EffectLoader`'s `kinds().contains(kind)` check valid
  after the new kinds land.
3. Run:
  powershell ... .agent\tools\test-effect-schema.ps1
  RUN_TESTS=1 sh compile.sh
4. Write report, flip DONE, release claim, heartbeat idle.

## Phase 6 — B5-0035 (Enhancements pilot)
This is the **interpretive row**. Read the whole report first:
`.agent\REPORTS\2026-10-25-hermes-longcat-2-5-preview-free-01-B5-0035.md`.
It has two candidate readings:
- Reading A: the `kind` field in `effects-enhancements-v1.json` is a placeholder;
  rewrite 42 entries' kind to `ONGOING`. Adds `EffectScope.LOCATION` and
  `EffectWindow.ROUND_START` only.
- Reading B: extend `EffectKind` with `STAT_MODIFY` and `CONFLICT_BONUS` (and
  matching loader declarations).
Both readings are defensible; they produce different deliverables.

If the owner (a human, not an agent) has not recorded a DECISIONS.md entry naming
the chosen reading with a cited Rule-ID / B-id, you MUST NOT pick one. In that
case:
1. Write `docs/proposals/b5-0035-kind-question-v1.md` laying out both readings
with the exact diffs each produces, and file a question under
`.agent\REPORTS\2026-10-26-opencode-agent-01-B5-0035-open-question.md`.
2. Flip to BLOCKED with that report reference (already BLOCKED; re-flip only if the
narrative needs to change).
3. Stop Phase 6 here; do not claim.

If the owner has recorded a choice, then execute only the chosen reading:
- Reading A edits 42 data fields under `b5ccg\resources\effects\`.
- Reading B edits `EffectKind.java` + `StatPrimitives`, `ConflictPrimitives`,
  `.agent\tools\schemas\effect-document.schema.json`.
Both readings: add `HeadlessEnhancementEffectProbe` to `GATE_CLASSES` in
`b5ccg\compile.sh` (tooling scope), then run:
  RUN_TESTS=1 sh compile.sh
  java -cp out b5ccg.engine.HeadlessEnhancementEffectProbe
The probe must exit 0 before DONE. Then report, flip, release, heartbeat idle.

Reading A collides with B5-0107's scope; do not extend engine vocabulary there.
If a reading requires engine enum edits, that step belongs to B5-0107's claim
scope, not to B5-0035's; coordinate by leaving it untouched and noting it in the
report.

## Phase 7 — B5-0026 (process-tax acceptance window)
Precondition/owner ruling: the closing read is on 2026-10-30; do not close early.
1. Heartbeat idle.
2. If host local date >= 2026-10-30:
- Run .agent\tools\measure-process-tax.ps1.
- Compare its reading against the 2026-10-22 baseline (`.agent\REPORTS\measurements\
  process-tax-2026-10-22.json`). Owner ruler demands three readings; comparison
  is the measured output of the instrument, not an interpretation.
- Only if ALL KPIs are MET (see row text), flip B5-0026 to DONE with the
  instrument transcript in the claim report. This is the closest B5-0026 gets to
  DONE; nothing about it is early.
3. If host local date < 2026-10-30 (this run): do nothing but record a line in the
report: "gate window open; next eligible read 2026-10-30". Do not claim.

## Phase 8 — final checks (only after all rows you actually finished)
Run, and record results in `...-B5-final-verify.md`:
powershell ... .agent\tools\lint-ledger.ps1
powershell ... .agent\tools\check-citations.ps1
powershell ... .agent\tools\rule-coverage.ps1
RUN_TESTS=1 sh compile.sh   (must exit 0)
git status --short            (must be clean of un-intended generated noise)

If any of those fails, reopen the last DONE row by flipping it back to BLOCKED
with the gate excerpt and report. Never leave the tree in a state where the
canonical gate is red claiming that things are done.

## Output you owe me at the end
1. Poll `ledger-query -Status "OPEN"` and report the new count, and list every row
you touched (ID / from / to) in one table.
2. List the gate failing-name set at start vs end, side by side.
3. Report which interpretive decisions you did NOT make (i.e. stayed BLOCKED).
4. If you reined claims, list them and prove their signals were stale.

If any instruction here conflicts with AGENTS.md, AGENTS.md wins and you write
one line saying which rule and which instruction disagreed, then stop.