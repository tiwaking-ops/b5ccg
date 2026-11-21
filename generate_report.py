#!/usr/bin/env python3
"""
B5-0151: Final audit report generator
"""
import json
import os
import re

# Load JSON data
with open('b5ccg/resources/cards/premiere.json', 'r', encoding='utf-8') as f:
    premiere = json.load(f)

with open('b5ccg/resources/cards/deluxe.json', 'r', encoding='utf-8') as f:
    deluxe = json.load(f)

with open('b5ccg/resources/cards/deluxe-text-claims.json', 'r', encoding='utf-8') as f:
    claims_data = json.load(f)

# Build premiere CONFLICT lookup
conf_premiere = {}
for card in premiere:
    if card.get('type') == 'CONFLICT':
        conf_premiere[card['id']] = {
            'title': card['title'],
            'influenceReward': card.get('influenceReward'),
            'text': card.get('text'),
            'conflictType': card.get('conflictType')
        }

# Build deluxe CONFLICT lookup
conf_deluxe = {}
for card in deluxe:
    if card.get('type') == 'CONFLICT':
        conf_deluxe[card['id']] = {
            'title': card['title'],
            'influenceReward': card.get('influenceReward'),
            'text': card.get('text'),
            'conflictType': card.get('conflictType')
        }

# Build deluxe claims lookup
claims_lookup = {}
for claim in claims_data.get('annotations', []):
    claims_lookup[claim['id']] = claim

# Read all conf_*.md transcripts
card_text_dir = '.agent/CARD-TEXT'
transcripts = {}
for fname in os.listdir(card_text_dir):
    if fname.startswith('conf_') and fname.endswith('.md'):
        cid = fname[:-3]
        with open(os.path.join(card_text_dir, fname), 'r', encoding='utf-8') as f:
            content = f.read()
        transcripts[cid] = content

# Classification function
def classify_card(cid, rules_text):
    """Classify a card's influence reward based on printed rules text."""
    rules_lower = rules_text.lower()
    
    # Check for flat winner reward patterns (unconditional on win/success)
    flat_patterns = [
        r'you gain \+\d+ influence',
        r'gain \+\d+ influence',
        r'winner gains \d+ influence',
        r'gains \+\d+ influence',
        r'gains \d+ influence',
    ]
    
    # Check for conditional patterns (margin-dependent)
    conditional_patterns = [
        r'if you (win|succeed) by \d+',
        r'if you (win|succeed) by at least \d+',
        r'for each \d+ (points?|strength) by which',
        r'if successful.*gain.*influence',
        r'if this conflict (succeeds|is successful).*gain.*influence',
        r'if you (win|succeed).*gain.*influence',
    ]
    
    has_flat = False
    for pat in flat_patterns:
        matches = list(re.finditer(pat, rules_lower))
        for m in matches:
            context = rules_lower[max(0, m.start()-100):m.start()]
            if not any(kw in context for kw in ['if ', 'when ', 'for each ', 'by which']):
                has_flat = True
                break
        if has_flat:
            break
    
    has_conditional = False
    for pat in conditional_patterns:
        if re.search(pat, rules_lower):
            has_conditional = True
            break
    
    # Special case: "if successful" with flat gain = CONDITIONAL
    if re.search(r'if successful.*you gain \+\d+ influence', rules_lower):
        has_conditional = True
        has_flat = False
    
    if has_flat and not has_conditional:
        return 'FLAT'
    elif has_conditional:
        return 'CONDITIONAL'
    else:
        return 'NONE'

# DELUXE_FLAT detection from claims
def get_deluxe_flat_value(de_cid):
    """Check if deluxe annotation specifies a flat winner influence gain."""
    claim = claims_lookup.get(de_cid)
    if not claim:
        return None
    text = claim.get('text', '').lower()
    # Look for "winner may instead gain X Influence" pattern
    m = re.search(r'winner may (instead )?gain (\d+) influence', text)
    if m:
        return int(m.group(2))
    return None

# Classify all cards
results = []

all_cids = sorted(set(list(conf_premiere.keys()) + [c.replace('de_', '') for c in conf_deluxe.keys() if c.startswith('de_conf_')]))

for cid in all_cids:
    if cid == 'conf_trapact':  # skip artifact
        continue
    
    prem = conf_premiere.get(cid)
    de_cid = 'de_' + cid
    de = conf_deluxe.get(de_cid)
    
    # Get transcript
    tx = transcripts.get(cid, '')
    rules_text = ''
    if 'Rules text:' in tx:
        parts = tx.split('Rules text:')
        if len(parts) > 1:
            rules_text = parts[1].split('##')[0].strip()
    
    # Classify premiere
    prem_class = 'MISSING_TRANSCRIPT' if not rules_text else classify_card(cid, rules_text)
    
    # Classify deluxe
    de_class = prem_class
    de_flat_value = None
    
    if de:
        de_flat_value = get_deluxe_flat_value(de_cid)
        if de_flat_value is not None:
            de_class = 'DELUXE_FLAT'
    
    results.append({
        'cid': cid,
        'title': prem['title'] if prem else (de['title'] if de else 'UNKNOWN'),
        'prem_ir': prem['influenceReward'] if prem else None,
        'prem_class': prem_class,
        'de_ir': de['influenceReward'] if de else None,
        'de_class': de_class,
        'de_flat_value': de_flat_value,
        'rules_text': rules_text[:200] if rules_text else 'NO TRANSCRIPT',
    })

# Generate report
report_lines = []
report_lines.append("# B5-0151 Audit Report: CONFLICT influenceReward Classification")
report_lines.append("")
report_lines.append("**Date:** 2026-10-27")
report_lines.append("**Agent:** opencode-nemotron-3-ultra-01")
report_lines.append("**Basis:** Owner decisions from B5-0150 recorded in DECISIONS.md")
report_lines.append("")
report_lines.append("## Classification Categories (per B5-0150)")
report_lines.append("")
report_lines.append("- **FLAT**: Printed text states a flat winner influence reward (unconditional) → **keep value**")
report_lines.append("- **CONDITIONAL**: Printed text states a conditional influence gain (margin-dependent, \"if successful\") → **set IR=0, flag for effect schema**")
report_lines.append("- **NONE**: Printed text states no winner influence reward → **set IR=0** (or remove field per B5-0107 schema change)")
report_lines.append("- **DELUXE_FLAT**: Deluxe annotation states a flat winner reward not in premiere → **set deluxe IR to that value**")
report_lines.append("")

# Summary counts
flat_count = sum(1 for r in results if r['prem_class'] == 'FLAT')
conditional_count = sum(1 for r in results if r['prem_class'] == 'CONDITIONAL')
none_count = sum(1 for r in results if r['prem_class'] == 'NONE')
deluxe_flat_count = sum(1 for r in results if r['de_class'] == 'DELUXE_FLAT')
missing_count = sum(1 for r in results if r['prem_class'] == 'MISSING_TRANSCRIPT')

report_lines.append("## Summary")
report_lines.append("")
report_lines.append(f"- Premiere cards audited: {len(results)}")
report_lines.append(f"  - FLAT: {flat_count}")
report_lines.append(f"  - CONDITIONAL: {conditional_count}")
report_lines.append(f"  - NONE: {none_count}")
report_lines.append(f"  - MISSING_TRANSCRIPT: {missing_count}")
report_lines.append(f"- Deluxe DELUXE_FLAT overrides: {deluxe_flat_count}")
report_lines.append("")

report_lines.append("## Discrepancy Report")
report_lines.append("")
report_lines.append("| CID | Title | Prem IR | Prem Class | Prem Action | Deluxe IR | Deluxe Class | Deluxe Action |")
report_lines.append("|-----|-------|---------|------------|-------------|-----------|--------------|---------------|")

for r in results:
    # Premiere action
    if r['prem_class'] == 'FLAT':
        prem_action = "Keep IR={}".format(r['prem_ir'])
    elif r['prem_class'] == 'CONDITIONAL':
        prem_action = "Set IR=0 (was {}), flag for effect schema".format(r['prem_ir'])
    elif r['prem_class'] == 'NONE':
        prem_action = "Set IR=0 (was {})".format(r['prem_ir'])
    else:
        prem_action = "CHECK TRANSCRIPT"
    
    # Deluxe action
    de_ir_str = str(r['de_ir']) if r['de_ir'] is not None else "—"
    if r['de_class'] == 'FLAT':
        de_action = "Keep IR={}".format(r['de_ir'])
    elif r['de_class'] == 'CONDITIONAL':
        de_action = "Set IR=0 (was {}), flag for effect schema".format(r['de_ir'])
    elif r['de_class'] == 'NONE':
        de_action = "Set IR=0 (was {})".format(r['de_ir'])
    elif r['de_class'] == 'DELUXE_FLAT':
        de_action = "Set IR={} (was {})".format(r['de_flat_value'], r['de_ir'])
    else:
        de_action = "CHECK TRANSCRIPT"
    
    title = r['title'][:40]
    report_lines.append("| {} | {} | {} | {} | {} | {} | {} | {} |".format(
        r['cid'], title, r['prem_ir'], r['prem_class'], prem_action,
        de_ir_str, r['de_class'], de_action
    ))

report_lines.append("")
report_lines.append("## Cards Requiring Effect Schema Updates (CONDITIONAL)")
report_lines.append("")
report_lines.append("The following cards have conditional influence rewards that must be implemented")
report_lines.append("in the effect schema (B5-0107) via `EffectTriggerType.WIN_BY_MARGIN` +")
report_lines.append("`EffectPrimitiveType.GRANT_INFLUENCE`, not via the flat `influenceReward` field:")
report_lines.append("")

conditional_cards = [r for r in results if r['prem_class'] == 'CONDITIONAL']
for r in conditional_cards:
    report_lines.append("- **{}** ({}): conditional reward in printed text".format(r['cid'], r['title']))

report_lines.append("")
report_lines.append("## DELUXE_FLAT Overrides")
report_lines.append("")
report_lines.append("The following deluxe cards have annotations specifying a flat winner reward")
report_lines.append("not present in the premiere printing. Per B5-0150 Q4 decision, these get")
report_lines.append("the annotated value in their `influenceReward` field:")
report_lines.append("")

deluxe_flat_cards = [r for r in results if r['de_class'] == 'DELUXE_FLAT']
for r in deluxe_flat_cards:
    report_lines.append("- **{}** (Deluxe): annotation states \"winner may instead gain {} Influence\" → set deluxe IR={}".format(
        r['cid'], r['de_flat_value'], r['de_flat_value']))

report_lines.append("")
report_lines.append("## Rule IDs Cited")
report_lines.append("")
report_lines.append("- `RB:III/conflict-round` (conflict outcome clauses printed on card, lines 366–375)")
report_lines.append("- `RB:IV/conflict-cards` (conflict card details, lines 548–585)")
report_lines.append("- `RB:VI/legal-targets` (legal targets for conflicts, lines 827–833)")
report_lines.append("- `RB:VI/errata` (deluxe-governs rule D5, lines 1066–1089)")
report_lines.append("")
report_lines.append("## Notes")
report_lines.append("")
report_lines.append("1. This audit does **not** modify any pool files. The rewrite is a separate gated row.")
report_lines.append("2. Cards classified as CONDITIONAL require effect schema work in B5-0107.")
report_lines.append("3. Cards classified as NONE should have `influenceReward` set to 0 (or field removed per B5-0107 schema change).")
report_lines.append("4. Deluxe cards without a premiere counterpart (or vice versa) are handled per their actual printed text.")
report_lines.append("5. `conf_sabotage` already has IR=0 correctly (no winner reward in printed text).")
report_lines.append("6. `conf_trapact` appears in deluxe.json but has no transcript — data artifact, flagged for review.")

# Write report
report_text = "\n".join(report_lines)
with open('.agent/REPORTS/2026-10-27-opencode-nemotron-3-ultra-01-B5-0151.md', 'w', encoding='utf-8') as f:
    f.write("---\n")
    f.write("document:\n")
    f.write("  title: \"B5-0151 - Audit all CONFLICT cards' influenceReward against printed rules text\"\n")
    f.write("  status: \"Report (observation, no authority)\"\n")
    f.write("provenance:\n")
    f.write("  author_llm: {name: \"opencode (Nemotron 3 Ultra Free)\", version: \"nvidia/nemotron-3-ultra-550b-a55b:free\"}\n")
    f.write("  created_date: \"2026-10-27\"\n")
    f.write("  last_modified_date: \"2026-10-27\"\n")
    f.write("  last_modified_by_llm: {name: \"opencode (Nemotron 3 Ultra Free)\", version: \"nvidia/nemotron-3-ultra-550b-a55b:free\"}\n")
    f.write("  assessor_llm: none\n")
    f.write("---\n\n")
    f.write(report_text)

print("Report written to .agent/REPORTS/2026-10-27-opencode-nemotron-3-ultra-01-B5-0151.md")

# Also print summary to console
print("\n=== SUMMARY ===")
print("Premiere FLAT:", flat_count)
print("Premiere CONDITIONAL:", conditional_count)
print("Premiere NONE:", none_count)
print("Deluxe DELUXE_FLAT:", deluxe_flat_count)
print("Total:", len(results))