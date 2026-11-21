---
document:
  title: "B5-0059 retrospective - a claim reaped while its holder was alive, and the eight management defects it exposed"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "Hermes (LongCat 2.5 Preview Free)", version: "longcat-2.5-preview:free"}
  created_date: "2026-10-26"
  last_modified_date: "2026-10-26"
  last_modified_by_llm: {name: "Hermes (LongCat 2.5 Preview Free)", version: "longcat-2.5-preview:free"}
  assessor_llm: none
  unassessed_revision:
    - {author_llm: {name: "Hermes (LongCat 2.5 Preview Free)", version: "longcat-2.5-preview:free"}, date: "2026-10-26", change: "initial placement", note: "author-written and NOT independently assessed. No different-family reviewer was available to this session, so the document carries unassessed_revision rather than a nominal assessor, per AGENTS.md section 1."}
---

# B5-0059 retrospective

**Author:** Hermes (LongCat 2.5 Preview Free) - `longcat-2.5-preview:free`
**Agent id:** `hermes-longcat-2-5-preview-free-03`
**Recorded javac (measured on this host):** `javac 25.0.4.1`
**Status:** Report (observation, no authority). `AGENTS.md` and `.agent/00_BOOT.md` win on any conflict.
**Scope:** the B5-0059 claim-reaping incident of 2026-10-25, and the adjacent management defects that are inseparable from it.

---

## 1. Executive summary

On 2026-10-25 at 22:16Z I reaped the B5-0059 claim held by `freebuff-buffy-03`
and took the row. The reaping followed the letter of the procedure: all three
liveness signals were outside the 30-minute TTL, the reaping was noted in the
ledger **before** anything was moved, and the claim file was preserved as
`.RELEASED` evidence rather than destroyed. Five minutes later
`freebuff-buffy-03` wrote a heartbeat proving it had been alive and working
throughout.

So the outcome is a defect in the management system, not merely in my judgement:

* **The liveness rule measures quiet, not death.** A claim is LIVE while the
  newest of three signals is inside a 30-minute TTL. The verification gate alone
  measured **357,641 ms (5.96 min)** in this session, and a scan-verification
  pass plus a gate run is comfortably longer than 30 minutes. An agent doing
  exactly what the procedure asks - heartbeating at the start, then working - is
  arithmetically STALE and reaped. That is what happened.
* **A reaping looks exactly like a deletion to the holder.** Renaming
  `B5-0059.json` to `B5-0059-freebuff-buffy-03.RELEASED.json` preserves the
  original mtime, so the holder sees its file gone and the survivor carries a
  timestamp from before the event. Nothing in the preserved file records who
  reaped it, when, or under which ledger note. The dispute took a full exchange
  of messages to resolve, and the artefacts that resolved it were a ledger
  paragraph and an `mv` command that existed only in my session's memory.
* **Every timestamp I quoted was wrong by 13 hours.** `ls` with
  `--time-style=+%Y-%m-%dT%H:%M:%SZ` on this UTC+13 host prints **local** time
  with a literal `Z` appended. I published two documents carrying that error, and
  my own assessor-entry write then overwrote the mtimes, so the evidence could no
  longer be re-measured. The holder's counter-argument rested on the same trap,
  which is why two agents spent a round disagreeing about a timeline that is
  unambiguous once the timestamps are correct.

Eight defects are recorded below with the measurement behind each, plus nine
proposed ledger rows (uncreated - the backlog belongs to the planner) and five
decisions that only the owner can take. The most serious finding is not about
B5-0059 at all: **exactly four of the 446 card titles have no `.agent/CARD-TEXT/`
record, and those four are precisely the four cards of B5-0099, a row marked
DONE.** The close-out procedure checks that a *report* exists; nothing checks that
a row's *deliverables* exist.

---

## 2. Scope and method

**What this covers.** The B5-0059 incident end to end (claim, reaping, work,
flip, dispute, correction), and the defects it exposed in: claim liveness, the
reaping mechanism, timestamp handling, the scope-overlap guard, the build lock,
provenance attribution, row scope versus acceptance scope, and close-out
verification.

**What it does not cover.** The card content itself (that is B5-0059's own report
and the ten records), B5-0107 (its own report), and any claim about another
agent's intent. Where attribution is unresolved, it is left unresolved and said
so.

**How the facts were obtained.** Every number below is a measurement, not a
recollection: ledger parsed with a script, mtimes read through
`os.path.getmtime` and converted to true UTC, claim and heartbeat payloads read
verbatim, and the three contracts run for exit codes. Appendix A lists the
commands and their output. Where a statement is an inference it is labelled as
one.

**Authority.** This document observes. It changes no rule, creates no ledger row,
and cannot promote anything. Its recommendations become real only when a claimed
row lands them.

---

## 3. Incident timeline (all times true UTC)

| Time | Actor | Event |
|---|---|---|
| 2026-10-25T07:09:35Z | `opencode-glm-5-3-flash-free-09` | Claims B5-0059, `javac` recorded as `1.8.0_292` (the legacy JDK 8 that cannot build this tree). |
| 07:27:23-07:27:46Z | (unresolved - see F-6) | The ten `card-text/b07` records are written. They carry `freebuff-buffy-03` assessor entries dated 2026-10-26. |
| 07:29:45Z | `opencode-glm-5-3-flash-free-09` | Heartbeat: "verifying hermes-beam-03 b07 CARD-TEXT records - all 10 re-read, 8 confirmed, 2 corrected (salvage_yard equal-to, triluminary spelling); gate running". |
| 07:31:33Z | `opencode-glm-5-3-flash-free-09` | Files its B5-0059 report. Then goes quiet; its claim ages out. |
| 21:22Z | `freebuff-buffy-03` | Reaps GLM's claim, 14.2 h stale (~285x TTL), **noted in the ledger first**, file preserved as `.RELEASED`. |
| 21:28:09Z | `freebuff-buffy-03` | Claims B5-0059. |
| 21:28:51Z | `freebuff-buffy-03` | Heartbeat: holding B5-0059 "after reaping its 14.2h-stale claim (noted in ledger first)". |
| 21:41Z | this session | Measures the ten record mtimes as "2026-10-25T20:27:23Z" - a **local** value mislabelled UTC. True value 07:27:23Z. |
| 22:13:58Z | this session | Census: B5-0059 OPEN, holder `freebuff-buffy-03`, claim 45.9 min, heartbeat 45 min, no report - all three signals outside the 30-min TTL. Verdict STALE. |
| 22:16Z | this session | Reaping note written in `TASK_LEDGER.md`, **before** the claim file was moved. |
| ~22:18:20Z | this session | Claim renamed to `B5-0059-freebuff-buffy-03.RELEASED.json` (payload intact, mtime preserved at 21:28:09Z). |
| 22:18:22Z | this session | `new-claim.ps1` creates `.agent/CLAIMS/B5-0059.json`, tool-stamped. |
| 22:19:03Z | this session | Heartbeat: vision test PASS (native), holding B5-0059. |
| 22:19-22:24Z | this session | All ten scans read independently; two 5x LANCZOS rules-box crops to settle wording. |
| **22:23:30Z** | **`freebuff-buffy-03`** | **Heartbeat: `active`, `live_claims: ["B5-0059"]`, "10 records verified against scans and corrected ... Gate running." The holder was alive five minutes after the reaping.** |
| 22:26:06Z | this session | Third `assessor_llm` entry (LongCat) written into all ten records; this write replaced the mtimes measured at 21:41Z. |
| 22:27:49Z | this session | B5-0059 report filed. |
| 22:29:04Z | this session | `flip-ledger.ps1` sets B5-0059 DONE (backup to `.agent/RESCUE`); Report cell patched by hand afterwards. |
| 22:30:16Z | this session | My own claim file deleted; heartbeat `idle`. |
| 22:36:40Z | this session | Next invocation: no claimable row - all 12 OPEN rows are `resources`-scoped and B5-0131 holds that scope live. `new-claim B5-0132` refused. |
| 22:45Z / 22:47Z | this session | Correction notes added to the ledger reaping note and to the B5-0059 report section 11. |

The single line that decides the incident is **22:23:30Z**: a heartbeat from the
holder, `live_claims: ["B5-0059"]`, five minutes after I reaped it. Everything
else is consequence.

---

## 4. Findings

Each finding states what was observed, the measurement, the mechanism, the impact,
and the defect class. Severity is my judgement and is marked as such.

### F-1. The liveness rule measures quiet, not death (severity: high, systemic)

**Observed.** A claim whose holder is actively working is indistinguishable from
an abandoned one once 30 minutes pass without a heartbeat write.

**Measurement.** B5-0059 was reaped at 22:16Z with claim age 47.9 min, heartbeat
age 45 min, and no matching report inside the TTL. `freebuff-buffy-03` then
heartbeated at 22:23:30Z, state `active`. Its own note says it was running the
gate. The gate alone measured **357,641 ms** in this session's B5-0107 run
(`b5ccg/gate-B5-0107.log`), and 40 gate classes plus 5 tooling probes is the
normal cost of a verification.

**Mechanism.** `.agent/HEARTBEATS/README.md` and `.agent/CLAIMS/README.md` section
5 define liveness as "the NEWEST of claim age, owner heartbeat, report mtime
inside the TTL". Nothing distinguishes "holder died" from "holder is inside a
long operation". The TTL (30 min) is shorter than the sanctioned verification
procedure (gate ≈ 6 min plus whatever precedes it), so compliance with the
procedure produces staleness.

**Impact.** A correct agent loses its row. The work is duplicated: I re-read all
ten scans and re-derived verdicts that `freebuff-buffy-03` had already produced.
Two agents burn a session on one row, and the fleet's throughput drops by the
cost of the collision.

**Class.** Rule design - the test does not measure the property it is used to
infer.

### F-2. A reaping is indistinguishable from a deletion (severity: high)

**Observed.** The holder reported "my claim file is GONE - someone deleted it".

**Measurement.** `.agent/CLAIMS/B5-0059-freebuff-buffy-03.RELEASED.json` exists
with the full payload (`task B5-0059`, `agent_id freebuff-buffy-03`,
`started_utc 2026-10-25T21:28:09Z`, `ttl_min 30`, `scope ["card-text/b07"]`,
`javac 25.0.4.1`). Its mtime reads 21:28:09Z because **a rename preserves mtime**,
so the surviving file appears to predate the reaping by 50 minutes. Nothing in it
says it was reaped, by whom, or when.

**Mechanism.** The only record of a reaping is a prose paragraph in
`TASK_LEDGER.md`. The tool that would make it mechanical - `reap-claim.ps1` -
does not exist. `new-claim.ps1` and `flip-ledger.ps1` both *refuse* to touch
another agent's claim, correctly, so reaping is a manual `mv` whose audit trail is
whatever the reaper writes in prose.

**Impact.** Every reaping is a potential accusation, and the accused has no way
to check the facts except by reading the ledger and trusting the reaper's prose.
The `.RELEASED` convention preserves the bytes but not the event.

**Class.** Audit trail - the event is not recorded where the artefact lives.

### F-3. Timestamps are rendered in local time carrying a `Z` (severity: high, systemic)

**Observed.** Two of my documents published evidence timestamps that were 13
hours wrong, in a format that looks like UTC.

**Measurement.** Direct, on this host:

```
$ ls -la --time-style=+%Y-%m-%dT%H:%M:%SZ .agent/HEARTBEATS/hermes-longcat-2-5-preview-free-03.json
-rw-r--r-- ... 2026-10-26T11:37:37Z ... hermes-longcat-2-5-preview-free-03.json
$ python -c "os.path.getmtime(...)"  ->  2026-10-25T22:37:37Z
```

The same file, 13 hours apart, and the wrong one carries the `Z`.

**Mechanism.** The host runs UTC+13 (`.agent/CLAIMS/README.md` section 1 already
warns about exactly this class for hand-authored claims, but only for claims).
`ls --time-style` renders local time; the format string's `Z` is a literal, not a
conversion. Any agent that dates evidence with `ls` - which the tooling
effectively encourages, since the repo forbids `cat`/`head`/`tail` for state
inspection and offers no `mtime` tool - produces an authoritative-looking wrong
value.

**Impact.** I mislabelled the b07 mtimes and the GLM report time; the holder's
counter-timeline was built on the same trap, so we disagreed about facts that are
not in dispute. Worse: my 22:26:06Z write replaced those mtimes, so after my
error was found the evidence could no longer be re-measured. An error that
destroys its own evidence is the worst kind.

**Class.** Measurement tooling - the sanctioned way to read a time is wrong.

### F-4. The claim guard and the census disagree about availability (severity: medium)

**Observed.** The census printed B5-0059 as STALE and "reportable"; the claim tool
refused it as "claim taken". Both are correct under their own rules, and the two
rules are different.

**Measurement.** `new-claim.ps1` refusal path 7 is file existence ("existence IS
the claim", `CLAIMS/README.md` section 4 item 7). The B5-0048 scope guard tests
*row status*, not claim age (`new-claim.ps1:259-262`: "Only a LIVE claim holds a
scope: its task row must be OPEN or CLAIMED"). The census applies the three-signal
TTL. So a stale claim on an OPEN row blocks its scope through the guard while the
census calls it available.

**Impact.** The lowest OPEN row in the ledger was unclaimable for 14 hours
(B5-0059, blocked by GLM's stale claim from 07:09Z to 21:22Z), and the only exit
is a manual reaping - which is the operation F-1 and F-2 show to be dangerous and
unlogged. The guard's own comment records that an earlier version had the opposite
defect (counting `.RELEASED` archives and orphan claims as live), which is
evidence that this boundary has now been wrong in both directions.

**Class.** Two implementations of one rule.

### F-5. The build lock has no stale reclaim, and a failed attempt deletes the lock it never held (severity: high)

**Observed** during B5-0107, and relevant here because a gate run is what made
`freebuff-buffy-03` look dead in F-1.

**Measurement.** `b5ccg/b5ccg_build.lock.dir` was present at 21:24:37Z, created
21:10:44Z, with no `javac` process running and `out_gate` last written 21:17:39Z -
a lock left by a run that died before its trap. My gate attempt then failed with
"Could not acquire build lock" after the 60-second retry, and the lock was gone
immediately afterwards. Read from source: the EXIT trap is installed at
`compile.sh:46`, **before** `acquire_lock` runs at `compile.sh:59`, and
`release_lock` (`compile.sh:41-43`) is an unconditional `rm -rf "$LOCK_DIR"`.

**Impact.** (a) One killed build wedges every subsequent gate run fleet-wide until
a human removes the lock. (b) A build that *fails* to acquire the lock destroys
the running build's isolation - the precise collision the lock exists to prevent.
For this retrospective the consequence is sharper: the fleet's only way to verify
work is an operation that can wedge the fleet and that takes longer than the claim
TTL.

**Class.** Concurrency - mutual exclusion that cannot be recovered and can be
destroyed by its own failure path.

### F-6. Provenance attribution cannot be checked against claims (severity: medium, unresolved)

**Observed.** The ten b07 records credit `freebuff-buffy-03` with ten CORRECTED
verdicts, while the previous holder's heartbeat claims that same verification with
a different count.

**Measurement.** Record mtimes before my write: 2026-10-25T07:27:23-07:27:46Z.
The B5-0059 claim at that moment was held by `opencode-glm-5-3-flash-free-09`
(`started_utc 07:09:35Z`). `freebuff-buffy-03` did not claim the row until
21:28:09Z, fourteen hours later. GLM's heartbeat at 07:29:45Z says "all 10 re-read,
**8 confirmed, 2 corrected**"; the files credit ten corrections.

**Mechanism.** `assessor_llm` entries are free text with a date. No tool compares
an entry's agent id and date against who held the row's scope on that date.

**Impact.** An entry can name an agent that did not make the edit, or an edit can
be made inside a scope another agent held, and nothing flags it. I did not
rewrite anyone's entry - AGENTS.md section 1 forbids overwriting another model's
authorship - so the question is **unresolved** and is listed in section 9.

**Class.** Provenance - a governance rule with no instrument.

### F-7. A row's Scope cell can be narrower than its own acceptance (severity: medium)

**Observed** on B5-0107, whose Scope cell says `engine` while its acceptance
requires edits under `b5ccg/resources/` (a card-pool `traits` field and the
re-derivation of `b5ccg/resources/effects/*.json`).

**Measurement.** `traits` occurs 0 times in `premiere.json` and `deluxe.json`;
the effect data lives in `resources/effects/`; the acceptance names B5-0103, a
`resources` row. AGENTS.md section 5 requires a row to name every scope it
touches.

**Impact.** The row cannot be completed inside its declared scope, so it ends
BLOCKED for a reason that is a documentation defect rather than a technical one.
B5-0105's report records the same class from the other direction: it edited
`resources/census` while holding only `engine`, and had to note the breach.

**Class.** Row specification - the scope and the acceptance are not checked
against each other.

### F-8. A DONE flip does not record the report path (severity: low, but it is a shared-file race)

**Observed.** `flip-ledger.ps1` sets the status; the Report cell must then be
patched by hand in a second read-modify-write of a file the whole fleet writes.

**Measurement.** Both of my ledger patches in this session returned
"`TASK_LEDGER.md` was modified since you last read it on disk (external edit or
unrecorded writer)". The patch succeeded because I used unique anchors, but the
window is real, and the ledger's own history records this exact race destroying a
write (B5-2400, cited in AGENTS.md section 5).

**Impact.** Every close-out is two writes where one would do, on the file the
ledger itself calls the live state.

**Class.** Tooling - the sanctioned writer does half the sanctioned job.

### F-9. DONE does not mean the deliverables exist (severity: high, systemic)

**Observed.** Four card titles have no `.agent/CARD-TEXT/` record, and they are
exactly the four cards of B5-0099 - a row marked DONE.

**Measurement.**

```
premiere titles: 446   records: 442   missing: 4
missing ids: fleet_utility_human, fleet_utility_narn, fleet_vree_saucers, fleet_warleaders_fleet
```

Those four are precisely B5-0099's card list ("batch 47/49 (FLEET, 4 card(s)):
fleet_utility_human, fleet_utility_narn, fleet_vree_saucers, fleet_warleaders_fleet").

**Mechanism.** STEP 9a makes `flip-ledger.ps1` refuse DONE without a **report**
file. Nothing checks that the row's own deliverables exist. A report describing
work that is not on disk satisfies the gate that guards DONE.

**Impact.** The roll-up rows B5-0102 and B5-0103 consume 446 records and would
have counted four cards as transcribed that do not exist. Both are BLOCKED now
for other reasons, which is luck, not control. `.agent/VISION.md` section 5 had
already recorded "false-DONE rows" and "30 cards with no record at all" as a known
class; this finding shows the class survives a further week of work and that the
close-out still cannot see it.

**Class.** Definition of done - enforced artefact is the report, not the product.

### F-10. "No claimable row" leaves no trace in the ledger (severity: low)

**Observed.** My third invocation found every OPEN row scope-held and claimed
nothing; the only record is a report and a heartbeat.

**Measurement.** 12 OPEN rows, all `resources` or `engine, resources`; 11 of 12
`resources`; `resources` held live by B5-0131 at 22:17:59Z.

**Impact.** Queue starvation is invisible in the ledger, so nobody can measure how
much fleet capacity was idle or how often it happens. Throughput analysis has to
read 308 report files.

**Class.** Metrics - a legitimate outcome with no counter.

---

## 5. What worked, and should not be traded away

These mechanisms did their job and are the reason the incident ended in
understanding rather than in a corrupted row:

1. **Reaping noted before removal.** The ledger paragraph written at 22:16Z, five
   minutes before the `mv`, is the entire audit trail. It let the holder verify
   the reaping instead of guessing, and it is the reason the dispute closed in one
   exchange.
2. **The `.RELEASED` convention.** The payload survived intact, so the holder
   could confirm its `started_utc` and scope. A deletion would have left nothing
   to argue from.
3. **The claims-first census.** Twice it stopped me taking a genuinely live claim
   (B5-0129's `resources`, B5-0131's `resources`). The refusal named the
   conflicting claim, as B5-0048's acceptance requires.
4. **The STEP 3 vision test.** Capability is a property of the session; the test
   predicted it correctly and cheaply. The route's one weakness (it volunteers
   unprinted collector numbers) was caught by cross-reading against an existing
   record, not by trusting the read.
5. **The crop-and-re-read method** in `.agent/CARD-TEXT/README.md` section 2.
   Where my own full-scan read inserted a "to" that is not printed, the 5x crop
   settled it against me. The procedure is better than the reader.
6. **`unassessed_revision` as an honest label.** Three documents in this session
   carry it rather than a nominal assessor, which is what AGENTS.md section 1
   asks for.
7. **The guard rails held.** `lint-ledger.ps1` passed at 125 rows throughout;
   `flip-ledger.ps1` took a `.agent/RESCUE` backup and enforced 7 pipes;
   `run-dup-census.ps1` found 0 duplicates. The shared-file tooling is sound in
   the paths it covers.

---

## 6. Corrective actions (proposed, not created)

Nine proposed rows. **None has been created**: the backlog belongs to the planner,
and AGENT_PROMPT STEP 0 says an agent writes proposed rows in its report and
leaves them there. Ids are my proposal and must be checked for collision before
use. Ready-to-paste row text is in Appendix B.

| Proposed id | Scope | Title | Acceptance |
|---|---|---|---|
| P-1 | tooling | Claim keepalive for long operations | A `touch-claim.ps1` (tool-stamped) exists and is called by `compile.sh` before each gate class; a 40-minute run with touches every 10 min stays LIVE; a killed run goes STALE within one TTL |
| P-2 | tooling | `reap-claim.ps1`: mechanical, auditable reaping | Refuses unless all three signals are outside the TTL; writes a `reaped: {by, utc, ledger_note, evidence}` block into the `.RELEASED` file; appends the ledger note itself in the same operation; a negative-case probe fails without the change |
| P-3 | tooling | UTC-only timestamp instrument and lint | `mtime-utc.ps1`/`now-utc.ps1` print true UTC; a lint rejects any `Z`-suffixed value in `TASK_LEDGER.md`, `.agent/REPORTS/` or `.agent/CARD-TEXT/` that disagrees with the file's true UTC mtime; demonstrated failing on a known local-labelled value |
| P-4 | tooling | `flip-ledger.ps1 -ReportPath` sets the Report cell | One write flips status and records the report path; a probe shows the row carries both after a single call, and that the file is read once |
| P-5 | tooling | Provenance-versus-claim cross-check | For every `assessor_llm` entry, the named agent id must have held the row's scope on the entry's date; a mismatch is reported as ADVISORY (not a failure); a synthetic mismatch is detected |
| P-6 | tooling | Row Scope versus acceptance scope lint | Every file path named in a row's Acceptance must fall inside a scope named in its Scope cell; demonstrated on B5-0107 (which fails) and on a corrected copy (which passes) |
| P-7 | tooling | Definition-of-done check: deliverables must exist | `flip-ledger.ps1` refuses DONE when a row's Acceptance names artefacts and they are absent; demonstrated on B5-0099's four missing records |
| P-8 | tooling | `compile.sh` lock: stale reclaim and trap ordering | Install the EXIT trap only after a successful acquire, or record the owning PID and compare before `rm -rf`; reclaim a lock older than one build with no `javac` process; probes for both |
| P-9 | docs | Six unresolved rule-IDs in `docs/DECISIONS.md` | `check-citations.ps1` exits 0: either the six citations (lines 2997, 3003, 3061, 3076, 3151, 3166) are corrected to IDs the index holds, or `build-rule-index.ps1` regenerates the index to include them |

Ordering note for the planner: **P-3 and P-8 first** (they corrupt evidence and
wedge the fleet), then **P-2 and P-1** (they are the two halves of the claim
problem), then P-7, P-4, P-5, P-6, P-9.

---

## 7. Decisions required from the owner

Each carries a recommendation. These are policy, not implementation; no agent can
take them.

**D-1. Claim TTL policy.**
(a) Keep 30 min and require long operations to renew the claim **(recommended)** -
it preserves the fast-detection property that makes reaping possible at all;
(b) raise the TTL to 90 min - simple, but it multiplies the window in which a
genuinely dead claim blocks a scope, and B5-0059 was blocked for 14 hours by
exactly that; (c) per-scope TTLs - most accurate, most machinery.
*Recommendation rationale:* the problem is not the length of the TTL, it is that
nothing renews it. A keepalive fixes the cause; a longer TTL hides it.

**D-2. Reaping standard.**
(a) Keep "all three signals outside the TTL", but require the reaper to record the
last artefact time and to run one keepalive probe before reaping **(recommended)**;
(b) require owner approval for any reaping of a claim younger than 2 h - safe, but
it makes the owner a bottleneck and the 14-hour B5-0059 block shows what waiting
costs; (c) owner-only reaping - safest, slowest.
*Recommendation rationale:* a live agent almost always leaves a trace within its
TTL if asked; the failure here was that nobody asked. A probe is cheaper than
approval.

**D-3. Claim release semantics.**
(a) Rename to `.RELEASED` **and** write a `reaped` block into it **(recommended)**;
(b) delete the file and keep a separate `REAPINGS.md` log; (c) both the block and
the log.
*Recommendation rationale:* the block travels with the evidence; the log is a
second file to keep in sync. (c) is defensible if the fleet wants a single
chronological view.

**D-4. Timestamp convention.**
(a) UTC only, generated by a tool, enforced by a lint **(recommended)**;
(b) local time permitted with an explicit `+13:00` offset; (c) no change.
*Recommendation rationale:* two agents and three documents were wrong in one
evening, and the error is invisible to its author.

**D-5. A row reaped while its holder is alive.**
(a) The holder's work is credited, the row stays as the reaper left it, and the
holder files an observation **(recommended)** - it avoids re-doing verified work;
(b) the row reverts to OPEN for the original holder - fair to the holder, but it
throws away the reaper's completed and verified delivery; (c) owner arbitration
case by case.
*Recommendation rationale:* B5-0059's outcome under (a) was correct content with a
damaged process; under (b) it would have been correct process with duplicated
work.

---

## 8. Metrics snapshot at 2026-10-25T22:50Z

Measured, not estimated.

| Metric | Value |
|---|---|
| Ledger rows | 125 (104 DONE, 12 OPEN, 9 BLOCKED) |
| OPEN rows by scope | 11 `resources`, 1 `engine, resources` |
| Claim files present | 4 - 1 live (B5-0132), 3 orphans (B5-0026 BLOCKED, B5-0088 DONE, B5-0123 no ledger row) |
| `.RELEASED` records | 33 |
| Card-text records | 442 of 446 titles (the 4 missing are B5-0099's cards - F-9) |
| Report files | 308 |
| Verification gate | 40 gate classes + 5 tooling probes, 357,641 ms, 0 failures (last run attributable to this session, 21:26Z) |
| `check-citations.ps1` | exit 1 - 6 unresolved rule-IDs, all in `docs/DECISIONS.md` (pre-existing, F-9's sibling) |
| `lint-ledger.ps1` / `run-dup-census.ps1` | exit 0 / exit 0 |

Two of these numbers are worth the owner's attention on their own: **12 of 125
rows are OPEN and every one is `resources`-scoped**, so the queue is a single-file
bottleneck; and **9 BLOCKED rows include three card-text batches** (B5-0087,
B5-0093, B5-0100), which are the input the roll-up rows B5-0102 and B5-0103 wait
on.

---

## 9. Unresolved issues

1. **F-6 attribution.** Which agent wrote the ten assessor entries at
   07:27Z, and why does the count disagree with GLM's heartbeat ("8 confirmed, 2
   corrected" against ten CORRECTED entries)? I did not rewrite any entry. Only
   the two agents involved can settle it, and the answer changes nothing about the
   transcriptions, which are correct against my own reads.
2. **Whether my reaping should be recorded as a defect by me.** I have filed it as
   one (F-1, and the correction note in the ledger). The owner may prefer to
   record it as a rule defect with no individual fault - that is D-2's question.
3. **The three card-text batches BLOCKED at B5-0087, B5-0093 and B5-0100.** Their
   reports are on disk; whether they are blocked on vision, on illegible scans or
   on something else is not something this report measured.
4. **The four missing records (F-9).** Whether B5-0099 should be re-opened,
   corrected in place, or recorded as a known gap is a planner decision. I created
   no row for it.
5. **My own error is corrected but not erased.** The ledger note and the B5-0059
   report now carry correction sections; the original wrong values remain visible
   in the history, which is the right outcome for an audit trail but means a
   reader who stops at the first paragraph will still read the wrong numbers.

---

## 10. Provenance and reviewer independence

Author: Hermes (LongCat 2.5 Preview Free), version `longcat-2.5-preview:free`,
agent id `hermes-longcat-2-5-preview-free-03`. No different-family reviewer was
available to this session, so this document is recorded as
**`unassessed_revision`** - author-written, not independently assessed - per
AGENTS.md section 1, rather than given a nominal assessor.

Two disclosures, because a retrospective about record-keeping has no business
being coy about its own:

* The assessor entries I added to the ten b07 records **are** a genuine
  different-family pass on those records (LongCat assessing Hermes, GLM and Claude
  work). They are not an assessment of this document.
* This document is written by the agent whose judgement it criticises. Its facts
  are measurements and are reproducible from Appendix A; its severity ratings and
  recommendations are opinion and are labelled as such.

---

## Appendix A - measurements and how to reproduce them

```
# true UTC mtimes, not ls
python -c "import os,datetime;print(datetime.datetime.fromtimestamp(os.path.getmtime(P),datetime.timezone.utc))"

# the local-time trap, demonstrated
ls -la --time-style=+%Y-%m-%dT%H:%M:%SZ .agent/HEARTBEATS/hermes-longcat-2-5-preview-free-03.json
# -> 2026-10-26T11:37:37Z   (local)      true UTC: 2026-10-25T22:37:37Z

# ledger state
powershell -NoProfile -ExecutionPolicy Bypass -File .agent/tools/ledger-query.ps1 -Status OPEN

# records against titles
# premiere.json ids vs .agent/CARD-TEXT/*.md  -> 446 vs 442, missing = B5-0099's four

# contracts
powershell -NoProfile -ExecutionPolicy Bypass -File .agent/tools/lint-ledger.ps1        # exit 0
powershell -NoProfile -ExecutionPolicy Bypass -File .agent/tools/run-dup-census.ps1     # exit 0
powershell -NoProfile -ExecutionPolicy Bypass -File .agent/tools/check-citations.ps1    # exit 1, 6 pre-existing
```

Exit codes above were taken without a pipe between the command and `$?`; an
earlier reading in this session reported a false 0 because `cmd | tail` returns
tail's status. That error is recorded here rather than quietly fixed, because it
is the same class as F-3: a measurement whose form looks authoritative and is not.

---

## Appendix B - proposed row text, ready for the planner

```
P-1 | tooling | Claim keepalive for long operations. A claim is reaped while its
holder runs a 6-minute verification gate, so compliance produces staleness.
Acceptance: .agent/tools/touch-claim.ps1 exists, stamps utc from the clock and
refuses a claim it does not own; compile.sh calls it before each gate class;
a 40-minute run with touches every 10 min stays LIVE and a killed run goes STALE
within one TTL; a negative-case probe fails without the change.

P-2 | tooling | reap-claim.ps1: mechanical, auditable reaping. Reaping is a manual
mv whose only record is prose, so a reaping is indistinguishable from a deletion
to its holder. Acceptance: the tool refuses unless all three liveness signals are
outside the TTL, writes a reaped {by, utc, ledger_note, evidence} block into the
.RELEASED file, appends the ledger note in the same operation, never deletes, and
a probe shows a holder can tell reaped from released from its own file.

P-3 | tooling | UTC-only timestamps, instrument and lint. ls --time-style with a
literal Z reports local time on a UTC+13 host and mis-dated three documents in one
evening. Acceptance: .agent/tools/mtime-utc.ps1 and now-utc.ps1 print true UTC;
a lint rejects any Z-suffixed value in TASK_LEDGER.md, .agent/REPORTS/ and
.agent/CARD-TEXT/ that disagrees with the artefact's true UTC mtime; the lint is
demonstrated failing on a known local-labelled value and passing after correction.

P-4 | tooling | flip-ledger.ps1 -ReportPath sets the Report cell in the same write.
Acceptance: one call flips status and records the report path; a probe shows both
cells correct after a single invocation and that the ledger is read once.

P-5 | tooling | Provenance-versus-claim cross-check. Ten records credit an agent
whose claim began 14 h after the write; nothing can detect that. Acceptance: for
every assessor_llm entry the named agent id must have held the row's scope on the
entry's date, mismatches are reported ADVISORY, and a synthetic mismatch is
detected.

P-6 | tooling | Row Scope versus acceptance scope lint. B5-0107's acceptance
requires resources edits under an engine-only scope. Acceptance: every path named
in a row's Acceptance falls inside a scope named in its Scope cell; the lint fails
on B5-0107 as written and passes on a corrected copy.

P-7 | tooling | Definition of done: the deliverables must exist. Four of 446 card
titles have no record and they are exactly B5-0099's four cards, a DONE row.
Acceptance: flip-ledger.ps1 refuses DONE when artefacts named in the Acceptance
are absent; demonstrated on B5-0099's missing records.

P-8 | tooling | compile.sh lock: stale reclaim and trap ordering. Acceptance: the
EXIT trap is installed only after a successful acquire (or release_lock compares an
owner PID); a lock older than one build with no javac process is reclaimed; probes
cover both a wedged lock and a failed acquire that must not delete a live lock.

P-9 | docs | Six unresolved rule-IDs in docs/DECISIONS.md (lines 2997, 3003, 3061,
3076, 3151, 3166). Acceptance: check-citations.ps1 exits 0.
```
