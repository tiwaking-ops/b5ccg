---
document:
  title: "B5-0268 - Miagi Hidoshi and Drigo wired into CardEffects; the DECISIONS-append tool stops injecting CRLF"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (ERNIE 5.5 Flash Preview)", version: "ernie-5-5-flash-preview-2026-11-13"}
  created_date: "2026-11-14"
  last_modified_date: "2026-11-14"
  last_modified_by_llm: {name: "opencode (ERNIE 5.5 Flash Preview)", version: "ernie-5-5-flash-preview-2026-11-13"}
  assessor_llm: none
related_task: "B5-0268"
---

# Report: B5-0268 - the two owner-approved wirings and the tool defect

## What the owner approved

Three items, all approved 2026-11-13 without further decision needed:

1. wire Miagi Hidoshi (scaling Diplomacy) into `CardEffects`,
2. wire Drigo (enhancement cost reduction) into `CardEffects`,
3. fix the `new-decisions-entry.ps1` CRLF defect.

## What was wrong

Both cards were invisible to the engine. Each had an `effects-v0.json` entry
carrying `provenance.textSha256`, and nothing else. `effects-v0.json` is a
declarative document — no `GameEngine` / `RulesEngine` / `GameController` path
reads it (AUTHORITY_INDEX, Effect Data (v0)). What makes a card reachable is a
literal in `CardEffects`: `behaviourReferences()` walks the static tables and
returns the ids they name, and the census's `covered` flag must equal that set
(EffectCensusChecker, B5-0005).

So "has an effect entry" and "is wired" were the same-looking thing from the
data file and completely different things from the engine. Both cards sat on the
wrong side of that line.

## What changed

### CardEffects

Registered both as printed clauses in `BEHAVIOUR_CLAUSES`:

```java
clause("char_miagi_hidoshi",
    ClauseKind.STAT_MODIFY, 1,
    "For every 2 influence you apply, Miagi Hidoshi gains +1 "
    + "Diplomacy for the rest of the turn, up to a maximum ability "
    + "of 10 Diplomacy.");
clause("char_drigo",
    ClauseKind.COST_REDUCTION, 2,
    "You may play character enhancements on Drigo at -2 influence "
    + "cost.");
```

Both texts are the printed text from `authoritative-premiere-card-data.json`,
not the v0 `restriction` strings, and both were already in agreement.

Miagi's magnitude is 1 — the +1 granted per 2 influence applied. The "up to a
maximum ability of 10 Diplomacy" cap is carried in the clause text, which is the
registry's convention for a number the magnitude field cannot express (compare
Lyta Alexander's `COST_REDUCTION, 0`, whose amount is the number of Vorlon
Marks, not a constant).

**What "wired" means here, precisely.** The clause is registered and queryable,
and `behaviourReferences()` names both ids, so the census and the engine agree
and the card is no longer invisible. The scaling accumulator — adding the bonus
as influence is applied, and capping it at 10 — is not a live path in
`resolveConflict`. That is the same state as every other `BEHAVIOUR_CLAUSES`
entry under the B5-0251 convention: the registry names the behaviour, the
accessor lets the enforcement call site find it, and enforcement lands one
surface per follow-up row. I have not claimed more than that, and the probe
asserts exactly the registered clause, not a simulated bonus.

### Census

`covered` flipped to `true` for both. 136 → 138.

This is not optional bookkeeping: `EffectCensusChecker` enforces
`covered flags equal the live behaviour-reference title set`, so adding two
ids to `behaviourReferences()` without flipping the flags turns the gate red
with `referenced-not-flagged`. The flip is the change, not a consequence of it.

Drigo is now the only `VANILLA` record with `covered=true`. That is consistent
with the checker's definition — `covered` means *named by a behaviour literal*,
not *has an ability* — and it is the reason B5-0263's proposed 35-card vanilla
flip collides with the checker (see below).

### The tool defect

`new-decisions-entry.ps1` built every entry as:

```powershell
$entry = "## $date $emDash $Title`r`n`r`n" + ($normalisedBody -replace "`n", "`r`n") + "`r`n"
```

`docs/DECISIONS.md` is pure LF. Every append therefore injected a CRLF block:
44 lines in B5-0265, 19 in B5-0266. Both were caught by
`test-encoding-guard.ps1` and repaired by hand. Nothing failed at the moment of
the write, which is the problem — the repair depended on a later guard run and
someone reading it.

Fixed by detecting the target's dominant ending:

```powershell
$crlfCount = ([regex]::Matches($text, "`r`n")).Count
$lfCount = ([regex]::Matches($text, "`n")).Count
$nl = if ($crlfCount -gt 0 -and $crlfCount -eq $lfCount) { "`r`n" } else { "`n" }
```

A file that is uniformly CRLF stays CRLF; anything else (uniform LF, or mixed)
gets LF. The B5-0233 guarantees are untouched: NUL and non-UTF-8 refusal still
fires, and a failed re-read still rolls back.

**Confirmed on the real file, not just a fixture.** The B5-0268 entry was
appended through the fixed tool: `docs/DECISIONS.md` now reports CRLF 0, lone LF
4081.

## Probes, with red states measured rather than assumed

### `B50268OwnerWiringProbe` (gate class, 10 checks)

Both ids in `behaviourReferences()`; both `clausesFor` non-empty; each clause's
kind, magnitude and printed text asserted against the card.

RED state measured: with both `clause(...)` blocks stripped from
`CardEffects.java` and the tree recompiled to `out_red`, the probe reported
**10 failures of 10** — "absent", "empty", "got -1", "printed text missing".
With the wiring restored: 10/10.

### `test-decisions-entry-eol.ps1` (tooling probe, 11 checks)

Builds its own fixtures and runs the real tool against them: an LF target must
stay pure LF, a CRLF target must stay pure CRLF, the entry must otherwise land
intact, and the non-UTF-8 refusal must still fire.

RED state: against the pre-fix tool the LF fixture reports `crlf=5` and a
missing paragraph separator (2 failures, exit 1). Against the fixed tool, 11/11.

## Verification

`RUN_TESTS=1 sh compile.sh`, staged JDK 25 (`javac 25.0.4.1`), `--release 8`.

| run | result |
|---|---|
| `_b50268-gate.log` | 58/58 gate classes; 15/15 tooling probes; Data-Authority PASS — card data green before the new probe existed |
| `_b50268-gate2.log` | **59/59 gate classes; 15/15 tooling probes; Data-Authority PASS** — 446 cards on 28 fields, 92 characters |

The gate-class count moved 58 → 59 because `B50268OwnerWiringProbe` was added to
`GATE_CLASSES`. `TOOL_PROBE_EXPECTED` moved 14 → 15 in the same edit as the
probe path, per the compile.sh comment that they must change together.

## What this does not settle

**B5-0263 is still BLOCKED, and this row makes the blocker sharper.** The
checker enforces `covered == behaviourReferences()` with no VANILLA/TRAIT_ONLY
exemption. B5-0263's seeding entry directs that the 35 confirmed
nothing-to-wire vanilla/trait cards be flipped `covered=true`; doing that makes
the gate red for no engine change, so the flips were reverted.

Drigo is now a proof that the two halves of that rule can both be satisfied — but
only because a real behaviour literal exists. It does not make the 35-card flip
legal: those cards have no literal, so flipping them would put them in
`flagged-not-referenced`, which is the exact failure B5-0263 hit. The two
adjudications sketched in the B5-0263 report are unchanged:

- **(a)** relax the checker's equality for VANILLA/TRAIT_ONLY, or
- **(b)** keep strict equality and record the flip clause as a dead letter.

This row took neither. It is still the owner's call.

**The four remaining intra-SoT stat contradictions** are untouched (Warleader
Shakiri diplomacy, Narn Captain diplomacy and leadership, N'Grath diplomacy).
Each is a pair of conflict records for the same card and field with different
values and different statuses. The gate cannot see them, because the applied
value always agrees with the deployed pool; only the records disagree.

## Files touched

- `b5ccg/src/b5ccg/engine/CardEffects.java` (2 clauses)
- `b5ccg/src/b5ccg/engine/B50268OwnerWiringProbe.java` (new)
- `b5ccg/compile.sh` (probe added to `GATE_CLASSES`; `TOOL_PROBE_EXPECTED` 14 → 15)
- `b5ccg/resources/census/effect-census.json` (2 `covered` flags)
- `.agent/tools/new-decisions-entry.ps1` (line-ending detection)
- `.agent/tools/test-decisions-entry-eol.ps1` (new)
- `docs/DECISIONS.md` (B5-0268 entry)
- `.agent/TASK_LEDGER.md` (B5-0267, B5-0268 rows)

## Mistake worth recording

My first attempt to strip the two clauses for the red-state test used a Python
string containing `clause(\"` inside a `python3 -c "..."` PowerShell command. The
escaping collapsed, the script raised a `SyntaxWarning`, and the strip silently
did not happen — so the "unwired" run passed and I nearly recorded a false red
state. The class file told the truth: it still contained `char_miagi_hidoshi`.
Two lessons, both already in the repo's guidance and both re-learned: check the
artefact rather than the intent of the command, and never write Java-source edits
through nested shell quoting. The second attempt wrote a real script file and
verified the class file before running.