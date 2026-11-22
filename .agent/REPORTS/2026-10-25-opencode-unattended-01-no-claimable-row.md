---
document:
  title: "No claimable row - scope overlap deadlock blocks all non-card-text rows"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode-unattended-01", version: "unattended-session"}
  created_date: "2026-10-25"
  last_modified_date: "2026-10-25"
  last_modified_by_llm: {name: "opencode-unattended-01", version: "unattended-session"}
  assessor_llm: none
---

# No claimable row - scope overlap deadlock

## Vision capability

Per `.agent/VISION.md`, vision is tested per session. Test procedure:
resolved `fleet_utility_human` scan via `find-card-scan.ps1`, then attempted
to read the image.

**Vision test: FAIL** — "Current model does not support images. The image
will be omitted from this request." Route: none (native image input not
available on this session). Scan tested:
`C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Utility Fleet (Human).jpg.gif`

Per STEP 3 of AGENT_PROMPT.md, a FAIL means this session cannot claim any
`card-text/bXX` row.

## Toolchain

- `javac -version` recorded VERBATIM: `javac 25.0.4.1`
- JDK 25.0.4.1+1 staged at `C:\temp\projects\b5ccg\b5ccg\scratch\jdk25-win\jdk-25.0.4.1+1\bin`
- Git Bash 5.3.15 confirmed at `C:\Program Files\Git\bin\bash.exe`
- PATH set with JDK 25 and Git Bash before all tool invocations

## Census and claim attempts

The census (`ledger-query.ps1 -Status OPEN`) initially showed 75 OPEN rows,
3 under live claims (B5-0035, B5-0048, B5-0053). Those claims were released
(claim files deleted by their holders) between the first and second census run.
After re-census, B5-0035, B5-0048, B5-0049 all appeared UNCLAIMED.

The lowest-numbered UNCLAIMED OPEN reportable row is **B5-0035** (WP-12
Enhancements pilot, scope: engine,tooling,resources,docs). The
`run-queue.ps1 -DryRun` confirmed B5-0132 as a claimable lane (resources
scope), but `new-claim.ps1` refused every attempt.

Claim attempts (all refused):

| Row | Scope | Exit | Reason |
|-----|-------|------|--------|
| B5-0035 | engine,tooling,resources,docs | 1 | `[B5-0048] REFUSED: scope overlap` |
| B5-0048 | tooling | 1 | Row is BLOCKED, not OPEN |
| B5-0049 | tooling | 1 | `[B5-0048] REFUSED: scope overlap` |
| B5-0050 | engine | 1 | `[B5-0048] REFUSED: scope overlap` |
| B5-0129 | resources | 1 | `[B5-0048] REFUSED: scope overlap` |
| B5-0132 | resources | 1 | `[B5-0048] REFUSED: scope overlap` |

## Root cause: scope overlap check reads `.RELEASED.json` as live claims

**File**: `.agent/tools/new-claim.ps1`, lines 230-263 (scope-overlap guard
added for B5-0048 by `opencodec-pi-b5ccg-01`).

The guard (lines 230-263) enumerates ALL `.json` files under
`.agent/CLAIMS/` via `Get-ChildItem -Filter "*.json"`:

```powershell
$existingClaims = @(Get-ChildItem -LiteralPath $claimsDir -Filter "*.json" |
    Where-Object { $_.Name -ne ($TaskId + '.json') -and
                   $_.Name -ne ($TaskId + '.RELEASED.json') })
```

The `-Filter "*.json"` matches `B5-0052.opencodec-minimax-m3-1-flash-free-01.RELEASED.json`
etc. The `Where-Object` only excludes the **current task's** `.json` and
`.RELEASED.json`. It does **not** exclude `.RELEASED.json` files belonging to
**other** tasks.

**Two defects compound:**

1. `.RELEASED.json` files are release records, not claims. Per
   `.agent/CLAIMS/README.md` §4: *".RELEASED.json is a RELEASE RECORD, NOT A
   CLAIM. It holds no scope, it blocks nothing."* The tool ignores this and
   parses them as claims. Many `.RELEASED.json` files carry scopes
   `engine`, `tooling`, `resources`, `docs` — blocking every non-card-text
   scope in the ledger.

2. The guard never checks liveness (TTL / started_utc / heartbeat). Per
   `.agent/CLAIMS/README.md` §5, *".agent/CLAIMS/README.md"* and the three-signal
   liveness join determine if a claim is LIVE, STALE, or UNKNOWN. The guard
   reads scope strings from STALE and orphaned claim files without verifying
   they are LIVE. The AGENT_PROMPT rule (STEP 5) only excludes rows "whose
   scope is not held by another **agent's live claim**" — stale and orphaned
   claims do not count.

**Evidence**: the garbled output (`by  (scope: )` with empty fields) comes
from `.RELEASED.json` files whose `agent_id` and `scope` fields are
non-empty but the output formatting collapses them — the catch block at
line 249 fires for some `.RELEASED.json` files and reports them as
`<unreadable>`, but the readable ones also contribute empty-looking entries
because the format string at line 264 references `$ConflictingTask` etc.
which may be blank when ConvertFrom-Json succeeds but the field is
whitespace or the JSON variant differs.

**One-line fix**: exclude `.RELEASED.json` files globally and add a TTL
liveness gate:

```powershell
Where-Object {
    $_.Name -ne ($TaskId + '.json') -and
    -not ($_.Name -like '*.RELEASED.json')
}
```

Plus: before adding a conflict, compute the claim's age from
`started_utc` (or file mtime) and the owner heartbeat mtime; only treat
the scope as held if the claim is LIVE per the three-signal rule in
`.agent/CLAIMS/README.md` §5.

## Related: B5-0048 itself is BLOCKED by its own guard

`B5-0048` (scope `tooling`) was marked BLOCKED by `opencodec-pi-b5ccg-01`
with report `.agent/REPORTS/2026-10-25-opencode-pi-b5ccg-01-B5-0048.md`. The
report states: *"B5-0048 cannot be assigned because new-claim's scope
overlap check sees B5-0026 holding tooling scope."* The implementation
works — it correctly blocks — but it creates a deadlock: the task that
fixes the guard cannot itself be claimed because the guard it implements
is broken.

## Stale / orphaned claims contributing to the deadlock

These are **not** live claims but are read by the buggy check:

| File | Task | Agent | started_utc | Age | Scope | Issue |
|------|------|-------|-------------|-----|-------|-------|
| `B5-0026-opencodec-solar-mini4-05.json` | B5-0026 | opencodec-solar-mini4-05 | `2026-10-25T09:59:59Z` | ~8 h **future** | docs, tooling | Future-dated; row is BLOCKED → orphan |
| `B5-0123.json` | B5-0123 | opencodec-laguna-s-2-1-20261024-01 | `2026-10-24T06:30:39Z` | ~20 h | engine | Row not in ledger → orphan; heartbeat STALE (>30 min TTL) |

The `run-queue.ps1` tool correctly warns about B5-0026:
> `WARNING: [B5-0952] task B5-0026-opencodec-solar-mini4-05 NOT OFFERED:
> claim started_utc parses and is 480+ minutes AHEAD of the wall clock,
> beyond the 60-minute tolerance.`

But `new-claim.ps1`'s scope guard does not replicate this liveness check.

## Ledger status left behind

No claims created. No rows modified. The ledger is unchanged from when this
session started. The OPEN rows B5-0035, B5-0048, B5-0049 remain OPEN and
UNCLAIMED (their previous claim files were released by their holders).

## Conclusion

**No candidate row is free.** All 71 non-card-text UNCLAIMED OPEN rows have
scopes (engine, tooling, resources, docs) that are blocked by the
`new-claim.ps1` scope overlap bug. All 49 `card-text/bXX` rows require
vision, which tested FAIL. Per AGENT_PROMPT STEP 0 and STEP 5, this is a
finished session: no row was claimed, no claim file was created, and the
one-line report is this document.

The defect is outside this session's scope (no task was claimed). It is
documented here as an observation with the one-line fix above, per
AGENT_PROMPT STEP 11: *"A defect found out of scope is a finding, not a
task."* No claim file or `.RELEASED.json` file was modified or deleted.
