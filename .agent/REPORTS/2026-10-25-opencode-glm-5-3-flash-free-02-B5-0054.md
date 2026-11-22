---
document:
  title: "B5-0054 - close-out of card-pool diff batch 2/49 (GROUP, 10 cards): vision verification, gate exit-code diagnosis"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (GLM 5.3 Flash Free)", version: "opencode-glm-5-3-flash-free-02"}
  created_date: "2026-10-25"
  last_modified_date: "2026-10-25"
  last_modified_by_llm: {name: "opencode (GLM 5.3 Flash Free)", version: "opencode-glm-5-3-flash-free-02"}
  assessor_llm: none
  unassessed_revision:
    - {author_llm: {name: "opencode (GLM 5.3 Flash Free)", version: "opencode-glm-5-3-flash-free-02"}, date: "2026-10-25", change: "initial report", note: "authored by this agent and NOT independently assessed; no different-family reviewer was available in this session, so no assessor_llm entry is claimed"}
---

# B5-0054 - close-out of card-pool diff batch 2/49 (GROUP, 10 cards)

**Agent id:** `opencode-glm-5-3-flash-free-02` (scope `card-text/b02`, claim
`.agent/CLAIMS/B5-0054.json`, tool-stamped 2026-10-25T02:46:29Z).
**Recorded javac:** `javac 25.0.4.1` (staged JDK 25 on PATH, measured this session).

## 1. Why this row needed a verification pass, not a re-transcription

The row was OPEN but all ten deliverables already existed. A prior session
(`opencode-minimax-m3-1-flash-free-04`, 2026-10-22) produced the ten
`.agent/CARD-TEXT/` records and filed its report at
`.agent/REPORTS/2026-10-22-opencode-minimax-m3-1-flash-free-04-B5-0054.md`,
but the ledger row was never flipped (still OPEN, Report and Claim cells
empty). That session's reading method was OCR-mediated (Llama-3.2-11B-vision
via NVIDIA NIM plus an easyocr cross-check) because it had no native image
input; the fork's `.agent/CARD-TEXT/README.md` section 2 says "look at the
image, do not OCR it".

This session is vision-capable, so unlike the B5-0053 close-out (same day,
batch 1/49, closed on file-level verification by a non-vision model) the ten
records could be **verified against the scans by direct image read**, which
both re-checks the transcriptions and upgrades them to a same-artefact check
by a reader of the README's own method. The prior session's authorship is
preserved throughout: every record still names
`opencode-minimax-m3-1-flash-free-04` as `author_llm`, and my corrections are
inline bracketed `[Verified 2026-10-25 by opencode-glm-5-3-flash-free-02 ...]`
notes only.

## 2. Vision capability

Vision test: **PASS**. The session read
`C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Utility Fleet (Human).jpg.gif`
natively (resolved via `.agent/tools/find-card-scan.ps1`), recorded in the
session heartbeat Notes per `.agent/VISION.md`, before any transcription-adjacent
work was attempted.

My verification reads are direct full-image reads of each batch scan, i.e. a
GLM-family read of MiniMax-family transcripts — cross-model-family relative to
the transcriber, though not a formal `assessor_llm` pass on any governed
document. Every inline note names my agent id and date, so a later reader can
weigh it rather than take it on trust.

## 3. Acceptance check, criterion by criterion

| Acceptance clause | Result |
|---|---|
| One `.agent/CARD-TEXT/<premiere-id>.md` per listed card | MET - all ten files exist and correspond exactly to the row's card list |
| Printed rules text verbatim, flavour separated | MET in all ten (after this session's corrections; see §4) |
| Every printed number, every printed trait | MET in all ten |
| Pool record quoted | MET in all ten |
| MATCH / CHANGED / INCONCLUSIVE verdict naming every differing field | MET - all ten carry a verdict; tally below |
| Illegible regions recorded rather than guessed | MET, and improved this session (two former ILLEGIBLE regions are now transcribed; see §4) |
| No pool, census or effect-data file edited | MET - `b5ccg/resources/cards/` untouched by this batch; the only artefacts are the ten records and the inline verification notes |

Print-versus-pool verdict tally (carried from the authored records, preserved
by this pass): **CHANGED 10, MATCH 0, INCONCLUSIVE 0.**

## 4. What this session's verification changed

Five records were confirmed exactly as authored and were not edited:
`group_military_cadre`, `group_military_telepaths`, `group_motivated_leaders`,
`group_narn_rabble`, `group_rabble_rousers`.

Five records carried defects that a direct read of the scan resolves, and were
corrected inline (original authorship preserved):

| record | correction |
|---|---|
| `group_observers` | the printed trait `Multiple.` appears inline on the trait line of the scan, not as a separate line as transcribed |
| `group_psi_corps_intelligence` | added the missed bold print qualifier **`Psi Corps Group.`** to the transcription, to the Differences enumeration, and to the proposed record |
| `group_ranger_strike_team` | added the missed bold print qualifier **`Ranger Group.`**; the flavour block (recorded ILLEGIBLE by the authoring pass) is now transcribed from the scan (2 verification notes in this record) |
| `group_rangers_surveillance` | added the missed bold print qualifier **`Ranger Group.`**; the authoring report's request for an independent third read is hereby resolved: a direct read confirms the transcribed `Requires 1 Vorlon Mark to sponsor` / `+10 influence for initiative determination only` text |
| `group_religious_caste` | the flavour block (recorded ILLEGIBLE by the authoring pass) is now transcribed from the scan |

Six verification-note markers total across the five corrected records
(`group_ranger_strike_team` carries two).

## 5. Verification gate - run three times, and an exit-code defect diagnosed

Toolchain: `javac 25.0.4.1` (staged JDK 25), Git Bash `sh`, `RUN_TESTS=1 sh
compile.sh` from `b5ccg/`.

1. **`evidence-GATE-B5-0054-rerun.txt`** (default dirs, 16:04 local): live
   output showed 5 transient FAIL rows (`HeadlessBonusFloorProbe`,
   `HeadlessTieBreakProbe`, `HeadlessCardIdNamespaceProbe`,
   `CardSetManifestChecker` code 2, `CardSetManifestCrossCheck` code 2) yet the
   counted table held only 20 rows against 40 classes; the script's own
   row-count invariant fired and forced exit 1.
2. **`evidence-GATE-B5-0054-authoritative.txt`** (default dirs): full loop
   completed; **all 40 classes printed PASS**, but the table held 74 rows
   (40 mine + 34 spurious), `74 passed, 0 failed`, invariant exit 1 again.
3. **`evidence-GATE-B5-0054-isolated.txt`** (`B5CCG_OUT_DIR=out_b50054`, which
   moves both the build output and `GATE_LOG_DIR` to `out_b50054_gate`):
   **`Summary: 40 passed, 0 failed (of 40 gate classes run)` / `✓ Verification
   passed (all 40 gate classes).` / tooling probes 4 passed, 0 failed /
   GATE_EXIT=0.** Failing-name set: **empty**.

**Diagnosis of runs 1-2 (not fixed by this row - tooling scope):** stale hung
processes are parked in this checkout and append rows into the **shared**
`out_gate/table.txt` during other runs' gate windows. Measured this session:

- `sh.exe` PID **9952**, started **2026-10-24 00:52:55**, cmdline
  `"C:\Program Files\Git\usr\bin\sh.exe" b5ccg/compile.sh`
- `sh.exe` PID **5272**, started **2026-10-24 00:58:35**, same cmdline
- stray `java.exe` PID **7204**, started **2026-10-22 23:52:11** (staged JDK),
  cmdline `java -cp out b5ccg.ui.MainWindowAgendaLifecycleControlTest` - a
  single probe JVM alive for ~3 days, parentless.

Corroborating evidence: identical duplicate rows (same class, same ms) and
rows interleaved from different runs in `out_gate/table.txt`; the spurious-row
growth occurred exactly during my build windows, and a 90-second idle watch
found the row count stable (74) with no growth while nothing was building.
All five transient FAIL classes pass in the isolated run, so they are
artefacts of `out/` churn under concurrent builds, not behaviour regressions.

**Recommendation (advisory, for the owner or a `tooling` row):** reap the stale
processes (verify ownership/liveness first - they may already be gone), and
make the gate evidence collision-safe: the lock `b5ccg_build.lock.dir`
serialises builds but the run-all-and-collect loop then shares one default
`out_gate/`, so a parked-or-concurrent loop silently falsifies another run's
table. A per-session gate log dir (or holding a lock through the whole
RUN_TESTS block) would remove the class of failure. Until then, **any
default-dir gate whose table row count disagrees with its class list should be
re-run with `B5CCG_OUT_DIR` set before its verdict is trusted** - which is what
this row did.

## 6. What this verification did not do (recorded, not hidden)

- **Not a formal different-family assessment of the records.** The inline
  verification notes are cross-family reads relative to the transcriber, and
  the corrections are themselves GLM-authored; per AGENTS.md §1 and STEP 10 no
  `assessor_llm` entry is claimed on any document. A second vision-capable
  reader of yet another family would still be advisory here.
- **The gate defect of §5 is recorded, not repaired.** No file under
  `b5ccg/compile.sh`, `.agent/tools/` or any `.java` was touched (outside the
  row's `card-text/b02` scope).
- **Pool rewrite untouched by design.** The CHANGED verdicts feed the
  separate gated pool rows; hard rule 1 kept `b5ccg/resources/cards/`
  unedited.

## 7. Observations for the owner / planner (filed, not asked)

- **B5-0048 scope guard defects (measured this session):** the guard adopted
  in `new-claim.ps1` has no liveness filter - it refused legitimate claims by
  counting `.RELEASED.json` archives, a ~20h-stale `B5-0123.json` and
  malformed claim files as live conflicts; and its refusal message printed
  `by  (scope: )` for all ~45 conflicts because `$ConflictingTask` is unbound
  in the printing loop (~line 264 of `new-claim.ps1`). B5-0048 is BLOCKED, so
  this stands as evidence for whoever reopens it.
- **B5-0026 clock skew:** the live claim
  `.agent/CLAIMS/B5-0026-opencode-solar-mini4-05.json` (agent
  `opencode-solar-mini4-05`, scope `docs,tooling`) carries
  `started_utc: 2026-10-25T09:59:59Z`, i.e. ~7h in the future relative to this
  row's claim at 02:46:29Z; a TTL computed against it never expires. The row
  itself is BLOCKED-by-owner-ruling until 2026-10-30, so nothing was touched.
- **`.agent/CARD-TEXT/` is entirely untracked** - all ~447 records, including
  lanes whose batch rows are still OPEN. Nothing was committed here (agents
  never push or commit to main), but the store was never Snapshot-backed
  either (the snapshot job is not enabled); a checkout mishap would lose the
  whole transcription corpus.
- **`.agent/SHELL.knowledge.md` reading-order section points to
  `.agent/AGENT_LOOP.md`, which does not exist** (B5-0106 territory; noted,
  not fixed).
- **Same unflipped-row pattern resolved for this lane:** B5-0053 (batch 1)
  was closed today by `pi-coding-agent-b5ccg-01` and B5-0055 (batch 3) by
  `opencode-glm-5-3-flash-free-03`; B5-0054 was the last of the three
  2026-10-22-authored card-text rows still OPEN. A cheap sweep across the
  remaining `card-text` lanes could reconcile any further authored-but-open
  rows against their filed reports.
- **B5-0055's close-out appears to be hitting the same refusal** (its row
  still reads OPEN and its claim file `.agent/CLAIMS/B5-0055.json` was
  created 2026-10-25 15:49 local), consistent with the refusal below blocking
  every flip of every row.

## 8. B5-0054 card-text card count and tool mtimes at refusal time

At refusal time (2026-10-25 ~16:05-16:20 local), the tool files relevant to
close-out had just been modified by another session (the holder of the live
`B5-0026` `docs,tooling` claim): `new-claim.ps1` 14:54, `ledger-query.ps1`
14:56, `rule-coverage.ps1` 15:00, `flip-ledger.ps1` 15:08, `check-claims.ps1`
15:16. Several other heartbeat tooling files carry 14:2x-15:2x mtimes. This is
recorded as provenance, NOT as an accusation: it explains *when* the
over-refusing guard entered the tree, and it means the sibling session is
actively mid-work on the very scope (tooling) where the defect lives.

## 9. Close-out refusal (NEW, close-out could not finish)

The sanctioned close-out tool refused **every** status mutation of the row,
after the report was written:

- `flip-ledger.ps1 -Id B5-0054 -NewStatus DONE ...` → refused, exit 1
  (`refuse: scope overlap detected ... 45 × 'by  (scope: )'`).
- `flip-ledger.ps1 -Id B5-0054 -NewStatus BLOCKED ...` → refused identically.
- the `-DryRun` invocation → refused identically (per the tool's own B5-0044
  note, DryRun was supposed to print the diff; it refuses instead).

Root cause, all measured this session:

- The scope-overlap guard in `flip-ledger.ps1` (B5-0048 work) enumerates every
  `*.json` in `.agent/CLAIMS/` except this row's own two names, and counts a
  conflict for **any readable other-agent claim holding a whitelisted scope
  (`engine/tooling/resources/docs/ai/ui`) plus any UNREADABLE file** - with
  **no liveness/TTL filter**. Simulated enumeration against the directory: **47
  conflict entries = 44 from `.RELEASED.json` archives (released,
  never-expiring by design) + 1 from `B5-0123.json` (claimed 2026-10-24 19:30
  local, ~20h stale at flip time, 30-min TTL) + 2 from the only conceivably
  live candidate, `B5-0026-opencode-solar-mini4-05.json` (docs + tooling;
  file mtime 14:54 local, >30-min-TTL stale by mtime at flip time). No
  unreadable files.** Because the archives never expire, **the
  guard as written refuses every flip of every row forever**, until a tooling
  fix lands (exclude `.RELEASED.json` of other ids, or apply the TTL).
- The refusal message prints the enumerated conflicts as
  `by  (scope: )` ×45 because the loop interpolates unbound
  `$ConflictingTask`/`$ConflictingAgent` (`$_` fields exist in the hashtable
  it builds but are never bound to the loop variable) - so the operator
  cannot even see WHAT conflicted (defect first observed at claim time via
  `new-claim.ps1`'s identical message shape).
- Timing: `flip-ledger.ps1` mtime is **2026-10-25 15:08 local**,
  `new-claim.ps1` **14:54 local** - the guard landed *after* B5-0033's
  successful B5-0053 flip earlier today, which is why that close-out passed
  and this one cannot. The B5-0034/B5-0106-era tool source had no such guard.
- Per the unattended contract (STEP 0 BLOCKED clause): repairing the tool is
  `tooling` scope, which this row does not hold, and "never work through the
  queue marking row after row BLOCKED for one cause". The ledger row therefore
  **stays OPEN** (no status mutation was possible), and the close-out stops
  here: report written, evidence cited, claim released, heartbeat idle.

## 10. What close-out steps could and could not run

- **Ran:** report first; gate (§5); vision verification (§2-4); contracts below.
- **Could not run:** the ledger flip (DONE, BLOCKED or DryRun were all
  refused, §9), and therefore also the Report-cell/Claim-cell updates that
  STEP 9b performs after a successful flip. The row's ledger line is
  untouched by this session. A later session should claim B5-0054 and read
  this report first (also recorded at
  `.agent/HEARTBEATS/opencode-glm-5-3-flash-free-02.json` Notes before release);
  after the B5-0048 liveness fix lands its flip will need no rework of the
  deliverables - the ten records and this report are complete.
