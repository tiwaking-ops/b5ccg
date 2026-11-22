import json

with open(r'C:\temp\projects\b5ccg\verified-character-stats-tiwa.json', 'r') as f:
    verified = json.load(f)
with open(r'C:\temp\projects\b5ccg\scan-data.json', 'r') as f:
    scan = json.load(f)

# Merge scan costs into verified
updated = 0
for cid, v in verified.get('verified', {}).items():
    s = scan.get(cid, {})
    badges = s.get('badges', {})
    if 'cost' in badges:
        if 'stats' not in v:
            v['stats'] = {}
        if 'cost' not in v['stats']:
            v['stats']['cost'] = badges['cost']
            updated += 1
            print(f'Added cost {badges["cost"]} to {cid} ({v.get("title", "")})')

# Also update the 'stats' section if it exists
if 'stats' in verified:
    for cid, stats in verified['stats'].items():
        s = scan.get(cid, {})
        badges = s.get('badges', {})
        if 'cost' in badges and 'cost' not in stats:
            stats['cost'] = badges['cost']

with open(r'C:\temp\projects\b5ccg\verified-character-stats-tiwa.json', 'w') as f:
    json.dump(verified, f, indent=2)

print(f'\nUpdated {updated} cards with scan cost data')
print('Saved to verified-character-stats-tiwa.json')