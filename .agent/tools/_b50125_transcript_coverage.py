import json, os, re

root = os.getcwd()
cards_dir = os.path.normpath(os.path.join(root, "b5ccg/resources/cards"))
ct_dir = os.path.normpath(os.path.join(root, ".agent/CARD-TEXT"))

transcripts = {}
if os.path.isdir(ct_dir):
    for fn in os.listdir(ct_dir):
        if fn.startswith("conf_") and fn.endswith(".md"):
            bare = fn[:-3]            # conf_<id>
            transcripts[bare] = os.path.join(ct_dir, fn)

def card_iter(name):
    with open(os.path.join(cards_dir, name), "r", encoding="utf-8") as f:
        data = json.load(f)
    cards = data if isinstance(data, list) else list(data.values())
    for c in cards:
        yield c

conflicts = []
for name in ["premiere.json", "deluxe.json"]:
    for c in card_iter(name):
        if str(c.get("type", "")) == "CONFLICT":
            conflicts.append((name, c))

print(f"Total CONFLICT records across pool: {len(conflicts)}")
with_tr = 0
no_tr = []
for name, c in conflicts:
    cid = c.get("id", "")
    bare = cid.replace("de_", "", 1) if cid.startswith("de_") else cid
    if bare in transcripts:
        with_tr += 1
    else:
        no_tr.append((name, c.get("title","?"), cid))
print(f"CONFLICT records WITH a conf_<id>.md transcript: {with_tr}")
print(f"CONFLICT records WITHOUT transcript: {len(no_tr)}")
for name, title, cid in no_tr[:25]:
    print(f"   no-transcript: {name:11} {cid:36} {title}")
# deluxe-only transcript check
de_tr = [fn for fn in os.listdir(ct_dir) if fn.startswith("de_conf_")]
print(f"\nDeluxe-only (de_conf_*) transcripts present: {len(de_tr)}  (sample {sorted(de_tr)[:6]})")
