import json
data = json.load(open('C:/temp/projects/b5ccg/b5ccg/resources/effects/effects-enhancements-v1.json', encoding='utf-8'))
print(f'Total entries: {len(data["entries"])}')
card_ids = [e['cardId'] for e in data['entries']]
print('Card IDs:')
for cid in card_ids:
    print(f'  {cid}')

# Check for duplicates
from collections import Counter
counts = Counter(card_ids)
print('\nDuplicate check:')
for cid, count in counts.items():
    if count > 1:
        print(f'  {cid}: {count} entries')