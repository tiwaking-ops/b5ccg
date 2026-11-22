import re, json

with open(r'C:\temp\projects\b5ccg\scan-attempt-inventory-report.md', 'r', encoding='utf-8') as f:
    content = f.read()

idx = content.find('### Character-record index: 92 top-level files')
table_start = content.find('| Source and card |', idx)

lines = content[table_start:].split('\n')

scan_data = {}
header_found = False
data_rows_parsed = 0

for line in lines:
    line = line.strip()
    if not line.startswith('|'):
        if data_rows_parsed > 0:
            break
        continue
    
    if line.startswith('| Source and card'):
        header_found = True
        continue
    if line.startswith('|---'):
        continue
    if not header_found:
        continue
    
    if data_rows_parsed >= 92:
        break
    
    parts = [p.strip() for p in line.split('|')[1:-1]]
    if len(parts) < 8:
        continue
    
    source_card = parts[0]
    card_id_match = re.search(r'char_[a-z_]+', source_card)
    if not card_id_match:
        continue
    card_id = card_id_match.group(0)
    
    author_version = parts[1]
    date = parts[2].strip('"')
    source_image = parts[3]
    status = parts[4]
    printed_numbers = parts[5]
    verdict = parts[6]
    report_mentions = parts[7]
    
    # Parse author
    author_name = 'Unknown'
    author_version_val = 'Unknown'
    av_match = re.search(r'\{name:\s*"([^"]+)",\s*version:\s*"([^"]+)"\}', author_version)
    if not av_match:
        av_match = re.search(r"\{name:\s*'([^']+)',\s*version:\s*'([^']+)'\}", author_version)
    if not av_match:
        av_match = re.search(r'\{name:\s*([^,\}]+),\s*version:\s*([^,\}]+)\}', author_version)
    if av_match:
        author_name = av_match.group(1).strip()
        author_version_val = av_match.group(2).strip()
    
    # Parse badges from printed_numbers - handle all formats
    badges = {}
    
    # Format 1: Concise "D 4 / I 0 / psi 0 / L 3"
    concise = re.search(r'D\s*(\d+)\s*/\s*I\s*(\d+)\s*/\s*psi\s*(\d+)\s*/\s*L\s*(\d+)', printed_numbers, re.IGNORECASE)
    if concise:
        badges['diplomacy'] = int(concise.group(1))
        badges['intrigue'] = int(concise.group(2))
        badges['psi'] = int(concise.group(3))
        badges['leadership'] = int(concise.group(4))
    else:
        # Format 2: "4 (diplomacy circle), 4 (intrigue circle), 0 (psi circle), 4 (leadership circle)"
        circle_pattern = re.findall(r'(\d+)\s*\((diplomacy|intrigue|psi|leadership)\s*circle\)', printed_numbers, re.IGNORECASE)
        for val, field in circle_pattern:
            badges[field.lower()] = int(val)
        
        # Format 3: "green 4", "blue 1", "purple 0", "orange 4", "red 10"
        if not badges:
            patterns = [
                (r'green\s*["\']?\s*(\d+)', 'diplomacy'),
                (r'blue\s*["\']?\s*(\d+)', 'intrigue'),
                (r'purple\s*["\']?\s*(\d+)', 'psi'),
                (r'orange[^a-z]*\s*["\']?\s*(\d+)', 'leadership'),
                (r'red\s*["\']?\s*(\d+)', 'cost'),
            ]
            for pattern, field in patterns:
                matches = re.findall(pattern, printed_numbers, re.IGNORECASE)
                if matches:
                    badges[field] = int(matches[-1])
            
            cost_match = re.search(r'cost\s+(\d+)', printed_numbers, re.IGNORECASE)
            if cost_match and 'cost' not in badges:
                badges['cost'] = int(cost_match.group(1))
        
        # Format 4: "left-edge badges, top to bottom: green 5, blue 1, orange-brown <digit UNRESOLVED>"
        if not badges:
            # Use simpler patterns without angle brackets
            green_match = re.search(r'green\s+(\d+)', printed_numbers, re.IGNORECASE)
            blue_match = re.search(r'blue\s+(\d+)', printed_numbers, re.IGNORECASE)
            orange_match = re.search(r'orange[^a-z]*\s+(\d+)', printed_numbers, re.IGNORECASE)
            if green_match:
                badges['diplomacy'] = int(green_match.group(1))
            if blue_match:
                badges['intrigue'] = int(blue_match.group(1))
            if orange_match:
                badges['leadership'] = int(orange_match.group(1))
            
            # Also check for explicit cost mention
            cost_match = re.search(r'cost:.*?(\d+)', printed_numbers, re.IGNORECASE)
            if cost_match:
                badges['cost'] = int(cost_match.group(1))
            cost_match2 = re.search(r'cost orb.*?(\d+)', printed_numbers, re.IGNORECASE)
            if cost_match2 and 'cost' not in badges:
                badges['cost'] = int(cost_match2.group(1))
        
        # Format 5: "Left-stat chips read as diplomacy 4 (green) and intrigue 3 (red)"
        if not badges:
            chip_pattern = re.findall(r'(diplomacy|intrigue|psi|leadership)\s+(\d+)\s*\((?:green|blue|purple|orange|red)\)', printed_numbers, re.IGNORECASE)
            for field, val in chip_pattern:
                badges[field.lower()] = int(val)
            
            # Check for "no X chip visibly printed"
            for field in ['psi', 'leadership', 'intrigue', 'diplomacy']:
                if re.search(r'no\s+' + field + r'\s+chip\s+visibly\s+printed', printed_numbers, re.IGNORECASE):
                    badges[field] = 0
        
        # Format 6: "5 (in bottom-right corner circle)" - single badge, could be cost
        if not badges:
            single_badge = re.search(r'(\d+)\s*\(in bottom-right corner circle\)', printed_numbers, re.IGNORECASE)
            if single_badge:
                badges['cost'] = int(single_badge.group(1))
        
        # Format 7: comma-separated "5, 12, 12" - Bester case
        if not badges:
            comma_nums = re.match(r'^\s*(\d+)\s*,\s*(\d+)\s*,\s*(\d+)', printed_numbers)
            if comma_nums:
                # For Bester: the verdict says "Rated a P12" for Psi, cost 12
                # The three numbers are likely: Diplomacy, Psi, Leadership (or Cost)
                # We can't know for sure without more context, but we'll store them
                badges['_comma_raw'] = [int(comma_nums.group(1)), int(comma_nums.group(2)), int(comma_nums.group(3))]
    
    # Extract rules text, flavor text, traits from BOTH printed_numbers and verdict
    # The printed_numbers column (parts[5]) often contains the full card text
    rules_text = ''
    flavor_text = ''
    traits = ''
    
    # Try printed_numbers first (often has the full card text)
    for source_text in [printed_numbers, verdict]:
        if not rules_text:
            rules_match = re.search(r'Rules text:\s*([^\.]+(?:\.[^\.]+)*?)(?:\s*Flavour text:|\s*Printed traits:|\s*$)', source_text)
            if rules_match:
                rules_text = rules_match.group(1).strip()
        
        if not flavor_text:
            flavor_match = re.search(r'Flavour text:\s*([^\.]+(?:\.[^\.]+)*?)(?:\s*Printed traits:|\s*$)', source_text)
            if flavor_match:
                flavor_text = flavor_match.group(1).strip()
        
        if not traits:
            traits_match = re.search(r'Printed traits:\s*([^\.]+(?:\.[^\.]+)*?)(?:\s*Rules text:|\s*$)', source_text)
            if traits_match:
                traits = traits_match.group(1).strip()
        
        # If we found all three, stop
        if rules_text and flavor_text and traits:
            break
    
    scan_data[card_id] = {
        'cardId': card_id,
        'author': author_name,
        'authorVersion': author_version_val,
        'date': date,
        'sourceImage': source_image,
        'status': status,
        'printedNumbers': printed_numbers,
        'verdict': verdict,
        'reportMentions': report_mentions,
        'badges': badges,
        'rulesText': rules_text,
        'flavorText': flavor_text,
        'traits': traits,
    }
    
    data_rows_parsed += 1

print(f'Parsed {data_rows_parsed} cards')

# Check key cards
for cid in ['char_jeffrey_sinclair', 'char_gkar', 'char_delenn', 'char_londo_mollari', 'char_bester', 'char_adira_tyree']:
    if cid in scan_data:
        d = scan_data[cid]
        print(f'{cid}:')
        print(f'  Author: {d["author"]} ({d["authorVersion"]})')
        print(f'  Badges: {d["badges"]}')
        print(f'  Rules: {d["rulesText"][:100]}...')
        print(f'  Flavor: {d["flavorText"][:100]}...')
        print(f'  Traits: {d["traits"]}')
        print()

# Save
with open(r'C:\temp\projects\b5ccg\scan-data.json', 'w', encoding='utf-8') as f:
    json.dump(scan_data, f, indent=2, ensure_ascii=False)
print('Saved to scan-data.json')