import json

with open(r'C:\temp\projects\b5ccg\verified-character-stats-tiwa.json', 'r') as f:
    verified = json.load(f)

# Stats to update (from user)
updates = {
    'char_adira_tyree': {'intrigue': 3, 'cost': 5},
    'char_ashan': {'diplomacy': 1, 'intrigue': 1, 'cost': 4},
    'char_bester': {'intrigue': 5, 'psi': 12, 'cost': 12},
    'char_carn_mollari': {'diplomacy': 1, 'intrigue': 1, 'cost': 4},
    'char_catherine_sakai': {'diplomacy': 1, 'cost': 5},
    'char_centauri_agent': {'intrigue': 3, 'cost': 4},
    'char_centauri_aide': {'diplomacy': 2, 'cost': 3},
    'char_centauri_captain': {'leadership': 2, 'cost': 3},
    'char_centauri_telepath': {'intrigue': 1, 'psi': 5, 'cost': 7},
    'char_cynthia_torqueman': {'diplomacy': 1, 'cost': 5},
    'char_gsten': {'diplomacy': 8, 'leadership': 5, 'cost': 12},
    'char_hedronn': {'diplomacy': 6, 'intrigue': 3, 'cost': 9},
    'char_human_agent': {'intrigue': 2, 'cost': 3},
    'char_human_aide': {'diplomacy': 3, 'cost': 4},
    'char_human_captain': {'leadership': 2, 'cost': 3},
    'char_jadoc': {'diplomacy': 2, 'leadership': 4, 'cost': 6},
    'char_jason_ironheart': {'psi': 10, 'cost': 10},
}

updated = 0
for cid, stats in updates.items():
    if cid in verified.get('verified', {}):
        if 'stats' not in verified['verified'][cid]:
            verified['verified'][cid]['stats'] = {}
        verified['verified'][cid]['stats'].update(stats)
        verified['verified'][cid]['verified'] = True
        updated += 1

# Also update the 'stats' section
for cid, stats in updates.items():
    if cid in verified.get('stats', {}):
        verified['stats'][cid].update(stats)

with open(r'C:\temp\projects\b5ccg\verified-character-stats-tiwa.json', 'w') as f:
    json.dump(verified, f, indent=2)

print(f'Updated {updated} cards in verified-character-stats-tiwa.json')
print('Done.')