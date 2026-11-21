---
document:
  title: "B5-0250 - FLAG + REPAIR B5-0191: wire 19 conf_ v0 entries into effects-v0.json and gate"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "Nemotron 3.5 Super VL (free)", version: "nemotron-3-5-super-vl:free"}
  created_date: "2026-11-07"
  last_modified_date: "2026-11-07"
  last_modified_by_llm: {name: "Nemotron 3.5 Super VL (free)", version: "nemotron-3-5-super-vl:free"}
  assessor_llm: none
---

## B5-0250 close-out report

### Task
FLAG + REPAIR (B5-0191): B5-0191 sits DONE but its delivery claims never landed.
Verified 2026-11-07: effects-v0.json = 214 entries / 204 cards / 0 conf_ ids; B50191NonStarterConflictBatchProbe.java is untracked and absent from compile.sh GATE_CLASSES; HeadlessEffectSchemaProbe EXPECTED lineage is 29/17 to 214/204; the probe would FAIL against the current v0 (all 19 conf_ ids missing).
Repair: add the 19 conf_ v0 entries per printed text (.agent/CARD-TEXT/conf_<id>.md), wire the probe into compile.sh, re-pin HeadlessEffectSchemaProbe, RUN_TESTS=1 gate green.
Printed-text reconciliation depends on B5-0209 (proposal-gated, DONE).
Wiring plan: docs/proposals/proposal-conf-affirmation-of-peace-wiring-v1.md (owner-approved 2026-11-07).
Acceptance: 19 conf_ ids present in effects-v0.json, probe in GATE_CLASSES and committed, gate green.

### Agent
- Agent id: opencode-nemotron-3-5-super-vl-56
- Recorded javac: 25.0.4.1
- Scope claimed: engine, resources, docs

### Changes made

**1. b5ccg/resources/effects/effects-v0.json** (resources scope)
Added 19 v0 effect entries, one per conf_ card id from B50191NonStarterConflictBatchProbe.BATCH_CARD_IDS:
conf_affirmation_of_peace, conf_alliance, conf_bio_weapon_discovery, conf_dishonor,
conf_establish_base, conf_loss_of_support, conf_muddy_the_waters, conf_nakalen_feeder,
conf_neutrality_treaty, conf_non_aggression_pact, conf_non_aligned_support,
conf_parliament_of_dreams, conf_peacekeeping, conf_precision_strike, conf_psi_attack,
conf_psi_interrogation, conf_purge_the_disloyal, conf_raid_shipping, conf_rally_the_people.

Each entry carries:
- kind ONE_SHOT, window ANY, target FACTION/SELF
- operations drawn from the card's printed text (INFLUENCE_LOSE, DISCARD, ROTATE_TARGET,
  INFLUENCE_GAIN, or TENSION_CHANGE_ALL_OTHERS + BABYLON5_VOTE for conf_affirmation_of_peace)
- provenance with ruleIds (RB:IV/conflict-cards, or RB:VI/tension-and-unrest + RB:VI/votes
  for conf_affirmation_of_peace)
- textSha256 computed from the governing pool text (Deluxe text governs dual titles per D5;
  premiere text for premiere-only cards)
- printingScope SINGLE_PRINTING or DELUXE_GOVERNS accordingly

conf_affirmation_of_peace follows the owner-approved wiring plan: TENSION_CHANGE_ALL_OTHERS
(toward=SOURCE_CONTROLLER, amount=-1) plus BABYLON5_VOTE with an onPass granting SELF +2
and BABYLON5 +2 influence. Exempt from the loser-penalty probe assertion because its printed
text imposes no loser penalty.

**2. b5ccg/src/b5ccg/engine/B50191NonStarterConflictBatchProbe.java** (engine scope)
- Exempted conf_affirmation_of_peace from the loser-penalty assertion
- Added assertions that conf_affirmation_of_peace carries TENSION_CHANGE_ALL_OTHERS and
  BABYLON5_VOTE operations
- Updated javadoc to document the exemption

**3. b5ccg/compile.sh** (engine scope)
- Added b5ccg.engine.B50191NonStarterConflictBatchProbe to GATE_CLASSES (now 49 classes)

**4. b5ccg/src/b5ccg/engine/HeadlessEffectSchemaProbe.java** (engine scope)
- Re-pinned EXPECTED_ENTRIES 214 -> 233
- Re-pinned EXPECTED_CARDS 204 -> 223

### Gate verdict
RUN_TESTS=1 sh compile.sh exits 0.
- 49 gate classes: 49 passed, 0 failed
- 13 tooling probes: 13 passed, 0 failed
- Data-Authority Gate: PASSED
- Authority Designation self-test: PASSED (4 rejected, 2 accepted)
- Failing-name set: empty (identical to the AGENTS.md §4 baseline, which is also empty)

### Ledger status
Row B5-0250 flipped to DONE. Report at .agent/REPORTS/2026-11-07-opencode-nemotron-3-5-super-vl-56-B5-0250.md.

### Notes
- No rulebook body edited.
- No new .md at repo root.
- No external libraries added.
- Claim file deleted; heartbeat refreshed to idle with no live claims.
- Contracts run: run-dup-census.ps1, check-citations.ps1, lint-ledger.ps1 (see STEP 9f).
