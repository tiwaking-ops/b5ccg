---
document:
  title: "Printed text of enh_latent_telepath read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Latent Telepath.jpg.gif"
  pool_record: {id: "enh_latent_telepath", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-25"
---

# Latent Telepath

## Printed text (transcribed verbatim)

Reading method: read directly from the scan at native resolution; the rules text box is legible at 1x.

Title: Latent Telepath
Type line: Character Enhancement
Printed numbers: cost 4 (bottom-right circle); Psi 0 and Psi 3 mentioned in rules text
Printed traits: none printed as a separate trait line
Rules text:

A Non-Narn character
with a Psi of 0 gains Psi 3.
Cannot be played on an ambassador.

Flavour text:

Earth Alliance law requires all telepaths
to be registered with the Psi Corps.
"Teeps" must join the Corps, take drugs
or enter prison.

## Illegible regions

None.

## Pool record text (current, quoted)

--- enh_latent_telepath [premiere] type=ENHANCEMENT cost=4 ---
  text: Attach to a Character. That character gains +2 Psi and may participate in Psi conflicts.
  structured: diplomacyBonus=0; intrigueBonus=0; psiBonus=2; militaryBonus=0; leadershipBonus=0

## Verdict

CHANGED - printed text and pool text differ; cost matches (4), type line matches (Character Enhancement), behaviour differs.

Differences (printed versus pool):

1. rules text: printed "A Non-Narn character with a Psi of 0 gains Psi 3. Cannot be played on an ambassador.", pool "Attach to a Character. That character gains +2 Psi and may participate in Psi conflicts."
2. structured fields: pool carries psiBonus=2; printed card sets Psi to 3 (not +2) and only for Non-Narn characters with Psi 0, and cannot be played on an ambassador. The printed card is a conditional replacement (Psi 0 -> Psi 3), while the pool card is an unconditional +2 Psi bonus with Psi conflict participation.
3. restrictions: printed card requires Non-Narn, Psi of 0, and cannot be played on an ambassador; pool card attaches to any Character.

Checked and not a difference:
- cost: printed 4, pool cost=4. Agrees.
- type line: printed "Character Enhancement", pool type=ENHANCEMENT subtype Character Enhancement. Agrees.
- title: printed "Latent Telepath", pool id enh_latent_telepath / title Latent Telepath. Agrees.

## Proposed corrected record

```json
{
  "id": "enh_latent_telepath",
  "title": "Latent Telepath",
  "type": "ENHANCEMENT",
  "subtype": "Character Enhancement",
  "cost": 4,
  "text": "A Non-Narn character with a Psi of 0 gains Psi 3. Cannot be played on an ambassador.",
  "flavour": "Earth Alliance law requires all telepaths to be registered with the Psi Corps. \"Teeps\" must join the Corps, take drugs or enter prison.",
  "traits": [],
  "diplomacyBonus": 0,
  "intrigueBonus": 0,
  "psiBonus": 0,
  "militaryBonus": 0,
  "leadershipBonus": 0,
  "note_conditional_psi": "Printed card conditionally sets Psi to 3 (only Non-Narn, Psi 0, not ambassador) rather than granting +2 Psi unconditionally as the pool states."
}
```
