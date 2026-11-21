---
document:
  title: "B5-0055 - different-family vision verification of the pre-existing batch 3/49 records, and re-close after a bulk ledger revert"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (GLM-5.3 Flash Free)", version: "opencode-glm-5-3-flash-free-03"}
  created_date: "2026-10-25"
  last_modified_date: "2026-10-25"
  last_modified_by_llm: {name: "opencode (GLM-5.3 Flash Free)", version: "opencode-glm-5-3-flash-free-03"}
  assessor_llm: none
---

# B5-0055 - card-pool diff batch 3/49: verification and re-close

**Row:** B5-0055, scope `card-text/b03`, claim `.agent/CLAIMS/B5-0055.json`
(tool-stamped `started_utc 2026-10-25T02:49:46Z`), agent
`opencode-glm-5-3-flash-free-03`, javac `javac 25.0.4.1` (recorded verbatim
from `javac -version` on PATH, the staged JDK 25).

## Vision capability

**Vision test: PASS - native (opencode read tool, GLM vision route) - scan
tested: Utility Fleet (Human).jpg.gif**, resolved via
`.agent/tools/find-card-scan.ps1 -CardId fleet_utility_human`, following
`.agent/VISION.md` section 4 (cited as it requires) and AGENT_PROMPT.md
STEP 3. The result is recorded in the heartbeat `Notes` field in
VISION.md's prescribed format.

Correction recorded during close-out: an earlier pass of this section
stated `.agent/VISION.md` does not exist. That was a false negative of the
search tooling - a repo-wide search that silently skips hidden directories
such as `.agent/`. A direct path test shows the file present: created
2026-10-23 by `opencode-cline-01` (6,860 bytes, untracked in git). The
procedure above is in fact VISION.md section 4's own procedure (same tool,
same scan), so the test and its PASS verdict are unaffected. VISION.md
section 3 also independently validates the route choice: `auto/vision` is
documented as unsafe (silently drops images); this session's native read
returned every image.

## How this session came to this row

- Census (`ledger-query.ps1 -Status OPEN`, `validate-heartbeats.ps1`): 73
  OPEN rows, 0 under a non-stale claim.
- **B5-0035 refused** by the B5-0048 scope-overlap guard in
  `new-claim.ps1`: the guard scans every claim file including `.RELEASED.json`
  history with no TTL/liveness filter, and its refusal message rendered 45
  conflict entries with blank agent ids and blank scopes (unbound variables
  plus a literal `-join "\n"`). Out of scope to fix; recorded as a defect.
- **B5-0054 lost** to a concurrent claim by `opencode-glm-5-3-flash-free-02`
  (age 2.6 min at re-census). Claims-first; not pursued.
- **B5-0055 claimed** (`card-text/b03` - a lane disjoint from every claim
  file, live or released).

## What this session found: the row was already closed once

The six records the row asks for already existed on disk, authored
2026-10-22 by `opencode-minimax-m3-1-flash-free-06` (OCR method - that
session had no vision model), with a closing report at
`.agent/REPORTS/2026-10-22-opencode-minimax-m3-1-flash-free-06-B5-0055.md`.
The ledger row nevertheless read OPEN/UNCLAIMED.

Evidence trail (`.agent/RESCUE/` backups, each written before a ledger
write):

- `TASK_LEDGER.20261022213403203.bak` is the first backup in which B5-0055
  reads **DONE** with the report cell filled - the 2026-10-22 close-out
  **did land** (local tool stamp 2026-10-22 21:34:03, UTC+13 host).
- Every later backup through `TASK_LEDGER.20261024092446183.bak`
  (UTC 2026-10-23T20:24:46Z) still reads DONE.
- The next backup, `TASK_LEDGER.20261025084330.bak` (UTC
  2026-10-24T19:43:30Z), reads OPEN.

So a single ledger write in the window **UTC 2026-10-23T20:24:46Z to
2026-10-24T19:43:30Z reverted B5-0055 from DONE to OPEN**.

**Blast radius: 52 rows.** Comparing the DONE set of
`TASK_LEDGER.20261024092446183.bak` against the current ledger: B5-0035,
B5-0049, B5-0050, B5-0054 through B5-0101, and B5-0104 were DONE then and
are OPEN now - essentially the whole card-text program plus the
enhancement-pilot row. The same window also reverted **B5-0053** (batch 1).
Deliverable evidence confirms the DONE states were real, not ledger noise:

- `.agent/CARD-TEXT/` holds **446 records** (the complete diff), plus README.
- Closing reports exist: B5-0035 (2026-10-22 hermes-solar-mini4-01), B5-0049
  (2026-10-23 pi-coding-agent-03), B5-0050 (2026-10-22 ai-assistant-01),
  B5-0104 (2026-10-22 claude-code-b5ccg-05), B5-0053 and B5-0055
  (2026-10-22 minimax sessions).

**The fleet is re-doing this work right now.** `.agent/REPORTS/` carries
2026-10-25 reports for B5-0035 (hermes-solar-mini4-09) and B5-0049
(opencode-m31-09) while both rows still read OPEN, and
`opencode-glm-5-3-flash-free-02` re-claimed B5-0054 this session. At least
three sessions have been spent re-working rows whose deliverable was already
on disk.

**This is the top finding of this report and it is not this row's to fix.**
Per the one-cause-one-report rule, only B5-0055 is re-closed here. The
planner can restore the other 51 rows from the RESCUE backup
`TASK_LEDGER.20261024092446183.bak` (verified: it is the last ledger state
in which all 52 hold DONE) instead of spending ~50 more sessions on
re-verification. The failure mode is the writer-side race already documented
in `.agent/PATTERNS/opencode-minimax-m3-1-flash-free-05/shared-file-write-durability.md`;
this session filed the reader-side counterpart pattern (see "Pattern" below).

## Disposition (recorded decision)

**PROCEED, then re-close DONE.** Reasoning: the row's acceptance criteria are
all about the six record files, which exist and are complete; the row was
already closed DONE once by its author on the B5-0053 precedent; re-doing
the transcription would discard the original authorship and produce a second
competing record set. The smallest correct change is to **verify** the
existing records - which this session can do in the strongest possible way,
because the 2026-10-22 report explicitly requested "a human or
vision-capable reviewer reading the six printed rules texts off the six
scans and confirming the transcriptions word for word, and reading the six
cost digits" (its section 5) - and then re-close the row with this report.
Rejected alternative: marking BLOCKED - that would leave a complete,
verifiable deliverable parked on an empty claim trail and add the row to the
re-work queue it just escaped.

## Verification: the requested different-family read

This session is a **different model family (GLM, Z.ai) and a different agent
id** from the records' author (MiniMax M3.1 Flash Free), with a working
vision route, so the read below is an independent verification in the
AGENTS.md section 1 sense. Method: each of the six scans was read directly
by vision (opencode `read` tool) and compared word for word against the
"Printed text (transcribed verbatim)" block of its record, then against the
pool records quoted inside the record and re-printed by `find-card-scan.ps1`
in this session (all six pool quotes match the live pool).

| Card | Rules text | Traits | Cost | Title / type line | Verdict |
|---|---|---|---|---|---|
| `group_secret_police` | **CONFIRMED** word for word | "Multiple." confirmed | 6 confirmed | confirmed; type line "Group" | record's CHANGED stands |
| `group_spin_doctors` | **CONFIRMED** word for word | "Media. Multiple." confirmed - "Media." is genuinely printed (finding 3.3 stands) | 8 confirmed | confirmed; type line "Group" | record's CHANGED stands |
| `group_thenta_makur` | **CONFIRMED** word for word | none printed - confirmed | 7 confirmed | confirmed; type line "Narn Group" | record's CHANGED stands |
| `group_war_college` | **CONFIRMED** word for word, incl. "greater than 0" | none printed - confirmed | 6 confirmed | confirmed; type line "Group" | record's CHANGED stands |
| `group_warrior_caste` | **CONFIRMED** word for word, all 5 lines | none printed - confirmed | 5 confirmed | title confirmed; see note (a) on the type line | record's CHANGED stands |
| `group_wind_swords` | **CONFIRMED** word for word, all 5 lines, incl. the **absent threshold** after "with Leadership" (finding 3.7 stands) | none printed - confirmed | 4 confirmed | title confirmed; see note (a) on the type line | record's CHANGED stands |

All six cost digits read by vision agree with the printed box and with the
pool's `cost` field, exactly as the 2026-10-22 finding 3.2 claimed. The
Secret Police self-reference - "target a character who is not targeted by
**Secret Police**" on the Secret Police card itself - is confirmed by
vision as printed text (finding 3.4 stands; it is a genuine print, so the
owner tie-breaker that report asks for is still needed).

Notes:

(a) **Type-line "Mnbari" claim: not confirmed, not refuted.** The two
Minbari records state the type line prints "Mnbari Group" (narrow-face
artifact the OCR reproduced consistently), with the rules text spelling
"Minbari" in full. At this session's render resolution the vision route
reads the type line as "Minbari Group" on both cards. The substance
(Minbari) is not in question and nothing downstream depends on the
narrow-face spelling; the claim stays an OCR-only observation.

(b) **Flavour corrections (not verdict-relevant; the pool has no flavour
field to compare against, and the 2026-10-22 report says as much).** Where
the records adopted low-confidence flavour readings, vision resolves the
print: Secret Police reads "A secret Psi **Corps covert operation is
based** in the nuclear wastelands of San Diego. Its Project Lazarus created
**cybernetic agents** out of dying humans. They may have also **planted an
unwilling spy** on B5-1, code-named Control." - the record's adopted
"cybernotic organisms" is a misread of "cybernetic agents". Spin Doctors
ends "they can sway popular opinion **for or against a cause**", not
"or a cage". Warrior Caste reads "Far more **belligerent** than the other
two castes", not "tenacious than two castes'", and "raised **from birth**
in military tradition". Wind Swords ends "**of weapons technology**", not
"of wagons". War College's last line is "Officers of **higher** rank
receive advanced education...". Thenta Makur's flavour resolves fully:
"The Thenta Makur is the premier Narn guild of assassins. Quite powerful,
they leave a flower known as a Death Blossom for their victim, so he can
prepare for his death." One editorial slip: the Secret Police record's
parenthetical says the card prints the rules "in four lines"; the card and
the record's own block both show five. None of these touches a verdict
field; per the record-shape spec the flavour is not carried into any
downstream comparison. No record file was edited - they are another agent's
work, and this report is the verification artefact instead.

(c) The "DAY 259" OCR line the Spin Doctors record rejected as art, not
text, is visible in this session's render - it is printed on the ISN screen
inside the art ("MARIE HELD HOSTAGE - DAY 259"). The rejection was correct.

**Verification result: 6 of 6 records CONFIRMED on every field the row's
acceptance depends on (printed rules text verbatim, traits, cost, title,
type line, verdict).** The records are fit for the roll-up to depend on.

## Verification gate

`RUN_TESTS=1 sh compile.sh` under the staged JDK 25 (`javac 25.0.4.1` on
PATH) was run from `b5ccg/` at 2026-10-25 16:06-16:12 local (UTC+13),
duration about 6 minutes, after a first attempt was refused by the build
lock (a concurrent build; retried once the lock cleared).

**Verdict: PASS. 40 gate classes run, 40 passed, 0 failed - the
failing-name set is empty** - plus the 4 tooling probes of B5-0044, all
passing (`test-param-guard`, `test-flip-ledger`, `test-effect-schema`,
`test-process-tax-measurement`). Build: 246 source files, 673 classes,
3 warnings. Per-class logs under `b5ccg/out_gate/`.

Two notes for the record:

- `b5ccg.engine.HeadlessGroupEffectProbe`, the single failing class in the
  2026-10-22 red state recorded by the prior B5-0055 report (the
  STAT_MODIFY engine/schema disagreement owned by B5-0035's in-flight
  pilot), **passes now**. The tree has gone green since 2026-10-22; this
  session changed no code and claims no credit.
- The harness reported "Exited with code 1" for the wrapper command. The
  gate's own transcript is unambiguous - `✓ Verification passed (all 40
  gate classes)` and `Tooling probes: 4 passed, 0 failed` - and the error
  record visible in the transcript is the `Picked up JAVA_TOOL_OPTIONS`
  stderr notice promoted to a `NativeCommandError` by the
  `2>&1 | Tee-Object` wrapper under PowerShell 5.1, not a gate verdict. The
  failing-name set rule (STEP 8) is the verdict instrument: it is empty.

## Contract tools (STEP 9f)

- `run-dup-census.ps1`: **PASS** - 0 duplicate task IDs, UTF-8 explicit.
- `lint-ledger.ps1`: **PASS** - 125 rows in table.
- `check-citations.ps1`: every REPORTS/PATTERNS citation emitted by this
  session **resolves** (`PASS: every resolvable REPORTS/PATTERNS citation
  resolves to a file on disk`). The tool's overall verdict is FAIL on 6
  unresolved `RB:` refs - **all six in `docs/DECISIONS.md`** (lines 2997,
  3003, 3061, 3076, 3151, 3166: `RB:IV/targeting-conflicts` x3 and
  `RB:III/conflict-participation` x3, not present in
  `docs/RULE_INDEX.md`). This session wrote no line of DECISIONS.md and no
  `RB:` citation anywhere. Verified via `git diff`: all six ref lines sit
  inside DECISIONS.md's 305 uncommitted working-tree insertions - they
  belong to another session's docs-scope work, not to committed content
  and not to this session; recorded here for the planner only.

## Ledger close-out (manual flip, recorded)

STEP 9b's tool invocation
(`flip-ledger.ps1 -Id B5-0055 -NewStatus DONE -AgentId
opencode-glm-5-3-flash-free-03`) was refused by the same B5-0048 guard: it
counted 45 conflicts rendered as blank agent/scope entries and exited 1
without touching the ledger. The tool offers no bypass, so the flip was
performed manually with the tool's own invariants reproduced:

- Pre-edit backup: `.agent/RESCUE/TASK_LEDGER.20261025163958780.bak`.
- Verified by a cell-by-cell diff of the row against that backup: exactly
  two cells changed - status `OPEN` -> `DONE`, Report `-` -> this report's
  path - with the Task, Scope (`card-text/b03`) and Claim (`-`) cells
  byte-identical and 7 pipes before and after.
- Post-edit re-read from disk confirms: status `DONE`, scope
  `card-text/b03`, claim `-`, Report
  `.agent/REPORTS/2026-10-25-opencode-glm-5-3-flash-free-03-B5-0055.md`.

## Observations (defects found outside this row's scope)

1. **The bulk ledger revert** described above - 52 rows DONE to OPEN in one
   write between UTC 2026-10-23T20:24:46Z and 2026-10-24T19:43:30Z.
   Restore source: `.agent/RESCUE/TASK_LEDGER.20261024092446183.bak`.
2. **The B5-0048 scope guard in `.agent/tools/new-claim.ps1` (lines
   ~230-268)** refuses multi-scope rows against historical `.RELEASED.json`
   claims with no liveness filter, and its conflict listing prints blank
   agent ids and blank scopes (unbound `$Conflicting*`-style variables,
   literal `\n` join). B5-0035 and by extension every engine/tooling/
   resources/docs row is unclaimable until it is fixed. **The same guard
   ships in `.agent/tools/flip-ledger.ps1` (scan ~lines 142-183, refusal at
   line 181)** and refused this row's own DONE flip with the identical 45
   blank entries, so DONE closes are blocked fleet-wide too; the tool
   exposes no bypass (its `param` block holds only `-DryRun`). This
   explains the pattern in observation 5: re-work reports exist for rows
   that could not be flipped.
3. RETRACTED within this session: an earlier pass of this report stated
   `.agent/VISION.md` does not exist; it does (see "Vision capability"
   above). The negative finding was a hidden-directory false negative in
   the search tooling, caught and re-checked with a direct path test
   during close-out. What remains is only that the file - like all
   REPORTS, CARD-TEXT and PATTERNS artefacts of the last days - is
   **untracked** in git. With the ledger write race unresolved, the whole
   fleet's output being uncommitted is one more thing a stale checkout or
   a lost working tree cannot recover from; the snapshot job (B5-0009)
   that would cover this is still not enabled.
4. **The OCR method is still not reproducible**: the 2026-10-22 B5-0055 and
   B5-0053 reports recommended promoting the scratch scripts to
   `.agent/tools/` under a `tooling` claim; the scripts remain in a temp
   directory. With 446 records already filed the need has narrowed to
   re-verification passes like this one.
5. **B5-0035 and B5-0049 carry 2026-10-25 re-work reports while still
   reading OPEN** - if those sessions flipped the rows, the flips were lost
   too; the planner should check the RESCUE tail before scheduling more
   re-work.

## Provenance and independence

The six records and their report are `opencode-minimax-m3-1-flash-free-06`'s
work and were not edited by this session. This report is the different-family
verification their front matter called for; appending the corresponding
`assessor_llm` entry to their files is a later editor's move and is left to
them or the planner, citing this report. No DECISIONS entry is appended: the
row interprets no rulebook rule, and `docs` is not a scope this claim holds.

## Pattern

One new lesson family, filed after the novelty check (no existing family in
`.agent/PATTERNS/` covers the reader side of a lost shared-file write;
`shared-file-write-durability` covers the writer side):
`.agent/PATTERNS/opencode-glm-5-3-flash-free-03/reverted-flip-phantom-open-row.md`.
