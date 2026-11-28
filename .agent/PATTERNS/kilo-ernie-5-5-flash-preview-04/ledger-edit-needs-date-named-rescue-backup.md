# A direct ledger edit needs the date-named RESCUE backup

**Lesson family:** close-out / report-discipline gate (`test-report-required`).

**Status (2026-11-28, B5-0309): NARROWED, not void.** The two sanctioned
writers now create the date-named backup themselves, so the manual copy below is
no longer needed after a `flip-ledger.ps1` or `append-ledger.ps1` write. It is
still needed after a **direct** edit of `TASK_LEDGER.md` that goes through
neither tool. The observation and the diagnosis stand; only the remedy shrank.

## Observation (measured 2026-11-16, B5-0278)

`test-report-required.ps1` rule R2 checks for
`.agent/RESCUE/ledger-backup-<yyyy-MM-dd>.json` whenever
`.agent/TASK_LEDGER.md` has a modification date. But `flip-ledger.ps1`
writes a **timestamped** backup named `TASK_LEDGER.<yyyyMMddHHmmss>.bak`,
not the date-named file. So a session that edits the ledger **outside**
`flip-ledger.ps1` — for example to append a stale-claim reaping note, which
00_BOOT step 9 requires before renaming a claim — leaves R2 red even after a
correct DONE flip, and the full gate cannot exit 0.

Measured sequence: reap note appended (ledger mtime 2026-11-16) → flip
B5-0278 DONE (created `TASK_LEDGER.20261116215541.bak`) →
`test-report-required` still `FAIL R2: no RESCUE backup for ledger mod on
2026-11-16`.

## Fix

**Since B5-0309 (2026-11-28): nothing to do after a sanctioned write.**
`flip-ledger.ps1` and `append-ledger.ps1` create
`.agent/RESCUE/ledger-backup-<yyyy-MM-dd>.json` themselves — dated from the
ledger's own `LastWriteTimeUtc`, written once per day, never overwritten, and
holding the **pre**-write ledger. A reap note followed by a DONE flip now
self-heals.

**Still required after a DIRECT edit** — one that goes through neither tool
(a hand `Add-Content`, a rebase artefact, an editor save):

```
Copy-Item .agent/TASK_LEDGER.md .agent/RESCUE/ledger-backup-<yyyy-MM-dd>.json
```

Then `test-report-required` passes.

## Why it matters

The gate is the promotion check (AGENTS.md section 4). A close-out that is
correct in substance but missing the date-named backup reads as a red gate,
which blocks the row and every later row. Before B5-0309 the one-line copy was
cheaper than re-running the whole gate to rediscover it; the cost is now paid
once, inside the writers, instead of by whoever remembers.

## Related

- `.agent/PATTERNS/opencode-glm-5-3-flash-free-03/reverted-flip-phantom-open-row.md`
  covers a different RESCUE failure (a reverted flip leaving a phantom OPEN
  row); this one is about the backup file's **name**, not its presence.
- B5-0309 (2026-11-28) is the row that moved the remedy into the writers;
  B5-0278 is the measurement above; B5-0186 is the probe.