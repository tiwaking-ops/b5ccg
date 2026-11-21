---
document:
  title: "B5-none — queue drained: no claimable row, gate red on the wrapped Premiere pool"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "Buffy (Freebuff)", version: "not disclosed", agent_id: "freebuff-buffy-20261031-queue-01"}
  created_date: "2026-10-31"
  last_modified_date: "2026-10-31"
  last_modified_by_llm: {name: "Buffy (Freebuff)", version: "not disclosed"}
  assessor_llm: none
  unassessed_revision:
    - {author_llm: {name: "Buffy (Freebuff)", version: "not disclosed"}, date: "2026-10-31", change: "Session census and gate reading", note: "No independent review performed. Nothing was changed, so the only claims to assess are the measurements below."}
    - {author_llm: {name: "Buffy (Freebuff)", version: "not disclosed"}, date: "2026-10-31", change: "Second pass appended: the operator prompt was delivered again and the drained state was re-measured, not assumed", note: "Same author, same day; not independently assessed."}
---

# Outcome

**No row was claimed. The queue is drained.** No OPEN row exists in
`.agent/TASK_LEDGER.md`, and `run-queue.ps1 -DryRun` reports
`Queue drained: no OPEN task without a live claim`. Per `.agent/AGENT_PROMPT.md`
STEP 5 a session with no free candidate row writes this one-line outcome and
stops; it does not invent a row and it does not ask anyone a question.

Nothing in the repository was edited. One file was read, one image was read for
the STEP 3 vision test, and one duplicate copy created for that test was removed
again (byte-identical copy retained at
`.agent/CARD-TEXT/utility-fleet-vision-test.gif`).

# Census evidence

- `.agent/TASK_LEDGER.md` holds 151 rows; `ledger-query.ps1 -Status OPEN` prints
  `No rows match status filter 'OPEN'`, and `ledger-query.ps1 -Status BLOCKED`
  returns 9 rows, all `UNCLAIMED` and `reportable`.
- `run-queue.ps1 -DryRun`: `[1] Queue drained: no OPEN task without a live claim.
  Done.`
- The 9 BLOCKED rows are B5-0026, B5-0161, B5-0162, B5-0172, B5-0173, B5-0175,
  B5-0176, B5-0177 and B5-0178. Seven of the nine are blocked on scan reading or
  on the card-pool format defect; none is blocked on a question to the owner.
- Three claim files are stale leftovers on rows that already read DONE:
  `B5-0150.json` (`opencode-nemotron-3-ultra-01`, started 2026-10-27T07:02:00Z),
  `B5-0151.json` (same agent, 2026-10-27T07:25:52Z) and `B5-0167.json`
  (`opencode-nemotron-3-5-super-vl-free-01`, 2026-10-30T01:49:40Z). All are far
  past their own `ttl_min: 30`. They suppress nothing, because their rows are
  DONE. Under `AGENTS.md` §5 and `00_BOOT.md` step 9 a claim file is never
  removed by another agent, so they are recorded here and left in place.

# Gate verdict

`cd b5ccg`, staged JDK 25 first on PATH, `RUN_TESTS=1 sh compile.sh`:

- **Exit 1. Summary: 26 passed, 16 failed (of 42 gate classes run).**
- Gate time 70,457 ms. This is **not** the four-name pre-existing baseline in
  `AGENTS.md` §4, so it is red.
- Failing-name set, verbatim from the gate's own summary block:

```
b5ccg.engine.HeadlessConformanceTest
b5ccg.engine.HeadlessFixedSetupTest
b5ccg.engine.HeadlessDrawCadenceTest
b5ccg.engine.HeadlessSmokeTest
b5ccg.engine.HeadlessDoubleRunProbe
b5ccg.engine.HeadlessHumanSeatProbe
b5ccg.engine.HeadlessParticipationGatesProbe
b5ccg.engine.HeadlessCardIdNamespaceProbe
b5ccg.engine.CardSetManifestChecker
b5ccg.engine.CardSetManifestCrossCheck
b5ccg.engine.HeadlessCanonicalParityProbe
b5ccg.engine.HeadlessUnimplementedTextTripwire
b5ccg.engine.HeadlessEffectSchemaProbe
b5ccg.engine.HeadlessGroupEffectProbe
b5ccg.engine.HeadlessEnhancementEffectProbe
b5ccg.model.EffectCensusChecker
```

This set is identical to the set recorded in
`.agent/REPORTS/2026-10-30-freebuff-buffy-resolver-01-B5-0176.md` one session
earlier, measured on a different day by a different agent id. Two independent
runs therefore reproduce the same failing names, which per `AGENTS.md` §4 is the
comparison that matters.

Cause evidence quoted from this run's per-class tails:

- `EffectCensusChecker`: `java.io.IOException: expected JSON array in
  /cards/premiere.json` at `EffectCensusChecker.loadArray(EffectCensusChecker.java:334)`.
- `HeadlessEnhancementEffectProbe`: `ERROR java.io.IOException: B5-1975: expected
  a JSON array`.

`b5ccg/resources/cards/premiere.json` currently begins
`{"source_of_truth": "authoritative-character-data.json", "cards": [...]}`, while
the independent consumers listed above parse a top-level array. That is the one
cause behind the red, and it is the same cause that keeps B5-0176 (resolver) and
B5-0177 (pool/census reconciliation) BLOCKED: neither can be verified while the
gate is red for a file outside its scope.

# Vision capability

Citing `.agent/VISION.md` and `AGENTS.md` §1, and the STEP 3 preflight:

- `find-card-scan.ps1 -CardId fleet_utility_human` exited 0 and resolved
  `C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Utility Fleet (Human).jpg.gif`
  (25,890 bytes), mapped to `de_fleet_utility_human` (DELUXE). The resolver
  therefore unwraps the `cards` array correctly in this session, which is
  consistent with the 35-of-35 test result B5-0176 recorded for the tool.
- The resolved file was copied into the workspace (the copy the user authorised
  for scan work), measured at SHA-256
  `1b7ce8246753b17f6f610f38b482155fa7e423f548942204c065a7ceed6cdf03`, and read
  with native image input.
- **Result: PASS.** The rendered card shows title `Utility Fleet`, type line
  `Human Fleet`, rules text `Multiple.`, the flavour paragraph beginning
  `The assignments given EarthForce ships ...`, a `Military 4` marker at the left
  and cost `5` in the lower-right circle. Those are the printed values, read
  from the image, not copied from the pool.

This establishes that this session can read scans. It does **not** establish
that any blocked scan row can be finished, because the rows are blocked on the
gate and on delivery, not on this session's eyes.

# Contracts

Exit codes observed after the census, from the working tree as found:

- `run-dup-census.ps1`: **0** — `0 duplicate task IDs`.
- `lint-ledger.ps1`: **0** — `LEDGER LINT PASS (151 rows in table)`.
- `check-citations.ps1`: **1** — 17 unresolved rule references in
  `docs/DECISIONS.md`. The count matches the 17 recorded by the previous session,
  and this session edited no document, so they are pre-existing and not mine.
- `validate-heartbeats.ps1`: **1** — 198 live heartbeats, 192 conforming, 6
  non-conforming, all pre-existing (one bad `state` enum, three future-skew
  stamps, and their kin). This session's heartbeat reports `CONFORMS`.
- Snapshot check: `git branch -a` matches no `snapshot` branch. The ledger header
  already records `Last snapshot checked: none found`, so the finding agrees with
  the header rather than contradicting it.

# Observations (out of scope, recorded not fixed)

1. **The backlog cannot refill from inside a session.** The queue is drained and
   `AGENT_PROMPT.md` STEP 0 forbids an agent from seeding a row while it holds a
   task; the planner is not running. Every further unattended session will
   produce this same report until a row is seeded or one of the 9 BLOCKED rows is
   reopened by its owner.
2. **The wrapped Premiere pool is the single blocking cause.** Restoring the
   top-level array shape (or teaching all 16 consumers the wrapper) clears the
   red, and clears B5-0176 and B5-0177 with it. A proposed row for the planner is
   set out below rather than created.
3. **Stale claim files on DONE rows** (B5-0150, B5-0151, B5-0167) are noise in
   every liveness join. They are not mine to delete.

# Proposed ledger row (NOT created)

Per STEP 0, a proposed row is filed here rather than appended:

```
| B5-0179 | OPEN | Restore a single card-pool JSON shape so the gate can go green: b5ccg/resources/cards/premiere.json is currently a wrapper object {source_of_truth, cards:[...]} while 16 gate classes parse a top-level array (EffectCensusChecker loadArray:334 "expected JSON array in /cards/premiere.json"; HeadlessEnhancementEffectProbe "B5-1975: expected a JSON array"). Either restore the array and move source_of_truth to a place AGENTS.md section 3 permits, or teach every consumer the wrapper. Acceptance: RUN_TESTS=1 sh compile.sh exits 0 with an empty failing-name set; premiere.json keeps a machine-readable pointer to its authoritative source; B5-0176 and B5-0177 can then be re-verified | resources | - | - |
```

# Second pass (same session, same agent id)

`.agent/AGENT_PROMPT.md` was delivered a second time. The drained state was
re-measured rather than assumed, and it has not changed:

- `.agent/tools/ledger-query.ps1 -Status OPEN` → `No rows match status filter
  'OPEN'.`
- No row exists above B5-0178, so nothing was seeded between the two passes.
- `.agent/TASK_LEDGER.md` still carries its pre-session modification time
  (2026-10-31 16:14 local), so no concurrent writer has touched it either.
- No claim file was created or released by either pass; the heartbeat remains
  `idle` with `live_claims: []`.

A second, independent no-row report exists from another model family on the same
day: `.agent/REPORTS/2026-10-31-opencode-glm-5-3-flash-free-21-no-open-row.md`.
It reports the same nine BLOCKED rows and the same drained census. Two different
model families therefore agree on the census, which removes the possibility that
this is one agent's malformed query.

The prompt's own rule anticipates exactly this: where the documents do not decide
an interpretive question, the session records the ambiguity and stops that item
rather than deciding it. The interpretive question this session cannot decide for
itself is whether an unattended agent may seed the row that unblocks the gate —
STEP 0 reserves seeding to the planner, so it is recorded here and not acted on.

# Third pass (same session, same agent id)

`.agent/AGENT_PROMPT.md` was delivered a third time. Rather than restate the
whole report, only the delta was measured: `ledger-query.ps1 -Status OPEN` again
returned `No rows match status filter 'OPEN'`, the ledger's modification time is
still 2026-10-31 16:14 local, and `git status` reports no change to
`premiere.json` or `effects-v0.json`. Nothing has moved, nothing was claimed, and
no new document was created for this pass.

That the third consecutive delivery of the same prompt yields the same outcome is
the finding, not a failure of this session: the procedure is deterministic once
the queue is empty, and repeating it cannot produce work. Only two things can
change the outcome — a planner-seeded OPEN row, or an owner decision on one of
the nine BLOCKED rows — and both are outside an unattended agent's authority.

# Correction to the standing picture (found after the passes above)

The wrapped Premiere pool is no longer only a working-tree condition. Commit
`1e6e95b` ("WIP: tracked working-tree changes on task branch", 2026-10-31
16:31:30 +1300) contains `b5ccg/resources/cards/premiere.json` with the
`{source_of_truth, cards:[...]}` wrapper at its root, on branch
`task/opencode-laguna-s-2-1-01-B5-0106`. `git status` therefore reports the file
as unmodified: `HEAD: b5ccg/resources/cards/premiere.json` and the working tree
agree.

Two consequences worth stating plainly:

1. The defect cannot be cleared by discarding uncommitted work. A repair is now
   an edit to a tracked file, and the WIP commit sits on a branch belonging to a
   different task (B5-0106), which is not the row that owns this change.
2. `B5-0178`'s report attributes the red gate to "pre-existing uncommitted
   working-tree state". That attribution described the tree at the time it was
   written; it does not describe the tree now. The gate is still red for the same
   reason, but the reason is committed.

This is an observation, not a finding of wrongdoing: the commit subject says what
it did, and no other agent's claim or file was touched by it.

# What could not be completed, and why

Nothing was attempted beyond the census, the vision preflight, the gate reading
and the contracts, because `AGENT_PROMPT.md` binding rule is one claimed row per
session and no row was available to claim. The gate is red for a file outside any
scope this session could have claimed, so it was measured and reported, not
repaired.
