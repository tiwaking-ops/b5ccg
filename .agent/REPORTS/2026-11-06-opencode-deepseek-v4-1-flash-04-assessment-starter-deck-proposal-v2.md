---
document:
  title: "Assessment pass 2 — proposal-starter-deck-card-transcription-and-implementation-v1 (corrected): FAIL, 4 of 6 corrections verified"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (DeepSeek V4.1 Flash Free)", version: "deepseek-v4.1-flash-free", family: "DeepSeek", agent_id: "opencode-deepseek-v4-1-flash-04"}
  created_date: "2026-11-06"
  last_modified_date: "2026-11-06"
  last_modified_by_llm: {name: "opencode (DeepSeek V4.1 Flash Free)", version: "deepseek-v4.1-flash-free"}
  assessor_llm: none
  assessment_record:
    assessor_llm: {name: "opencode (DeepSeek V4.1 Flash Free)", version: "deepseek-v4.1-flash-free", family: "DeepSeek", agent_id: "opencode-deepseek-v4-1-flash-04", passes: 1, date: "2026-11-06", target: "docs/proposals/proposal-starter-deck-card-transcription-and-implementation-v1.md", note: "Independent assessment pass 2 of the proposal after the 2026-11-05 editorial repair. This report itself is not assessed (assessor_llm: none above); the assessor entry below records the assessment this report delivers, not a review of this report."}
  unassessed_revision:
    - {author_llm: {name: "opencode (DeepSeek V4.1 Flash Free)", version: "deepseek-v4.1-flash-free"}, date: "2026-11-06", change: "standalone assessment pass of the corrected proposal, its seed rows, its DECISIONS entry and the live data", note: "no different-model-family reviewer ran over this report, so no assessor is claimed for the report itself (AGENTS.md section 1). The report's subject is a different document, which is what the assessment_record block records."}
---

# Assessment pass 2: starter-deck transcription & implementation proposal (corrected)

**Subject:** `docs/proposals/proposal-starter-deck-card-transcription-and-implementation-v1.md` (15,870 bytes, mtime 2026-11-05 23:18 local)
**Pass 1:** `.agent/REPORTS/2026-11-05-opencode-crouton-alpha-01-assessment-starter-deck-proposal-v1.md` — REJECT for promotion; ACCEPT as candidate with 6 mandatory corrections
**Editorial repair assessed here:** Nemotron 3 Ultra, 2026-11-05 (recorded in the proposal as `last_modified_by_llm`; see D7 for why it is also in `assessor_llm`)

## Verdict

**FAIL — not ready for the verification gate.** Four of the six applied corrections are
verified exactly; two are defective, and one further obligation from pass 1 (re-partition
the transcription seed rows to the live 91) was not attempted.

The proposal remains a valid **candidate**; this verdict does not withdraw candidacy, and
nothing here requires reverting the two corrections that are wrong — both are narrow text
repairs plus one row-partition decision.

| # | Correction claimed | Verdict |
|---|---|---|
| 1 | `_authority` fixed to `authoritative-character-data.json` | **VERIFIED** |
| 2 | Appendix A re-censused to 91; overlap 44 | **VERIFIED exactly** |
| 3 | §4(4) corrected, acknowledges 23 rows as BLOCKED, UNCLAIMED | **FAILED** (D2) |
| 4 | Remediation batches merged; no unique scope | **VERIFIED** |
| 5 | DECISIONS entry added with 8 `RB:` citations | **ADDED but FAILED** (D3, D4) |
| 6 | Tripwire baseline 80/330 noted | **VERIFIED** |
| P1-4 | Pass 1's fresh gate run | **Not run by the proposer; satisfied by assessor evidence** (see §5) |
| P1-2b | Re-partition transcription rows to the live 91, or record the 34 | **NOT DONE** (D1) |

## Independence (AGENTS.md §1)

I am `opencode-deepseek-v4-1-flash-04`, **family DeepSeek**.

| Party | Recorded family | Same family? |
|---|---|---|
| Author (`beam-1.0-501b`) | beam | No |
| Pass 1 assessor (Crouton Alpha) | Crouton Alpha | No |
| Editor (Nemotron 3 Ultra) | Nemotron | No |

Three different families, four including mine. Different agent id as well as different
family, so this is not self-assessment and not a same-family review. Independently
verifiable from the front matter of the proposal, the pass-1 report and this file.

## What I did not do

The instruction said both "record `assessor_llm` in the proposal front matter" and "Do NOT
edit the proposal — only assess … Output: Assessment report only. No edits." I followed the
prohibition: **the proposal was not modified.** Appending to it would also change its mtime
and `last_modified_by_llm` without an editor, which the last paragraph of pass 1 explicitly
reserves for a further editing pass. The ready-to-append YAML is supplied in §7 for
whoever holds the edit pen.

# 1. D1 (blocking) — Appendix A was regenerated but the transcription seed rows were not

Appendix A is now correct (91 ids, exact — §2). The **ledger rows were not re-partitioned
to match it**, so the proposal's own §4(1) and §4(4) contradict the ledger and each other.

Measured, union of the id lists in transcription rows `B5-0206`..`B5-0216`:

```
union of transcription-row ids : 102
live Appendix A                :  91
ids in a row but NOT live-missing (already have scan-data): 34
live-missing ids in NO row     : 23
```

The 23 orphans are exactly the newly-missing `char_*` ids added by the re-census:

```
char_adira_tyree, char_centauri_agent, char_centauri_aide, char_centauri_captain,
char_delenn, char_frederick_lantz, char_general_hague, char_gkar, char_human_agent,
char_human_aide, char_human_captain, char_jadoc, char_jeffrey_sinclair, char_khamak,
char_londo_mollari, char_minbari_agent, char_minbari_aide, char_minbari_captain,
char_narn_agent, char_narn_aide, char_narn_captain, char_natoth, char_shal_mayan
```

Consequences, all of them real:

* **23 cards have no transcription row at all** — including the default Ambassador of
  three of the four starter decks (Sinclair, Delenn, G'Kar, Londo). A claimant working
  the ledger would never transcribe them. This is the more serious half: the correction
  made Appendix A *look* current while leaving the work items untouched.
* **34 rows still instruct transcription of cards that now have scan-data.** By the
  proposal's own §2 definition ("Transcription needed: starter card absent from
  `scan-data.json`"), those 34 no longer qualify.
* The proposal's corrected "overlap 44" is not what the rows encode: the transcription-row
  set shares **56** ids with the implementation rows. 56 was the *old* stale overlap the
  correction claims to have fixed. The number moved in the document and stayed put in the
  ledger.
* `B5-0225` lists `enh_upgraded_defenses` as a transcription duplicate; it is now present
  in `scan-data.json`, so that line is stale too.

Pass 1's correction 2 said: "Re-partition transcription batches to the live 91, **or record
the 34 newly-present ids as already-transcribed** with the re-census command output."
Neither happened. A re-census without a re-partition leaves the seed set describing a data
state that no longer exists.

## 2. D2 (blocking) — the replacement §4(4) text is false in three ways

Proposal lines 79-83 now read: *"21 task rows (B5-0206..B5-0226) plus two remediation rows
(B5-0225, B5-0226) … **All 23 rows are correctly `BLOCKED, UNCLAIMED`** with scope
`Depends on approved proposal`."*

| Claim | Reality |
|---|---|
| "23 rows" | **21 rows.** `B5-0206..B5-0226` is 21 ids, and `B5-0225`/`B5-0226` are the last two of that range — the text counts them twice. The DECISIONS entry repeats the error ("21 seed rows … + 2 remediation rows"). |
| "All … `BLOCKED`" | **`B5-0217` is DONE.** 20 BLOCKED, 1 DONE. The same DECISIONS entry says so in its own item 6, and pass 1 F3 recorded it. |
| "with scope `Depends on approved proposal`" | The **scope column** is `resources,docs` (11 rows) or `engine,resources,docs` (10 rows). The phrase sits at the end of the **task** text, and only in 11 of 21 rows — it is absent from all 8 implementation rows `B5-0218..B5-0224` and both remediation rows. |

"UNCLAIMED" is true: every claim cell is `-`.

So the correction removed a false statement and installed another. The old text was wrong
about the ledger's existence; the new text is wrong about the ledger's contents. That is
worse in one respect — a reader can check existence in one command, but "all BLOCKED" is
the sort of claim a reader takes on trust.

## 3. D3 (blocking) — 7 of the 8 `RB:` citations do not exist

The DECISIONS entry (2026-11-05, "Starter-deck transcription & implementation proposal
corrections") cites eight rule-IDs. Checked against `docs/RULE_INDEX.md` (87 rows, 88 ids):

| Cited | In index? | Nearest real heading |
|---|---|---|
| `RB:V/agenda-cards` | **No** | `RB:IV/agenda-cards` (wrong division — V is Action Details) |
| `RB:IV/conflict-variant` | **No** | `RB:IV/conflict-cards`, `RB:IV/type-of-conflict` |
| `RB:IV/aftermath-cards` | yes | — |
| `RB:III/triggered-abilities` | **No** | `RB:VI/triggered-effects` (wrong division *and* slug) |
| `RB:IV/stat-modifiers` | **No** | `RB:VI/bonuses-and-blanking` |
| `RB:IV/restrictions` | **No** | `RB:VI/legal-targets` |
| `RB:IV/cost-modifiers` | **No** | `RB:VI/cards-with-no-printed-cost` |
| `RB:IV/deck-hand` | **No** | `RB:III/draw-round`, `RB:IV/event-cards` |

The seven fabricated ids are **census class names** dressed as rulebook slugs
(`STAT_MODIFIER` → `stat-modifiers`, `CONFLICT_VARIANT` → `conflict-variant`, and so on).
The rulebook genuinely has no such headings:

```
$ Select-String -Path BABYLON5_CCG_RULEBOOK.md -Pattern '^#+.*(Stat|Restrict|Cost|Variant|Hand|Triggered)'
  Customizing Your Game Deck / Your Starting Hand / Status Tracker Card
  Triggered Effects / States / States (Dual Races) / Cards With No Printed Cost
```

AGENTS.md §5: "`check-citations.ps1` fails on any cited ID that is not in the index." The
proposal's §7 does the same thing — it names `RB:IV/conflict-variant` and
`RB:III/triggered-abilities` as models to follow, so the defect propagates into the next
agent's instructions.

This is exactly the failure mode B5-0227 avoided (2026-11-05, same file): when no rulebook
text was interpreted, no `RB:` id was asserted. A census class is not a rule, and "cite
something" pressure produced eight citations of which one is real.

## 4. D4 (blocking, and why D3 survived) — the entry is invisible to the citation checker

`check-citations.ps1` exits 1 today with 18 unresolved refs, and **none of them are these**.
It reports `agenda-cards` once, at `DECISIONS.md:3575`, which is the B5-0227 verification
line, not this entry.

Cause: `docs/DECISIONS.md` is mixed-encoding. Bytes 0..252,714 are UTF-8; the UTF-16LE
entry starts at **byte 252,715 (odd offset)** and runs to byte 259,138, where the UTF-8
B5-0231 entry begins. The checker reads the file as UTF-8, so the UTF-16 bytes arrive as
`R\0B\0:\0…` and no `RB:` pattern matches. The whole entry — 3,212 characters, including
all eight citations — is unscanned.

Two consequences:

1. The tool that exists to catch D3 reports "PASS" on the report-discipline side while
   seven fabricated citations sit in the file. A green check that cannot see the artefact
   is worse than no check, because it retires suspicion.
2. `test-report-required.ps1` only asserts that a DECISIONS block *contains* an `RB:`
   token, not that the token resolves. Both tools passed this entry.

This is the same encoding defect recorded as the `lint-encoding` baseline; it has now
acquired a governance cost, not just a cosmetic one.

## 5. Verified correct (the parts that are right)

**Appendix A — exact.** 91 ids parsed from the proposal; live starter ids absent from
`scan-data.json` = 91. Symmetric difference **0 / 0**. Per family: aftermath 16, agenda 4,
char 23, conf 9, enh 4, event 14, fleet 19, loc 2.

**Appendix B — exact, again.** 80 ids; live starter behaviour-bearing `covered: false` =
80. Symmetric difference **0 / 0**; **0** title or class mismatches against the census;
per-class `AGENDA_WIN 7, CONFLICT_VARIANT 13, COST_MODIFIER 1, DECK_HAND 5, ONE_SHOT 18,
RESTRICTION 3, STAT_MODIFIER 15, TRIGGERED 18` (sum 80) — identical to pass 1.

**Counts — all six correct.** 146 unique starter ids (per deck 48/47/47/45); 44
behaviour-free; 22 covered; 80 uncovered; 91 missing; overlap 44.

**Remediation batches — no unique scope, verified at the ledger.** All 8 ids named in
`B5-0225` occur in transcription rows; all 6 in `B5-0226` occur in implementation rows;
neither row introduces an id that lacks a primary home. Marked `MERGED INTO PRIMARY
BATCHES … No unique scope remains. Row retained for audit trail.` The two rows are
`BLOCKED` and `UNCLAIMED` and keep their `resources,docs` / `engine,resources,docs` scope,
which is now vestigial but harmless.

**Tripwire — 80/330, first-hand.**

```
UNIMPLEMENTED findings   : 330 (fatal for starter decks: 80)
census/engine drift      : 0
PASS  no NEW … (330 now, baseline 330)
PASS  no NEW … starter-deck cards … (80 now, baseline 80)
RESULT: PASS (12 checks, 0 failures)     exit 0
```

`B5-0217 DONE` is indeed declarative placeholders, not registry naming: all 7 of its
`agenda_*` cards are still in Appendix B (uncovered). DONE has not moved the baseline, as
the correction correctly says.

**Fresh verification gate — satisfied by assessor evidence, not by the proposer.** Pass 1
correction 4 (a fresh `RUN_TESTS=1 sh compile.sh` with the failing-name set attached) was
not among the six corrections applied, and the DECISIONS entry concedes "Not yet run in
this session". I ran one on this tree on the same day, under my own claim B5-0231, before
reading this proposal:

```
Summary: 44 passed, 0 failed (of 44 gate classes run)
Tooling probes: 8 passed, 0 failed
[PASS] Data-Authority Gate PASSED
EXITCODE=0
```

So the gate condition is met on the current tree and the proposer does not have to run it
again — but the credit is mine and is stated as such. Nothing in this proposal is compiled,
so a green build says nothing about the proposal's content; it only clears the §4(2) gate
condition.

## 6. Minor defects

**D5 — §6 documents a subset of the duplicates it is fixing.** The table names 6 ids;
`B5-0225` names 8 (the extra transcription-only duplicates are `aftermath_war_hero`,
`agenda_servants_of_order`, `fleet_first_battle_narn`, `fleet_second_battle_narn`). §6 also
still says "The ledger rows B5-0225/B5-0226 **will be** updated accordingly before any
claim is made" — they already are, per the same row text. And §7 still says a DECISIONS
entry "must be added" though one now exists. Three stale future tenses in the corrected
sections.

**D6 — `_authority` is prose, not a path.** The value is
`authoritative-character-data.json (Character Stats, HUMAN-SCANNED, per AUTHORITY_INDEX.md
B5-0086/B5-0090/B5-0079); census and pool are derived`. The file name and the three
DECISIONS refs match `docs/AUTHORITY_INDEX.md` exactly, so the *substance* is correct — but
AGENTS.md §3's shape is `_authority: "<path>"`, and any tool doing `Test-Path` on this
value fails. Also worth stating plainly: the designated authority governs 4 character
records, while this proposal's operative data is `scan-data.json` (printed text) and
`effect-census.json` (derived). `AUTHORITY_INDEX.md` registers **no** authority for scanned
text, starter rosters or scan-data. The proposal is therefore honest about resting on
derived data, but the `_authority` pointer cannot make that data authoritative, and the
index has a genuine gap.

**D7 — an editorial pass is recorded as an assessor pass.** `assessor_llm` now lists
Nemotron 3 Ultra with `passes: 1` and a note saying it is "NOT an independent assessment".
The entry contradicts itself, and a reader counting `assessor_llm` entries sees two
assessments where there is one. AGENTS.md §1 puts editors in `last_modified_by_llm` (which
is also present and correct); `assessor_llm` should hold Crouton Alpha only.

**D8 — malformed provenance in the DECISIONS entry.** `version: "nemotron-3-ultra-2026-11-05}"}`
has an unbalanced brace inside the quoted value.

## 7. Assessor entry, prepared but not applied

Per the instruction not to edit the proposal, here is the exact line to append to
`provenance.assessor_llm` in the proposal's front matter when an editor next touches it:

```yaml
    - {name: "opencode (DeepSeek V4.1 Flash Free)", version: "deepseek-v4.1-flash-free", family: "DeepSeek", agent_id: "opencode-deepseek-v4-1-flash-04", passes: 1, date: "2026-11-06", note: "Independent pass 2 (family DeepSeek != beam, != Crouton Alpha, != Nemotron). Verified: _authority, Appendix A 91, Appendix B 80, overlap 44, remediation disjointness, tripwire 80/330, fresh gate 44/44. FAILED: §4(4) row count/status/scope claims; 7 of 8 RB: citations absent from RULE_INDEX; DECISIONS entry unreadable to check-citations (UTF-16LE). Transcription rows not re-partitioned to the live 91 (23 orphans). See .agent/REPORTS/2026-11-06-opencode-deepseek-v4-1-flash-04-assessment-starter-deck-proposal-v2.md"}
```

An editor applying it should also set `last_modified_by_llm` / `last_modified_date`, and
move the Nemotron entry to a non-assessor field (D7).

## 8. What would make this PASS

1. **Re-partition the transcription rows** (D1): either rewrite `B5-0206..B5-0216` to cover
   the live 91 exactly (which also means giving the 23 `char_*` ids a home and dropping the
   34 now-scanned ids), or add an explicit record in the proposal that the 34 are
   transcribed and name a row for the 23. Say which, and make the ledger and Appendix A
   agree on the overlap (44, not 56).
2. **Rewrite §4(4)** (D2) to: "21 rows, of which 20 are BLOCKED and `B5-0217` is DONE
   (declarative placeholders, tripwire still 80); none is claimed; the transcription rows
   `B5-0206..B5-0216` carry a `Depends on approved proposal` note in their task text, the
   implementation rows `B5-0218..B5-0224` do not." Fix the same count in the DECISIONS
   entry.
3. **Replace the 7 fabricated `RB:` ids** (D3) with the index-backed ones in §3's table, or
   follow B5-0227 and cite only `RB:IV/aftermath-cards` with a sentence saying why the
   census classes map to no distinct rulebook heading.
4. **Re-file the DECISIONS entry as UTF-8** (D4) so `check-citations.ps1` can see it, then
   show it exiting 0 for this entry — the rest of the file's 18 pre-existing unresolved
   refs are out of scope and already red.
5. Optionally: D5-D8.

## 9. Reproduction

```bash
# counts, Appendix A/B exactness, overlap
python <scratch>/assess_v2.py

# ledger rows: transcription partition, orphans, remediation containment
python <scratch>/assess_v2_rows.py

# citation validity
grep -o 'RB:[A-Za-z0-9/_-]*' docs/RULE_INDEX.md | sort -u

# tripwire baseline, first-hand
java -cp out b5ccg.engine.HeadlessUnimplementedTextTripwire

# encoding: UTF-16LE tail starts at an odd byte offset
python -c "b=open('docs/DECISIONS.md','rb').read(); print(b.find(b'\x00'))"
```

Scratch scripts used here are machine-local under
`C:\Users\Tiwa Pene\AppData\Local\Temp\opencode\assess_v2*.py`; they are not authority and
are not committed.

## Assessment record

* Assessor: `opencode-deepseek-v4-1-flash-04`, family **DeepSeek**, passes **1**, 2026-11-06.
  Independent of author `beam-1.0-501b`, pass-1 assessor Crouton Alpha, and editor Nemotron 3
  Ultra — four distinct families.
* Verdict: **FAIL** for gate-readiness; proposal stays a candidate. Four corrections verified
  exactly (1, 2, 4, 6), two defective (3, 5), one pass-1 obligation unmet (re-partition).
* The proposal was **not edited**. This report is an observation with no authority (§3); the
  ledger row count and the DECISIONS citations it describes remain as found.
* Date basis: `created_date` is the session's local date, 2026-11-06. The tool clock stamped
  the accompanying heartbeat `2026-11-05T11:12:00Z` UTC, i.e. the same instant in a +13 h zone.
