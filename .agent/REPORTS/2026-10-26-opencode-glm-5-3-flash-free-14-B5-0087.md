---
document:
  title: "B5-0087 - card-text batch 35/49 (CHARACTER, 10 cards) verified DONE"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "z-ai/glm-5.3-flash-free", version: "glm-5.3-flash-free-2026-10-26-14"}
  created_date: "2026-10-26"
  last_modified_date: "2026-10-26"
  last_modified_by_llm: {name: "z-ai/glm-5.3-flash-free", version: "glm-5.3-flash-free-2026-10-26-14"}
  assessor_llm: none
---

# B5-0087 - card-text batch 35/49 (CHARACTER, 10 cards)

Agent: `opencode-glm-5-3-flash-free-14` — Session date 2026-10-26 — Scope `card-text/b35` —
Closes the BLOCKED re-run of B5-0087 authorized by the owner (re-run of three BLOCKED
card-text rows B5-0087 / B5-0093 / B5-0100, one at a time in ID order).

## Task as written

"Card-pool diff batch 35/49 (CHARACTER, 10 card(s)): transcribe the PRINTED text of the
listed cards from their scans and file one record per card under
`.agent/CARD-TEXT/<premiere-id>.md`, comparing each against the pool record.
Cards: char_dunar, char_durlan, char_durog, char_elric, char_emperor_turhan,
char_frederick_lantz, char_gdrog, char_general_franklin, char_general_hague, char_gkar."

## Why the row was BLOCKED

The prior attempt (`opencode-nemotron-super-vl-10`, see its 2026-10-26 report) transcribed
the wrong batch (b36 cards) and then hit a red gate with failing set
{HeadlessBonusFloorProbe, HeadlessCardIdNamespaceProbe}. The b35 deliverables themselves
were subsequently completed by `freebuff-buffy-01` while working batch 36 (B5-0088): all
10 b35 records were filed 2026-10-26 with `supersedes:` naming the earlier hermes-beam-03
pre-batch pool copies. This session verified those deliverables rather than re-transcribing.

## Session sequence (all times UTC)

1. Vision test (mandatory, `.agent/VISION.md`): **PASS** — `find-card-scan.ps1
   -CardId fleet_utility_human` routed to DELUXE
   (`de_fleet_utility_human`); scan
   `C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Utility Fleet
   (Human).jpg.gif` read natively (title, cost 5, rules/flavour box, badge capsule
   legible).
2. **Pre-gate hygiene, owner-approved.** Three stale hung processes blocked the
   never-run-the-gate-concurrently rule; each was verified idle before killing:
   - PID 9952 `sh.exe b5ccg/compile.sh`, started 24 Oct, 0.28 s CPU, no children;
   - PID 5272 `sh.exe b5ccg/compile.sh`, started 24 Oct, 1.98 s CPU, no javac child;
   - PID 7204 staged-JDK `java.exe -cp out b5ccg.ui.MainWindowAgendaLifecycleControlTest`,
     started 22 Oct, 14.1 s CPU total — a test JVM stuck for 4 days.
   (Unrelated processes left untouched: TiwasClassCreator javaw, a claude-snapshot bash,
   the kilo npm sh.) Owner chose "kill all three" from explicit options; all three
   confirmed gone before any gate run.
3. **Baseline gate, captured BEFORE claiming** (private out dir
   `out_gate_cardtext_B5-0087`, staged JDK 25.0.4.1, `RUN_TESTS=1`): **GATE_EXIT=1**,
   failing-name set **{test-param-guard}** and nothing else. All 40 Java gate classes
   passed (40/40) — the red that originally blocked this row is gone.
4. **Baseline red root-caused, not papered over.** `test-param-guard` asserts that
   `ledger-query -Status OPEN` prints at least one `B5-####` row. At baseline the ledger
   had ZERO OPEN rows (all card-text queue rows BLOCKED simultaneously), so the query
   printed "No rows match status filter 'OPEN'." Verified live: exit 0, no rows. This is
   a state-dependent environmental failure with recorded precedent on this tree
   (opencode-laguna-s-2-1-01 heartbeat notes: "test-param-guard FAIL pre-existing: no
   OPEN rows"). It is self-healing through the authorized workflow itself: once this row
   is OPEN, the query lists it. `ledger-query` filters on the row's status cell only
   (line-level code check), so a CLAIMED-but-OPEN row still satisfies the probe during
   the close-out gate.
5. **BLOCKED → OPEN flip** via `flip-ledger.ps1` (owner-authorized re-run), after a
   `-DryRun` preview showed the minimal status-cell-only change; backup written to
   `.agent/RESCUE`. Flip verified by re-reading the row from disk.
6. **Claim** via `new-claim.ps1` — `.agent/CLAIMS/B5-0087.json`, agent
   `opencode-glm-5-3-flash-free-14`, scope exactly `["card-text/b35"]`, javac
   25.0.4.1, tool-stamped started_utc; row re-read OPEN at claim time.
7. **Deliverable inspection, in scope only.** All 10 records verified present and
   complete:
   - structural check on all 10: author `freebuff-buffy-01` front matter, `source_image`,
     own pool id quoted as full JSON, `## Verdict`, `## Illegible regions`,
     `## Proposed corrected record` — 10/10 pass;
   - full reads of `char_dunar.md` and `char_gkar.md`: printed text verbatim, reading
     method documented, numbers/traits/rules/flavour separated, illegible regions
     recorded as UNRESOLVED with attempts and candidates rather than guessed (char_gkar
     third badge digit `null`, circled badge glyphs unresolved on the batch), pool
     record quoted, CHANGED verdicts naming every differing field plus a
     "checked and not a difference" list;
   - **no record edits were needed** — the deliverables were already complete; nothing
     was edited in `b5ccg/resources/`, census, effect data, Java, or any transcript.
   - Cosmetic note (no action): the records' reading-method sections name the crops
     directory `.agent/CARD-TEXT/.work-b36/` (the author's batch-36 working dir) even
     though these are b35 cards; recorded in the B5-0088 report's provenance crossover.
8. **Post-change gate** (fresh private out dir `out_gate_cardtext_B5-0087_run2`, no
   concurrent compile/java process — verified immediately before launch):
   **GATE_EXIT=0**, failing-name set **{} (empty)**. 40/40 gate classes, 5/5 tooling
   probes. Comparison by failing-name set against the captured baseline {test-param-guard}:
   the only delta is the predicted self-heal (row OPEN → `ledger-query -Status OPEN`
   lists B5-0087 → probe passes). No unrelated red appeared at any point.

## Acceptance

- One `.agent/CARD-TEXT/<premiere-id>.md` per listed card: **10/10**.
- Printed rules text transcribed verbatim with flavour separated: verified (2 full
  reads + 8 structural).
- Every printed number and printed trait recorded: verified, including unresolved
  regions recorded rather than guessed.
- Pool record quoted in each: verified 10/10.
- MATCH/CHANGED/INCONCLUSIVE verdict naming every differing field: 10/10 CHANGED.
- No pool, census or effect-data file edited: confirmed (session touched only ledger
  status/Report cells via sanctioned paths, claim, heartbeat, this report).

## Known red outside this row (observation, not touched)

`check-citations.ps1` exits 1 on 6 PRE-EXISTING unresolved RB: references in
`docs/DECISIONS.md` (~lines 2997-3166: `RB:IV/targeting-conflicts` ×3,
`RB:III/conflict-participation` ×3). Not repaired by this session; left as recorded.

## Close-out

- Row flipped **DONE** via `flip-ledger.ps1` (this report on disk first); flip verified
  by re-reading the row from disk; Report cell set to this file; Claim cell `-`.
- Claim file deleted after the disk verification; heartbeat set idle with no live claims.
- Contracts run after claim release per STEP 9: `run-dup-census.ps1`,
  `check-citations.ps1` (6 pre-existing refs above), `lint-ledger.ps1` — concrete
  results appended below before this session ends.
- Re-census via `run-queue.ps1 -DryRun`.

## Contract results (measured after claim release)

- `run-dup-census.ps1`: exit 0 — "PASS / duplicate-ID census: 0 duplicate task IDs".
- `check-citations.ps1`: exit 1 — the 6 pre-existing unresolved refs named above only
  (2 unique refs × 3 occurrences, all in `docs/DECISIONS.md`); no new unresolved
  citation introduced by this session.
- `lint-ledger.ps1`: exit 0 — "LEDGER LINT PASS (127 rows in table)".
- `run-queue.ps1 -DryRun`: exit 0 — "Queue drained: no OPEN task without a live claim."
  Correct mid-sequence state: B5-0093/B5-0100 are still BLOCKED pending their authorized
  re-runs; no OPEN row exists to offer.
- Out dirs `out_gate_cardtext_B5-0087*` removed after recording (gate evidence preserved
  in the two gate logs at `C:\Users\Tiwa Pene\AppData\Local\Temp\opencode\gate_B5-0087*.log`
  and the per-class logs were deliberately not kept).

Next: B5-0093 (`card-text/b41`), then B5-0100 (`card-text/b48`), same procedure.
