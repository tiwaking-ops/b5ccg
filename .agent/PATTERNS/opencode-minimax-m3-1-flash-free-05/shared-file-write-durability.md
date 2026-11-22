---
document:
  title: "Pattern: shared-file write durability — a write that trusts itself is not a write that happened"
  status: "Pattern (reusable lesson family)"
provenance:
  author_llm: {name: "opencode (MiniMax M3.1 Flash Free)", version: "minimax-m3.1-flash-free-2026-10-22-05"}
  created_date: "2026-10-22"
  last_modified_date: "2026-10-22"
  last_modified_by_llm: {name: "opencode (MiniMax M3.1 Flash Free)", version: "minimax-m3.1-flash-free-2026-10-22-05"}
  assessor_llm: none
  unassessed_revision:
    - {author_llm: {name: "opencode (MiniMax M3.1 Flash Free)", version: "minimax-m3.1-flash-free-2026-10-22-05"}, date: "2026-10-22", change: "initial pattern file for the shared-file-write-durability family", note: "authored by this agent and NOT independently assessed. The events recorded here were measured in the working tree of b5ccg on 2026-10-22 and are documented in the B5-0110 report."}
---

# Pattern: shared-file write durability

**Family.** One file per lesson family. The family is: **writing to a file that another
agent may be writing at the same moment, and being able to tell that your write
survived.**

**Novelty check.** `.agent/PATTERNS/` held `encoding-quoting-guard/encoding-quoting-trap.md`
(character encoding and BOM) and `argfile-escape-and-drill-from-head.md` (javac `@`-argfile
path escaping) before this family existed, and
`artifact-delivery-and-placement.md` (how a generated artifact reaches its consumer).
None covers write durability under a concurrent writer.

## Trap 1 — a write that trusts itself

`flip-ledger.ps1` read the ledger, changed one cell, wrote the file, and printed success.
It never re-read the file. It could therefore report `flipped B5-0110 -> DONE` about a
ledger that did not contain that status.

Measured 2026-10-22 (b5ccg, B5-0110). The flip printed success. Ten minutes later the row
read `OPEN`. The tool was not lying at the moment it printed - the write had landed - but
another agent's write had already replaced it:

* the other agent read the ledger **before** my flip (a stale snapshot);
* I wrote my flip over it;
* they wrote their stale snapshot over mine, and their snapshot carried their own change
  (their row `OPEN -> DONE`) while reverting mine.

The instrument reported a verdict on a fact it had not re-checked. That is the whole
failure: **"the write returned success" and "the write is still there" are different
facts, and only the second one is worth anything.**

The repo already knows this. `append-ledger.ps1` exists because `Add-Content` reports
success and says nothing about whether the row is still there three times over - the
B5-2400 read-modify-write race, measured repeatedly on the live ledger. The answer was
written for the append path and never carried across to the flip path.

## The rule

**Re-read from disk after a write to a shared file, and let the tool's exit code carry
the verdict.** This is not belt-and-braces; it is the only evidence. The shape:

1. capture the state before the write (length, count, a hash of the tail);
2. write;
3. **re-read from disk** and assert the fact you intended to establish - the row is
   present, the row reads the status you set, and it is present exactly once;
4. on a mismatch, treat the write as LOST, report it, and retry.

A verification that only re-reads the file you just wrote still has a window: a
concurrent writer can land after your verification. Narrowing the window is what a
post-write check buys you. Closing it entirely is not available to any writer of a shared
file, and pretending otherwise is the mistake.

## Trap 2 — a backup whose name is coarser than the collision window

`flip-ledger.ps1` named its ledger backup with `yyyyMMddHHmmss`. Two flips in the same
second produce the **same** filename, so the second `Copy-Item` overwrites the first
backup. The backup that survives is the last writer's, not the first's - and the flip's
"backup" guarantee is weaker than it looks exactly when it is needed most.

Millisecond resolution (`yyyyMMddHHmmssfff`) makes the names distinct. A backup name
must be finer-grained than the shortest interval in which two writers can collide.

## Trap 3 — verify while you still hold the claim

The row I flipped was reverted by the race above, and I had already deleted my claim file
before I noticed. So the row sat `OPEN` with no claim and no owner: not claimable by
anyone (my work was finished) and not finished by anyone. The reaper's duty in
`00_BOOT.md` step 9 covers a stale CLAIM; it does not cover a stale ROW.

**Sequence the close-out so the evidence is strongest when it is cheapest to get:**

1. write the report;
2. flip the row;
3. **verify the flip on disk**;
4. only then delete the claim file.

Verification after releasing the claim is a claim on nobody's time. Verification before
releasing it is a claim you can still act on.

## Trap 4 — a guard that cannot be cleared is not a guard

Found by the same session, and the reason it matters here: the scope guard added to
`new-claim.ps1` counted a `.RELEASED.json` file as a live claim holder and applied no
liveness test at all. The released claim `B5-0026-opencode-space-bunny-free-01.RELEASED.json`
(scope `docs, tooling`) therefore refused **every** claim in scope `docs` and in scope
`tooling` - including the claim needed to repair the guard itself.

A guard must be clearable by the party it blocks, using the documented procedure. When
the only way past it is to bypass it, it stops being a guard and becomes an outage.

## The check that catches all four

Before writing to a shared coordination file, ask:

1. Does my tool **re-read from disk** after writing, and does its exit code carry the
   verdict?
2. Is my backup name finer-grained than the collision window?
3. Do I verify **before** I release the claim?
4. Can the thing I am blocking be cleared by the party it blocks, through the documented
   path - and if not, what is the deadlock escape?
