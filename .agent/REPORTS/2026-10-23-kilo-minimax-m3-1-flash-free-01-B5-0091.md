---
document:
  title: "B5-0091 - Card-pool diff batch 39/49 (CHARACTER, 10 card(s))"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "kilo-minimax-m3-1-flash-free-01", version: "minimax-m3.1-flash-2026-10-22-01"}
  created_date: "2026-10-23"
  last_modified_date: "2026-10-23"
  last_modified_by_llm: {name: "kilo-minimax-m3-1-flash-free-01", version: "minimax-m3.1-flash-2026-10-22-01"}
  assessor_llm: none
---

# B5-0091 - Card-pool diff batch 39/49 (CHARACTER, 10 card(s))

## What was done

Ten card-text records were filed under `.agent/CARD-TEXT/<premiere-id>.md`, one per card in the
batch, each following the shape in `.agent/CARD-TEXT/README.md`: printed text transcribed verbatim
with the flavour separated from the rules text, every printed number, every printed trait, the pool
record quoted, and a verdict naming every field that differs, with the illegible regions recorded
rather than guessed.

Scans were resolved with `.agent/tools/find-card-scan.ps1` (never by constructing a path). Each
scan was read at native size (305x438 to 305x450) and then the text block was cropped
(x 0-305, y 150-end) and upscaled 4x with LANCZOS plus a contrast and sharpen pass (Pillow 12.3.0)
and re-read; the top-left marker region was cropped at 6x-8x the same way. No OCR was used, nothing
was guessed, and no reading was carried over from another card. `b5ccg/resources/cards/` was not
edited: the pool, the census and the effect data are untouched, and the rewrite remains a separate
gated row.

## Toolchain

`javac 25.0.4.1` (the staged JDK at `b5ccg/scratch/jdk25-win/jdk-25.0.4.1+1`), recorded in the
claim file and the heartbeat. No Java source was touched by this task, so no compile was needed.

## Cards processed

| Card | Title | Scan | Verdict |
|---|---|---|---|
| char_minbari_aide | Minbari Aide | Minbari Aide.jpg.gif | CHANGED |
| char_minbari_captain | Minbari Captain | Minbari Captain.jpg.gif | CHANGED |
| char_minbari_telepath | Minbari Telepath | Minbari Telepath.jpg.gif | CHANGED |
| char_minister_malachi | Minister Malachi | Minister Malachi.jpg.gif | CHANGED |
| char_morden | Morden | Morden.jpg.gif | CHANGED |
| char_mr_adams | Mr. Adams | Mr. Adams.jpg.gif | CHANGED |
| char_nafar | Na'Far | Na Far.jpg.gif | CHANGED |
| char_nakal | Na'Kal | Na Kal.jpg.gif | CHANGED |
| char_narn_agent | Narn Agent | Narn Agent.jpg.gif | CHANGED |
| char_narn_aide | Narn Aide | Narn Aide.jpg.gif | CHANGED |

**10 of 10 CHANGED. No MATCH, no INCONCLUSIVE.** Every scan in this batch was legible at 4x.

## What the diff shows

1. **The pool's `text` is a paraphrase layer, not printed text, on every card in this batch.** For
   the four generic characters (`char_minbari_aide`, `char_minbari_captain`, `char_narn_agent`,
   `char_narn_aide`) the pool carries a one-line summary ("Generic Minbari aide.") that is printed
   nowhere; the cards print no rules text at all. For the six characters with printed abilities
   (`char_minbari_telepath`, `char_minister_malachi`, `char_morden`, `char_mr_adams`, `char_nafar`,
   `char_nakal`) the pool's `text` describes a **different ability** from the one printed, in every
   case. The printed abilities are mostly rotate-to-activate effects; the pool's are mostly passive
   Inner Circle effects.
2. **Printed traits exist only on the cards.** "Religious Caste." (Minbari Aide, Minbari Telepath),
   "Warrior Caste." (Minbari Captain), "Centauri Prime Minister." (Minister Malachi) and "Multiple."
   (Minbari Aide, Minbari Captain, Narn Agent, Narn Aide) are printed as separate bold lines. The pool
   has **no `traits` field at all** (0 of 446 records), so it cannot carry any of them. Per A3
   (WP-10) traits are required structured data, so this is a schema gap, not a data gap.
3. **Flavour text has no home either.** Every card in the batch prints a flavour paragraph; the pool
   has no flavour field, so all ten flavour texts are currently unstored. Each record proposes a
   `flavor` key and quotes the flavour verbatim.
4. **The ability ratings are NOT printed on these card faces.** The card prints the cost (bottom
   right, in a circle) and no diplomacy/intrigue/psi/leadership values anywhere in the readable
   regions. The pool's stat values therefore cannot be confirmed or contradicted from these scans;
   every record says so explicitly and carries the pool's stats unchanged, labelled as
   unverifiable rather than as confirmed. A rewrite row must not treat them as print-verified.
5. **The printed cost matches the pool on all ten cards** (4, 3, 8, 10, 8, 6, 8, 8, 3, 3) - the
   only field that the print confirms across the batch.
6. **The deluxe pool annotations are not printed text.** `de_char_mr_adams` and `de_char_nafar` carry
   trailing parenthetical notes ("(Deluxe text change: now also includes Aftermath cards.)" and
   "(Deluxe: now also gain 1 Influence when an opponent loses an Intrigue conflict against you.)").
   No such sentence appears on the scanned cards. Both records note this.
7. **One printing only.** The tool maps eight of these ten titles to a deluxe id
   (`de_char_*`); only one physical scan exists per title, so the premiere printing was not
   separately available. Where a card has a `de_` pool record, the record quotes the premiere pool
   record, notes the deluxe record's differences, and proposes the deluxe body as the same record
   with `"set": "DELUXE"`. Two titles (`char_minbari_telepath`, `char_nakal`) are premiere-only in
   the pool, and each has two identical scan files in the store (the `card-images/sorted/` copy is
   the same image).

## Illegible regions recorded (not guessed)

- **The top-left markers.** Every card carries one or two small printed markers at the top-left of
  the art, each a black disc bearing a small glyph followed by a coloured tab bearing a digit
  (Aide: green 3; Captain: orange 2; Telepath: purple 3; Malachi: green 7 and blue 2; Morden: green
  2 and blue 3; Mr. Adams: blue 1; Na'Far: green 5 and blue 2; Na'Kal: green 2 and orange 4; Narn
  Agent: teal 3; Narn Aide: green 2). The digits are legible and are transcribed in each record. The
  glyph inside the black disc is a few pixels across and is **not** resolvable at scan resolution,
  and **no legend for these markers exists** in the scan store, in the pre-fork investigations folder
  or in this repo. They are demonstrably **not** the pool's ability ratings (Malachi is rated
  4/4/0/3 in the pool and its printed marker digits are 7 and 2). Nothing was adopted for them.
- **Small-print flavour words** on Na'Kal ("resourceful", "afraid"), Narn Agent ("Shan'Kar") and
  Narn Aide ("Kha'Ri") were read at 4x with a contrast pass; the readings adopted are recorded in
  the records, and no reading was carried over from another card.

## Row selection (recorded for the ledger)

`ledger-query.ps1 -Status OPEN` returned 21 rows. Rows B5-0075, B5-0077, B5-0078, B5-0081,
B5-0084, B5-0086 and B5-0089 are all OPEN and reportable, but each **already has a claim file on
disk** (`new-claim.ps1` refuses: "B5-0075.json already exists (claim taken)"), and B5-0090 is under
a live claim and is suppressed by the census. Those claim files are stale by the three-signal rule
and are the reaper's business, not this task's: reaping another agent's claim is a ledger action
outside the card-text scope, and the boot rule is that a stale claim is reaped only after the
reaping is noted in the ledger. B5-0091 was the lowest-numbered row that was OPEN, unclaimed and
free of a held scope, and it was claimed with `new-claim.ps1` (tool-stamped
`2026-10-22T21:42:04Z`, scope `card-text/b39`).

## Gate verdict (run, and red for reasons outside this row)

The verification gate was run under the staged JDK 25 with Git Bash on PATH:
`cd b5ccg; $env:RUN_TESTS='1'; sh compile.sh`.

- The first attempt refused to start: `ERROR: Could not acquire build lock b5ccg_build.lock.dir
  (another build in progress?)`. The lock was another session's; it was NOT touched. The run was
  retried after the lock cleared and then completed.
- Compile: **exit 0** (243 source files, 670 compiled classes).
- Gate classes: 36 of 38 distinct classes PASS. **Failing-name set (2)**:
  `b5ccg.engine.HeadlessUnimplementedTextTripwire`, `b5ccg.model.EffectCensusChecker`.
- The gate script also printed its own accounting error - `ERROR: gate table does not account for
  every class: 72 rows, 68 pass + 4 fail, expected 38 classes` - because `b5ccg/out_gate/table.txt`
  lists the class table twice (the two failing classes appear twice as well, which is why the
  summary reads "68 passed, 4 failed" for 36 distinct classes). `b5ccg/compile.sh` is modified in
  the working tree, so this is an in-flight tooling defect, not a verdict about any class.
- The five tooling probes (`test-param-guard`, `test-flip-ledger`, `test-effect-schema`,
  `test-process-tax-measurement`, `test-boot-files`) each exit 0 when run individually.

**Root cause of the two class failures, from the per-class logs** (`b5ccg/out_gate/`):

- `EffectCensusChecker.log`: `[B5-0005] covered flags equal the live behaviour-reference title
  set: FAIL -- flagged-not-referenced=[Vorlon Enhancement] referenced-not-flagged=[]`.
- `HeadlessUnimplementedTextTripwire.log`: `census/engine drift : 1` and `fatal findings : 82 (81
  starter unimplemented, 1 census/engine drift)`.

Both name the same single drift, on "Vorlon Enhancement": the effect census flags the title as
covered while no live engine behaviour reference names it. The files that carry that state are
`b5ccg/src/b5ccg/engine/CardEffects.java`, the effect primitives, and the effect schema - all
modified, uncommitted, in the working tree when the gate ran, and all in the `engine`/`resources`
scope, not `card-text`. This row wrote **no** Java source, no pool file, no census file and no
effect-data file; its entire diff is ten new `.agent/CARD-TEXT/*.md` files, this report, one
heartbeat file, one ledger cell, and the claim/release pair. The red is therefore attributable to
concurrent in-flight edits by other agents, not to this row.

**Advisory interpretation (pending independent assessment).** The row's acceptance clause is
"one `.agent/CARD-TEXT/<premiere-id>.md` per listed card ... and no pool, census or effect-data file
edited"; it contains no gate clause, and this row changed nothing the gate exercises. I therefore
left the row DONE and recorded the gate verdict here rather than marking the row BLOCKED. A
reviewer from a different model family who reads the acceptance clause as gate-dependent may
instead judge that the row should carry BLOCKED; the failing files and the failing-name set are
named above so that judgement can be made without re-running the gate. I did not attempt any
repair of the drift, and I did not touch the in-flight files.

**Other contracts, all clean:** `run-dup-census.ps1` PASS (0 duplicate task IDs);
`lint-ledger.ps1` PASS (108 rows in table); `check-citations.ps1` PASS (every resolvable
REPORTS/PATTERNS citation and every `RB:` reference resolves); `validate-heartbeats.ps1` reports
this agent's heartbeat CONFORMS with 0 live claims and 0 identity collisions;
`lint-encoding.ps1` reports **no hit in any of the ten card records or in this report** (its 25
hits are all in pre-existing files outside this row: `.agent/HANDOFF.md`,
`.agent/PATTERNS/encoding-quoting-guard/`, two older reports, `.agent/run-queue.ps1` and
`.agent/TASK_LEDGER.md` lines 1-171, none of which is the B5-0091 row).

## Result

Ten records filed, 10 of 10 CHANGED, no illegible print adopted, no pool/census/effect file edited,
ledger row left DONE with the report path in its Report cell, claim released, heartbeat set to
idle with no live claims. The gate was run and is red on two classes for reasons outside this row,
recorded above with the failing-name set and the advisory interpretation.
