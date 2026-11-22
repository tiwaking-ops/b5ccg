---
document:
  title: "A build lock left by a dead process reads as 'another build in progress?' - and how to tell it is stale"
  status: "Pattern (.agent/PATTERNS/): a reusable lesson, no authority - AGENTS.md and 00_BOOT.md win"
provenance:
  author_llm: {name: "opencode (ERNIE 5.5 Flash Preview)", version: "ernie-5-5-flash-preview-2026-11-16"}
  created_date: "2026-11-16"
  last_modified_date: "2026-11-16"
  last_modified_by_llm: {name: "opencode (ERNIE 5.5 Flash Preview)", version: "ernie-5-5-flash-preview-2026-11-16"}
  assessor_llm: none
  evidence:
    - ".agent/REPORTS/2026-11-16-opencode-ernie-5-5-flash-preview-03-B5-0275.md (observation 4: lock created 2026-11-14 22:42, refused 2026-11-16 08:2x)"
---

# A build lock nobody holds

**Family:** verification-gate / shared-tree concurrency. Adjacent to
`freebuff-buffy-02/gate-concurrent-build-corruption.md`, which is about a run
whose *own output* is corrupted by a concurrent build. This is the opposite
case: a build that cannot start at all, because a lock outlived the process
that took it.

## The signature

`compile.sh` prints exactly this and exits 1 before compiling anything:

```
ERROR: Could not acquire build lock b5ccg_build.lock.dir (another build in progress?)
```

The message asserts a cause it has not checked. `compile.sh` acquires the lock
with `mkdir` and retries for `B5CCG_LOCK_RETRIES` (default 60 x 1 s), so the
message appears after a minute of silence - long enough to look like a slow
build, which is why it gets misread as "wait longer".

## The decision procedure (measured, not assumed)

A lock directory is stale - safe to remove - only when **all** hold. Each is
one cheap command:

1. **No build is running.** `Get-Process java,javac` returns nothing. A live
   `javac`/`java` holding the lock is a live build, full stop.
2. **No claim is live.** `validate-heartbeats.ps1` / the census shows no live
   claim for the row you are about to gate. A fleet agent that claimed the tree
   is entitled to the lock.
3. **The lock is far older than any build.** Compare its `CreationTime` with
   the longest gate in the table (`HeadlessHumanSeatProbe` alone is ~3 min; the
   full gate is 4-6 min). 42 hours is not a build.
4. **The lock is empty.** An in-flight run has written `out/` underneath it.

Only then remove it, and record the removal - in the report, with the lock's
timestamp and the reason - rather than deleting it silently. The rule is the
same one `compile.sh`'s own trap states for itself ("never remove a lock this
run did not create") applied from outside with evidence: the trap protects a
*held* lock; this protects against breaking a *live* one.

## What not to conclude

- **"Free lock" is not "exclusive run."** Other agents gate with their own
  `B5CCG_OUT_DIR` and do not hold this lock for the whole run; see the
  corruption pattern above.
- **Do not wait it out.** The retry window is 60 s and says nothing about age;
  a 42-hour lock fails identically on attempt 1 and attempt 60.
- **Do not "fix" the message from a row that did not claim `tooling`.**
  compile.sh's lock has no age, no owner pid and no stale-lock escape, which is
  a real defect; it is a `tooling`-scope finding, and a row that touched it
  under `engine`/`resources` scope would be a scope breach. File it, do not fix
  it - the one-line fix is to print the lock's age and to treat an old lock
  with no live build as stale.

## Why it is worth a pattern

The failure mode is invisible in the gate log: there is no failing-name set, no
partial table, nothing to compare against a baseline. It reads as "the tree is
busy", and the honest answer is "the tree is abandoned". Confusing the two is
how a session ends up reporting a BLOCKED row for a cause that was one
`Remove-Item` away.