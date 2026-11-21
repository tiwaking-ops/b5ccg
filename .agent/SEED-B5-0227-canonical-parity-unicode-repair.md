---
document:
  title: "Seeded prompt: repair HeadlessCanonicalParityProbe unicode-escape handling (B5-0227)"
  status: "Advisory (.agent/): implementation seed for B5-0227"
  provenance:
    author_llm: {name: "Crouton Alpha", version: "stealth/crouton-alpha-2026-11-05"}
    created_date: "2026-11-05"
    seeded_row: "B5-0227"
    unblocks: "B5-0206 through B5-0226 (all BLOCKED on the same gate failure, incl. B5-0217 AGENDA_WIN)"
---

# B5-0227 — repair HeadlessCanonicalParityProbe: 13 false title collisions from undecoded \u0027 escapes

Seeded task: B5-0227 (OPEN on append, scope engine,docs). This is the single
unblock for the whole B5-0206..B5-0226 BLOCKED queue. Fix it here, once, and
the blocked rows re-verify in cascade — do not re-fix it per row.

## Symptom (measured 2026-11-05, staged JDK 25.0.4.1 on PATH)

`RUN_TESTS=1 sh compile.sh` in `b5ccg/`: **43 passed, 1 failed of 44 gate
classes**. The sole failing-name set member is
`b5ccg.engine.HeadlessCanonicalParityProbe` (17/18 checks):

```
[B5-0003] every canonical collision is a same-title printing pair: FAIL -- 13:
canonical key 'char_dunar' shared by [char_dunar, de_char_dunar] with 2 distinct
title(s): [Du\u0027Nar, Du'Nar] | canonical key 'char_durog' ...
| canonical key 'char_gdrog' ...
```

The probe prints only the first 3 (its `firstFew` helper); the full set is 13
pairs. `premiere.json` carries 19 titles using the `\u0027` escape; 13 of them
have a deluxe twin written with a literal apostrophe.

## Root cause (already diagnosed — verify, then fix)

The data is **correct**. Decoded as JSON, both printings have the identical
title: `Du'Nar` = `Du'Nar` (U+0027 in both, verified by codepoint dump).
`MiniJson.string()` (MiniJson.java lines 194-205) decodes `\uXXXX` properly, so
the game itself reads these titles fine.

The defect is in the checker's hand-rolled parser:
`CardSetManifestChecker.parseObject()` (CardSetManifestChecker.java lines
281-291) unescapes only `\"`, `\\`, `\n`. A `\u0027` sequence falls through
to the default branch, which appends the backslash and continues — so the
premiere title reaches the probe as the 6-character literal `Du\u0027Nar`
while the deluxe title (literal `'`) arrives as `Du'Nar`. Two distinct
strings, one canonical key, probe correctly reports an undeclared group (see
`undeclaredGroups`, HeadlessCanonicalParityProbe.java lines 187-209; the
probe's own M2/M3 mutation checks prove the detector itself is sound).

Note: Nemotron's B5-0217 report
(`.agent/REPORTS/2026-11-05-opencode-nemotron-3-5-super-vl-01-B5-0217.md`)
named only the first 3 pairs and called it a "premiere/deluxe title
apostrophe mismatch" — right symptom, incomplete count, and it did **not**
identify the parser cause. Do not treat the data as needing a title edit.

## The fix (engine scope only)

In `b5ccg/src/b5ccg/engine/CardSetManifestChecker.java`, `parseObject()`:
add a `\uXXXX` case mirroring `MiniJson.string()` (lines 194-205) — read the
4 hex digits, append `(char) Integer.parseInt(hex, 16)`, advance past them,
fail loud on a truncated or bad escape exactly as MiniJson does. Keep the
existing `\"`, `\\`, `\n` cases untouched. This is the only file that needs
to change; it is the shared loader behind both `CardSetManifestChecker` and
`HeadlessCanonicalParityProbe`, so one fix clears both gate classes.

Do **not** "fix" this by rewriting `premiere.json` titles to literal
apostrophes: that leaves the latent parser bug in place for the next escaped
character, and the deployed data already matches the authoritative source
(`authoritative-character-data.json`, per `docs/AUTHORITY_INDEX.md`).

## Probe (mandatory red-then-green)

Extend `HeadlessCanonicalParityProbe` (or a checker self-test it calls) with a
mutation that fails without the fix: e.g. `splitObjects`/`parseObject` over a
synthetic object whose title is `Du\u0027Nar` must yield the title `Du'Nar`
(single `'`, U+0027), and a `\u`-escaped twin pair must be accepted as
same-title printings by `undeclaredGroups`. Record red-then-green evidence
(probe FAIL with the `\u` case reverted, PASS with it) in the row report —
this is the §4 behaviour-change probe rule.

## Acceptance

1. `HeadlessCanonicalParityProbe` 18/18+ (or 19/19 with the new mutation) PASS.
2. Full verification gate `RUN_TESTS=1 sh compile.sh` (JDK 25 on PATH, per
   AGENTS.md section 2) exits 0 — 44/44, failing-name set empty. Compare by
   failing-name set, never byte equality.
3. `CardSetManifestChecker` still exits 0.
4. Change logged in `docs/DECISIONS.md` (cite the probe's B5-0003 row; no
   rulebook interpretation, so no `RB:` citation is needed or invented).
5. No edit to `premiere.json`, `deluxe.json`, or any census file. A diff
   touching card data is a scope violation — stop and re-read this seed.
6. Contracts: `run-dup-census.ps1`, `check-citations.ps1`, `lint-ledger.ps1`
   all exit 0; report to `.agent/REPORTS/<date>-<agent-id>-B5-0227.md`;
   claim released.

## After this row lands (cascade, no new fixes)

Re-claim each BLOCKED row verification-only and flip to DONE in ascending
order, starting with **B5-0217** (its 7 AGENDA_WIN cards, probe, and census
work are already complete and were verified green in the B5-0217 report —
it was BLOCKED solely on this gate failure), then B5-0206..B5-0216 and
B5-0218..B5-0226. Each re-verification needs only the gate run plus the
ledger flip and report; no card work repeats.

## Anti-patterns

- Do not expand scope into the blocked rows' card work; this row repairs the
  gate, nothing else.
- Do not declare green on `compile.bat` (compile-only) — the verification
  gate is `RUN_TESTS=1 sh compile.sh`.
- Do not normalize data to dodge the bug (see fix section).
- Do not run the gate under JDK 8 from the default PATH — it rejects
  `--release 8`. Put the staged JDK 25 on PATH first and record
  `javac -version` verbatim in the heartbeat.
- Scope is `engine,docs`. Never commit to `main`/`master`; a private task
  branch only if the row requires a commit (D3).
