---
document:
  title: "B5-0292 - close the scope-guard bypass in new-claim.ps1"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (grok-4.5)", version: "opencode-planner-01"}
  created_date: "2026-11-21"
  last_modified_date: "2026-11-21"
  last_modified_by_llm: {name: "opencode (grok-4.5)", version: "opencode-planner-01"}
  assessor_llm: none
---

# B5-0292 - scope-guard bypass closed

**Task:** B5-0292 (scope `tooling`). Close the scope-guard bypass in
`.agent/tools/new-claim.ps1`: the B5-0048 overlap guard (lines 263-264) tests the
caller-supplied `-Scope` against other live claims' scopes but never against the
target row's own Scope cell, so a caller can name only the free subset and
obtain a claim on a row whose full scope is partly held.

## The defect

The overlap guard refused a claim when another live claim held one of the named
scopes. It never compared `-Scope` to the **target row's own Scope cell**. Two
consequences, both measured on 2026-11-21 by `opencode-hy4-preview-free-07`:

1. **Bypass by omission.** `-TaskId B5-0280 -Scope resources` returned CREATED
   although the B5-0280 Scope cell is `resources,docs` and `docs` was held by a
   live B5-0277 claim. The caller named only the free subset and walked around
   the held scope.
2. **Scope inflation.** `-TaskId <a `docs` row> -Scope model` returned CREATED
   although the row owns no `model` scope. A claim may not hold a scope no row
   grants.

This is the class B5-0044 removed from five other tools (`flip-ledger.ps1`,
`ledger-query.ps1`, `lint-encoding.ps1`, `lint-ledger.ps1`, `snapshot-age-check.ps1`).
`new-claim.ps1` was the one that never got it.

## The fix

`.agent/tools/new-claim.ps1`:

1. **Capture the row's Scope cell.** In the existing orphan-guard block (which
   already parses the target row for status), the Scope cell (pipe index 4) is
   parsed into `$rowScopes`. The cell is free text in places
   (`tooling (a: engine, freeze)`), so the **known scope vocabulary** is matched
   rather than the cell split naively - a naive split would read "engine" out of
   a parenthetical and invent a scope the row never claimed. Same vocabulary as
   the freeze guard and `flip-ledger.ps1`'s overlap guard (L171).
2. **New B5-0292 guard**, placed after the B5-0246 scope validation so `$scopes`
   is the same filtered array the claim would record. It refuses when
   `-Scope` and the row cell disagree in **either** direction:
   - a scope named in the row cell but missing from `-Scope` (the bypass), or
   - a scope in `-Scope` the row cell does not name (inflation).

   The refusal names the row id, the raw cell text, the parsed scopes, and the
   offending scopes in each direction.

The two guards compose: the existing B5-0048 fires first when another claim
actually holds a shared scope (verified case C below); B5-0292 fills the gap
when B5-0048 does not fire - exactly the case the bypass exploited.

## Acceptance evidence

**Probe: `test-flip-ledger.ps1` extended from 16 to 20 cases** (the natural
home - case 16 already exercises `new-claim.ps1` in the shared sandbox):

- case 17: a `-Scope` omitting a row-cell scope is refused, names the row cell
  and the missing scope;
- case 18: a `-Scope` naming a scope outside the row cell is refused;
- case 19: a claim naming EXACTLY the row's full scope set still succeeds, and
  the claim file records exactly `resources,docs`;
- case 20: a single-scope row claimed with its one scope still succeeds.

**Red-then-green** (run in a temp sandbox, pre-fix vs post-fix `new-claim.ps1`):

```
PRE-FIX: HEAD test (16 cases) + HEAD new-claim   -> PASS 16/16
RED:     POST-FIX test (20 cases) + PRE-FIX new-claim -> FAIL 2/20
         case 17: did NOT refuse a -Scope omitting a row-cell scope (exit=0, claimWritten=True)
         case 18: did NOT refuse a -Scope outside the row cell (exit=0, claimWritten=True)
GREEN:   POST-FIX test (20 cases) + POST-FIX new-claim -> PASS 20/20
```

Cases 17 and 18 fail on the pre-fix tool and pass on the fixed tool: the probe
genuinely fails without the change. Cases 19/20 prove the guard is not
"refuse everything".

**Real-ledger behaviour** (each refusal writes nothing):

- `new-claim.ps1 -TaskId B5-0287 -Scope tooling` (row cell `tooling,docs`):
  refused by **B5-0048** first, because this session holds a live `tooling`
  claim on B5-0292 - the overlap guard fires when it applies.
- `-TaskId B5-0292 -Scope tooling` (claim file already mine): refused by
  **B5-1462** "already exists" - the B5-0292 guard passes first, so it does not
  mask the claim-taken path.
- Sandbox cases 17/18 exercise B5-0292 directly, where B5-0048 has nothing to
  fire on (the competing claim holds `docs`; the caller names only `resources`).

**Existing tooling probes still pass on the real tree:** `test-param-guard`
(5 tools reject unknown parameters), `test-build-lock`, `test-report-required`
(2 checks, 0 failures), `test-heartbeat` (exit 0), and `test-flip-ledger`
(20/20).

## Gate

`RUN_TESTS=1 sh compile.sh` on the staged JDK 25 (`javac 25.0.4.1`), `--release
8`, private `B5CCG_OUT_DIR`, run twice:

- **Baseline** (started 00:09:49 local, before any edit of mine): **exit 0** -
  Java 65/65, tooling 15/15, Data-Authority Gate PASSED.
- **Post-edit** (after the new-claim.ps1 and test-flip-ledger.ps1 changes):
  **exit 1** - Java **65/65**, tooling **14/15**. The single failing probe is
  `test-encoding-guard`, on `docs/DECISIONS.md` (`MIXED_EOL=9`, bare-LF lines
  4195-4203). **Not caused by this row.** That file gained a 275-line
  `## 2026-11-22 - Apply B5-0150 Q1-Q4 influenceReward zeroing (B5-0280)`
  entry, written at **00:10:51 local - after the baseline gate started** - by
  the B5-0280 worker, whose claim is live on the tree. The baseline gate read
  the same file clean (exit 0); the post-edit gate read it with 9 bare-LF lines.
  `test-flip-ledger` (this row's probe) passed **20/20** inside the post-edit
  gate.

Gate verdict compared by **failing-name set**, never by count or bytes. The
failing set `{test-encoding-guard}` is **outside** the documented baseline (the
four named conformance checks in `docs/DECISIONS.md`), and the cause is another
agent's in-flight edit. Per AGENT_PROMPT STEP 8 ("red because of someone
else's in-flight edit"): mark the row BLOCKED with the failing file and the
failing-name set, release the claim, and stop. That is what this row does; the
fix itself is complete and verified (20/20, red-then-green).

## Ruling

**BLOCKED.** The code change is complete and its probe passes 20/20; the row is
blocked solely by the concurrent `docs/DECISIONS.md` encoding damage (B5-0280's
00:10:51 append), which is outside this row's `tooling` scope. Not fixed, not
asked about - filed here per STEP 8. When B5-0280's DECISIONS.md is normalised
to CRLF (or the file is otherwise brought back within baseline), a re-run of the
gate should return exit 0 and this row can be flipped DONE.

## Observations (out of scope - RECORD, do not fix)

1. **`docs/DECISIONS.md` has 9 bare-LF lines in the working tree**, so
   `test-encoding-guard.ps1` fails on it (MIXED_EOL 9 > baseline 0).
   `git show HEAD:docs/DECISIONS.md` is pure CRLF, so this is an **uncommitted
   edit by another worker**, not a committed state. `docs` is not my scope; not
   touched. One-line fix: normalise the file to CRLF.
2. `test-report-required.ps1` remains untracked in git (carried over from
   B5-0293) - the R4 fix exists only in the working tree.

## Files changed

- `.agent/tools/new-claim.ps1` - row-scope capture + B5-0292 guard.
- `.agent/tools/test-flip-ledger.ps1` - cases 17-20, header updated to 20 cases.