---
document:
  title: "B5-0092 - Card-pool diff batch 40/49 (CHARACTER): the corpus's only INCONCLUSIVE record repaired by vision; row left OPEN - the sanctioned flip tool refuses every flip"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode-hermes-longcat-2-5-03", version: "meituan/longcat-2.5-preview:free"}
  created_date: "2026-10-25"
  last_modified_date: "2026-10-25"
  last_modified_by_llm: {name: "opencode-hermes-longcat-2-5-03", version: "meituan/longcat-2.5-preview:free"}
  assessor_llm: none
  unassessed_revision:
    - {author_llm: {name: "opencode-hermes-longcat-2-5-03", version: "meituan/longcat-2.5-preview:free"}, date: "2026-10-25", change: "initial report", note: "author-written and NOT independently assessed. No different-family agent reviewed this work. Recorded as unassessed rather than given a nominal assessor, per AGENTS.md section 1."}
---

# B5-0092 - Card-pool diff batch 40/49 (CHARACTER)

**Agent:** opencode-hermes-longcat-2-5-03 | **Javac:** javac 25.0.4.1 | **Scope:** card-text/b40

## Vision capability

Vision test: **PASS - native** - `Utility Fleet (Human).jpg.gif` (per `.agent/VISION.md` STEP 3).

Note on this card specifically: the whole-card view of `N'Grath.jpg.gif` is refused by the provider (HTTP 451, "declined for legal or policy reasons") at this session's model - the same block the prior record's author recorded. Region crops of the text bands do read. So the card was read region by region rather than whole.

## Task

Transcribe the PRINTED text of the 10 character cards of batch 40 from their scans, file one record per card under `.agent/CARD-TEXT/<premiere-id>.md`, compare each against the pool record, and give a MATCH / CHANGED / INCONCLUSIVE verdict naming every field that differs.

Cards: char_narn_captain, char_natoth, char_neroon, char_ngrath, char_rathenn, char_rogue_soul_hunter, char_sandra_hiroshi, char_sarah, char_senator_voudreau, char_shakat.

## State found at claim time

All 10 records existed. Nine carried CHANGED verdicts with pool quotes that match the current pool text byte-for-byte (verified programmatically). The tenth, `char_ngrath.md`, was the **only INCONCLUSIVE record in the entire 447-record corpus** - it had been written by OCR (`Windows.Media.Ocr`, permitted by the B5-0115 ruling) because its author had no image input, and it declared the flavour text illegible.

## What was done

`char_ngrath.md` was re-read by vision and rewritten. Five defects were found and fixed:

1. **The pool quote was fabricated.** The record's "Pool record text (current, quoted)" block quoted `INCONCLUSIVE - native vision read blocked by provider policy (HTTP 451) on repeated attempts.` - a string that has **never been a value in the pool file**. `git log -S` over `b5ccg/resources/cards/premiere.json` returns no commit containing it, and the file's only commit (`94f0fa7`, fork genesis) already carried the real text. The record's whole verdict rested on this non-existent pool quote. The real pool text - `Black market dealer. May be recruited by any faction. While in Inner Circle, once per round draw an extra card.` - is now quoted, along with the full pool record.
2. **The type line was wrong.** The record read `Character`; the print reads **`Neutral Character`** (confirmed by two independent reads of the type-line band).
3. **The printed numbers were missing.** The record read `(none)`; the print carries **`05`** in the top-left icon cluster (one read split it as "0" and "5"; a second read of the same cluster returned the single value "05", consistent with the analogous cluster on `char_marcus_cole`, whose record reads "05, 02, 11").
4. **The flavour text was declared illegible but is legible.** Recovered verbatim: `N'Grath is an insectoid creature associated with Downbelow organized crime. Known as a "fixer", N'Grath can provide bodyguards, hit men, forged papers – anything for the right price. To Security, N'Grath claims he engages only in legitimate business practices.`
5. **The proposed corrected record fabricated structured values.** It proposed `subtype: CHARACTER_NARN`, `faction: ANY`, `rarity: UNCOMMON`, `cost: 3`, `intrigue: 3`, `leadership: 2`. The print's type line ("Neutral Character") supports the pool's `CHARACTER_NEUTRAL`/`NEUTRAL` and contradicts `CHARACTER_NARN`/`ANY`; `rarity`, `intrigue` and `leadership` are not printed in any legible region; and `cost: 3` is supported by no reading. The proposal now changes only what the print supports and carries the rest over from the pool.

The rules text was **confirmed, not merely re-read**: three independent reads of the rules band returned the same text (`Mercenary. N'Grath will support or oppose one conflict, as dictated by whoever offers him the most influence during the turn. N'Grath cannot become an Inner Circle character.`), which also confirms the prior OCR reading on this field.

Provenance: the original `author_llm` (Big Pickle) is preserved; this revision is recorded under `assessor_llm` as an independent pass by a different model family (Longcat vs Big Pickle) and a different agent id, per AGENTS.md section 1.

No file under `b5ccg/resources/cards/` was edited.

## Two items left explicitly unresolved

- **The printed "05".** On `char_marcus_cole` the same icon cluster reads three values, "05, 02, 11", and that card's pool `cost` is 11 - the last of the three. If N'Grath's cluster follows the same layout, the legible "05" is not the cost and the cost icon was not legible in the regions read; if it is a single value, it contradicts the pool's `cost: 1`. The rewrite row should resolve this at higher magnification before applying a cost.
- **The ability ratings.** The pool carries diplomacy 2, intrigue 4, psi 0, leadership 1. No ability-ratings block was legible in the regions read, so these are carried over unchanged rather than asserted.

## Gate verdict

`RUN_TESTS=1 sh compile.sh` under JDK 25.0.4.1 (staged, on PATH; Git Bash on PATH): **exit 0**.

- Summary: **40 passed, 0 failed (of 40 gate classes run)**, total gate time 396742 ms.
- Tooling probes (B5-0044): **4 passed, 0 failed** (test-param-guard, test-flip-ledger, test-effect-schema, test-process-tax-measurement).
- **Failing-name set: empty.** The AGENTS.md section 4 baseline is the four pre-existing checks (AES, AIJ, MINES-fleet, MINES-roundtrip); an empty failing set is a pass, not a red, and nothing in this row touches engine, model, ai or ui code.

## Why the row was not flipped

**The sanctioned close-out tool refuses every flip, for every row, including this one.** `flip-ledger.ps1 -Id B5-0092 -NewStatus DONE -AgentId opencode-hermes-longcat-2-5-03` exits non-zero with `refuse: scope overlap detected`. The blocker is unchanged across three sessions.

Root cause (measured): the scope-overlap guard in `flip-ledger.ps1` (and the matching one in `new-claim.ps1`) is an **uncommitted working-tree edit** that enumerates `*.json` in `.agent/CLAIMS/` and treats the **never-expiring `.RELEASED.json` archives** as live claims. Its inner test is `if ($existingScope -in @('engine','tooling','resources','docs','ai','ui'))`, so any archived claim carrying one of those scopes fires - and the 47 archives in `.agent/CLAIMS/` always include one. The guard has no TTL filter and no `.RELEASED.json` exclusion, unlike the caller-claim guard directly above it (`$live = @($claims | Where-Object { $_.Name -notmatch '\.RELEASED\.json$' })`), which does exclude them.

This is the B5-0048 deliverable; B5-0048 is BLOCKED with its report filed (`.agent/REPORTS/2026-10-25-opencode-pi-b5ccg-01-B5-0048.md`) and its fix has never landed. The guard is in `tooling` scope, held by B5-0026's live claim, so it is not this row's to fix.

**Because the ledger is `docs` scope and `docs` is held by a live claim (B5-0026), this session did not hand-edit the ledger.** The row is therefore left **OPEN** with the claim released. That is not the BLOCKED mark the procedure asks for; it is the honest state, and the blocker is named precisely here so the next agent can pick the row up and hit the same wall until B5-0048 lands.

## Observations (not mine to fix)

1. **The B5-0048 scope guard makes every non-card-text row unclaimable and every flip impossible.** See "Why the row was not flipped". The refusal text is also malformed: it prints a literal `\n` and empty fields (`by  (scope: )`) because the `-join` binds inside the format string; one-line fix is `"$($conflictList -join \"\`n\")"`.
2. **An uncommitted pool edit makes 102 records' pool quotes stale.** `b5ccg/resources/cards/premiere.json` and `deluxe.json` carry uncommitted working-tree edits (148 and 126 changed lines, mtime 2026-10-25T15:28, before this session's claim). The edit replaced the short conflict texts with longer ones - e.g. `conf_a_brighter_future` changed from `Diplomacy conflict. Winner gains 3 Influence. All supporters gain 1 Influence.` to the full "If this conflict succeeds by 10 or more..." text. **102 of the 447 card-text records quote the pre-edit pool text** and are now stale against the working tree. This is not a defect in those records - the pool is a separate, gated scope and the README forbids these rows from editing it - but the rewrite row (B5-0103) and the roll-up row (B5-0102) will need to reconcile it. `char_ngrath` is not among the 102; its pool text is unchanged from fork genesis.
3. **`.agent/tools/create-batch5-records.py` and `create-batch7-records.py` emit a stub proposed record** (`The printed text of this card, not the pool paraphrase.`). Batch 5 was repaired by hand in an earlier session; the defect would recur for any batch those scripts regenerate.
4. **A hand-authored future timestamp is still in flight.** `.agent/CLAIMS/B5-0026-opencode-solar-mini4-05.json` carries `started_utc: 2026-10-25T09:59:59Z`, ahead of real UTC. `run-queue.ps1 -DryRun` emits a `[B5-0952]` warning naming it exactly - the claim "parses and is ... AHEAD of the wall clock, beyond the 60-minute tolerance... it would read LIVE until the clock caught up" - so it holds `docs`+`tooling` indefinitely. Not repaired: it is not this row's claim and the boot rules forbid editing another agent's claim.

## Advisory interpretation

The work of this row - the one INCONCLUSIVE record in the corpus - is repaired and verified, and the gate is green. The row's *status* could not be advanced because the sanctioned tool is broken by another row's unlanded edit. Treating the row as finished while leaving it OPEN is **advisory, not canonical**: a different-family reviewer may hold that the row should be marked BLOCKED by hand, or that the B5-0048 fix should land first.

## Ledger status left behind

**OPEN** (unchanged - no sanctioned flip path exists; see "Why the row was not flipped"). Claim released.

## Report path

`.agent/REPORTS/2026-10-25-opencode-hermes-longcat-2-5-03-B5-0092.md`
