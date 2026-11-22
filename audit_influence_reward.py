#!/usr/bin/env python3
"""
B5-0151: Audit all CONFLICT cards' influenceReward against printed rules text.
Classifies each record as FLAT, CONDITIONAL, NONE, or DELUXE_FLAT per B5-0150 decisions.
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
    claims = json.load(f)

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

# Build claims lookup
claims_lookup = {}
for claim in claims.get('claims', []):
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

print(f"Premiere CONFLICT cards: {len(conf_premiere)}")
print(f"Deluxe CONFLICT cards: {len(conf_deluxe)}")
print(f"Transcripts found: {len(transcripts)}")

# Classification function
def classify_card(cid, rules_text, is_deluxe=False, deluxe_claim=None):
    """
    Classify a card's influence reward based on printed rules text.
    Returns: 'FLAT', 'CONDITIONAL', 'NONE', 'DELUXE_FLAT'
    """
    rules_lower = rules_text.lower()
    
    # Check for flat winner reward patterns (unconditional on win/success)
    # Patterns like "you gain +X influence", "gain +X influence", "winner gains X influence"
    # but NOT conditional on margin
    flat_patterns = [
        r'you gain \+\d+ influence',
        r'gain \+\d+ influence',
        r'winner gains \d+ influence',
        r'gains \+\d+ influence',
        r'gains \d+ influence',
    ]
    
    # Check for conditional patterns (margin-dependent)
    conditional_patterns = [
        r'if you (win|succeed) by \d+',  # "if you win by 5 or more"
        r'if you (win|succeed) by at least \d+',
        r'for each \d+ (points?|strength) by which',  # "for each 5 points by which"
        r'if successful.*gain.*influence',  # conditional on success
        r'if this conflict (succeeds|is successful).*gain.*influence',
        r'if you (win|succeed).*gain.*influence',
    ]
    
    # Check for flat reward first (unconditional)
    has_flat = False
    for pat in flat_patterns:
        if re.search(pat, rules_lower):
            # But exclude if it's actually conditional
            # Check if the match is in a conditional context
            matches = list(re.finditer(pat, rules_lower))
            for m in matches:
                # Look at context before the match
                context = rules_lower[max(0, m.start()-100):m.start()]
                if not any(kw in context for kw in ['if ', 'when ', 'for each ', 'by which']):
                    has_flat = True
                    break
            if has_flat:
                break
    
    # Check for conditional reward
    has_conditional = False
    for pat in conditional_patterns:
        if re.search(pat, rules_lower):
            has_conditional = True
            break
    
    # Special case: "if successful" with flat gain - this is CONDITIONAL per B5-0150 Q3
    # "If successful, you gain +X influence" = conditional on success, not flat
    if re.search(r'if successful.*you gain \+\d+ influence', rules_lower):
        has_conditional = True
        has_flat = False
    
    if has_flat and not has_conditional:
        return 'FLAT'
    elif has_conditional:
        return 'CONDITIONAL'
    else:
        return 'NONE'

# Classify all cards
results = []

for cid in sorted(set(list(conf_premiere.keys()) + [c.replace('de_', '') for c in conf_deluxe.keys()])):
    # Get premiere data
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
    
    # Classify deluxe (same printed text, but check deluxe claim for DELUXE_FLAT)
    de_class = prem_class
    de_flat_value = None
    
    if de:
        # Check deluxe-text-claims for flat winner reward annotation
        claim = claims_lookup.get(de_cid)
        if claim and claim.get('text'):
            claim_text = claim['text'].lower()
            # Look for "winner may instead gain X Influence" or similar
            de_flat_match = re.search(r'winner may (instead )?gain (\d+) influence', claim_text)
            if de_flat_match:
                de_flat_value = int(de_flat_match.group(2))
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

# Print summary
print("\n=== CLASSIFICATION RESULTS ===\n")

flat_count = 0
conditional_count = 0
none_count = 0
deluxe_flat_count = 0

for r in results:
    print(f"{r['cid']}:")
    print(f"  Title: {r['title']}")
    print(f"  Premiere: IR={r['prem_ir']}, Class={r['prem_class']}")
    print(f"  Deluxe:   IR={r['de_ir']}, Class={r['de_class']}", end='')
    if r['de_flat_value'] is not None:
        print(f" (DELUXE_FLAT value={r['de_flat_value']})")
    else:
        print()
    print(f"  Rules: {r['rules_text']}")
    print()
    
    if r['prem_class'] == 'FLAT':
        flat_count += 1
    elif r['prem_class'] == 'CONDITIONAL':
        conditional_count += 1
    elif r['prem_class'] == 'NONE':
        none_count += 1
    
    if r['de_class'] == 'DELUXE_FLAT':
        deluxe_flat_count += 1

print(f"=== SUMMARY ===")
print(f"Premiere FLAT: {flat_count}")
print(f"Premiere CONDITIONAL: {conditional_count}")
print(f"Premiere NONE: {none_count}")
print(f"Deluxe DELUXE_FLAT: {deluxe_flat_count}")
print(f"Total premiere cards: {flat_count + conditional_count + none_count}")

# Generate discrepancy report
print("\n=== DISCREPANCY REPORT ===\n")
print("Format: CID | Current Prem IR | Class | Action Needed | Current Deluxe IR | Deluxe Class | Deluxe Action")
print("-" * 120)

for r in results:
    # Premiere action
    prem_action = ""
    if r['prem_class'] == 'FLAT':
        prem_action = f"Keep IR={r['prem_ir']}"
    elif r['prem_class'] == 'CONDITIONAL':
        prem_action = f"Set IR=0 (was {r['prem_ir']}), flag for effect schema"
    elif r['prem_class'] == 'NONE':
        prem_action = f"Set IR=0 (was {r['prem_ir']})"
    else:
        prem_action = "CHECK TRANSCRIPT"
    
    # Deluxe action
    de_action = ""
    if r['de_class'] == 'FLAT':
        de_action = f"Keep IR={r['de_ir']}"
    elif r['de_class'] == 'CONDITIONAL':
        de_action = f"Set IR=0 (was {r['de_ir']}), flag for effect schema"
    elif r['de_class'] == 'NONE':
        de_action = f"Set IR=0 (was {r['de_ir']})"
    elif r['de_class'] == 'DELUXE_FLAT':
        de_action = f"Set IR={r['de_flat_value']} (was {r['de_ir']})"
    else:
        de_action = "CHECK TRANSCRIPT"
    
    print(f"{r['cid']:<35} | {str(r['prem_ir']):>5} | {r['prem_class']:<12} | {prem_action:<45} | {str(r['de_ir']):>5} | {r['de_class']:<12} | {de_action}")

# Save detailed results to JSON for report
with open('b5-0151-audit-results.json', 'w', encoding='utf-8') as f:
    json.dump(results, f, indent=2)

print("\nDetailed results saved to b5-0151-audit-results.json")