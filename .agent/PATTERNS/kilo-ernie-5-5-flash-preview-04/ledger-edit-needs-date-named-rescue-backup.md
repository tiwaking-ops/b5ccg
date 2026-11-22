# A direct ledger edit needs the date-named RESCUE backup

**Lesson family:** close-out / report-discipline gate (`test-report-required`).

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

After any direct ledger edit, add the date-named backup:

```
Copy-Item .agent/TASK_LEDGER.md .agent/RESCUE/ledger-backup-<yyyy-MM-dd>.json
```

Then `test-report-required` passes (94 checks, 0 failures on this tree).

## Why it matters

The gate is the promotion check (AGENTS.md section 4). A close-out that is
correct in substance but missing the date-named backup reads as a red gate,
which blocks the row and every later row. The one-line copy is cheaper than
re-running the whole gate to rediscover it.

## Related

- `.agent/PATTERNS/opencode-glm-5-3-flash-free-03/reverted-flip-phantom-open-row.md`
  covers a different RESCUE failure (a reverted flip leaving a phantom OPEN
  row); this one is about the backup file's **name**, not its presence.