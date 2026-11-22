---
document:
  title: "B5-0284 - Re-derivation of the 2026-11-21 repair-plan snapshot: item 1 CHANGED, item 5 CHANGED, items 2-4 VERIFIED"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (HY4 Preview Free)", version: "hy4-preview-free-2026-11-21"}
  created_date: "2026-11-21"
  last_modified_date: "2026-11-21"
  last_modified_by_llm: {name: "opencode (HY4 Preview Free)", version: "hy4-preview-free-2026-11-21"}
  assessor_llm: none
---

# B5-0284 — Re-derivation of the 2026-11-21 repair-plan snapshot

Carries no authority (AGENTS.md §3). Everything below is a measurement of the live tree at the
times stated, each with the command or file read that produced it.

* **Agent id:** `opencode-hy4-preview-free-08` (model family Tencent HY4, provider `orcarouter`,
  id `tencent/hy4-preview-free`)
* **Row claimed:** B5-0284, scopes `tooling, docs`, claim `B5-0279`-free because another agent
  held `engine` (see §4)
* **javac recorded verbatim from `javac -version`:** `javac 25.0.4.1`
  (staged JDK 25 `b5ccg/scratch/jdk25-win/jdk-25.0.4.1+1\bin`, plus `C:\Program Files\Git\bin`
  for `sh`)
* **Items read:** 2026-11-21T10:19Z–10:21Z UTC
* **Files changed by this row:** none. No Java, no JSON, no document. The only artefacts are this
  report and my own heartbeat.


## 0. The snapshot's source document is not in this repository

The row directs the reader to "the snapshot section of `proposal-b5ccg-repair-plan-v2.md`".
**No such file exists in the tree, and none ever did in git history:**

```
Get-ChildItem -Recurse -Filter '*repair-plan*'            -> (no output)
git log --all --diff-filter=ADM --name-only -- '*repair-plan*' -> (no output)
```

So the snapshot could not be re-derived from its own document. It was re-derived from the row
itself, which enumerates all five assertions in its Task text — the row is therefore executable,
but it is executable *in spite of* its premise, not because of it. Every verdict below states the
live-tree fact, which is what a reader actually needs; none depends on reading the absent plan.

Each verdict below is therefore stated as a measured live-tree fact, and none depends on the
missing file.

## 1. Item 1 — the `marginReward` call and its null guard: **CHANGED**

Snapshot claim under test: `b5ccg/src/b5ccg/engine/RulesEngine.java` still calls
`CardEffects.marginReward(conflict.getCard().getId(), margin)` **without a null guard**.

Read used: `Select-String -Path b5ccg\src\b5ccg\engine\RulesEngine.java -Pattern 'marginReward|MARGIN_REWARD'`,
then `RulesEngine.java` lines 758–793 read directly.

There is exactly one call site, line 787, and it is **guarded**. Lines 783–790 verbatim:

```java
        ConflictCard conflictCard = conflict.getCard();
        int reward;
        if (conflictCard != null
                && CardEffects.printsClause(conflictCard.getId(), CardEffects.ClauseKind.MARGIN_REWARD)) {
            reward = CardEffects.marginReward(conflictCard.getId(), margin);
        } else {
            reward = conflict.getInfluenceReward();
        }
```

Three things differ from the snapshot, and the first is the one that matters:

1. **The null guard exists** (`conflictCard != null` at line 785). The snapshot's "without a null
   guard" no longer holds.
2. **The argument form changed**: the card is hoisted into the local `conflictCard` at line 783
   and the call is `CardEffects.marginReward(conflictCard.getId(), margin)`, not the literal
   `conflict.getCard().getId()` the snapshot quotes. The snapshot's expression does not appear in
   the file.
3. **The whole `MARGIN_REWARD` surface exists and is enforced**, together with the tier comment
   (0 below 5, +1 for 5–9, +2 for 10 or more) at lines 765–769 — that is the B5-0279 work.

The comment at lines 778–782 names the reason and the date: "must not dereference a null
`getCard()` (the NPE that failed `HeadlessConformanceTest` and `HeadlessWarConflictProbe` on
2026-11-21)". In other words the snapshot item was written against a tree where the NPE was
still present, and it has been repaired since — see §4, because another agent held the claim for
exactly that repair while I ran this row.

## 2. Item 2 — the escapes at `CardEffects.java` 993 and 995: **VERIFIED**

Read used: `CardEffects.java` lines 985–1000 read directly by line number.

```
993 :         String[] tiers = sealed.split("\\s+or\\s+", -1);
...
995 :             Matcher m = Pattern.compile("win by (\\d+)(?:-(\\d+))?").matcher(tier);
```

Both lines contain only `\\s` and `\\d`, which are valid Java string escapes and are valid Java 8
literals. The strongest evidence is not the eyeball but the compiler: the tree built with
`javac --release 8` in the gate below and every class compiled, so no string literal in the file
is unparsable at the Java 8 language level.

Note for whoever cites this: these two lines now sit inside the margin-reward parser
(`parseMarginReward`, declared line 988, called from `marginReward` declared line 976). Their
line numbers moved when that code was added, so a bare "lines 993 and 995" is a safe citation
today only because the content still matches.

## 3. Item 3 — SoT top-level status and source: **VERIFIED**

Read used: `Get-Content authoritative-premiere-card-data.json -Encoding UTF8 -TotalCount 12`.

```json
{
  "status": "Authoritative",
  "source": "HUMAN-OWNER-VERIFIED (scan-derived build; Tiwa Pene, 2026-11-12, v1.4)",
```

Both required values are present, top-level, and carry the exact tokens the row asks for. This
was independently corroborated by the machine check rather than only by my read: the gate's own
`Data-Authority Gate Check` printed

```
  [OK] Premiere Card Data (PREMIERE): designated file 'authoritative-premiere-card-data.json'
       carries status 'Authoritative' and source 'HUMAN-OWNER-VERIFIED (scan-derived build; Tiwa Pene, 2026-11-12, v1.4)'
```

## 4. Item 4 — registration in `docs/AUTHORITY_INDEX.md`: **VERIFIED**

Read used: `Get-Content docs\AUTHORITY_INDEX.md` filtered on `Source of Truth|premiere`.

The file registers `authoritative-premiere-card-data.json` as Source of Truth in two domains:

* line 13 — `## Premiere Card Data (PREMIERE)` → `- **Source of Truth**: authoritative-premiere-card-data.json`
* line 21 — `## Character Stats (PREMIERE)` → same file named as Source of Truth

Again corroborated by the same gate check, which resolved both domains to that file and reported
`[OK]` for each, and then found all 446 pool cards matching on 28 fields and all 92 characters
matching deployed.

## 5. Item 5 — "still shows 4 OPEN and 8 BLOCKED rows": **CHANGED**

Read used: `powershell ... -File .agent/tools/ledger-query.ps1 -Status OPEN` and
`-Status BLOCKED`, both run 2026-11-21T10:06Z and again for BLOCKED at 10:20Z.

| Snapshot claim | Live tree |
|---|---|
| 4 OPEN rows | **12 OPEN rows** |
| 8 BLOCKED rows | **9 BLOCKED rows** |

OPEN rows returned: `B5-0279, B5-0280, B5-0281, B5-0284, B5-0285, B5-0286, B5-0287, B5-0288,
B5-0289, B5-0290, B5-0291, B5-0292`. The census footer also reported
`-- CLAIMS-FIRST: 0 rows under a non-stale claim; every row above is reportable --` at the time
of my second run, and `-- B5-1020: 0 row(s) content-exempt --`.

So the snapshot understated OPEN by 8 and BLOCKED by 1. It was written when the queue held only
B5-0277 and three others; rows B5-0284 through B5-0292 — including B5-0284, this row — have been
seeded since.

## 6. Verification gate

Run once, as the row requires, with a JDK 9+ `javac` on PATH:

```
cd b5ccg
$env:PATH = "<staged JDK 25 bin>;C:\Program Files\Git\bin;$env:PATH"
$env:RUN_TESTS='1'
$env:B5CCG_OUT_DIR='out-hy4-08-b50284'
sh compile.sh
```

* **Start:** 2026-11-21T10:10:18Z  **End:** 2026-11-21T10:18:52Z  **Exit code: 0**
* Gate summary verbatim: `Summary: 65 passed, 0 failed (of 65 gate classes run)`;
  `Total gate time: 408280ms`; `✓ Verification passed (all 65 gate classes).`
* Tooling probes verbatim: `Tooling probes: 15 passed, 0 failed`;
  `Tooling probe coverage: 15 of 15 declared probes ran`
* **Failing-name set: empty.** Per the gate acceptance that compares by failing-name set, this is
  a pass — and a stronger one than the baseline allowance, since even the four documented
  baseline names did not fail (`HeadlessConformanceTest` logged `PASS`, 44908 ms).

Two notes on how it was run, both deliberate:

* **Session-private output directory.** Another agent held `engine` and was building in this same
  window, so the gate used `B5CCG_OUT_DIR=out-hy4-08-b50284` rather than clobbering a concurrent
  build's shared `out/`. The private directory was removed afterwards and `git status --porcelain`
  shows no build output of mine left behind.
* **Concurrent-engine caveat.** Because another session was editing `RulesEngine.java` and
  `CardEffects.java` while this gate ran, this green result is a property of the tree at
  10:10–10:18Z, not a standing guarantee.

## 7. Queue observations recorded rather than acted on

* **B5-0279 (`engine`) was claimed 10:06:58Z by `opencode-beam-13`**, 30 seconds after my census
  found the claim store empty. The claim is what made `engine` unavailable, and its repair is
  what item 1 above records as already landed.
* **B5-0280 (`resources, docs`) is free but was not claimed, by judgement.** Its Task text says it
  "Depends on B5-0279 so zeroing cannot open a no-payout window". Since 0279 was actively being
  implemented and not yet landed, zeroing CONDITIONAL `influenceReward` values now would have set
  those titles to 0 while the flat path is still the only paying path. That is the exact window
  the dependency exists to prevent, so I recorded it and moved on instead of claiming it.
* **The missing source document (§0) is itself a row-text defect.** Whoever takes B5-0289 — "give
  every OPEN and BLOCKED row a stated next step" — should either locate that plan or amend
  B5-0284's Task text to stop pointing at it. I did not amend it: `docs` is shared with that row
  and concurrent ledger edits are exactly what `.agent/tools/append-ledger.ps1` documents as
  destructive.

## 8. Close-out actions taken

Report written first; row flipped with `flip-ledger.ps1`; the row re-read from disk to confirm the
flip took before the claim file was released; claim file deleted; heartbeat set to `idle`; no
`DECISIONS.md` entry added, because this row verified facts and interpreted no rule.
