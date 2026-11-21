import json
with open(r'C:\temp\projects\b5ccg\verified-character-stats-tiwa.json', 'r') as f:
    verified = json.load(f)
with open(r'C:\temp\projects\b5ccg\scan-data.json', 'r') as f:
    scan = json.load(f)

# Cards missing cost in verified but HAVE cost in scan
missing_verified = ['char_adira_tyree', 'char_ashan', 'char_bester', 'char_carn_mollari', 'char_catherine_sakai', 
           'char_centauri_agent', 'char_centauri_aide', 'char_centauri_captain', 'char_centauri_telepath', 
           'char_cynthia_torqueman', 'char_gsten', 'char_hedronn', 'char_human_agent', 'char_human_aide', 
           'char_human_captain', 'char_jadoc', 'char_jason_ironheart']

print('Cards missing cost in verified but HAVE cost in scan:')
for cid in missing_verified:
    v = verified['verified'].get(cid, {})
    s = scan.get(cid, {})
    cost = s.get('badges', {}).get('cost', 'NO SCAN COST')
    has_cost_in_verified = 'cost' in v.get('stats', {})
    print('  {}: verified_has_cost={}, scan_cost={}'.format(cid, has_cost_in_verified, cost))