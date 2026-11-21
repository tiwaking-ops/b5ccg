with open(r'C:\temp\projects\b5ccg\verify-images\image-map.json', 'r', encoding='utf-8') as f:
    content = f.read()

# Fix the missing comma on kodath line
content = content.replace('  "kodath": "kodath.jpg"\n', '  "kodath": "kodath.jpg",\n')

with open(r'C:\temp\projects\b5ccg\verify-images\image-map.json', 'w', encoding='utf-8') as f:
    f.write(content)

# Verify
import json
with open(r'C:\temp\projects\b5ccg\verify-images\image-map.json', 'r', encoding='utf-8') as f:
    data = json.load(f)
print('Fixed! Total mappings:', len(data))
non_null = sum(1 for v in data.values() if v)
print('Non-null:', non_null)
null = [k for k,v in data.items() if not v]
print('Null:', len(null), null[:10])