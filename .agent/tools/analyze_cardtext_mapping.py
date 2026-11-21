import json, os, re

d = json.load(open('C:\\temp\\projects\\b5ccg\\scan-data.json', encoding='utf-8'))
card_dir = 'C:\\temp\\projects\\b5ccg\\.agent\\CARD-TEXT'

# Index .md files by source_image path
md_by_source = {}
md_files_list = []
for f in sorted(os.listdir(card_dir)):
    if not f.endswith('.md') or f in ('README.md', 'B5-0173-CONTINUOUS-WORK.md'):
        continue
    path = os.path.join(card_dir, f)
    content = open(path, encoding='utf-8').read()
    m = re.search(r'source_image:\s*"([^"]+)"', content)
    if m:
        md_by_source[m.group(1)] = f
        md_files_list.append(f)

print('Total .md card files indexed:', len(md_by_source))
print()

# Match scan-data records to .md files by sourceImage
matched = 0
unmatched = []
for card_id, rec in d.items():
    src = rec.get('sourceImage', '')
    if src in md_by_source:
        matched += 1
    else:
        unmatched.append(card_id)

print('Matched:', matched, 'of', len(d))
print('Unmatched:', len(unmatched))
if unmatched:
    print('First 20 unmatched:')
    for u in unmatched[:20]:
        print('  ', u, '->', d[u].get('sourceImage'))
