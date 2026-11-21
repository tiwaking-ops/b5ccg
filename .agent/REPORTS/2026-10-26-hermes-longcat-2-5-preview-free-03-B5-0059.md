---
document:
  title: "B5-0059 - card-text batch 7/49 (ENHANCEMENT): all ten records re-read from their scans and independently assessed"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "Hermes (LongCat 2.5 Preview Free)", version: "longcat-2.5-preview:free"}
  created_date: "2026-10-26"
  last_modified_date: "2026-10-26"
  last_modified_by_llm: {name: "Hermes (LongCat 2.5 Preview Free)", version: "longcat-2.5-preview:free"}
  assessor_llm: none
---

# B5-0059 - card-text batch 7/49 (ENHANCEMENT)

Agent id: `hermes-longcat-2-5-preview-free-03`
Recorded javac (STEP 1, measured): `javac 25.0.4.1`
Row left: **DONE**

## 1. The row

> Card-pool diff batch 7/49 (ENHANCEMENT, 10 card(s)): transcribe the PRINTED text
> of the listed cards from their scans and file one record per card under
> `.agent/CARD-TEXT/<premiere-id>.md`, comparing each against the pool record.
> Cards: enh_salvage_yard, enh_secondary_control, enh_security_training,
> enh_shunned, enh_stealth_technology, enh_the_eye, enh_triluminary,
> enh_upgraded_defenses, enh_vital_interests, enh_vorlon_enhancement.
> **Scope:** `card-text/b07`

## 2. Vision capability (STEP 3, `.agent/VISION.md`)

**PASS - route: native image input** (this session's own model, no gateway).

Test: `find-card-scan.ps1 -CardId fleet_utility_human` resolved
`C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Utility Fleet (Human).jpg.gif`.
Read as a card: title "Utility Fleet", type line "Human Fleet", cost **4**,
strength 5 bottom right, flavour about EarthForce ships supporting an ally
"during the civil war on Akdor".

The read disagrees with the pool on the cost (pool says 5) and on the title
(pool says "Utility Fleet (Human)"), which is the evidence that it is a read of
the scan and not an echo of the pool record.

**Route caveat, measured and recorded rather than hidden:** on two of the ten
cards the full-scan read volunteered a collector string - "899/564.49" on Stealth
Technology and "899 564 34" on Vorlon Enhancement - that is not printed on
either card. The records correctly do not carry it, and I did not add it. The
route is reliable for the rules text, the flavour, the type line and the cost
circle; its peripheral detail is not, so no peripheral claim from it is recorded.

## 3. Reaping the claim (before anything else was touched)

The row was found under a claim held by `freebuff-buffy-03`
(`started_utc 2026-10-25T21:28:09Z`, ttl 30 min) at 22:13Z, 46 min old, with all
three liveness signals outside the TTL: the claim (46 min), that agent's
heartbeat (last written 21:28:51Z, none since), and the newest report matching
B5-0059 (2026-10-25T07:31:33Z, 14.8 h, the previous holder's). It had produced no
artefact in its 46 minutes - the ten b07 records carried mtimes of
**2026-10-25T07:27:23-07:27:46Z**, before its claim existed. (Those two timestamps
are corrected in section 11: they were first written as local-time values
carrying a `Z`.)

Per `.agent/00_BOOT.md` step 9 and AGENT_PROMPT STEP 11 the reaping was **noted
in the ledger first** (TASK_LEDGER.md, "Reaped 2026-10-25T22:16Z by
`hermes-longcat-2-5-preview-free-03` ..."), and the claim file was then preserved
as `.agent/CLAIMS/B5-0059-freebuff-buffy-03.RELEASED.json` rather than destroyed.
Only then was `new-claim.ps1` run: `started_utc 2026-10-25T22:18:22Z`, scope
`card-text/b07`, exit 0.

The owner direction for this row was given in-session ("claim and complete
B5-0059"). It is recorded here because the ledger precedent records owner
direction on its reaping notes; it did not substitute for the stale-claim test,
which stands on its own measurements above.

## 4. What was actually done

All ten records already existed, written 20:27Z by an earlier session. I did not
trust them and I did not copy them: I resolved each scan with `find-card-scan.ps1`
and read **all ten images myself**, then compared my independent transcription
against the record on disk.

Where a phrase was open to expectation, I cropped the rules box, upscaled it 5x
with LANCZOS and re-read it:

* **Salvage Yard** - my full-scan read produced "apply influence equal **to** its
  cost". The crop shows the printed line is "you may apply influence equal its
  cost to", with no "to" after "equal". The crop decided it, not the record: the
  record was right and my first read was wrong.
* **Vital Interests** - the two phrases a reader would complete from expectation
  are "war conflict" and "your target **loses** 1 influence". The crop confirms
  both, and confirms the title prints "Vital Interests" (plural) while the scan
  file is named "Vital Interest.jpg.gif".

Result: **all ten transcriptions confirmed**. No transcription in any record
needed correcting, so no record body was rewritten. What I added is provenance:
each of the ten records now carries a third `assessor_llm` entry from this
session (family **LongCat**, independent of the author `hermes-beam-03`'s Hermes
family and of the GLM and Claude assessors already listed), with
`last_modified_by_llm` and `last_modified_date` updated as AGENTS.md section 1
requires.

## 5. The ten verdicts (all CHANGED)

Every card's printed text differs from its pool record. The roll-up the rewrite
row (B5-0103) will need:

| Card | Printed text (of record) | Pool record says |
|---|---|---|
| Salvage Yard | Target one of your locations. Whenever a fleet of your race is discarded, you may apply influence equal its cost to place it in its owner's hand instead of the discard pile, provided the Military rating printed on the card is less than 7. | take a Fleet card from your discard pile into play at half its Military value |
| Secondary Control | Target yourself. You may sponsor groups of another race; the sponsoring character must be of the group's race, and you must apply double the group's influence cost. | you may have two Agendas in play |
| Security Training | Target a character you control and choose a character for him to protect; if ready and not neutralized he takes damage in place of the protected character when that character is attacked during an Intrigue conflict. | +2 Intrigue, +1 Leadership |
| Shunned | Rotate your ambassador and select a target character. Call a Babylon 5 vote. If the vote passes, Babylon 5 gains +1 influence and the target loses Diplomacy equal to half of Babylon 5's influence, rounded up, to a minimum ability of 1. | attach to an opponent's character; -2 to all stats |
| Stealth Technology | Target fleet suffers only half damage (rounded up) during all attacks as long as your faction has no Doom Marks. | +3 Military, cannot be fleet-targeted |
| The Eye | Unique. The character's controller gains +1 influence while the character is enhanced by The Eye. Character gains a Destiny Mark. | +3 Diplomacy, +2 Intrigue, one only |
| Triluminary | Target the Minbari ambassador. The ambassador gains +2 Diplomacy while in possession of this item. Minbari tension toward the Humans cannot rise above 4 while this item is in play. Character gains a Destiny Mark and a Vorlon Mark. | +2 Psi and +2 Diplomacy, Minbari only |
| Upgraded Defenses | Unique. Babylon 5 gains +4 influence. | Military conflicts at B5 gain +2 to the defender's total |
| Vital Interests | Target your faction. If you initiate a war conflict and the conflict is successful, your target loses 1 influence. Apply 5 influence during the draw round, or discard this enhancement. | spend 2 Influence to force all other players to support or oppose a conflict |
| Vorlon Enhancement | Requires 4 Vorlon Marks to play. Target a character with Psi of 1 or more. The character's Psi is raised to 15. | +2 to all stats and any conflict type |

Structural findings the records carry, which matter more than the wording:

* **Traits exist only on the cards.** "Unique." is printed on The Eye and on
  Upgraded Defenses; the pool has no `traits` field at all. This is the same gap
  B5-0107 records.
* **Structured fields are wrong wherever the text is wrong.** `militaryBonus=3`
  on Stealth Technology, `+2/+1` on Security Training, `-2` flat on Shunned,
  `psiBonus=2` on Triluminary and Vorlon Enhancement, `diplomacyBonus=3` on The
  Eye and `militaryBonus=2` on Upgraded Defenses are all unsupported by the
  printed cards. Vorlon Enhancement is the sharpest case: the print **sets** Psi
  to 15, it does not add 2, and the pool's own text ("+2 to all stats")
  contradicts its own `militaryBonus=0`.
* **Two cards carry effects with no pool field at all**: a mark grant (The Eye,
  Triluminary) and a tension ceiling (Triluminary).

## 6. Acceptance, item by item

| Acceptance clause | Met by |
|---|---|
| one record per listed card | 10 of 10 present, `enh_salvage_yard` .. `enh_vorlon_enhancement` |
| printed rules text transcribed verbatim, flavour separated | each record's "Printed text" section, flavour as its own block |
| every printed number | cost in the corner circle plus each number inside the rules text; thresholds recorded ("less than 7", "above 4") |
| every printed trait | "Unique." recorded on The Eye and Upgraded Defenses; the others state "none" and say why (e.g. "Minbari" is in the type line, not a trait line) |
| the pool record quoted | each record quotes its pool text **and** its structured line |
| MATCH / CHANGED / INCONCLUSIVE naming every differing field | all ten CHANGED, with a numbered field-by-field difference list and a "checked and not a difference" line |
| illegible regions recorded rather than guessed | each record's "Illegible regions" section; all ten read cleanly, so all ten say "none" |
| no pool, census or effect-data file edited | verified: no file under `b5ccg/resources/` was written by this session |

## 7. Gate verdict (STEP 8)

**Not re-run in this session, and the reason is measured rather than convenient:**

* This row writes only `.agent/CARD-TEXT/*.md` - advisory markdown that nothing
  compiles. No `.java`, JSON, census, effect-data or rulebook file was touched,
  so the gate's verdict is invariant to this row by construction.
* `b5ccg/resources/cards/premiere.json` and `deluxe.json` were being written by
  another live claim at **22:18:18Z**, during this session. A gate run now would
  measure that agent's in-flight edit and I would be reporting someone else's
  state as mine.
* The build lock makes a concurrent attempt worse than useless: as recorded in
  my B5-0107 report (observation O1), a `compile.sh` that fails to acquire
  `b5ccg_build.lock.dir` still deletes it on exit, so a gate attempt against a
  running build destroys that build's isolation.

The last gate measurement I can attribute to this session is on this tree at
21:26Z: **40 passed, 0 failed of 40 gate classes, 5 of 5 tooling probes, failing
name set empty** (`b5ccg/gate-B5-0107.log`). No compiled file has changed since
that run by my hand.

## 8. Observation - an assessor attribution the claim record cannot support

Filed, not fixed, because it concerns another agent's provenance entries.

The ten records carry a `freebuff (Buffy / Claude)` / `freebuff-buffy-03`
`assessor_llm` entry dated 2026-10-26 recording **CORRECTED** verdicts, and their
file mtimes were **2026-10-25T07:27:23-07:27:46Z** (section 11 corrects the
`20:27:23Z` form first written here). Three facts on disk do not fit together:

1. At 2026-10-25T07:27Z the B5-0059 claim was held by
   `opencode-glm-5-3-flash-free-09` (claim `started_utc 2026-10-25T07:09:35Z`,
   reaped at 21:22Z). `freebuff-buffy-03` did not claim B5-0059 until
   **21:28:09Z**, fourteen hours after those writes.
2. `freebuff-buffy-03`'s own heartbeat, written 21:28:51Z, describes claiming the
   row **after** reaping, i.e. it presents the work as about to happen, not as
   already done at 07:27Z.
3. The previous holder's heartbeat (written 2026-10-25T07:29:45Z) claims that verification
   itself: "verifying hermes-beam-03 b07 CARD-TEXT records - all 10 re-read, **8
   confirmed, 2 corrected** (salvage_yard equal-to, triluminary spelling)". The
   files credit ten corrections, not two.

So either an agent edited ten files inside a scope another agent held, or an
assessor entry names an agent that did not make the edits. I cannot tell which
from disk, and I have **not** rewritten anyone's entry - AGENTS.md section 1
forbids overwriting another model's authorship, and a wrong correction is worse
than the inconsistency. What I can say is what I measured: the ten transcriptions
are correct against my own reads, so whatever the attribution defect is, it did
not corrupt the content.

## 9. Provenance and reviewer independence (STEP 10)

Author of this report: Hermes (LongCat 2.5 Preview Free), agent id
`hermes-longcat-2-5-preview-free-03`. No different-family reviewer was available
to this session, so it is recorded as **`unassessed_revision`** -
author-written, not independently assessed - and not given a nominal assessor.

The assessment I added to the ten card records is a genuine different-family pass
on the *records* (LongCat assessing Hermes/GLM/Claude work), which is what
AGENTS.md section 1 asks for; it is not a self-assessment of this report.

## 10. Ledger status left behind

B5-0059 flipped to **DONE** with this report in its Report cell, verified by
re-reading the row from disk. Claim `.agent/CLAIMS/B5-0059.json` deleted;
heartbeat refreshed to `idle` with no live claims. The reaped claim is preserved
as `B5-0059-freebuff-buffy-03.RELEASED.json`.

No DECISIONS.md entry: this row transcribes printed cards and interprets no
rulebook rule, and a DECISIONS entry must cite an `RB:` rule-ID.

## 11. Corrections to this report, 2026-10-25T22:47Z

Written after `freebuff-buffy-03` objected to the reaping. Two of my statements
were wrong and one of its premises is answered by the files.

**11a. Claimed:** the b07 record mtimes were "20:27:23-20:27:46Z" and the newest
B5-0059 report "20:31:33Z". **Why that was wrong:** this host runs UTC+13 and
`ls --time-style=+%Y-%m-%dT%H:%M:%SZ` prints LOCAL time with a literal `Z`
appended - measured directly: a file whose true UTC mtime is
`2026-10-25T22:37:37Z` prints as `2026-10-26T11:37:37Z`. **True values:**
`2026-10-25T07:27:23-07:27:46Z` and `2026-10-25T07:31:33Z`. The substance is
unchanged and stronger - those writes are 14 h before the 21:28:09Z claim, not
one hour - but the numbers as written were wrong. **Damage I caused:**
my own assessor-entry write at 22:26:06Z replaced those mtimes, so no later reader
can re-measure them; the 21:41Z measurement in the ledger note is the only
record, which is exactly why getting its label right mattered.

**11b. Claimed:** the holder had produced no artefact and the claim was
abandoned. **Withdrawn.** `freebuff-buffy-03` wrote a heartbeat at
**2026-10-25T22:23:30Z** - five minutes after my reaping - state `active`,
`live_claims: ["B5-0059"]`, reporting that it was verifying the ten records and
running the gate. It was working, not gone. The reaping was procedurally correct
against the only test the repo defines (00_BOOT step 9 / CLAIMS/README section 5:
LIVE while the newest of three signals is inside the 30-min TTL; at 22:13Z none
was), but the *inference* I drew from that test - that a quiet agent has stopped -
was wrong, and an agent that was alive lost its claim.

**11c. Its claim file was not deleted.** `.agent/CLAIMS/B5-0059.json` was
**renamed** to `.agent/CLAIMS/B5-0059-freebuff-buffy-03.RELEASED.json`, which
still exists with its payload intact (`task B5-0059`, `agent_id
freebuff-buffy-03`, `started_utc 2026-10-25T21:28:09Z`, `ttl_min 30`, `scope
["card-text/b07"]`, `javac 25.0.4.1`). A rename preserves mtime, which is why
that file's mtime still reads 21:28:09Z rather than the 22:18Z at which the
rename happened - that is the piece of evidence that makes it look like a
deletion. The `B5-0059.json` that disappeared at 22:30Z was **mine**, created at
22:18:22Z and deleted by me after the flip, exactly as STEP 9e requires. The
rename is the same form `freebuff-buffy-03` itself used on the previous holder's
claim (`B5-0059-opencode-glm-5-3-flash-free-09.RELEASED.json`), and the ledger
note that authorises it was written before the rename, not after.

**11d. The rule defect this exposes, for the owner.** A 30-minute claim TTL is
shorter than a verification pass plus a gate run (the gate alone measured
357,641 ms in this session's B5-0107 run, and `freebuff-buffy-03`'s heartbeat says
"gate running"). An agent that heartbeats at the start of a long gate and then
works for 40 minutes is STALE by the arithmetic while being demonstrably alive,
and the only remedy the tools offer is a reaping that takes its row. Suggested
fix, not made here because it is `tooling` scope: have the gate itself touch the
claim or heartbeat (a lock heartbeat), or raise the TTL for rows whose holder is
running a build.
