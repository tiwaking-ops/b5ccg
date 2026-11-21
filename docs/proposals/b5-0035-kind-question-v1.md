---
document:
  title: "B5-0035 kind question v1 — two readings for the 42 placeholder kinds in effects-enhancements-v1.json"
  status: "Proposal (candidate tier — never truth until merged and compiled)"
provenance:
  author_llm: {name: "opencode-agent-01", version: "glm-5-3-flash-free"}
  author_family: "GLM"
  created_date: "2026-10-26"
  last_modified_date: "2026-10-26"
  last_modified_by_llm: {name: "opencode-agent-01", version: "glm-5-3-flash-free"}
  assessment_status: "assessed"
  assessor_llm:
    - {name: "opencode (claude-3-opus-20240229, Claude family)", version: "claude-3-opus-20240229", passes: 1, date: "2026-10-26", note: "independent different-family review (assessor family Claude vs author family GLM), session ses_e88e9961dffeH0UEdoCDN0Lvem: verdict PASS, all 13 central claims re-measured and confirmed (histograms, enum lists, line citations, probe exit 2, DECISIONS absence, BLOCKED status, claims-dir cleanliness), zero contradictions found; assessment was read-only"}
---

# B5-0035 kind question v1 — two readings for the 42 placeholder kinds

## The question

`b5ccg/resources/effects/effects-enhancements-v1.json` (78 entries, the WP-12
Enhancements pilot deliverable) fails to load. The probe
`b5ccg.engine.HeadlessEnhancementEffectProbe` exits 2 with
`entries[0].kind: unknown effect kind 'STAT_MODIFY'`. The cause: 42 of the 78
entries carry a `kind` value that is not in the engine's closed seven-kind set.
Everything else in the document resolves.

The open question is interpretive: **are those 42 `kind` values wrong data, or
is the kind vocabulary incomplete?** This proposal lays out both readings with
exact diffs. It decides nothing. Ledger row B5-0035 stays BLOCKED; per AGENTS.md
section 4 a rulebook interpretation of this size belongs in `docs/DECISIONS.md`
with a rule-ID, and per `.agent/AGENT_PROMPT.md` STEP 0 the row leaves "what
done is" to judgement, so it must not be decided unilaterally. Two prior
sessions did decide it unilaterally, recorded DONE, and left the tree unable to
load (see the blocking report cited below).

## Evidence (all measured 2026-10-26, this session)

**The contract.** The fork-point proposal
`docs/proposals/claude-b5ccggamedesign-system-improvements-v1.md` is A3, "Data
driven effect system v0" (section begins line 250). Its effect-entry shape
table's `kind` row (line 265) reads, verbatim:

> kind | one-shot, ongoing, triggered, replacement, restriction, cost modifier, trait | rulebook lines 530, 775 (anchors as recorded in A3's table; the modern rule-ID mapping lives in `docs/RULE_INDEX.md`)

`b5ccg/src/b5ccg/engine/effect/EffectKind.java` implements exactly those seven
(`ONE_SHOT, ONGOING, TRIGGERED, REPLACEMENT, RESTRICTION, COST_MODIFIER,
TRAIT`) and its javadoc records the contract: "The values below are the seven
the proposal lists". A3 principle 4 is "Fail closed. An unknown effect kind is
a load error."

**The data.** `.agent/tools/schemas/effect-document.schema.json` line 66
mirrors the same seven-kind enum. Against it, the pilot document's 78 entries
distribute:

| `kind` value | entries | in the seven? |
|---|---|---|
| STAT_MODIFY | 41 | no |
| ONE_SHOT | 16 | yes |
| RESTRICTION | 14 | yes |
| COST_MODIFIER | 4 | yes |
| TRIGGERED | 2 | yes |
| CONFLICT_BONUS | 1 | no (`enh_upgraded_defenses`, "Upgraded Defenses") |

All 42 out-of-vocabulary entries have `"duration": "WHILE_SOURCE_IN_PLAY"`. The
`operations[].primitive` fields (`STAT_MODIFY`, `CONFLICT_BONUS`) are **not**
the problem — those primitives exist in the registry and resolve fine.

**The enforcement point.** `EffectLoader.java:323`:
`if (!resolved.kinds().contains(kind))` — the entry's `kind` must be declared
by the primitive it names. Today `StatPrimitives.STAT_MODIFY` declares
`{ONE_SHOT, ONGOING, REPLACEMENT, TRIGGERED}` (StatPrimitives.java:55-58) and
`ConflictPrimitives.CONFLICT_BONUS` declares `{ONE_SHOT, ONGOING, TRIGGERED}`
(ConflictPrimitives.java:46-48).

**Precedent on the two axes.** The B5-0052 decision (docs/DECISIONS.md, entry
of 2026-10-22) treats `kind` and the operation's primitive as distinct axes:
"Motivated Leaders" is a `ONE_SHOT` entry that *uses* `STAT_MODIFY`, and the
fix there widened the primitive's declared kinds — the data's `kind` stayed.
That precedent is what makes Reading A defensible.

## Reading A — the data is wrong; the seven-kind vocabulary stands

The 42 entries' `kind` fields were written as a placeholder echoing the
primitive name. Under A3's model `kind` is the effect's temporal/behavioural
class and the primitive already carries what the effect does. Every one of the
42 has `duration: WHILE_SOURCE_IN_PLAY`, which is verbatim `EffectKind`'s
javadoc definition of `ONGOING` ("Stays in effect while the source is in
play"). `ONGOING` is declared by both primitives, so the loader check passes
with no Java change to `EffectKind` or the primitives.

**Exact diff:**

1. `b5ccg/resources/effects/effects-enhancements-v1.json` — 42 edits, data
   only: the 41 entries with `"kind": "STAT_MODIFY"` become
   `"kind": "ONGOING"`; the single `enh_upgraded_defenses` entry
   (`"kind": "CONFLICT_BONUS"`) becomes `"kind": "ONGOING"`. No
   `operations[].primitive` field changes.
2. Plus the common vocabulary additions in the next section.

**Cost:** no engine kind changes; the proposal's seven-kind contract is
preserved untouched. **Risk:** if the owner reads any of these 42 as something
other than an ongoing effect (a triggered or one-shot reading of a specific
card), the blanket ONGOING rewrite is wrong per-card; the diff is mechanical
but the semantic claim is per-card.

## Reading B — the kind vocabulary must be extended

The 42 values are the intended new kinds: the pilot legitimately needs kinds
that say *what* the effect does. This is what the two prior sessions
attempted; it was never committed, and it contradicts the seven-kind list both
A3 and the `EffectKind` javadoc record — so it is a vocabulary amendment, not a
bug fix, and needs the amendment recorded, not slipped in.

**Exact diff:**

1. `b5ccg/src/b5ccg/engine/effect/EffectKind.java` — add `STAT_MODIFY` and
   `CONFLICT_BONUS` constants with javadoc (nine kinds total), and revise the
   javadoc sentence "the seven the proposal lists", which would otherwise
   become false.
2. `b5ccg/src/b5ccg/engine/effect/primitives/StatPrimitives.java:55-58` — add
   `EffectKind.STAT_MODIFY` to the declared kinds of the `STAT_MODIFY`
   primitive.
3. `b5ccg/src/b5ccg/engine/effect/primitives/ConflictPrimitives.java:46-48` —
   add `EffectKind.CONFLICT_BONUS` to the declared kinds of the
   `CONFLICT_BONUS` primitive.
4. `.agent/tools/schemas/effect-document.schema.json:66` — extend the kind
   enum with both names, or the schema check and the engine disagree.
5. Plus the common vocabulary additions in the next section.

**Cost:** the closed set that A3 principle 4 and the loader both rely on grows
by two kinds whose names currently duplicate primitive names — future entries
would have both a `kind: STAT_MODIFY` and an `operations[].primitive:
STAT_MODIFY`, and the distinction the B5-0052 precedent relies on blurs.
**Risk:** enum growth without a recorded DECISIONS entry repeats the exact
failure mode of the two prior sessions.

## Common to both readings (required either way)

These are ordinary vocabulary gaps, not placeholders — neither name collides
with a primitive, and the blocking report's section 4 already identifies them
as needed under either reading:

1. `b5ccg/src/b5ccg/engine/effect/EffectScope.java` — add `LOCATION` (the data
   uses scope `LOCATION` on 9 entries; the engine enum holds CARD, FACTION,
   RACE, GLOBAL).
2. `b5ccg/src/b5ccg/engine/effect/EffectWindow.java` — add `ROUND_START` (the
   data uses it on 4 entries; the engine enum holds ANY, READY, SUSTAINED,
   CONFLICT, ACTION, RESOLUTION, AFTERMATH, DRAW — `DRAW` is already present,
   so `ROUND_START` is the only window gap).
3. `.agent/tools/schemas/effect-document.schema.json` — sync both enums: the
   `scope` enum (line 140) gains `LOCATION`; the `effectWindow` enum (line 70)
   gains `ROUND_START`. Caution: `ROUND_START` already appears at line 75 under
   `effectTrigger` — that is a different field and is not the gap.
4. `b5ccg/compile.sh` — add `b5ccg.engine.HeadlessEnhancementEffectProbe` to
   the `GATE_CLASSES` heredoc (tooling scope); the probe is absent today, so
   the row's acceptance is not measurable from the gate until this lands.
5. Re-run `java -cp b5ccg/out b5ccg.engine.HeadlessEnhancementEffectProbe`
   (classpath is `b5ccg/out`, not bare `out`) and expect exit 0 before any
   DONE flip.

Whether items 1-2 belong to B5-0035 or to B5-0107 (whose row text claims the
printed cards need more vocabulary than the paraphrases do) is itself part of
the owner question — the readings above do not pre-judge it.

## What this proposal does not do

- No edit to any file. Nothing here is merged.
- No flip of B5-0035 (already BLOCKED), no claim, no DECISIONS entry.
- No choice between the readings; no per-card semantic audit of the 42.

## Reproduction

```
java -cp b5ccg/out b5ccg.engine.HeadlessEnhancementEffectProbe   # exit 2, unknown effect kind 'STAT_MODIFY'
Select-String docs\proposals\claude-b5ccggamedesign-system-improvements-v1.md -Pattern 'one-shot, ongoing'   # line 265, A3's kind row
Select-String b5ccg\src\b5ccg\engine\effect\EffectLoader.java -Pattern 'contains\(kind\)'   # line 323, enforcement
```

Kind histogram: load the JSON with
`$doc = Get-Content b5ccg\resources\effects\effects-enhancements-v1.json -Raw |
ConvertFrom-Json` (it is an object `{schema_version, entries}`, not a bare
array) and group `@($doc.entries)` on `kind`.
