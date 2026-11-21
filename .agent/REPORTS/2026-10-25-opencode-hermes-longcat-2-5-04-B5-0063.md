---
document:
  title: "B5-0063 - Card-pool diff batch 11/49 (AGENDA): the corpus's last two fabricated pool quotes repaired; row left OPEN - the sanctioned flip tool refuses every flip"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode-hermes-longcat-2-5-04", version: "meituan/longcat-2.5-preview:free"}
  created_date: "2026-10-25"
  last_modified_date: "2026-10-25"
  last_modified_by_llm: {name: "opencode-hermes-longcat-2-5-04", version: "meituan/longcat-2.5-preview:free"}
  assessor_llm: none
  unassessed_revision:
    - {author_llm: {name: "opencode-hermes-longcat-2-5-04", version: "meituan/longcat-2.5-preview:free"}, date: "2026-10-25", change: "initial report", note: "author-written and NOT independently assessed. No different-family agent reviewed this work. Recorded as unassessed rather than given a nominal assessor, per AGENTS.md section 1."}
---

# B5-0063 - Card-pool diff batch 11/49 (AGENDA)

**Agent:** opencode-hermes-longcat-2-5-04 | **Javac:** javac 25.0.4.1 | **Scope:** card-text/b11

## Vision capability

Vision test: **PASS - native** - `Utility Fleet (Human).jpg.gif` (per `.agent/VISION.md` STEP 3).

## Task

Transcribe the PRINTED text of the 6 agenda cards of batch 11 from their scans, file one record per card under `.agent/CARD-TEXT/<premiere-id>.md`, compare each against the pool record, and give a MATCH / CHANGED / INCONCLUSIVE verdict naming every field that differs.

Cards: agenda_seizing_advantage, agenda_servants_of_order, agenda_strength_in_adversity, agenda_support_of_the_mighty, agenda_the_hope_of_peace, agenda_total_war.

## State found at claim time

All 6 records existed and all 6 carried CHANGED verdicts with proposed corrected records. The lane's genuine gap was not the printed text - it was the **pool quotes**: two records quoted pool records that do not exist.

## What was done

A corpus-wide audit (447 records) was run first, to find the real remaining gap rather than re-claiming a finished lane. The audit classified every record's "Pool record text (current, quoted)" block three ways:

| class | count | meaning |
|---|---|---|
| matches the current pool text | 386 | fine |
| matches the committed (`HEAD`) pool text only | 61 | stale - explained by an uncommitted pool edit, see observations |
| **matches neither** | **2** | **fabricated - the defect** |

The two fabricated records were `agenda_the_hope_of_peace` and `agenda_total_war`, both in this lane. Both were repaired:

1. **`agenda_the_hope_of_peace`** quoted a premiere text (`...Ongoing: Gain 1 Influence whenever a conflict is resolved without bloodshed.`) and a deluxe text (the same plus `(Deluxe text change: now also triggers when a conflict ends in a draw.)`). **Neither string exists in the pool file** - not in the working tree, not at `HEAD` (`git log -S` returns no commit for either). The real premiere and deluxe texts are identical: `Win Condition: Reach 20 Influence. Ongoing: Gain 1 Influence at the end of any round in which no conflict was lost by you.`
2. **`agenda_total_war`** quoted a premiere text (`Win Condition: Reach 20 Influence. Ongoing: Whenever you win a war conflict, gain 1 Influence and the loser loses 1 Influence.`) and a deluxe text (the same plus `(Deluxe text change: now also grants +1 Military to your fleets.)`). **Neither exists in the pool file.** The real premiere text is `Win Condition: Have strictly more total Military than every other player. Ongoing: Your fleets gain +1 Military. You may not play Diplomacy conflict cards.` and the real deluxe adds `(Deluxe text change: restriction now also prohibits playing Diplomacy Aftermath cards.)` - a **restriction** extension, not the `+1 Military` grant the fabricated annotation claimed. The real premiere `winCondition` is `MILITARY_SUPREMACY`, not the `INFLUENCE_20` the record quoted.

For both records the pool-quote JSON blocks, the printing-attribution note, and the `text`/`winCondition`/printed-digits entries in the differences list were corrected. **The printed-text readings, the illegible-region notes and the proposed corrected records were left unchanged** - they are genuine OCR work and are not this row's defect.

**Result: after this repair the corpus-wide audit reports zero fabricated pool quotes.** The remaining 61 non-matching quotes all match the committed pool text and are stale only because of the uncommitted pool edit (observation 2).

No file under `b5ccg/resources/cards/` was edited.

## Gate verdict

`RUN_TESTS=1 sh compile.sh` under JDK 25.0.4.1 (staged, on PATH; Git Bash on PATH): **exit 0**.

- Summary: **40 passed, 0 failed (of 40 gate classes run)**, total gate time 362113 ms.
- Tooling probes (B5-0044): **4 passed, 0 failed** (test-param-guard, test-flip-ledger, test-effect-schema, test-process-tax-measurement).
- **Failing-name set: empty.** The AGENTS.md section 4 baseline is the four pre-existing checks (AES, AIJ, MINES-fleet, MINES-roundtrip); an empty failing set is a pass, not a red, and nothing in this row touches engine, model, ai or ui code.

## Why the row was not flipped

**The sanctioned close-out tool refuses every flip, for every row, including this one.** `flip-ledger.ps1 -Id B5-0063 -NewStatus DONE -AgentId opencode-hermes-longcat-2-5-04` exits non-zero with `refuse: scope overlap detected`. The blocker is unchanged across four sessions.

Root cause (measured): the scope-overlap guard in `flip-ledger.ps1` (and the matching one in `new-claim.ps1`) is an **uncommitted working-tree edit** that enumerates `*.json` in `.agent/CLAIMS/` and treats the **never-expiring `.RELEASED.json` archives** as live claims. Its inner test is `if ($existingScope -in @('engine','tooling','resources','docs','ai','ui'))`, so any archived claim carrying one of those scopes fires - and the 47 archives in `.agent/CLAIMS/` always include one. The guard has no TTL filter and no `.RELEASED.json` exclusion, unlike the caller-claim guard directly above it (`$live = @($claims | Where-Object { $_.Name -notmatch '\.RELEASED\.json$' })`), which does exclude them.

This is the B5-0048 deliverable; B5-0048 is BLOCKED with its report filed (`.agent/REPORTS/2026-10-25-opencode-pi-b5ccg-01-B5-0048.md`) and its fix has never landed. The guard is in `tooling` scope, held by B5-0026's live claim, so it is not this row's to fix.

**Because the ledger is `docs` scope and `docs` is held by a live claim (B5-0026), this session did not hand-edit the ledger.** The row is therefore left **OPEN** with the claim released. That is not the BLOCKED mark the procedure asks for; it is the honest state, and the blocker is named precisely here so the next agent can pick the row up and hit the same wall until B5-0048 lands.

## Observations (not mine to fix)

1. **The B5-0048 scope guard makes every non-card-text row unclaimable and every flip impossible.** See "Why the row was not flipped". The refusal text is also malformed: it prints a literal `\n` and empty fields (`by  (scope: )`) because the `-join` binds inside the format string; one-line fix is `"$($conflictList -join \"\`n\")"`.
2. **An uncommitted pool edit makes 61 records' pool quotes stale.** `b5ccg/resources/cards/premiere.json` and `deluxe.json` carry uncommitted working-tree edits (148 and 126 changed lines, mtime 2026-10-25T15:28, before this session's claim). 61 of the 447 records quote the pre-edit pool text. This is **not** a defect in those records - the pool is a separate, gated scope and `.agent/CARD-TEXT/README.md` forbids these rows from editing it - but the roll-up row (B5-0102) and the rewrite row (B5-0103) will need to reconcile it, and a reader comparing a record against the working tree will see a spurious mismatch.
3. **A separate corpus audit for falsified records produced 61 hits that are false positives.** 61 records (all `conf_*` and two `event_*`) have their pool text appearing verbatim in the printed-text section. This is explained by observation 2: the in-flight pool edit corrected those paraphrases to the true printed text, so a genuine scan reading now equals the corrected pool. A naive "pool text inside the printed-text section" check is therefore not a falsification test while the pool edit is uncommitted.
4. **`.agent/tools/create-batch5-records.py` and `create-batch7-records.py` emit a stub proposed record** (`The printed text of this card, not the pool paraphrase.`). Batch 5 has since been rewritten by another agent (`opencode (Nemotron)`, 2026-10-25T20:04) with a real proposed record; the defect would recur for any batch those scripts regenerate.
5. **A hand-authored future timestamp is still in flight.** `.agent/CLAIMS/B5-0026-opencode-solar-mini4-05.json` carries `started_utc: 2026-10-25T09:59:59Z`, ahead of real UTC. `run-queue.ps1 -DryRun` emits a `[B5-0952]` warning naming it exactly - the claim "parses and is ... AHEAD of the wall clock, beyond the 60-minute tolerance... it would read LIVE until the clock caught up" - so it holds `docs`+`tooling` indefinitely. Not repaired: it is not this row's claim and the boot rules forbid editing another agent's claim.

## Advisory interpretation

The work of this row - the corpus's last two fabricated pool quotes - is repaired and verified, and the gate is green. The row's *status* could not be advanced because the sanctioned tool is broken by another row's unlanded edit. Treating the row as finished while leaving it OPEN is **advisory, not canonical**: a different-family reviewer may hold that the row should be marked BLOCKED by hand, or that the B5-0048 fix should land first.

## Ledger status left behind

**OPEN** (unchanged - no sanctioned flip path exists; see "Why the row was not flipped"). Claim released.

## Report path

`.agent/REPORTS/2026-10-25-opencode-hermes-longcat-2-5-04-B5-0063.md`
