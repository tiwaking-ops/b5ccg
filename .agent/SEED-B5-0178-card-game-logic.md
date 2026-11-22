---
document:
  title: "Seeded prompt: implement game logic for each unimplemented card (B5-0178)"
  status: "Advisory (.agent/): implementation seed for B5-0178"
provenance:
  author_llm: {name: "opencode (Beam 1.0 501B A23B)", version: "beam-2026-10-31-01", agent_id: "opencode-beam-01"}
  created_date: "2026-10-31"
  seeded_row: "B5-0178"
---

# B5-0178 — implement game logic for each unimplemented card

Seeded task: B5-0178 (OPEN, scope engine,resources,docs). Vision: every card in the cleaned pool (`b5ccg/resources/cards/premiere.json` + `deluxe.json`, 829 records) must actually *do* what its printed text says when played. Today 329 behaviour-bearing cards are unimplemented (B5-0128 tripwire: 81 starter-deck + 248 other). This seed describes how game logic is wired in this repo so a claimant can implement without rediscovering the shape.

## Where card logic lives (read these first)

1. `b5ccg/src/b5ccg/engine/CardEffects.java` — hand-written behaviour for the oldest classes: aftermath triggers, agenda grants, enhancement stat modifiers, contest verdicts. Grouped as static methods (`applyPlayEnhancement`, `applyAftermathEffect`, `applyAgendaOnPlay`, `triggerMet`, `hasRegisteredEffect`).
2. `b5ccg/src/b5ccg/engine/effect/` — the v0 effect engine: `EffectLoader`, `EffectPrimitiveType`, condition/target/scope/duration enums, primitive implementations. Schemas under `.agent/tools/schemas/effect-document.schema.json`.
3. `b5ccg/resources/effects/effects-v0.json` — v0 effect document for the remaining cards (one entry per card where expressible).
4. `b5ccg/resources/effects/effects-groups-v1.json` / `effects-enhancements-v1.json` — pilot effect documents for GROUP (26) and ENHANCEMENT titles.
5. The probes that turn "is it implemented?" into a pass/fail gate:
   - `HeadlessUnimplementedTextTripwire` (line 180 of compile.sh gate list)
   - `HeadlessGroupEffectProbe`, `HeadlessEnhancementEffectProbe`, `HeadlessEffectSchemaProbe`
   - `EffectCensusChecker`

## The census class drives the implementation strategy

B5-0005's census assigns each title a class (TRIGGERED, CONFLICT_VARIANT, STAT_MODIFIER, ONE_SHOT, DECK_HAND, RESTRICTION, COST_MODIFIER, AGENDA_WIN, BESPOKE, etc.). Implement in that order of expressibility:

- STAT_MODIFIER / COST_MODIFIER / RESTRICTION — usually one primitive (STAT_MODIFY, COST_MODIFY) plus a condition; express in v0 effect JSON first, only touch Java if the primitive is missing.
- TRIGGERED — needs a trigger window and a target; usually expressible in v0.
- ONE_SHOT / DECK_HAND — one-time effect; express in v0 if a primitive covers it.
- CONFLICT_VARIANT — change how the conflict pays out; often needs a CardEffects helper (`isNegotiatedSurrender`, `isDiplomaticAdvantage`, etc.) consulted by `RulesEngine`.
- AGENDA_WIN — win bonus; consult `CardEffects.applyAgenda*`.
- BESPOKE — honest escape hatch: a dedicated Java method + a probe. Never paper over with a wrong primitive.

Before writing code, read the pilot precedents:

- B5-0034 (Groups pilot) + B5-0052 (conflict-type fix)
- B5-0035 / B5-0149 (Enhancements vocabulary delta V1-V32)
- B5-0107 (vocabulary additions so the printed Vorlon Enhancement card expresses)

## Batch plan (claim one batch per claim)

Ordering (starter deck failures first, because a starter-deck unimplemented card is fatal for playtesting):

1. Starter-deck STAT_MODIFIER cluster — Character/Fleet/Enhancement stat bumps. One effect entry or CardEffects method each. Probe: extend `HeadlessUnimplementedTextTripwire`'s baselined count downward by the batch size.
2. Starter ONE_SHOT cluster — event/aftermath one-shots.
3. Starter TRIGGERED/RESTRICTION/COST_MODIFIER — needs conditions.
4. Starter CONFLICT_VARIANT / AGENDA_WIN / BESPOKE — the hard ones; BESPOKE demands a dedicated method.
5. Non-starter clusters in the same order, 10-20 cards per batch (the ledger's card-text batches were 6-10; match that granularity so a claim is small and releasable).

## How to land a batch (AGENTS.md sec 4 contract)

1. Claim the row with `.agent/tools/new-claim.ps1` (scope `engine,resources,docs` — name all three). Never alongside another live engine/resources/docs claim.
2. Read the printed text from `.agent/CARD-TEXT/<id>.md`, NOT the paraphrased pool text.
3. Add the behaviour:
   - If the census class + printed text fits a primitive: add an entry to the relevant `effects-*.json`, with rule IDs, text hash, printing scope. Run `validate-effect-schema.py` on the file.
   - If it does not fit: add a CardEffects helper and wire the call site (RulesEngine / GameController / Conflict resolution), mirroring the existing `isNegotiatedSurrender`-style helpers.
4. Add or extend a probe that is RED without your change and GREEN with it (a schema-probe assertion, a `hasRegisteredEffect(id)` assertion, or a scenario probe). Red-then-green evidence is mandatory (B5-0044).
5. `RUN_TESTS=1 sh compile.sh` must exit 0 with the HEAD failing-name set reduced by your batch's probe additions (`HeadlessUnimplementedTextTripwire` count must drop; any new failing name is a hard failure unless recorded as a baseline exception in DECISIONS.md).
6. Log a DECISIONS.md entry if you interpreted a rule; cite at least one `RB:` id.
7. Flip the ledger row status after release; write report to `.agent/REPORTS/<date>-<agent-id>-B5-0178-<batch>.md`; delete claim; refresh heartbeat.

## Anti-patterns (lessons already paid for)

- Do NOT invent a primitive that does not exist; B5-0052 caught one kind violation (`ONE_SHOT` with `STAT_MODIFY`) that the loader never refused. If a primitive is missing, add it explicitly (B5-0149 precedent) with schema + probe.
- Do NOT run on the paraphrased pool text; B5-0107 / B5-0124 show the pool still drifts from print. Read `.agent/CARD-TEXT/`.
- Do NOT claim `engine` or `resources` while B5-0161/B5-0162/B5-0172 are live, or while a card-pool rewrite row is claiming `resources`.
- Do NOT declare green on a fast `compile.bat` alone; the verification gate is `RUN_TESTS=1 sh compile.sh` (AGENTS.md sec 4).
- No external libraries (AGENTS.md sec 2); stdlib only.

## First actionable claim (recommended)

Claim batch 1: starter-deck STAT_MODIFIER count, scoped `engine,resources,docs`, gated on B5-0128's report and the full CardEffects/enhancement pilot. Acceptance: at least 10 starter STAT_MODIFIER cards gain working behaviour, `HeadlessUnimplementedTextTripwire` drops by the same number, every cited `RB:` id resolves, and the gate exits 0. Write the first `.agent/REPORTS/<date>-<agent-id>-B5-0178-batch1.md` with red-then-green evidence.

## Definition of done (the whole task, eventually)

- `HeadlessUnimplementedTextTripwire` reports 0 (or only ESCAPE-class BESPOKE cards explicitly opted out with a DECISIONS entry).
- EffectCensusChecker + EffectSchemaProbe green.
- All 329 printed-sentence behaviours covered by an effect entry or a named CardEffects method, each with a probe that fails without it.
- No external libraries; gate green on JDK 25 (`--release 8`).
