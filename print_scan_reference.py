import json

with open(r'C:\temp\projects\b5ccg\scan-data.json', 'r') as f:
    scan = json.load(f)

# The 17 cards with badge data
cards_with_badges = ['char_adira_tyree', 'char_ashan', 'char_bester', 'char_carn_mollari', 'char_catherine_sakai', 
           'char_centauri_agent', 'char_centauri_aide', 'char_centauri_captain', 'char_centauri_telepath', 
           'char_cynthia_torqueman', 'char_gsten', 'char_hedronn', 'char_human_agent', 'char_human_aide', 
           'char_human_captain', 'char_jadoc', 'char_jason_ironheart']

print("=== SCAN DATA FOR 17 RESCANNED CARDS (copy/paste this) ===\n")
for cid in cards_with_badges:
    s = scan.get(cid, {})
    badges = s.get('badges', {})
    rules = s.get('rulesText', '')
    flavor = s.get('flavorText', '')
    traits = s.get('traits', '')
    print(f'{cid} ({s.get("author", "unknown")}):')
    print(f'  BADGES: {badges}')
    if rules:
        print(f'  RULES: {rules[:200]}...')
    if flavor:
        print(f'  FLAVOR: {flavor[:200]}...')
    if traits:
        print(f'  TRAITS: {traits[:100]}...')
    print()