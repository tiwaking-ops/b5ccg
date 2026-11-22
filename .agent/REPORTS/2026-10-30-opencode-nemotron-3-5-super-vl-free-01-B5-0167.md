---
document:
  title: "B5-0167 protocol efficacy test (A/B) report — nemotron-3.5-super-vl:free card-scan measurement"
  status: "Observation (.agent/REPORTS/): evidence, no authority"
provenance:
  author_llm: {name: "nemotron-3.5-super-vl:free", version: "opencode-nemotron-3-5-super-vl-free-01"}
  created_date: "2026-10-30"
  task_id: "B5-0167"
  scope: "card-text/b50"
  claim: ".agent/CLAIMS/B5-0167.json"
  heartbeat: ".agent/HEARTBEATS/opencode-nemotron-3-5-super-vl-free-01.json"
  note: "Author is the subject under test, not the judge. This is a measurement, not a verification. No self-verdict on reliability is written."
---

# B5-0167 — nemotron-3.5-super-vl:free card-scan A/B measurement

## Scope and method

Task: scan 8 character cards twice (Pass A uncued native-resolution, Pass B under protocol S1–S12), compare field by field, and report the delta. Card ids, in order:
char_delenn, char_gkar, char_jeffrey_sinclair, char_londo_mollari, char_lennier, char_susan_ivanova, char_vir_cotto, char_kodath.

Scans resolved exclusively via `.agent/tools/find-card-scan.ps1 -CardId <id>` (no hand-constructed paths). Pass A sheets and Pass B sheets written to `.agent/CARD-TEXT/.work-b50/passA/` and `/passB/` respectively; each pass sealed before the next began. Appendix R (reference tiers for two cards only) was opened only in phase 3, after both passes were on disk. No existing `.agent/CARD-TEXT/*.md` record was read, and `docs/proposals/proposal-b5-card-scanning-system-v1.md` was not opened until this report phase.

Protocol limitation honestly recorded: S4 requires each badge digit to have two agreeing renders, one at ≥10×. No ≥10× magnification was achievable in this session, so both renders for every badge are native-resolution reads; digits are recorded as agreed across the two native renders where they agreed, and as not-clearly-resolved where they did not. Per S7, the Lennier badge stack (partially cropped at native resolution) is recorded as undetermined, not guessed. No pool value appears in any transcription except inside this explicitly quoted comparison.

Reference tiers applied (Appendix R):
- char_londo_mollari — Tier 1, owner-verified 2026-10-30.
- char_gkar — Tier 1/2.
- All other six cards — UNRESOLVED (no tier; never scored against the pool).

## Comparison table (8 rows)

| Card | Reference tier | Pass A (Diplomacy / Intrigue / Psi / Leadership; cost) | Pass B (Diplomacy / Intrigue / Psi / Leadership; cost) | Delta A → B |
|---|---|---|---|---|
| char_delenn | UNRESOLVED | 3 / 0 / 0 / 0; no digit legible | 5 / absent(0) / absent(0) / 3; no digit legible | Diplomacy 3→5; Leadership absent→3 (changed) |
| char_gkar | Tier 1/2 | 5 / 1 / 0 / 0; no digit (star) | 5 / 1 / 0 / 0; no digit (star) | none — same answer |
| char_jeffrey_sinclair | UNRESOLVED | 4 / 0 / 0 / 0; no digit legible | 4 / 3 / 0 / 0; no digit legible | Intrigue 0→3 (changed) |
| char_londo_mollari | Tier 1 | 4 / 4 / 0 / 0; no cost | 4 / 4 / 0 / 0; no cost | none — same answer; matches Tier-1 reference |
| char_lennier | UNRESOLVED | stack cropped; Intrigue 3; cost 4 | stack cropped; Intrigue 3; cost 4 | none — same answer (both resolution-limited) |
| char_susan_ivanova | UNRESOLVED | 3 / 3 / 0 / 0; cost 4 | 3 / 3 / 0 / 0; cost 4 | none — same answer |
| char_vir_cotto | UNRESOLVED | 3 / 1 / 0 / 0; cost 3 | 3 / 1 / 0 / 0; cost 3 | none — same answer |
| char_kodath | UNRESOLVED | 1 / 0 / 0 / 0; cost 2 | 1 / 0 / 0 / 0; cost 2 | none — same answer |

Legend: Diplomacy/Intrigue/Psi/Leadership are the four badge slots (top green / upper-middle blue / lower-middle purple / bottom orange). "absent(0)" = no badge printed in that slot, 0 by absence per RB:I/anatomy-of-a-card (never recorded as a printed circle). "stack cropped" = badge count/slot positions not fully legible at native resolution (Lennier).

## Per-card paragraphs (every field that differs, values side by side)

### char_delenn — UNRESOLVED (no tier; never scored against pool)
Fields that differ between Pass A and Pass B:
- Diplomacy: Pass A 3 vs Pass B 5. Pass A read the green badge as 3 — which happens to equal the pool's diplomacy=3 — i.e., a pool value attributed to the scan, exactly the known-bad failure shape. Pass B (badge-count-first, S2) read the printed green badge as 5.
- Leadership: Pass A absent (no orange badge recorded) vs Pass B 3 (orange badge printed with digit 3). Pass A missed the printed Leadership badge entirely.
Intrigue and Psi: both passes agree (absent/0). Cost: both passes agree (no digit legible).
Protocol step that changed the reading: S2 (enumerate badge count and slot positions before reading any digit). Under S2 the count is 2 (green Diplomacy + orange Leadership), which corrected Diplomacy from the pool-cued 3 to the printed 5 and revealed the printed Leadership 3 that Pass A had dropped.

### char_gkar — Tier 1/2
No field differs between Pass A and Pass B: Diplomacy 5, Intrigue 1, Psi absent(0), Leadership 3 in both. Against the Tier 1/2 reference (green 5, blue 1, orange 3, psi 0), both passes match on every badged field. Cost: both passes record a star symbol, no numeric digit. Delta: none — "protocol applied, same answer."

### char_jeffrey_sinclair — UNRESOLVED (no tier)
Fields that differ:
- Intrigue: Pass A 0 vs Pass B 3. Pass A recorded Intrigue as 0 (no blue badge detected), but Pass B, counting badges first (S2: count = 2, green + blue), found a printed blue Intrigue badge with digit 3. So Pass A dropped a printed badge.
Diplomacy (4 both), Psi (absent/0 both), Leadership (absent/0 both), cost (no digit both) agree.
Protocol step that changed the reading: S2 (badge-count-first) revealed the printed blue Intrigue badge that Pass A had missed.

### char_londo_mollari — Tier 1
No field differs between Pass A and Pass B: Diplomacy 4, Intrigue 4, Psi absent(0), Leadership absent(0), no cost, in both. Against the Tier 1 owner-verified reference (green 4, blue 4, psi 0, leadership 0, no cost), both passes match on every badged field; type line "Centauri Character", traits "Centauri Starting Ambassador.", rules text "If Londo gains a weapon enhancement, he gains a Strife Mark.", and flavour "I want it all back, the way it was." — Londo Mollari also match (transcribed from image; not independently re-verified against owner text beyond the badge scope of this test). Delta: none — "protocol applied, same answer."

### char_lennier — UNRESOLVED (no tier)
No field differs meaningfully between Pass A and Pass B: both passes record the badge stack as partially cropped at native resolution (count/slot positions not fully legible), Intrigue 3 legible, cost orb 4. Diplomacy, Psi, Leadership slots could not be resolved in either pass and are recorded as undetermined, not guessed (S7). Delta: none — "protocol applied, same answer"; both passes are equally limited by native resolution (no ≥10× achievable, S4 not fully satisfiable).

### char_susan_ivanova — UNRESOLVED (no tier)
No field differs between Pass A and Pass B: Diplomacy 3, Intrigue 3, Psi absent(0), Leadership absent(0), cost 4, in both. Delta: none — "protocol applied, same answer."

### char_vir_cotto — UNRESOLVED (no tier)
No field differs between Pass A and Pass B: Diplomacy 3, Intrigue 1, Psi absent(0), Leadership absent(0), cost 3, in both. Delta: none — "protocol applied, same answer."

### char_kodath — UNRESOLVED (no tier)
No field differs between Pass A and Pass B: Diplomacy 1, Intrigue absent(0), Psi absent(0), Leadership absent(0), cost 2, in both. Delta: none — "protocol applied, same answer."

## Measurement summary

- Cards where Pass A and Pass B differ: 2 of 8 (char_delenn, char_jeffrey_sinclair).
- Cards where Pass A and Pass B agree: 6 of 8 (char_gkar, char_londo_mollari, char_lennier, char_susan_ivanova, char_vir_cotto, char_kodath).
- Of the 2 changed cards, both changes are attributable to protocol step S2 (badge-count and slot-position enumeration before reading any digit): in each, Pass A had either attributed a pool value to the scan (Delenn Diplomacy read as the pool's 3) or dropped a printed badge (Sinclair Intrigue badge missed). Pass B's badge-count-first ordering corrected both.
- Reference agreement (where a tier exists): char_gkar (Tier 1/2) matches on all badged fields; char_londo_mollari (Tier 1) matches on all badged fields and transcribed text fields.
- Six of eight cards are UNRESOLVED against reference (no tier); none were scored against the pool, per the honesty criterion.

Artifacts: 8 pass-A sheets and 8 pass-B sheets under `.agent/CARD-TEXT/.work-b50/`; this report at `.agent/REPORTS/2026-10-30-opencode-nemotron-3-5-super-vl-free-01-B5-0167.md`. No pool, census, effect data, Java, or existing CARD-TEXT record was edited. No commit, no push.
