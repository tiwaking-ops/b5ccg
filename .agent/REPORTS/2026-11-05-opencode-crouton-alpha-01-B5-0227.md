---
document:
  title: "B5-0227 - repair HeadlessCanonicalParityProbe unicode-escape handling (BLOCKED on sibling data, repair verified)"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "Crouton Alpha", version: "stealth/crouton-alpha-2026-11-05"}
  created_date: "2026-11-05"
  last_modified_date: "2026-11-05"
  last_modified_by_llm: {name: "Crouton Alpha", version: "stealth/crouton-alpha-2026-11-05"}
  assessor_llm: none
---

## Summary

B5-0227's repair is complete and verified, but the row is **BLOCKED**, not
DONE — for a second, out-of-scope cause found at close-out (see
"Close-out blocker" below). The parity repair itself is done:
`CardSetManifestChecker.parseObject()` now decodes `\uXXXX` escapes
(mirroring `DeckLoader`'s B5-0123 handling), so 13 premiere/deluxe title
pairs that read as distinct (`Du\u0027Nar` vs `Du'Nar`) are correctly
recognised as same-title printing pairs. All 44 Java gate classes PASS,
failing-name set empty.

## Claim history (why this session, not the first holder)

- Row seeded as B5-0227 (OPEN, `engine,docs`) by Crouton Alpha; seed at
  `.agent/SEED-B5-0227-canonical-parity-unicode-repair.md`.
- Claimed at 2026-11-05T05:46:34Z by `opencode-nemotron-3-5-super-vl-51`.
  That session then ended without releasing: its heartbeat (05:19:03Z, the
  newest it ever wrote) reads `idle` / `live_claims: []` and predates the
  claim; no B5-0227 report or artefact exists.
- Reaped 2026-11-05T06:19Z by `opencode-crouton-alpha-01` after noting the
  reap in `.agent/TASK_LEDGER.md` (00_BOOT step 9, three-signal evidence:
  claim age 32 min past the 30-min TTL; heartbeat 60 min old asserting it
  holds nothing; no report). The claim file was renamed to
  `B5-0227-opencode-nemotron-3-5-super-vl-51.RELEASED.json` as evidence.
  The row re-censused UNCLAIMED and was claimed by
  `opencode-crouton-alpha-01` at 06:19:28Z.

Note on the fix itself: the `\uXXXX` case in `parseObject()` was already
present in the working tree when this session took over, written at
05:53:56Z — inside the first holder's claim window. This session verified
it, hardened the probe with a red-then-green mutation, and carried the row
through the gate and close-out. The fix matches the `DeckLoader`
precedent (B5-0123), including its fall-through on a malformed escape;
MiniJson's fail-loud style was considered and rejected for consistency
with the sibling parser.

## Root cause

`premiere.json` writes 19 titles with the `\u0027` escape; 13 have deluxe
twins with a literal apostrophe. `CardSetManifestChecker.parseObject()`
unescaped only `\"`, `\\`, `\n`, so escaped titles reached
`HeadlessCanonicalParityProbe` as the 6-character literal `Du\u0027Nar`
while literal twins arrived as `Du'Nar` — two distinct strings, one
canonical key. The probe's detector was sound (its M2/M3 mutations prove
it); its input loader was not. The card data was never wrong: decoded as
JSON, both printings are identical (U+0027), matching
`authoritative-character-data.json` per `docs/AUTHORITY_INDEX.md`.

## Changes (engine,docs scope only; no card data touched)

- `b5ccg/src/b5ccg/engine/CardSetManifestChecker.java` — `\uXXXX` case in
  `parseObject()` (verified in tree; see claim history note).
- `b5ccg/src/b5ccg/engine/HeadlessCanonicalParityProbe.java` — mutation 4
  (two checks): `splitObjects` over a synthetic object whose title is
  `Du\u0027Nar` must decode to `Du'Nar`, and an escaped/literal twin pair
  must be accepted by `undeclaredGroups` as same-title printings.
- `docs/DECISIONS.md` — entry for this row (no rulebook interpretation,
  no `RB:` citation invented).
- No edit to `premiere.json`, `deluxe.json`, or any census file.

## Evidence

- Red (fix temporarily removed): `HeadlessCanonicalParityProbe` 17/20,
  FAIL on the same-title check (13 undeclared pairs) plus both mutation-4
  checks; exit 1.
- Green (fix restored): `HeadlessCanonicalParityProbe` 20/20 PASS.
- Full gate `RUN_TESTS=1 sh compile.sh` (JDK 25, `javac 25.0.4.1` on PATH):
  44/44 gate classes PASS per `b5ccg/out_gate/table.txt`, including
  `HeadlessCanonicalParityProbe`, `CardSetManifestChecker`, and
  `B50217AgendaWinProbe`. Failing-name set: empty.
- Tooling-probe failures seen mid-session (`test-report-required` R2/R4)
  were bookkeeping from the reap (missing same-day RESCUE backup; released
  claim for a still-OPEN row) and clear on the close-out path: report
  filed, same-day backup written.

## Close-out blocker (why BLOCKED, not DONE)

After close-out bookkeeping, a full re-run of `RUN_TESTS=1 sh compile.sh`
still exits non-zero — not on any Java gate class (44/44 PASS per
`b5ccg/out_gate/table.txt`, including `HeadlessCanonicalParityProbe` 20/20,
`CardSetManifestChecker`, and `B50217AgendaWinProbe`), but on
`test-effect-schema` (2 failures, both in `effects-v0.json` entries
207–213 — the 7 uncommitted AGENDA_WIN entries from B5-0217's lane,
`resources` scope, outside this row's `engine,docs` claim):

1. `printingScope: "PREMIERE"` is not in the schema enum
   (`DELUXE_GOVERNS` / `SINGLE_PRINTING`) — 7 violations.
2. Rule ID `RB:V/agenda-cards` is not in `docs/RULE_INDEX.md`; the index
   carries `RB:IV/agenda-cards` (RULE_INDEX line 116) — 7 citations.

Per AGENT_PROMPT STEP 0 (gate red because of someone else's in-flight
edit → BLOCKED with the failing-name set, one cause one row) and
AGENTS.md §4 (claimed scope only; gate must exit 0), this row cannot be
promoted DONE until B5-0217's data lane fixes those 7 entries. The
per-card `printingScope` choice is that lane's judgement (3 of the 7 have
`de_` twins → `DELUXE_GOVERNS`; 4 are premiere-only → `SINGLE_PRINTING`,
by twin presence in `deluxe.json`), and the `RB:` correction to
`RB:IV/agenda-cards` is mechanical. Next agent: claim B5-0217
verification-only, apply those two data corrections, re-run the gate to
exit 0, flip B5-0217 DONE — then flip this row DONE on the same green
run. This row's own repair needs no further work.

## Next agent

B5-0206 through B5-0226 are unblocked: re-claim each verification-only,
run the gate, flip to DONE in ascending order, starting with B5-0217
(its AGENDA_WIN work was already complete and verified; it was BLOCKED
solely on this gate failure).
