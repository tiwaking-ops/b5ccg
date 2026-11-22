#!/usr/bin/env python3
"""
Extract scan data from .agent/CARD-TEXT/char_*.md files.
These have the corrected rescans (by GLM-5.3 Flash Free) that properly
separate rules text from flavour text.
"""

import json
import re
from pathlib import Path

CARDTEXT_DIR = Path(r"C:\temp\projects\b5ccg\.agent\CARD-TEXT")
OUTPUT_FILE = Path(r"C:\temp\projects\b5ccg\scan-data.json")

def clean_text(text):
    """Clean up extracted text."""
    if not text:
        return ""
    # Remove markdown code fence artifacts
    text = re.sub(r'^```\w*\n', '', text)
    text = re.sub(r'\n```$', '', text)
    # Remove parenthetical explanations like "(printed as the bold centred line...)"
    text = re.sub(r'\s*\([^)]*\)\s*', ' ', text)
    # Remove "UNRESOLVED" markers and angle brackets
    text = re.sub(r'<[^>]*UNRESOLVED[^>]*>\s*', '', text)
    # Remove leading/trailing quotes
    text = text.strip(' "\'')
    # Collapse whitespace but preserve intentional line breaks
    text = re.sub(r'[ \t]+', ' ', text)
    text = re.sub(r'\n\s*\n', '\n\n', text)
    # Clean up `/` separators (replace with space)
    text = text.replace(' / ', ' ').replace('/ ', ' ').replace(' /', ' ')
    # Remove trailing periods from quoted text artifacts
    text = re.sub(r'\.+\s*$', '', text)
    return text.strip()

def extract_verbatim_field(section, field_name):
    """
    Extract a verbatim field from the rescan section.
    Handles multi-line labels and content with various formats.
    """
    # Find the line containing the field name
    lines = section.split('\n')
    start_idx = -1
    for i, line in enumerate(lines):
        if field_name in line and (line.strip().startswith('Verbatim') or 'verbatim' in line.lower()):
            start_idx = i
            break
    
    if start_idx == -1:
        return ""
    
    # Find the colon - it might be on the same line or subsequent lines
    colon_idx = -1
    for i in range(start_idx, min(start_idx + 5, len(lines))):
        if ':' in lines[i]:
            colon_idx = i
            break
    
    if colon_idx == -1:
        return ""
    
    # Extract content from after the colon
    content_lines = []
    for i in range(colon_idx, len(lines)):
        line = lines[i]
        if i == colon_idx:
            parts = line.split(':', 1)
            if len(parts) > 1:
                content_lines.append(parts[1])
        else:
            content_lines.append(line)
        
        # Stop at next verbatim field, pool quarantine, corrigenda, or table
        next_line = lines[i+1] if i+1 < len(lines) else ""
        if (next_line.strip().startswith('Verbatim') or 
            next_line.strip().startswith('Pool quarantine') or
            next_line.strip().startswith('Corrigenda') or
            next_line.strip().startswith('|') or
            next_line.strip().startswith('##')):
            break
    
    content = '\n'.join(content_lines).strip()
    # Remove surrounding quotes
    content = content.strip(' "\'')
    # Remove trailing parenthetical explanations
    content = re.sub(r'\s*\([^)]*\)\s*$', '', content)
    # Clean up `/` separators
    content = content.replace(' / ', ' ').replace('/ ', ' ').replace(' /', ' ')
    # Remove "printed as..." and similar commentary
    content = re.sub(r'\s*\(printed[^)]*\)', '', content)
    content = re.sub(r'\s*\(no "Multiple"[^)]*\)', '', content)
    content = re.sub(r'\s*\(a qualifier[^)]*\)', '', content)
    content = re.sub(r'\s*\(the rescan[^)]*\)', '', content)
    content = re.sub(r'\s*\(two printed sentences[^)]*\)', '', content)
    content = re.sub(r'\s*\(four printed lines[^)]*\)', '', content)
    
    return clean_text(content)

def extract_card_data(md_file):
    """Extract data from a single CARD-TEXT markdown file."""
    with open(md_file, 'r', encoding='utf-8') as f:
        content = f.read()
    
    card_id = md_file.stem
    
    # Extract author from frontmatter
    author_match = re.search(r'author_llm:\s*\{name:\s*"([^"]+)"', content)
    author = author_match.group(1) if author_match else "unknown"
    
    # Split into original and rescan sections
    rescan_section = ""
    original_section = content
    has_rescan = "## Rescan per the v2 protocol" in content
    if has_rescan:
        idx = content.index("## Rescan per the v2 protocol")
        original_section = content[:idx]
        rescan_section = content[idx:]
    
    # ===== BADGES =====
    badges = {}
    
    # Parse from rescan occupancy table (most accurate)
    badge_patterns = [
        (r'\|\s*green chip.*?\|\s*DIGIT\s+(\d+)', 'diplomacy'),
        (r'\|\s*blue chip.*?\|\s*DIGIT\s+(\d+)', 'intrigue'),
        (r'\|\s*purple chip.*?\|\s*DIGIT\s+(\d+)', 'psi'),
        (r'\|\s*orange chip.*?\|\s*DIGIT\s+(\d+)', 'leadership'),
        (r'\|\s*cost orb.*?\|\s*DIGIT\s+(\d+)', 'cost'),
    ]
    
    search_text = rescan_section if has_rescan else original_section
    for pattern, stat in badge_patterns:
        match = re.search(pattern, search_text, re.IGNORECASE)
        if match:
            badges[stat] = int(match.group(1))
    
    # ===== RULES TEXT & FLAVOUR TEXT =====
    rules_text = ""
    flavor_text = ""
    
    if has_rescan:
        # USE RESCAN DATA ONLY - it's the corrected, verified version
        rules_text = extract_verbatim_field(rescan_section, "Verbatim rules text")
        
        # Qualifier line (for cards like Ashan where qualifier IS the rules)
        qualifier_text = extract_verbatim_field(rescan_section, "Verbatim printed qualifier line")
        if not rules_text and qualifier_text:
            rules_text = qualifier_text
        
        flavor_text = extract_verbatim_field(rescan_section, "Verbatim flavour text")
        
    else:
        # No rescan - fall back to original transcription
        rules_match = re.search(r'Rules text:\n(.*?)(?:\n\n|\n##|\nFlavour text:)', original_section, re.DOTALL)
        if rules_match:
            rules_text = rules_match.group(1).strip()
        
        flavor_match = re.search(r'Flavour text:\n(.*?)(?:\n\n|\n##)', original_section, re.DOTALL)
        if flavor_match:
            flavor_text = flavor_match.group(1).strip()
            if flavor_text.lower() in ("none.", "none"):
                flavor_text = ""
    
    # ===== TRAITS =====
    traits = ""
    traits_match = re.search(r'Printed traits:\s*([^\n]+)', original_section)
    if traits_match:
        traits = traits_match.group(1).strip()
    
    # ===== PRINTED NUMBERS =====
    printed_numbers = ""
    printed_nums_match = re.search(r'Printed numbers:\s*([^\n]+)', original_section)
    if printed_nums_match:
        printed_numbers = printed_nums_match.group(1).strip()
    
    # ===== VERDICT =====
    verdict = ""
    verdict_match = re.search(r'## Verdict\n\n(.*?)(?:\n\n##|\n\n```)', original_section, re.DOTALL)
    if verdict_match:
        verdict = verdict_match.group(1).strip()
    
    # Clean all text fields
    rules_text = clean_text(rules_text)
    flavor_text = clean_text(flavor_text)
    traits = clean_text(traits)
    printed_numbers = clean_text(printed_numbers)
    verdict = clean_text(verdict)
    
    return {
        "cardId": card_id,
        "author": author,
        "badges": badges,
        "rulesText": rules_text,
        "flavorText": flavor_text,
        "traits": traits,
        "printedNumbers": printed_numbers,
        "verdict": verdict
    }

def main():
    all_data = {}
    
    for md_file in sorted(CARDTEXT_DIR.glob("char_*.md")):
        try:
            data = extract_card_data(md_file)
            all_data[data["cardId"]] = data
        except Exception as e:
            print(f"Error processing {md_file}: {e}")
            import traceback
            traceback.print_exc()
    
    with open(OUTPUT_FILE, 'w', encoding='utf-8') as f:
        json.dump(all_data, f, indent=2, ensure_ascii=False)
    
    print(f"Extracted {len(all_data)} cards to {OUTPUT_FILE}")
    
    with_badges = sum(1 for d in all_data.values() if d['badges'])
    with_rules = sum(1 for d in all_data.values() if d['rulesText'])
    with_flavor = sum(1 for d in all_data.values() if d['flavorText'])
    print(f"Cards with badges: {with_badges}")
    print(f"Cards with rules text: {with_rules}")
    print(f"Cards with flavor text: {with_flavor}")
    
    # Verify a few key cards
    for cid in ['char_ashan', 'char_bester', 'char_adira_tyree', 'char_gkar', 'char_delenn', 'char_londo_mollari', 'char_jeffrey_sinclair', 'char_carn_mollari', 'char_catherine_sakai']:
        if cid in all_data:
            d = all_data[cid]
            print(f"\n{cid}:")
            print(f"  Badges: {d['badges']}")
            print(f"  Rules: {d['rulesText'][:200]}...")
            print(f"  Flavor: {d['flavorText'][:200]}...")
            print(f"  Traits: {d['traits'][:100]}...")

if __name__ == "__main__":
    main()