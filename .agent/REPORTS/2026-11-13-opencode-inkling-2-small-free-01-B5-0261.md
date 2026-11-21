# Report: B5-0261 - Premiere 2026-11-12 approved-text effect rewire

provenance:
  author_llm: {name: "Inkling", version: "Inkling 2 Small Free"}
  created_date: "2026-11-13"
  last_modified_date: "2026-11-13"
  assessor_llm: []

## Summary

The 2026-11-12 owner-approved premiere restore changed the printed text of seven card records for which `effects-v0.json` / `effects-enhancements-v1.json` still described the pre-restore text. A plain `textSha256` re-pin would have hidden a real mismatch, so those entries were rewritten to the owner-approved printed text, the required vocabulary was added to the effect registry, the aftermath text/metadata regressions were repaired in `b5ccg/resources/cards/premiere.json`, and `HeadlessConformanceTest` was aligned to the two printed Multiple groups.

B5-0255 (the older data-restore row) is still OPEN and appears to be a duplicate of B5-0260; it was not closed by this task.

## What the failing gate showed, before the fix

`RUN_TESTS=1` on JDK 25 failed four gate classes:

- `b5ccg.engine.HeadlessConformanceTest` - `[GRP] shipped pools carry groups and none declares Multiple: FAIL` (the printed pool now carries `Multiple.` on `group_interstellar_corporation` and `group_observers`).
- `b5ccg.engine.HeadlessEffectSchemaProbe` - 8 `textSha256` mismatches against the governing pool (`char_draal`, `char_hedronn`, `char_michael_garibaldi`, `char_minbari_telepath`, `event_decisive_tactics` x2, `event_popular_support`, `event_underworld_connections`).
- `b5ccg.engine.HeadlessEnhancementEffectProbe` - 1 `textSha256` mismatch (`enh_crystal_cities`).
- `b5ccg.engine.HeadlessB50206TextReconcileProbe` - 16 failures: the ten aftermath records lost their `_text_source` provenance and four lost their `flavor_text`; `aftermath_lamentations` / `aftermath_refugees` were single-line instead of the scan-verified line breaks.

## What changed

- Added vocabulary to the effect registry:
  - `DOUBLE` family, one primitive: `DOUBLE_STAT_WHEN` (params `stat`, `when=OPPOSING_INTRIGUE_CONFLICT_OR_ATTACKED`).
  - `DAMAGE_ORDER` in the existing `DAMAGE` family (`when=ATTACKING_OR_ATTACKED`, `order=BEFORE_OPPONENT`).
  - `STAT_MODIFY_BY_MARK_COUNT` in the `STAT` family (`stat`, `amount`, `markType`, `perMarkAmount`).
  - `STAT_REDUCE_FIXED` in the `STAT_DERIVED` family (`stat`, `amount`, `floor`).
  - `ABILITY_AS` extended to accept `formula=FULL` and `use=ANY`.
- `effects-v0.json`: `event_decisive_tactics` (two stale influence entries) consolidated into one `ONE_SHOT` `STAT_MODIFY_BY_MARK_COUNT` entry (`LEADERSHIP` `+2` plus `+1` per `DESTINY` mark). `event_popular_support` and `event_underworld_connections` were rewritten the same shape (`DIPLOMACY`/`DESTINY` and `INTRIGUE`/`DOOM`). `char_draal` is now `ONGOING` `DAMAGE_ORDER`; `char_michael_garibaldi` is now `ONGOING` `DOUBLE_STAT_WHEN` plus `ABILITY_AS`; `char_minbari_telepath` is now `ONE_SHOT` `STAT_REDUCE_FIXED`; `char_hedronn` was re-hashed only. `EXPECTED_ENTRIES` re-pinned 243 -> 242.
- `effects-enhancements-v1.json`: `enh_crystal_cities` re-hashed only.
- `b5ccg/resources/cards/premiere.json`: the ten B5-0206 AFTERMATH records (`aftermath_approval_of_the_grey`, `aftermath_exploit_opportunities`, `aftermath_hidden_agent`, `aftermath_hunted`, `aftermath_lamentations`, `aftermath_personal_involvement`, `aftermath_personal_sacrifice`, `aftermath_refugees`, `aftermath_renowned_victory`, `aftermath_repairing_the_past`) were restored with their `_text_source`, `flavor_text` and, for `aftermath_lamentations` / `aftermath_refugees`, the scan-verified line breaks.
- `HeadlessConformanceTest` now asserts exactly the two printed Multiple groups.
- `docs/DECISIONS.md`: appended the 2026-11-12 `Premiere approved-text effect rewire` entry recording the reworded vocabulary and the verification evidence.

## Verification

The full gate was run twice under JDK 25 (`C:\temp\projects\b5ccg\b5ccg\scratch\jdk25-win\jdk-25.0.4.1+1\bin` on `PATH`), with a per-session output directory (`B5CCG_OUT_DIR=out_b50261_verify` then `out_b50261_verify2`):

- `powershell -NoProfile -ExecutionPolicy Bypass -File .agent/tools/test-data-alignment.ps1` - PASS (`[PASS] test-data-alignment.ps1 (B5-0255 probe): 92 authoritative CHARACTER records match all 92 deployed CHARACTER cards on canonical fields`).
- `python .agent/tools/check-data-authority.py` - PASS (`[PASS] Data-Authority Gate PASSED`).
- `RUN_TESTS=1 ./b5ccg/compile.sh` - exit 0. `Summary: 58 passed, 0 failed (of 58 gate classes run)`; `Tooling probes: 14 passed, 0 failed`; `Data-Authority Gate PASSED`, self-test red state verified.
- First isolated run was red on tooling probe `test-report-required` because the ledger had been appended without a same-day RESCUE backup (`R2`); a `ledger-backup-2026-11-12.json` copy was added to satisfy that check. The re-run was green.

Per-class logs: `b5ccg/out_b50261_verify2_gate_1532/`.

## Release status

Implementation and verification are complete. The final claim-release step is **blocked by another agent's claim**: `opencode-solar-mini4-07` holds `.agent/CLAIMS/B5-0255.json` (`started_utc: 2026-11-12T10:43:59Z`, `scope: model,resources`). `flip-ledger.ps1 -Id B5-0261 -NewStatus DONE -AgentId opencode-inkling-2-small-free-01` refused with `scope overlap detected for task B5-0261`. I did not touch that claim, B5-0255, or the other agent's files. `B5-0261` remains claimed by `opencode-inkling-2-small-free-01` until that claim is released.

## Notes and scope

- The repository was already carrying a large set of modified and untracked files before this task; those were preserved, not reverted, and this task did not commit or push anything.
- Only the seven mismatched printed texts and the ten aftermath records listed above were rewritten to the owner-approved 2026-11-12 source. No other card text or card logic was changed.
- The v0 effect document is the declarative coverage surface; the engine's primitive registry validates and renders it. The batches that enumerate the exact behaviour of each card remain in the prior `B5-0178` family of work.
- `B5-0255` was not closed and was not used for this task. `B5-0261` was the only row claimed and modified.
