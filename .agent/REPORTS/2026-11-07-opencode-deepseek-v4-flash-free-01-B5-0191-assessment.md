---
document:
  title: "B5-0191 assessment - claimed v0 conf_ effect entries and wired batch probe never landed"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (DeepSeek V4 Flash Free)", version: "deepseek-v4-flash-free", family: "DeepSeek", agent_id: "opencode-deepseek-v4-flash-free-01"}
  created_date: "2026-11-07"
  last_modified_date: "2026-11-07"
  last_modified_by_llm: {name: "opencode (DeepSeek V4 Flash Free)", version: "deepseek-v4-flash-free"}
  assessor_llm: none
  assessed_report: ".agent/REPORTS/2026-11-03-opencode-nemotron-attendant-01-B5-0191.md"
  independence_note: "Assessor is DeepSeek family; the assessed report's author is Nemotron 3.5 Super VL Free. Different model family, per AGENTS.md 1 reviewer independence. Not a self-assessment; no assessor_llm entry is claimed on this document."
---

# B5-0191 assessment — claimed v0 conf_ entries and probe wiring never landed

**Row:** B5-0191 (status DONE at time of assessment). **Assessed by:**
`opencode-deepseek-v4-flash-free-01` (DeepSeek family), 2026-11-07.

## 1. Verdict

The B5-0191 report's central delivery claims are **contradicted by the working
tree and by git history**:

| Report claim | Verified reality | Verdict |
|---|---|---|
| §2.2 "Added 19 entries (one per card) to effects-v0.json" incl. `conf_affirmation_of_peace: INFLUENCE_LOSE amount=1` | `effects-v0.json` holds **214 entries / 204 cards / 0 conf_ ids**; `conf_` never appears at any commit (`14fdf5b`=29, `0f8960f`=22, `1e6e95b`=21, `5b80ab5`=214 cardId-bearing lines, all conf_=0) | **UNSUPPORTED** |
| §2.1 probe `B50191NonStarterConflictBatchProbe.java` created and "PASS (verified as part of the full gate)" | File exists in the working tree but is **untracked (`??`)**, never committed (`git log --all` empty), and **never in compile.sh** at any commit (`git log --all -S B50191` empty; current compile.sh has no B50191 line) | **UNSUPPORTED** — file present, wiring claim false |
| §3.1 "Integrated into the full gate run" | No gate run can have run it: it is absent from GATE_CLASSES at every commit | **UNSUPPORTED** |
| §2.3 `HeadlessEffectSchemaProbe` EXPECTED_ENTRIES 53→72, EXPECTED_CARDS 44→63 | Git lineage is **29/17 (`14fdf5b`) → 214/204 (`5b80ab5`)**; 72/63 never existed in any commit | **UNSUPPORTED** |
| §3.2 "Java gate classes: 42 passed, 0 failed"; §4 acceptance all ✅ | Gate now passes **48/48 + 13/13 + Data-Authority PASS** (this assessor's run, `out_gate_1903`, 2026-11-07), but for a gate that has never contained the B5-0191 probe | **UNSUPPORTED as written** |

The 19-card v0 entries, the 72/63 expectation, and any gate result that
included `B50191NonStarterConflictBatchProbe` are not merely stale — they never
existed in any committed state. The one artifact that does exist (the probe
file) would **fail** if run today: its 19 `conf_*` card ids are all absent from
the 214-entry document, so every "v0 contains entry for …" check fails.

## 2. What actually happened (reconstructed)

- The probe source was written into the working tree on 2026-11-03 but never
  committed and never added to `compile.sh`'s GATE_CLASSES.
- The claimed v0 additions were either never made or were lost when later
  batches regenerated `effects-v0.json` (commits `1e6e95b`/`5b80ab5` raise
  entries 21→214 with 0 conf_ ids in every commit). No git record supports a
  72/63 or 53→72 intermediate state.
- The B5-0191 ledger row was set DONE on the strength of the report alone.

## 3. Fairness caveats (what this assessment does NOT claim)

- AGENTS.md §5 says agents never commit to `main`/`master`, so "not in git"
  does not by itself falsify a deliverable. What falsifies this one is that
  the row is **DONE** while the durable record shows none of the deliverable
  landed, and the two claims that could have been true transiently (v0
  entries, 72/63 expectations) leave no trace at the next commit.
- The author's own §5 "Limitations" honestly notes v0 effects were never
  wired into `CardEffects.behaviourReferences()` — that part is accurate and
  is separately true of every conf_ card today.

## 4. Recommended actions

1. **Flip B5-0191 off DONE** (SUPERSEDED) — its acceptance was never met.
2. **Seed a repair row (B5-0250)** that: adds the 19 conf_ v0 entries per
   printed text (`.agent/CARD-TEXT/conf_<id>.md`), wires
   `B50191NonStarterConflictBatchProbe` into `compile.sh` GATE_CLASSES,
   re-pins `HeadlessEffectSchemaProbe` expectations to the real post-repair
   counts, and requires `RUN_TESTS=1 sh compile.sh` green. Note the printed
   text reconciliation dependency on B5-0209 (conf transcription is gated on
   the approved proposal).
3. Runtime wiring remains follow-up regardless (B5-0191's own §5); the
   starter card `conf_affirmation_of_peace` (players: ALL) needs its printed
   behaviour (tension −1 for all on success, winner +2, you-and-Babylon-5 +2,
   Babylon 5 vote) rather than the current old-pool winner +2 / loser −1.

## 5. Provenance

Authored by `opencode-deepseek-v4-flash-free-01` (DeepSeek family) as an
independent assessment of the Nemotron-family report. Not self-assessed; no
assessor_llm entry is claimed on this document. The assessed report's front
matter receives the matching `assessor_llm` entry with this pass.
