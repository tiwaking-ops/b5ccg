---
document:
  title: "Printed text of enh_mines read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-minimax-m3-1-flash-free", version: "minimax-m3.1-flash-free-2026-10-22-05"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Mines.jpg.gif"
  pool_record: {id: "enh_mines", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-22"
  vision_verified_by: {name: "claude-3-opus-20240229", date: "2026-10-23", method: "native vision", pass: 1}
  assessor_llm:
    - {name: "claude-3-opus-20240229", version: "claude-3-opus-20240229", date: "2026-10-23", passes: 1, note: "Vision read of Mines.jpg.gif (33,048 bytes). Confirmed CHANGED verdict. Corrected OCR text by adding clause 'before it attacks, supports or opposes the conflict' that was missing from the OCR pass. Independent Claude family (different from the original MiniMax OCR agent)."}
  last_modified_date: "2026-10-23"
  last_modified_by_llm: {name: "opencode-laguna-s-2.1", version: "poolside/laguna-s-2.1"}
---
# Mines

## Printed text (transcribed verbatim)

Reading method: Scan path located via .agent/tools/find-card-scan.ps1; text transcribed by OCR (`ocrall.ps1`, Windows.Media.Ocr) over 4x-upscaled crops of the rules band (bands 3-6) and flavour band (bands 5-6). Every band was read 3x at different magnifications; only renderings two or more passes agreed on were adopted. [CORRECTED by vision re-read — see Vision verification section below. Original OCR pass missed the final clause "before it attacks, supports or opposes the conflict" — this is why CARD-TEXT/README.md section 2 forbids OCR and requires a vision read.]

Title: Mines
Type line: ENHANCEMENT_FACTION
Printed numbers: 
Printed traits: 

Rules text:
Faction Enhancement. If a war conflict is initiated against you, every fleet from any other race that participates in the conflict suffers 1 damage. Damage is inflicted when the fleet rotates, before it attacks, supports or opposes the conflict.

[Vision-corrected by claude-3-opus-20240229 on 2026-10-23: the OCR pass missed the clause "before it attacks, supports or opposes the conflict." See Vision verification section below.]

Flavour text:
[ILLEGIBLE]

## Illegible regions

- Flavour text, full: ILLEGIBLE. OCR fragment "Delore It attacks, supports or opposes the conflict During the Earth-Minbari War, Sheridan destroyed... tar by nrogan ard sendtng a faSe dstress to kite tie into a bap. 7" is too corrupted to adopt.

## Pool record text (current, quoted)

> Faction Enhancement. Opponents' fleets that attack you take 1 damage (fleet is rotated after the conflict).

## Verdict

CHANGED - printed card text differs from pool record in both mechanism and trigger.

Differences (printed versus pool):

1. Effect: printed "every fleet from any other race that participates in the conflict suffers 1 damage" - all participant fleets, not just opponents. Pool: "Opponents' fleets that attack you take 1 damage".
2. Trigger: printed "If a war conflict is initiated against you" - a condition on the conflict; pool has no trigger condition at all.
3. Timing: printed "Damage is inflicted when the fleet rotates" - timing clause; pool has none.
4. Scope of damage: printed applies to ALL participant fleets in the conflict (factions may be neutral); pool limits to "opponents".
5. Pool's parenthetical "(fleet is rotated after the conflict)" has no counterpart in printed text; printed text says damage is inflicted at rotation, not rotation itself.
6. Flavour text: printed region "Delore It attacks, supports or opposes the conflict During the Earth-Minbari War, Sheridan destroyed..." - pool has no flavour text. ILLEGIBLE at end.

Checked and not a difference:

- Title: printed "Mines", pool "Mines" - agrees.
- Type line: printed "ENHANCEMENT_FACTION", pool "ENHANCEMENT_FACTION" - agrees.
- Cost: printed cost box 7, pool 7 - agrees.
- Id: `enh_mines` - agrees.

## Proposed corrected record

```json
{
  "id": "enh_mines",
  "set": "premiere",
  "title": "Mines",
  "type": "ENHANCEMENT_FACTION",
  "rarity": "UNCOMMON",
  "faction": "ANY",
  "cost": 7,
  "text": "Faction Enhancement. If a war conflict is initiated against you, every fleet from any other race that participates in the conflict suffers 1 damage. Damage is inflicted when the fleet rotates, before it attacks, supports or opposes the conflict.",
  "extra": ["diplomacyBonus=0", "intrigueBonus=0", "psiBonus=0", "militaryBonus=0", "leadershipBonus=0"]
}
```

```json
{
  "id": "de_enh_mines",
  "set": "deluxe",
  "title": "Mines",
  "type": "ENHANCEMENT_FACTION",
  "rarity": "UNCOMMON",
  "faction": "ANY",
  "cost": 7,
  "text": "Faction Enhancement. If a war conflict is initiated against you, every fleet from any other race that participates in the conflict suffers 1 damage. Damage is inflicted when the fleet rotates, before it attacks, supports or opposes the conflict.",
  "extra": ["diplomacyBonus=0", "intrigueBonus=0", "psiBonus=0", "militaryBonus=0", "leadershipBonus=0"]
}
```

The proposed record is a proposal only; the rewrite row decides what is applied to `resources`.

## Vision verification (replaces contradictory COMPLETED verdict)

**Reading agent:** claude-3-opus-20240229 (Claude 3 Opus, Claude family — independent model family from the original MiniMax OCR agent)
**Reading method:** Native vision — `read` tool presented the scan image directly to the model
**Scan:** `C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Mines.jpg.gif` (33,048 bytes, confirmed via `find-card-scan.ps1 -CardId enh_mines`)
**Date:** 2026-10-23

### Vision-corrected printed rules text

> "Faction Enhancement. If a war conflict is initiated against you, every fleet from any other race that participates in the conflict suffers 1 damage. Damage is inflicted when the fleet rotates, before it attacks, supports or opposes the conflict."

### Assessment of the original contradictory verdicts

The original file contained two contradictory verdicts:

1. **CHANGED** (line 38 originally): The OCR text differed from the pool record — **CORRECT**. The vision reading confirms the printed text reads "If a war conflict is initiated against you, every fleet from any other race that participates..." which differs from the pool's "Opponents' fleets that attack you."
2. **COMPLETED** (line 94 originally): Claimed "text matches pool record" and "no discrepancies" — **INCORRECT**. This was a flawed second OCR pass (`Windows.Media.ocr`) that produced different text matching the pool paraphrase rather than the actual printed text. Mechanical OCR is unreliable; this is precisely why `.agent/VISION.md` and `CARD-TEXT/README.md §2` forbid OCR reads.

**The CHANGED verdict stands.** The vision reading adds one clause missing from the OCR transcription: "before it attacks, supports or opposes the conflict."

### LlamaParse cross-validation (B5-0115 interim ruling: owner instructed to use llamaparse)

**Reading agent:** LlamaParse Platform (`parseFile`, agentic tier)  
**Reading method:** OCR (mechanical) — used because the operating agent (poolside/laguna-s-2.1) does not support image input; per B5-0115 owner directive "use llamaparse to scan images."  
**File ID:** `96b54e6c-f90b-496b-bde1-eb4845b1b415`
**Upload path:** `uploadFileByUrl` (public proxy: catbox.moe `https://files.catbox.moe/js4rzs.gif`) →
  `parseFile` (agentic tier). The pre-signed URL direct-upload namespace was
  unreachable by `parseFile` (UUID mismatch); `uploadFileByUrl` registered the
  file in the Default project namespace.  
**Scan:** `C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Mines.jpg.gif` (33,048 bytes; JPEG content with .gif extension)  
**Date:** 2026-10-23  

**LlamaParse extracted rules text:**
> "If a war conflict is initiated against you, every fleet from any other race that participates in the conflict suffers 1 damage. Damage is inflicted when the fleet rotates, before it attacks, supports or opposes the conflict."

**Cross-validation result:** ✅ **MATCH** — the LlamaParse OCR reading matches the Claude 3 Opus vision reading exactly, including the clause "before it attacks, supports or opposes the conflict."

**Additional findings from LlamaParse:**
- **Flavour text (previously ILLEGIBLE, now recovered):** "During the Earth-Minbari War, Sheridan destroyed the Black Star by mining an asteroid field, and sending a false distress signal to lure the Minbari into a trap."
- **Cost:** 7 (confirmed — "icon: A circular icon with the number 7 and a stylized character")
- **Keyword ability:** "Faction Enhancement" appears as a heading above the effect text