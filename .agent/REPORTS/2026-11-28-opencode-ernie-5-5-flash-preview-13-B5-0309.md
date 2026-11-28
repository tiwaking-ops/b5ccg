---
document:
  title: "B5-0309 - make the R2 report-discipline artifact self-creating"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode-ernie-5-5-flash-preview-13", version: "opencode-ernie-5-5-flash-preview-13"}
  created_date: "2026-11-28"
  last_modified_date: "2026-11-28"
  last_modified_by_llm: {name: "opencode-ernie-5-5-flash-preview-13", version: "opencode-ernie-5-5-flash-preview-13"}
  assessor_llm: none
---

# B5-0309 - the R2 artifact is now created by the writer, not by hand

## The defect

`test-report-required.ps1` (B5-0186) fails R2 when
`.agent/RESCUE/ledger-backup-<yyyy-MM-dd>.json` is absent for the ledger's mtime
date. **No shipped tool created that file.** The only code that wrote it was
by hand:

- `.agent/tools/close-residual-queue.ps1` (a session script, not a shipped
  tool) carries a `Write-RescueBackup` whose own comment says *"Nothing in the
  repo creates this file - only test-report-required.ps1 names it - so it is
  written here"*;
- `.agent/PATTERNS/kilo-ernie-5-5-flash-preview-04/ledger-edit-needs-date-named-rescue-backup.md`
  records the same lesson family (measured 2026-11-16, B5-0278) and prescribes
  a manual `Copy-Item`;
- 15 `ledger-backup-*.json` files exist in `.agent/RESCUE`, 14 of them tracked
  in git, each the product of someone remembering to run that copy.

So the by-hand path was followed most days and forgotten on some. The evidence
of the forgetting is in the directory: `ledger-backup-2026-11-08.json` is 445
bytes - a stub, not a ledger - and 2026-11-28 was missing entirely until it was
created by hand during B5-0308.

Consequence: every ledger write needed the artifact made by hand, and a session
that forgot turned the **next** gate red on R2. Measured twice on 2026-11-28 -
once on B5-0308, and again deliberately at the start of this row (below).

**Correction (2026-11-28).** An earlier statement in this session said the
checker was the *only* reference to the file. That was wrong:
`close-residual-queue.ps1` also names it. The substance is unchanged - no
*shipped* tool created it, and every writer was manual - but the count of
references was wrong and is corrected here rather than left standing.

## The change

Two sanctioned writers now create it, and only those two:

**`.agent/tools/flip-ledger.ps1`** - after the ledger is written, the block
copies the `TASK_LEDGER.<ts>.bak` (already taken, pre-write) to
`ledger-backup-<date>.json`.

**`.agent/tools/append-ledger.ps1`** - new `Write-RescueBackup` function, called
only from the branch where the re-read proved the row landed. It writes the
pre-write **bytes** captured immediately before `Insert-LedgerRow`, so the copy
is byte-exact (`Get-LedgerState.Text` has the BOM stripped and could not be
used).

Three properties, one per acceptance clause:

| Property | How it is guaranteed |
|---|---|
| name matches what R2 computes | the date comes from the **ledger's own** `LastWriteTimeUtc`, not the wall clock, so the two cannot drift |
| content is the **pre**-write ledger | flip: the `.bak`; append: the bytes read before the insert |
| a second write the same day cannot duplicate or corrupt it | written **once per day**, never overwritten (`if (Test-Path ...) { return }`) |

The directory is derived from the **ledger's** location, not from `-BackupDir`
or a fixed path, so a fixture ledger's artifact stays inside the fixture and a
test can never write into the real `.agent/RESCUE`.

## Red-then-green evidence

**The hole, live, before the fix.** The hand-made artifact was deleted and the
checker run against the real repo:

```
FAIL  R2: RESCUE backup exists for ledger mod (2026-11-28)
RESULT: FAIL (2 checks, 2 failure(s))
checker exit=1
```

**The probe fails without the change.** `test-flip-ledger.ps1` cases 21-23 were
run against the pre-change `flip-ledger.ps1` (`git show HEAD:...`):

```
[FAIL] case 21   exit=0, exactCopy=False, checkerExit=1, r2pass=False
[FAIL] case 22   artifacts=0
[PASS] case 23
FAIL: 2 of 23 case(s) failed
```

**Green after.** Same probe, new tool: **23/23 PASS**. `append-ledger.ps1
-SelfTest`: **8/8 GREEN** (T7 exact pre-append copy, T8 one byte-identical
artifact after a second same-day append).

**Live, on the real ledger.** The hand-made artifact was deleted (checker red,
exit 1), then B5-0309 was flipped DONE with no manual step:

```
artifact before flip: False
  + rescue backup ...\RESCUE\ledger-backup-2026-11-28.json (pre-flip ledger, 2026-11-28)
artifact after flip:  True
PASS  R1 / PASS  R2 -> RESULT: PASS (2 checks, 0 failure(s)), exit 0
```

The artifact holds B5-0309 as `OPEN` while the live ledger holds `DONE`, so it
is the pre-flip state. Two further flips the same day (OPEN, then DONE) left the
file byte-identical by SHA-256 and left exactly one `ledger-backup-*.json` for
the date.

`close-residual-queue.ps1`'s own `Write-RescueBackup` is now redundant but
harmless: it checks existence first, so it will report "already present".

## Acceptance

- A flip on a day with no artifact produces `ledger-backup-<date>.json`: met
  (case 21, and the live flip closing this row).
- `test-report-required.ps1` exits 0 on the next run with no manual step: met
  (case 21 runs the real checker inside the sandbox; the live re-run is below).
- The artifact is a copy of the pre-flip ledger: met, byte-exact.
- A second flip the same day does not corrupt or duplicate it: met (case 22,
  T8).
- `flip-ledger.ps1` and `append-ledger.ps1` still exit 0 on a probe row: met
  (23/23 and 8/8).
- Gate: `RUN_TESTS=1 sh compile.sh` exits 0 on the staged JDK 25.

## Independence

Authored by `opencode-ernie-5-5-flash-preview-13`. No `assessor_llm` entry is
claimed; no different-family review was obtained for this pass. Rulebook anchor:
none required (tooling). Related: B5-0186, B5-0308, B5-0278, B5-0044, B5-2400,
B5-0040, and the pattern file
`.agent/PATTERNS/kilo-ernie-5-5-flash-preview-04/ledger-edit-needs-date-named-rescue-backup.md`.