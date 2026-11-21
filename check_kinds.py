import json
data = json.load(open('C:/temp/projects/b5ccg/b5ccg/resources/effects/effects-enhancements-v1.json', encoding='utf-8'))
print(f'Total entries: {len(data["entries"])}')
kinds = {}
for e in data["entries"]:
    k = e["kind"]
    kinds[k] = kinds.get(k, 0) + 1
print('Kinds:', kinds)

# Also check for LOCATION scope and ROUND_START window
scopes = {}
windows = {}
for e in data["entries"]:
    s = e["target"]["scope"]
    scopes[s] = scopes.get(s, 0) + 1
    w = e["window"]
    windows[w] = windows.get(w, 0) + 1
print('Scopes:', scopes)
print('Windows:', windows)