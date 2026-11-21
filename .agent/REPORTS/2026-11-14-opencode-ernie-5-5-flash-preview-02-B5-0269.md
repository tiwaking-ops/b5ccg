---
document:
  title: "B5-0269 - owner-named clause kinds, four contradictions closed, B5-0263 restated"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (ERNIE 5.5 Flash Preview)", version: "ernie-5-5-flash-preview-2026-11-14"}
  created_date: "2026-11-14"
  last_modified_date: "2026-11-14"
  last_modified_by_llm: {name: "opencode (ERNIE 5.5 Flash Preview)", version: "ernie-5-5-flash-preview-2026-11-14"}
  assessor_llm: none
related_task: "B5-0269"
---

# Report: B5-0269 - clause kinds renamed, contradictions closed

## 1. Clause kinds renamed to the owner-named mechanisms

B5-0268 wired both cards but used the nearest existing kinds. That was a poor
choice, and the owner's names are better:

| card | was | now | magnitude |
|---|---|---|---|
| Miagi Hidoshi | `STAT_MODIFY` | `PAY_2_DIPLOMACY_MODIFY` | 1 |
| Drigo | `COST_REDUCTION` | `CHARACTER_ENHANCEMENT_COST_REDUCTION` | 2 |

The reason the generic names were wrong is that they were already occupied by
different mechanisms:

- `COST_REDUCTION` is also `char_general_hague` (2 per construction token
  removed) and `char_lyta_alexander` (reduced by the count of Vorlon Marks,
  magnitude 0 because the amount is not a constant).
- `STAT_MODIFY` is also used by other batch entries for "target stat +/- for the
  turn".

So "what is Drigo's mechanism?" answered with `COST_REDUCTION` described three
cards at once. The new names name the card's own mechanism, and the comment above
the two clauses says why the specific pair was chosen over the generic pair.

`ClauseKind` is referenced only in `CardEffects.java` and
`B50268OwnerWiringProbe.java` — verified by scanning every `.java` under
`b5ccg/src`. No switch statement dispatches on it, so the rename could not break
a dispatch path; it only changed the two literals and the enum.

`B50268OwnerWiringProbe` was updated to assert the new names, and its red state
was **re-measured** after the rename rather than carried over: with both
`clause(...)` blocks stripped and the tree recompiled to `out_red`, the probe
reports 10 failures of 10. The output now names the kinds explicitly:

```
PASS  Miagi Hidoshi carries a PAY_2_DIPLOMACY_MODIFY clause
PASS  Drigo carries a CHARACTER_ENHANCEMENT_COST_REDUCTION clause
RESULT: PASS (10 checks, 0 failures)
```

## 2. The four contradictions are closed

Each of these four had two conflict records for one card and field, disagreeing.
The owner ruled the deployed value correct in each case.

| card | field | `_RULE` said | `_USER` said | applied / deployed | kept |
|---|---|---|---|---|---|
| Warleader Shakiri | diplomacy | 5 | 6 | 6 | the 6 |
| Narn Captain | diplomacy | 3 | 0 | 0 | the 0 |
| Narn Captain | leadership | 0 | 3 | 3 | the 3 |
| N'Grath | diplomacy | 5 | 0 | 0 | the 0 |

All four had the same structure, which is why the pass was mechanical rather than
judgement: in every case exactly one record already agreed with the applied
value, and it was the `RESOLVED_BY_USER` one. The `_USER_RULE` record disagreed.

The merge keeps the agreeing record and folds the other into its `rejected` list
with its source and value, adds `approvedBy: "Tiwa Pene (Human)"`, `date`, and a
`note` recording the ruling. Nothing was deleted — the overruled reading survives
as evidence.

Each card was also gated: the script refused to touch a card where the SoT body
disagreed with the deployed pool. None did.

## 3. Verification

```
intra-SoT contradictions remaining:            0
conflict records disagreeing with card body:   0
canonical differences (SoT vs deployed):       0
OPEN conflicts:                                0
```

The second line is a **new check** introduced by this row: it compares every
conflict record's `chosen` against its own card's body field. It is the check
that would have caught all four contradictions, because the gate compares
applied values to the deployed pool, and in all four the applied value agreed.
A gate that only checks one direction cannot see a two-record disagreement.

Final counts: 446 cards, 0 differences across the 15 canonical fields the
comparison covers, 92 characters matched.

## 4. B5-0263 - the blocker, restated

**The rule.** `EffectCensusChecker` (B5-0005) requires:

> census `covered` flags equal the live behaviour-reference title set

That is an equality in both directions: a card flagged `covered` must be named by
a `CardEffects` literal, and a card named by a literal must be flagged.

**The collision.** B5-0263's seeding entry directs that 35 confirmed
nothing-to-wire `VANILLA`/`TRAIT_ONLY` cards be marked `covered=true`. Those
cards have no behaviour literal and no reason to get one — that is what
"nothing-to-wire" means. So the flag lands in `flagged-not-referenced` and the
gate goes red for zero engine change. B5-0263 tried it and reverted.

**Why Drigo is not a counterexample.** Drigo is `VANILLA` and now `covered=true`,
which looks like it proves the flip is fine. It does not: he passes because
B5-0268 gave him a literal (`CHARACTER_ENHANCEMENT_COST_REDUCTION`). He is the
one `VANILLA` record where both halves of the equality can be satisfied. The 35
cards in B5-0263 have no literal to supply, so they fail the same equality.

**The two resolutions, unchanged:**

- **(a)** Exempt `VANILLA`/`TRAIT_ONLY` from the flag-equality join, mirroring
  `HeadlessUnimplementedTextTripwire`, which already skips those two classes via
  `BEHAVIOUR_FREE`. The equality then binds every behaviour-bearing record and
  the vanilla flips become permissible.
- **(b)** Keep strict equality and record the "flip to covered=true" clause of the
  seeding entry as a dead letter. The residual accounting stays 310 uncovered /
  250 behaviour-bearing, and wiring batches flip only alongside a literal.

Neither is taken. This is an owner/planner decision about whether `covered`
means "has engine behaviour" (b) or "has been triaged" (a). The two readings are
both defensible; the checker currently encodes (b).

## Files touched

- `b5ccg/src/b5ccg/engine/CardEffects.java` (2 enum members added; 2 clause kinds repointed)
- `b5ccg/src/b5ccg/engine/B50268OwnerWiringProbe.java` (assertions renamed)
- `authoritative-premiere-card-data.json` (4 conflict records merged)
- `docs/DECISIONS.md` (B5-0269 entry)
- `.agent/TASK_LEDGER.md` (B5-0269 row)

## Limitation

The owner's ruling settles which value stands; it does not make the losing
records wrong about their provenance. All four losers were `RESOLVED_BY_USER_RULE`
entries citing a scan or the "generic characters have one printed chip" rule, and
they are now recorded as overruled rather than erased. If any is revisited, the
evidence is intact.