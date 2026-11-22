---
document:
  title: "B5-0150 - Owner guidance on influenceReward interpretation for CONFLICT cards"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (Nemotron 3 Ultra Free)", version: "nvidia/nemotron-3-ultra-550b-a55b:free"}
  created_date: "2026-10-27"
  last_modified_date: "2026-10-27"
  last_modified_by_llm: {name: "opencode (Nemotron 3 Ultra Free)", version: "nvidia/nemotron-3-ultra-550b-a55b:free"}
  assessor_llm: none
---

# B5-0150 Report

## Task
B5-0150: Request owner guidance on influenceReward interpretation for CONFLICT cards: four decisions needed (template vs printed baseline; cards with different mechanics; conditional rewards; deluxe annotations). Decisions recorded in DECISIONS.md and become acceptance criteria for B5-0151.

## Scope
`docs` (DECISIONS.md entry only; no code or data files changed)

## Agent
- Agent ID: `opencode-nemotron-3-ultra-01`
- Model: Nemotron 3 Ultra (free) — NVIDIA
- Javac recorded: `25.0.4.1` (JDK 25 on PATH per AGENTS.md §2)

## Gate Verdict
Not applicable — this row required owner guidance (human approval) and did not modify source code. The verification gate was run before claiming and exited 0 (40/40 gate classes + 5/5 tooling probes, failing-name set empty).

## Owner Decisions Recorded

The owner provided decisions on all four questions via direct input. These are recorded in `docs/DECISIONS.md` (2026-10-27 entry) and summarised here:

### Q1: Template vs. Printed Text (Baseline Rule)
**Decision: A — Remove.**
When printed text lacks a flat "Winner gains X Influence" statement, the `influenceReward` is a template error and shall be set to `0` (or removed if schema permits). The rulebook does not imply a baseline winner reward not printed on the card (`RB:III/conflict-round`).

### Q2: Cards with Completely Different Mechanics
**Decision: D — Remove field.**
For cards whose printed mechanic is entirely different from a flat winner reward (e.g., Bio-Weapon Discovery: fleet enhancement; Black Market: faction cost reduction), the `influenceReward` field shall be removed from the JSON record (or set to `0` with a marker if the loader requires the key). Escalated to B5-0107 as schema decision: make `influenceReward` nullable/optional for "no-flat-reward" conflicts.

### Q3: Conditional Rewards
**Decision: A — Set to 0.**
For conditional rewards (e.g., Attacking Pawns: "succeed by 10+ → gain +1 influence"), `influenceReward` shall be `0`. The conditional mechanic belongs in the effect schema (`EffectTriggerType.WIN_BY_MARGIN` + `EffectPrimitiveType.GRANT_INFLUENCE`), not in a flat field.

### Q4: Deluxe Annotations
**Decision: A — Yes, update where deluxe annotation specifies a flat winner reward.**
When a deluxe annotation explicitly states a flat winner influence gain (e.g., Black Market Deluxe: "winner may instead gain 3 Influence"), that value shall be written into the deluxe record's `influenceReward`. Annotations that don't specify a flat winner reward do not affect `influenceReward`.

**Special case — Attacking Pawns Deluxe:** Dual-gate mechanic (win by 5–9 discards character; win by 10+ gains +1 influence; only one takes effect). Per Q3, `influenceReward` remains `0` for deluxe too; the conditional is expressed in the effect schema.

## Immediate Consequence for Three Example Cards

| Card (Premiere / Deluxe) | Premiere `influenceReward` | Deluxe `influenceReward` | Rationale |
|--------------------------|---------------------------|--------------------------|-----------|
| `conf_attacking_pawns` / `de_conf_attacking_pawns` | `0` | `0` | Conditional only; deluxe annotation is hand-discard |
| `conf_bio_weapon_discovery` / `de_conf_bio_weapon_discovery` | `0` | `0` | No flat reward; deluxe annotation is loser penalty |
| `conf_black_market` / `de_conf_black_market` | `0` | `3` | Deluxe annotation explicitly states "winner may instead gain 3 Influence" |

## Acceptance Criteria for B5-0151 (Dependent Row)

B5-0151 will audit all 108 CONFLICT records (54 distinct titles × Premiere/Deluxe) against their `.agent/CARD-TEXT/conf_<id>.md` transcripts and classify each `influenceReward` as:
- `FLAT` — printed text states a flat winner reward → keep value
- `CONDITIONAL` — printed text states a conditional influence gain → set to `0`, flag for effect schema
- `NONE` — printed text states no winner influence reward → set to `0` (or remove field per B5-0107 schema change)
- `DELUXE_FLAT` — deluxe annotation states a flat winner reward not in premiere → set deluxe `influenceReward` to that value

Discrepancy report produced; no pool file edited by B5-0151 (rewrite is separate gated row).

## Rule IDs Cited
- `RB:III/conflict-round` — conflict outcome clauses are printed on the card
- `RB:IV/targeting-conflicts` — participation/targeting is per-card
- `RB:VIII/deluxe-printing-diffs` — deluxe governs where printings differ (confirmed scan text only)

## Artifacts
- Decision record: `docs/DECISIONS.md` (2026-10-27 entry)
- Guidance prompt: `prompt-influence-reward-guidance.md`
- CARD-TEXT transcripts: `.agent/CARD-TEXT/conf_bio_weapon_discovery.md`, `.agent/CARD-TEXT/conf_black_market.md`, `.agent/CARD-TEXT/conf_attacking_pawns.md`

## Ledger Status Left
B5-0150 → DONE (this report written, ledger flipped)
B5-0151 → OPEN (now unblocked; depends on these decisions)

## Provenance
This report authored by `opencode (Nemotron 3 Ultra Free)`, version `nvidia/nemotron-3-ultra-550b-a55b:free`. No independent assessment performed (different-family reviewer not available); recorded as `unassessed_revision` per AGENTS.md §1.