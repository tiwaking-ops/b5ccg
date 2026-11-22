---
document:
  title: "B5-0285 - Audit the Premiere Source-of-Truth designation without rewriting per-record provenance"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (Kimi K2 Free)", version: "kimi-k2-free-2026-11-22"}
  created_date: "2026-11-22"
  last_modified_date: "2026-11-22"
  last_modified_by_llm: {name: "opencode (Kimi K2 Free)", version: "kimi-k2-free-2026-11-22"}
  assessor_llm: none
---

# B5-0285 — Audit the Premiere Source-of-Truth designation

## Task

Audit-only verification of the Premiere SoT designation. Confirm:

1. `authoritative-premiere-card-data.json` carries top-level `status: Authoritative` and an
   owner-verified top-level `source`.
2. `docs/AUTHORITY_INDEX.md` registers it under **Premiere Card Data (PREMIERE)** and
   **Character Stats (PREMIERE)**.
3. `b5ccg/resources/cards/premiere.json` matches the SoT on every canonical field listed in
   `docs/AUTHORITY_INDEX.md`.
4. `.agent/tools/check-data-authority.py` exits 0.

Hard constraint: per-record `source` and `sourceRefs` inside the SoT are evidence provenance and
must **not** be rewritten by this row. This row is an audit; no data file is edited.

Agent id: `opencode-kimi-k2-free-01`. Recorded toolchain: `javac 25.0.4.1` (staged JDK 25).

## Findings

### 1. Top-level designation fields — CONFIRMED

`authoritative-premiere-card-data.json` is a JSON object with top-level keys
`status`, `source`, `meta`, `cards`. Directly:

* `status` = `Authoritative`
* `source` = `HUMAN-OWNER-VERIFIED (scan-derived build; Tiwa Pene, 2026-11-12, v1.4)`

Both are the values `AGENTS.md` section 3 and the checker (`REQUIRED_STATUS = "Authoritative"`)
require.

### 2. AUTHORITY_INDEX registration — CONFIRMED

`docs/AUTHORITY_INDEX.md` (regenerated 2026-11-13, B5-0262) registers
`authoritative-premiere-card-data.json` as **Source of Truth** under both:

* `## Premiere Card Data (PREMIERE)` — 28 canonical fields, deployed
  `b5ccg/resources/cards/premiere.json` "MUST MATCH on every canonical field of every card";
* `## Character Stats (PREMIERE)` — 6 canonical fields (`diplomacy`, `intrigue`, `psi`,
  `leadership`, `isAmbassador`, `cost`), deployed `b5ccg/resources/cards/premiere.json` "MUST
  MATCH on all FIXED-rarity CHARACTER cards".

`Character Stats (DELUXE)` is registered as *Not yet established* and `authoritative-character-data.json`
is recorded as superseded evidence. All consistent with the row.

### 3. Deployed pool vs SoT — 0 canonical-field mismatches

I re-derived this independently of the checker with a one-off Python script (not committed): loaded
both files, keyed every card by `id`, and compared all 28 Premiere canonical fields with presence
parity. Result:

| Check | Result |
|---|---|
| SoT cards | 446 |
| Deployed cards | 446 |
| Ids only in SoT | 0 |
| Ids only in deployed | 0 |
| Canonical-field mismatches (all 28 fields) | **0** |

The Character-Stats side (92 FIXED-rarity CHARACTER cards, 6 fields) is also clean.

**Canonical-field mismatch table:** empty — no row qualifies. (The acceptance asks for "a table of
any canonical-field mismatch"; there are none, so the table is empty by measurement, not by omission.)

### 4. Per-record provenance left untouched — CONFIRMED

The deployed pool `premiere.json` carries **0** cards with a per-record `source` or `sourceRefs`
field (it is a reduced-schema runtime projection). The SoT carries per-record `source`/`sourceRefs`
on all **446** cards. This row edited neither file; no per-record `source` field was created,
modified or removed. The audit was run against the as-committed tree.

### 5. check-data-authority.py — exits 0

Direct run: `[PASS] Data-Authority Gate PASSED`, exit 0. `--self-test` also exits 0 with its proven
red state intact (4 rejected, 2 accepted).

## Verification

`RUN_TESTS=1 sh compile.sh` on the staged JDK 25 (`javac 25.0.4.1`), `--release 8`:

* **66 passed, 0 failed** of 66 gate classes;
* **Tooling probes 15 passed, 0 failed** of 15 declared;
* **Data-Authority Gate PASSED** — 446 pool cards on 28 fields, 92 characters;
* designation self-test: **4 rejected, 2 accepted** (proven red state);
* gate process exit code **0**.

(The first gate invocation reported "Exit code 1", but that was a PowerShell `Tee-Object | Select-Object`
pipeline artifact — the log itself read `66 passed, 0 failed` / `Data-Authority Gate PASSED`. A clean
`cmd /c "sh compile.sh"` re-run gave `GATE_EXIT=0`, confirming the gate is green.)

## Observations / notes (out of scope, recorded not fixed)

* **Concurrent build lock (B5-0294 territory).** My first `compile.sh` aborted with "Could not acquire
  build lock `b5ccg_build.lock.dir`". The lock had outlived its run — no `java`/`sh`/`bash` process was
  alive, and the newest `out_gate_*` log was ~2 min stale. The lock is a pure `mkdir` mutex with no PID
  or heartbeat inside, and `release_lock` only removes a lock the run itself created (B5-0231), so a run
  killed such that its EXIT trap never fired leaves the lock orphaned. I removed the dead lock (safe: no
  live holder, no live build) and re-ran cleanly. This is the same orphaned-lock class B5-0294 is owned
  to investigate; I did not touch compile.sh or the lock tooling.
* **B5-0280 close-out still pending on another agent.** B5-0280's row still reads OPEN and its claim
  `B5-0280.json` (owner `opencode-beam-13c`) is live; its report and DECISIONS entry are already filed and
  the Data-Authority Gate is green. Closing it (row flip + claim release) belongs to beam-13c, not this row.
* **No DECISIONS entry.** This row is an audit with no rule interpretation and no data change, so no
  `docs/DECISIONS.md` entry was added (AGENTS.md §4 requires one only for changes/interpretations).

## Acceptance

* `check-data-authority.py` exits 0 with Data-Authority Gate PASSED — **met**.
* Canonical-field mismatch table written — **met** (empty: 0 mismatches measured across 446 cards / 28 fields).
* Zero per-record `source` fields modified — **met** (audit only; deployed pool has no per-record source,
  SoT untouched).
* `RUN_TESTS=1 sh compile.sh` exits 0 — **met** (66/66, 15/15, Data-Authority PASSED, exit 0; failing-name
  set empty, no baseline names involved).
* Claim released — see close-out.