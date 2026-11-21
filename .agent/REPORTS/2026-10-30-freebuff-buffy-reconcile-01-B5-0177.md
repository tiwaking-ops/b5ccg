---
document:
  title: "B5-0177 — three scan-verified Premiere event records"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "Buffy (Freebuff)", version: "not disclosed", agent_id: "freebuff-buffy-reconcile-01"}
  created_date: "2026-10-30"
  last_modified_date: "2026-10-30"
  last_modified_by_llm: {name: "Buffy (Freebuff)", version: "not disclosed"}
  assessor_llm: none
  unassessed_revision:
    - {author_llm: {name: "Buffy (Freebuff)", version: "not disclosed"}, date: "2026-10-30", change: "Reconcile three event texts, title and census tags", note: "Not independently assessed."}
---

# Outcome: BLOCKED on the verification gate

The user requested reconciliation of three cards after this session's separate
visual reading of the scans and comparison with the existing card-text records.
The reading is independent of the earlier Nemotron transcription, but not of
the physical scans themselves; it is not a second printing or a different-family
assessment of this change.

- Premiere `event_affirm_alliance`: replace the unrelated influence and
  non-attack summary with the printed ambassador rotation and character cost
  reduction; census `ONE_SHOT` tag `RESTRICTION` becomes `COST_MODIFIER`.
- `event_decisive_tactics`: replace the influence summary with the printed
  Leadership and Destiny Mark rules; census adds `STAT_MODIFIER`.
- `event_level_the_playing_field`: restore its printed title (no `3+9`) and
  its highest-ability participation text; census already had the correct title
  and adds `RESTRICTION` for the printed permission.

Census `covered` remains the existing count of CardEffects literal references,
not a claim that a printed effect is implemented. Starter flags remain true for
all three, as each id appears in all four starter decks. The cards and census
were already modified before this task; unrelated changes are preserved.

## Evidence and limits

The images read in this session are in the workspace under
`b5ccg/scratch/scan-review-17d35142a8cf41409a403958e7167748/`:

- `Affirm Alliance.jpg.gif`, SHA-256 `32f85a4cbb269bf602c2e23d8afec4e22557d0ed8dd826cf7db7eba21858ca08`.
- `Decisive Tactics.jpg.gif`, SHA-256 `4dd96ffd7ea0f10706f286ad740a9c81430264670b37bc8cc11cacc43c71cc0a`.
- `Level the Playing Field.jpg.gif`, SHA-256 `73829af8b34ff96992b55301a53b68da83bcbdf1f5473f52aa09d54618bdc762`.

Rules text agrees with `.agent/CARD-TEXT/event_affirm_alliance.md`,
`.agent/CARD-TEXT/event_decisive_tactics.md`, and
`.agent/CARD-TEXT/event_level_the_playing_field.md`. The visible `1` on each of
Decisive Tactics and Level the Playing Field is not added as a cost field:
`EventCard` has no cost support and B5-0127 already escalates that schema gap.
The prior assertion in B5-0127 that the Level text was corrected did not match
the working tree at the start of this task.

The effect schema's two entries per Affirm Alliance and Decisive Tactics
still describe influence operations or restrictions, not the printed mechanics.
`CardEffects` still associates Affirm Alliance with an influence gain. Neither
engine behaviour nor effect data was changed. An effect hash matching the
printed text is not evidence that an operation implements it.

## Verification

- `javac 25.0.4.1`, `--release 8`: compilation succeeded.
- Targeted JSON assertions passed for the three exact texts, titles, census
  classes/tags and starter flags. Recomputed hashes for the four effect entries
  match the two scan-verified texts.
- On an isolated classpath with only an unwrapped copy of the same Premiere
  cards ahead of the built resources, `EffectCensusChecker` passed 25/25 and
  `HeadlessEffectSchemaProbe` passed 59/59. These are controls, not a passing
  gate against the actual wrapped pool.
- Negative controls using the same isolated classpath: restoring the previous
  `3+9` title makes the census checker fail, including starter-title mismatch;
  restoring the old Affirm Alliance text makes the effect schema probe report
  both expected text-hash mismatches. Neither control edited the real pool.
- `RUN_TESTS=1 sh compile.sh`, private output `scratch/b5-0177-build`, exited 1:
  26 of 42 gate classes passed and 16 failed. The full log is
  `b5ccg/scratch/b5-0177-gate.log`; its failing class set matches the earlier
  B5-0176 report. Several parsers reject or misread the wrapped Premiere object;
  do not assume that this accounts for every failed class. Promotion is blocked.
- Standalone data-authority check passed for four Premiere characters; it skips
  card text and the census and is not evidence for these event records.
- Duplicate ledger census and ledger lint passed. Citation checking exited 1
  for the same 17 pre-existing unresolved rule references reported under
  B5-0176; all resolvable report paths and the new rule citation resolved.
