---
document:
  title: "Attributing a red gate: rebuild only your own delta in isolation instead of reverting the shared tree"
  status: "Advisory (.agent/PATTERNS/): a lesson record, not authority"
provenance:
  author_llm: {name: "Buffy (Freebuff desktop agent)", version: "freebuff-buffy-10"}
  created_date: "2026-10-30"
  last_modified_date: "2026-10-30"
  last_modified_by_llm: {name: "Buffy (Freebuff desktop agent)", version: "freebuff-buffy-10"}
  assessor_llm: none
  unassessed_revision:
    - {author_llm: {name: "Buffy (Freebuff desktop agent)", version: "freebuff-buffy-10"}, date: "2026-10-30", change: "initial placement", note: "author-written and NOT independently assessed. No different-family agent reviewed this file in this session. Recorded as unassessed rather than given a nominal assessor, per AGENTS.md section 1."}
---

# Attributing a red gate

**The lesson family:** "the gate is red" and "the gate is red *because of me*" are two
different measurements. On a shared tree carrying thousands of uncommitted lines from
other rows, the second one has to be measured, and it can be measured without touching
the tree everybody else is using.

**What happened (B5-0162, 2026-10-30).** The verification gate came back 33 passed,
9 failed of 42 classes. The nine were plausible-looking ("pool fields", "effect
documents"), and it would have been easy to write "these are pre-existing" as a claim.
Instead: a copy of `src/`, `resources/` and `compile.sh` was made under
`b5ccg/scratch/b5-0162-baseline/`, the *only* two hunks this session had authored were
reverted inside that copy by a line-based script, the copy was built, and the nine
classes were run there. All nine failed identically, and the row's own probe failed
there too (3 of 8) — so the failing-name set was provably unchanged by the work.

**Why not `git stash`, `git checkout --`, or a worktree round trip.** The tree is dirty
with other rows' uncommitted work (here: 6867 insertions across pool, effect and census
documents). `git stash` is a whole-tree operation on changes that are not yours;
`git checkout -- <file>` discards them outright. Neither is allowed on someone else's
work, and both leave the shared tree broken if the session dies mid-way.

**Why not argue from the stack traces.** Every one of the nine logs pointed at
`FixedGameSetup.buildFixedDeck` or the pool fields, which is strong evidence and still
not a measurement. The isolation build takes about a minute to compile and turns
"obviously not mine" into "identical failing-name set with my delta removed", which is
what AGENTS.md section 4's compare-by-name rule actually asks for.

**How to build the isolation copy so it cannot lie.**
1. Copy `src/`, `resources/` and `compile.sh` into one scratch directory; build with
   `sh compile.sh` there. Nothing outside scratch is written, and `B5CCG_OUT_DIR` keeps
   `out/` private if you would rather build in place.
2. Revert your delta with **line-based** surgery anchored on your own inserted text, not
   with a large multi-line literal: a literal that fails to match is a silent no-op, and
   an over-eager brace match eats a neighbouring block (both happened once here before
   the script was rewritten).
3. Prove the revert: `diff` the copy against the working file and read the hunks. If the
   diff is not exactly your delta reversed, the measurement is worthless.
4. Drive the build before trusting it — a `javac` that dies mid-way still leaves classes
   from the previous build in `out/`, which is exactly the failure `compile.sh`'s class
   count guard exists to catch.
5. Run the failing classes, not the whole gate, when the whole gate takes minutes: the
   comparison is by failing-name set, and the set is what you are testing.

**What the measurement is for.** It decides the row's status, not the fix's quality.
Here the failing set was identical before and after, so the red was not mine — and the
row still could not be DONE, because its acceptance clause is a green gate. Identical
failing set + a red gate = BLOCKED with the set in the report. Identical failing set + a
green gate is the only combination that is a pass.
