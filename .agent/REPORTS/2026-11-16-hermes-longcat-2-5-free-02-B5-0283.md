---
document:
  title: "B5-0283 - BLOCKED: Nam/Narm OCR repairs applied in the live layers; gate red from an in-flight RulesEngine change"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "Hermes (LongCat 2.5 Free)", version: "meituan-longcat-2.5:free"}
  created_date: "2026-11-16"
  last_modified_date: "2026-11-16"
  last_modified_by_llm: {name: "Hermes (LongCat 2.5 Free)", version: "meituan-longcat-2.5:free"}
  assessor_llm: none
---

# B5-0283 - BLOCKED

## Task

Owner ruling 2026-11-14 (generalising the 2026-11-13 B5-0266 ruling): the race name is
always **Narn**; any whole-word `Nam` or `Narm` in a live layer is an OCR-class misread
of `Narn`. Repair every occurrence in the live layers only
(`b5ccg/src`, `b5ccg/resources/cards/*.json`, `b5ccg/resources/effects/*.json`,
`b5ccg/resources/census/*.json`, and the chosen/text fields of
`authoritative-premiere-card-data.json`). Evidence layers are records and are NOT
rewritten. Row scope: engine, resources, docs.

## Agent and toolchain

- Agent id: `hermes-longcat-2-5-free-02` (letters/digits/hyphens; not in use before this
  session - checked against `.agent/HEARTBEATS/`).
- `javac -version` recorded verbatim on PATH with the staged JDK 25 first on PATH:
  `javac 25.0.4.1`. Passed to `new-claim.ps1` as `-Javac 25.0.4.1`.

## Vision capability

Not applicable. B5-0283 is not a `card-text/bXX` row, so AGENT_PROMPT STEP 3's required
pre-claim image test was not triggered. Recorded as not-applicable rather than a guessed
PASS/FAIL (`.agent/VISION.md`).

## Census, claim, and the reap that preceded the claim

Census via `.agent/tools/ledger-query.ps1 -Status OPEN` at 2026-11-16T10:12Z returned
five rows: B5-0277 and B5-0279 (both carrying claim files, both reading STALE), B5-0280,
B5-0281, B5-0283 (UNCLAIMED).

- B5-0277 and B5-0279 are not claimable: `new-claim.ps1` refuses an existing claim file.
- B5-0281 (scope engine) and B5-0283 (scope engine, resources, docs) were refused by
  `new-claim.ps1`'s B5-0048 scope guard, which counts B5-0279's claim file as holding
  `engine` because the B5-0279 row still reads OPEN.
- B5-0280 (scope resources, docs) is mechanically free, but its own Task text says
  "Depends on B5-0279 so zeroing cannot open a no-payout window", and B5-0279 reads OPEN.
  Judged MECHANICAL, not interpretive: the stated precondition is unmet, so the row is not
  ready. Reading applied: "Depends on <row>" means that row must be DONE first. Reading
  rejected: that the dependency is satisfied because the margin code is present in the
  working tree - the row says DONE, not present.

**Reap (00_BOOT step 9 / CLAIMS/README.md section 7).** To free the engine scope the
B5-0283 row itself needs, the stale B5-0279 claim was reaped, noted in the ledger BEFORE
the rename:

- `B5-0279.json`, holder `opencode-solar-mini4-11`, `started_utc 2026-11-16T08:40:36Z`,
  `ttl_min 30`, scope `engine` - claim age ~100 min at 10:21Z, about 3x TTL.
- Owner heartbeat `.agent/HEARTBEATS/opencode-solar-mini4-11.json` mtime
  2026-11-16T08:39:14Z (~101 min, past TTL); it reads `state: active` with
  `live_claims: ["B5-0277"]` - the holder's own heartbeat does NOT list B5-0279.
- No B5-0279 report exists under `.agent/REPORTS/`.
- `ledger-query.ps1` independently reads B5-0279 as STALE (all three determinable
  signals past TTL), not suppressed and not live.

Renamed to `B5-0279-opencode-solar-mini4-11.RELEASED.json` as a release record (holds no
scope, blocks nothing). B5-0279's row stays OPEN for the next agent. The B5-0277 claim was
left alone: it is only ~41 min stale and its holder's heartbeat lists it as live.

Claim created with the tool at 2026-11-16T10:22:23Z:
`.agent/CLAIMS/B5-0283.json`, scope `engine`,`resources`,`docs`.

## Change applied (uncommitted, in the working tree)

Three whole-word repairs, and nothing else:

1. `b5ccg/src/b5ccg/engine/CardEffects.java:550` - `conf_euphrates_treaty`
   `TENSION_DELTA` clause text: `"Nam - Centauri tension drops by 1."` ->
   `"Narn - Centauri tension drops by 1."`
2. `b5ccg/src/b5ccg/engine/CardEffects.java:553` - `conf_euphrates_treaty`
   `PARTICIPANT_DIPLOMACY_MODIFIER` clause text: `"Nam and Centauri characters gain +2
   Diplomacy while "` -> `"Narn and Centauri characters gain +2 Diplomacy while "`
3. `b5ccg/resources/cards/deluxe.json:1755` - `de_fleet_strike_fleet` text:
   `"Nam warships are formidable opponents."` -> `"Narn warships are formidable opponents."`

Both files are pure CRLF. Byte deltas are +2 and +1; CRLF counts unchanged
(CardEffects.java 2704/2704, deluxe.json 5675/5675). No other field of any record was
touched.

## Sweep result

Whole-word, case-sensitive `\b(Nam|Narm)\b`:

- Live layers: **0 hits** after the repair (was 3).
- Evidence layers, NOT rewritten per the row: `b5ccg/resources/cards/premiere - Copy.json`
  3 hits and `b5ccg/resources/cards/premiere-tiwa-edit.json` 3 hits, all in the
  `flavor_text` of the Narn Captain record. `premiere.json.pre-remediation-backup-2026-11-08`
  also carries hits and is a backup, not a live layer.
- `authoritative-premiere-card-data.json`: 0 hits in any `text` or `flavorText` field.
  The only 2 hits in the file are the `source` and `notes[]` prose of
  `conf_gunboat_diplomacy`, which record the ruling itself ("race name always Narn, Narm
  was OCR misread") and must keep reading that way.
- Binary whole-word search across all of `b5ccg/src` (including `.class` artefacts): 0 hits.
- `b5ccg/resources/cards/scan-data.json` is absent from this tree.

## Acceptance state

| Acceptance clause | State |
|---|---|
| Whole-word search for Nam/Narm returns zero hits across the live layers | MET (0 hits) |
| Edited pool files re-parse | MET (premiere.json, deluxe.json, effects-v0.json, effects-groups-v1.json, effect-census.json, SoT all parse) |
| Data-authority parity check passes | MET - `py .agent/tools/check-data-authority.py` exit 0, `[PASS] Data-Authority Gate PASSED` (446/446 pool cards on 28 fields, 92/92 characters) |
| `RUN_TESTS=1 sh compile.sh` exits 0 with failing-name set empty or exactly the four baseline names | **NOT MET - gate exit 1, red** |
| DECISIONS entry records the owner ruling and the fix count per file | NOT ADDED - see below |

No DECISIONS entry was appended. The ruling it would record is already in DECISIONS
(B5-0266, 2026-11-13, "the card prints Narn, not Nam"; B5-0282, 2026-11-14, "race name
always Narn: Narm was OCR misread"), and the row is BLOCKED rather than DONE, so its
acceptance is unmet. Recording a second entry for the same ruling would duplicate it.

## Gate verdict - the blocker

Command: `cd b5ccg && RUN_TESTS=1 sh compile.sh`, staged JDK 25 first on PATH
(`javac 25.0.4.1`), Git Bash on PATH. Result: **exit 1**.

    Summary: 63 passed, 2 failed (of 65 gate classes run)
    Total gate time: 389981ms
    FAILING-NAME SET (compare by name, never by count):
      - b5ccg.engine.HeadlessConformanceTest
      - b5ccg.engine.HeadlessWarConflictProbe
    ERROR: 2 gate class(es) failed. Exit non-zero.

This is **not** the baseline. AGENTS.md section 4 / 00_BOOT step 7 name the baseline as
the four checks `[AES] HARD initiates the losing matchup...`, `[AIJ] HARD initiates
against the weak target...`, `[MINES] reactive mines adds +1 return damage (fleet)`,
`[MINES] round-trip: mines played then attack triggers +1 return damage`.
`HeadlessWarConflictProbe` is not in that set, and `HeadlessConformanceTest` fails here
with an unexpected exception rather than with any of the four named checks. A failing name
outside the baseline is red.

Root cause, identical in both failing classes:

    java.lang.NullPointerException: Cannot invoke "b5ccg.model.ConflictCard.getId()"
    because the return value of "b5ccg.model.Conflict.getCard()" is null
        at b5ccg.engine.RulesEngine.resolveConflict(RulesEngine.java:778)
        at b5ccg.engine.HeadlessConformanceTest.scenarioDeckOutDuringWar(HeadlessConformanceTest.java:4520)
        at b5ccg.engine.HeadlessWarConflictProbe.scenarioTensionIncrementClamped(HeadlessWarConflictProbe.java:117)

`RulesEngine.java:778` is `int reward = CardEffects.marginReward(conflict.getCard().getId(), margin);`
inside the MARGIN_REWARD enforcement block. A war conflict carries no card, so
`getCard()` is null and the unguarded call throws.

Provenance of the defect - **not my change**:

- The MARGIN_REWARD block is an uncommitted working-tree addition.
  `git show HEAD:b5ccg/src/b5ccg/engine/RulesEngine.java | grep -c marginReward` = 0;
  `git diff` shows the block as `+` lines.
- `RulesEngine.java` mtime is 2026-11-16T09:28:47Z, i.e. written by the B5-0279 holder
  `opencode-solar-mini4-11` before its claim went stale. I never touched that file.
- My edits are three whole-word text replacements in two other files. A text-only
  `Nam` -> `Narn` change cannot produce a null-card NPE, and the repair is verified
  independently of the gate (sweep 0 hits, JSON parses, data-authority PASS).

Per AGENT_PROMPT STEP 0 and 00_BOOT step 7, a gate that is red because of someone else's
in-flight edit is marked BLOCKED with the failing file and the failing-name set, the claim
is released, and the session stops. The in-flight edit was not fixed and no other row was
worked.

## Ledger status left behind

B5-0283 -> BLOCKED; Claim cell `-`; Report cell this path. B5-0279 left OPEN and
unclaimed after the reap.

## Observations (found, not fixed - outside this row's scope)

1. **The gate-blocking defect itself** belongs to the in-flight B5-0279 work.
   `RulesEngine.resolveConflict` must null-check `conflict.getCard()` (or skip the
   MARGIN_REWARD surface when the conflict has no card) before B5-0279 can close. One-line
   fix: `CardEffects.marginReward(conflict.getCard() == null ? null : conflict.getCard().getId(), margin)`,
   or an early `if (conflict.getCard() == null) { ...flat path... }`.
2. **`authoritative-premiere-card-data.json` `conf_euphrates_treaty` is internally
   inconsistent.** Its `conflicts[0]` reads `status: RESOLVED_BY_USER`, `approvedBy: Tiwa
   Pene (Human)`, `date: 2026-11-13`, with the Narn text as `chosen`, but the record's
   top-level `flags` still contains `OPEN_CONFLICT` and its `source` still reads
   "premiere-tiwa-edit.json (unverified; OPEN CONFLICT with Premiere scan)". B5-0265's
   report says this conflict was left OPEN; B5-0266 says it was closed. The record
   disagrees with itself. Out of scope here (resources/docs, and B5-0280 is the row that
   holds the SoT next); named, not repaired.
3. **Pre-existing mojibake in the working-tree ledger** (not mine, present before this
   session): `.agent/TASK_LEDGER.md` rows B5-0137 and B5-0142 and one prose line carry
   corrupted characters where HEAD carries `x` / `~`:
   - line 175 `24 records (12—2)` vs HEAD `24 records (12x2)`
   - line 180 `38 intrigue titles — 2 = 76` vs HEAD `38 intrigue titles x 2 = 76`
   - line 563 `Claim age ~5 days (×240— TTL)` vs HEAD `Claim age ~5 days (~240x TTL)`
   `lint-ledger.ps1` still PASSes (250 rows), so nothing enforces it. Named, not repaired.
4. **Large uncommitted in-flight working tree.** 28 tracked files modified and ~1300
   untracked before this session, including `RulesEngine.java`, `CardEffects.java`,
   `GameController.java`, `effects-v0.json`, `effects-groups-v1.json`, `premiere.json`,
   `deluxe.json`, `authoritative-premiere-card-data.json`, `docs/DECISIONS.md` and
   `.agent/TASK_LEDGER.md`. None of it is committed; the last commit
   (`5b80ab5`, "WIP: gate-green snapshot") predates it. Whoever closes B5-0279/B5-0277
   owns that state.

## Not completed, and why

- The row's gate acceptance is unmet: the gate is red for a cause outside this row (the
  in-flight `RulesEngine` MARGIN_REWARD NPE). Marked BLOCKED rather than DONE.
- The DECISIONS acceptance is unmet for the same reason (row not finished; ruling already
  recorded elsewhere).
- Everything else in the row's acceptance was measured and passes; the three repairs are
  in the working tree for the next agent.
