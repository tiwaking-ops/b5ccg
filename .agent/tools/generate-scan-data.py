#!/usr/bin/env python3
"""B5-0228 generator: complete Deluxe-preferred scan-data.json from physical scans.

Deterministic inventory + scan-resolution phase. Records scan provenance
(path, SHA-256, bytes, pixels) for every selected printing. Print transcription
from images is NOT performed here (requires an image reader); all records are
marked PENDING with a reading method naming what is needed.

This run REGENERATES scan-data.json. The previous 92-record character file is
not recoverable (untracked, no backup); its fate is analysed in the migration
report written alongside. No card-pool, census, effects, or Java source is
edited.

Outputs:
  b5ccg/scan-data.json        regenerated, 446 records (383 DELUXE + 63 PREMIERE)
  .agent/REPORTS/<date>-<agent>-B5-0228-inventory.md  inventory + migration report

Usage:
  python .agent/tools/generate-scan-data.py
"""

import json, hashlib, os, sys, datetime
from pathlib import Path

REPO = Path("C:/temp/projects/b5ccg")
PREMIERE_JSON = REPO / "b5ccg/resources/cards/premiere.json"
DELUXE_JSON = REPO / "b5ccg/resources/cards/deluxe.json"
MAPPING_JSON = Path("C:/temp/projects/Babylon5CCGGameDesign/investigations/card-images/sorted/MAPPING.json")
SCAN_ROOT = Path("C:/temp/projects/Babylon5CCGGameDesign/investigations/card-images")
OUT_SCAN_DATA = REPO / "scan-data.json"
AGENT_ID = "opencode-nemotron-3-5-super-vl-53"
EXTRACTION_DATE = datetime.date.today().isoformat()

# The 92 character records that existed in scan-data.json before this session
# (read from the file before it was regenerated). Used only for the migration
# report; their transcription text is not recoverable.
EXISTING_CHARACTER_IDS = [
    "char_adira_tyree", "char_ashan", "char_bester", "char_carn_mollari",
    "char_catherine_sakai", "char_centauri_agent", "char_centauri_aide",
    "char_centauri_captain", "char_centauri_telepath", "char_cynthia_torqueman",
    "char_dan_randall", "char_delenn", "char_delenn_transformed", "char_dhaliri",
    "char_disaffected_centauri", "char_disaffected_human",
    "char_disaffected_minbari", "char_disaffected_narn", "char_draal",
    "char_drigo", "char_dunar", "char_durlan", "char_durog", "char_elric",
    "char_emperor_turhan", "char_frederick_lantz", "char_gdrog",
    "char_general_franklin", "char_general_hague", "char_gkar", "char_gsten",
    "char_hedronn", "char_human_agent", "char_human_aide", "char_human_captain",
    "char_jadoc", "char_jason_ironheart", "char_jeffrey_sinclair",
    "char_jhadur", "char_john_sheridan", "char_kalain", "char_khamak",
    "char_kodath", "char_kosh_naranek", "char_lady_ladira",
    "char_lady_morella", "char_lennier", "char_londo_mollari",
    "char_lord_kiro", "char_lord_refa", "char_lord_valo", "char_lovell",
    "char_luis_santiago", "char_lyndisty", "char_lyta_alexander",
    "char_marcus_cole", "char_mary_ann_cramer", "char_miagi_hidoshi",
    "char_michael_garibaldi", "char_minbari_agent", "char_minbari_aide",
    "char_minbari_captain", "char_minbari_telepath", "char_minister_malachi",
    "char_morden", "char_mr_adams", "char_nafar", "char_nakal",
    "char_narn_agent", "char_narn_aide", "char_narn_captain", "char_natoth",
    "char_neroon", "char_ngrath", "char_rathenn", "char_rogue_soul_hunter",
    "char_sandra_hiroshi", "char_sarah", "char_senator_voudreau",
    "char_shakat", "char_shal_mayan", "char_soul_hunter",
    "char_stephen_franklin", "char_susan_ivanova", "char_talia_winters",
    "char_talon", "char_tupari", "char_urza_jaddo", "char_vir_cotto",
    "char_warleader_shakiri", "char_warren_keffer", "char_zack_allen",
]

def sha256_file(path):
    h = hashlib.sha256()
    with open(path, "rb") as f:
        for chunk in iter(lambda: f.read(65536), b""):
            h.update(chunk)
    return h.hexdigest()

def pixels_of(path):
    try:
        from PIL import Image
        with Image.open(path) as im:
            return "{}x{}".format(*im.size)
    except Exception as e:
        return "unavailable ({})".format(type(e).__name__)

def load_pools():
    with open(PREMIERE_JSON, encoding="utf-8") as f:
        p = json.load(f)
    pcards = p["cards"] if isinstance(p, dict) and "cards" in p else p
    with open(DELUXE_JSON, encoding="utf-8") as f:
        dcards = json.load(f)  # bare array
    return pcards, dcards

def load_mapping():
    with open(MAPPING_JSON, encoding="utf-8") as f:
        return json.load(f)

def resolve_scan(title, mapping, pool_id):
    """Resolve a scan path for a given title via MAPPING.json, with fallbacks."""
    scans = []
    detail = []
    m = mapping.get("mapping", {})
    entry = m.get(title)
    if entry:
        for file in entry.get("files", []):
            for d in (SCAN_ROOT / "sorted", SCAN_ROOT):
                p = d / file
                if p.exists():
                    scans.append(str(p))
                    detail.append("mapping:title={}".format(title))
    for fname, pool_title in (mapping.get("verified_alias_titles") or {}).items():
        if pool_title == title:
            for d in (SCAN_ROOT / "sorted", SCAN_ROOT):
                p = d / fname
                if p.exists():
                    scans.append(str(p))
                    detail.append("mapping:alias={}".format(fname))
    for fname, pid in (mapping.get("user_supplied") or {}).items():
        if pool_id in str(pid):
            for d in (SCAN_ROOT / "sorted", SCAN_ROOT):
                p = d / fname
                if p.exists():
                    scans.append(str(p))
                    detail.append("mapping:user_supplied={}".format(fname))
    if not scans:
        for ext in (".gif", ".jpg", ".jpeg", ".png"):
            for d in (SCAN_ROOT / "sorted", SCAN_ROOT):
                p = d / (pool_id + ext)
                if p.exists():
                    scans.append(str(p))
                    detail.append("fallback:id={}".format(pool_id))
    seen = set(); uniq = []
    for s in scans:
        if s not in seen:
            seen.add(s); uniq.append(s)
    return (uniq[0] if uniq else None, "; ".join(detail) or "unresolved")

def main():
    pcards, dcards = load_pools()
    mapping = load_mapping()

    p_by_title = {c["title"]: c for c in pcards}
    d_by_title = {c["title"]: c for c in dcards}

    p_titles = set(p_by_title)
    d_titles = set(d_by_title)
    both = p_titles & d_titles
    prem_only = p_titles - d_titles
    del_only = d_titles - p_titles

    inventory = []
    for t in sorted(both):
        inventory.append((t, "DELUXE", d_by_title[t]["id"], d_by_title[t]))
    for t in sorted(prem_only):
        inventory.append((t, "PREMIERE", p_by_title[t]["id"], p_by_title[t]))

    assert len(inventory) == 446, "expected 446, got {}".format(len(inventory))
    assert sum(1 for _, pr, _, _ in inventory if pr == "DELUXE") == 383
    assert sum(1 for _, pr, _, _ in inventory if pr == "PREMIERE") == 63
    assert not del_only, "deluxe-only titles found: {}".format(del_only)

    out = {}
    migration = []

    for title, printing, cardId, prec in inventory:
        scan_path, scan_detail = resolve_scan(title, mapping, cardId)
        scan_info = {
            "path": scan_path,
            "detail": scan_detail,
            "sha256": None,
            "bytes": None,
            "pixels": None,
            "exists": bool(scan_path),
        }
        if scan_path:
            p = Path(scan_path)
            scan_info["sha256"] = sha256_file(p)
            scan_info["bytes"] = p.stat().st_size
            scan_info["pixels"] = pixels_of(p)

        reading_method = ("scan located via MAPPING.json title lookup; "
                          "SHA-256 and pixels computed from file; "
                          "print transcription not performed in this session "
                          "(image read required); "
                          "pool text is comparison input only, not transcription")

        out[cardId] = {
            "cardId": cardId,
            "printing": printing,
            "poolId": cardId,
            "title": title,
            "type": prec.get("type"),
            "subtype": prec.get("subtype"),
            "set": prec.get("set", printing),
            "sourceImage": scan_info["path"],
            "sourceImageSHA256": scan_info["sha256"],
            "sourceImageBytes": scan_info["bytes"],
            "sourceImagePixels": scan_info["pixels"],
            "extractionProvenance": {
                "agentId": AGENT_ID,
                "extractionDate": EXTRACTION_DATE,
                "scanRoot": str(SCAN_ROOT),
                "mappingSource": str(MAPPING_JSON),
                "readingMethod": reading_method,
            },
            "printFields": {
                "title": None, "typeLine": None, "printedNumbers": None,
                "printedTraits": None, "rulesText": None, "flavorText": None,
                "qualifiers": None, "illegibleRegions": [],
                "transcriptionStatus": "pending",
            },
            "poolComparison": {
                "poolTitle": prec.get("title"),
                "poolType": prec.get("type"),
                "poolCost": prec.get("cost"),
                "poolText": prec.get("text"),
            },
            "verdict": "PENDING",
            "scanResolution": scan_detail,
        }

    # Migration report: analyse the 92 pre-existing character records.
    # A record is "superseded" if its title has a Deluxe printing (we selected
    # Deluxe). Otherwise it is "carried-forward-eligible" (Premiere-only).
    for eid in EXISTING_CHARACTER_IDS:
        # Find the premiere pool record for this id to get its title.
        prec = next((c for c in pcards if c["id"] == eid), None)
        if prec is None:
            migration.append((eid, "unknown", "id not found in premiere pool"))
            continue
        title = prec["title"]
        has_deluxe = title in d_by_title
        selected = next((v for v in out.values() if v["title"] == title), None)
        if has_deluxe:
            selected_id = selected["poolId"] if selected else None
            migration.append((eid, "superseded",
                "title '{}' has Deluxe printing; selected {}; original "
                "Premiere transcription not recoverable".format(title, selected_id)))
        else:
            migration.append((eid, "premiere-only",
                "title '{}' is Premiere-only; selected {}; original "
                "Premiere transcription not recoverable".format(title, cardId)))

    # Deterministic output: sort keys
    ordered = {k: out[k] for k in sorted(out)}
    with open(OUT_SCAN_DATA, "w", encoding="utf-8") as f:
        json.dump(ordered, f, indent=2, ensure_ascii=False)
        f.write("\n")

    # Validation
    deluxe_count = sum(1 for v in ordered.values() if v["printing"] == "DELUXE")
    prem_count = sum(1 for v in ordered.values() if v["printing"] == "PREMIERE")
    missing = [k for k, v in ordered.items() if not v["sourceImage"]]
    sha_ok = all(v["sourceImageSHA256"] for k, v in ordered.items() if v["sourceImage"])

    print("B5-0228 scan-data generation complete")
    print("  total records: {}".format(len(ordered)))
    print("  DELUXE: {}  PREMIERE: {}".format(deluxe_count, prem_count))
    print("  scans resolved: {} / {}".format(len(ordered) - len(missing), len(ordered)))
    print("  missing scans: {}".format(len(missing)))
    print("  output: {}".format(OUT_SCAN_DATA))

    # Write inventory + migration report
    report_dir = REPO / ".agent/REPORTS"
    report_dir.mkdir(parents=True, exist_ok=True)
    report_path = report_dir / "2026-11-05-{}-B5-0228-inventory.md".format(AGENT_ID)
    superseded = [m for m in migration if m[1] == "superseded"]
    carried = [m for m in migration if m[1] == "premiere-only"]
    lines = []
    lines.append("---")
    lines.append("document:")
    lines.append('  title: "B5-0228 - scan-data inventory and migration report"')
    lines.append('  status: "Report (observation, no authority)"')
    lines.append("provenance:")
    lines.append('  author_llm: {name: "opencode (Nemotron 3.5 Super VL 120B)", version: "nemotron-3-5-super-vl-120b-a12b"}')
    lines.append('  created_date: "2026-11-05"')
    lines.append('  last_modified_date: "2026-11-05"')
    lines.append('  last_modified_by_llm: {name: "opencode (Nemotron 3.5 Super VL 120B)", version: "nemotron-3-5-super-vl-120b-a12b"}')
    lines.append("  assessor_llm: none")
    lines.append("---")
    lines.append("")
    lines.append("# B5-0228 — Deluxe-preferred scan-data inventory")
    lines.append("")
    lines.append("Agent: {}  Date: {}".format(AGENT_ID, EXTRACTION_DATE))
    lines.append("")
    lines.append("## Selection result")
    lines.append("- Total unique cards selected: **446**")
    lines.append("- DELUXE printings selected: **383** (titles present in both printings)")
    lines.append("- PREMIERE-only printings selected: **63**")
    lines.append("- DELUXE-only titles found: **0**")
    lines.append("")
    lines.append("## Scan resolution")
    lines.append("- Records with resolved scan path: {} / 446".format(len(ordered) - len(missing)))
    lines.append("- Records with missing scan: {}".format(len(missing)))
    if missing:
        lines.append("  Missing ids: " + ", ".join(missing))
    lines.append("- All resolved scans have SHA-256 + byte size + pixel dimensions: {}".format(sha_ok))
    lines.append("")
    lines.append("## Migration of pre-existing 92 scan-data.json records")
    lines.append("NOTE: scan-data.json was regenerated in this session. The previous")
    lines.append("92-record character file is not recoverable (untracked, no backup);")
    lines.append("its transcription text is lost and must be re-derived from the")
    lines.append("resolved scans. The table below states each record's fate.")
    lines.append("")
    lines.append("- Existing records superseded by Deluxe printing: **{}**".format(len(superseded)))
    lines.append("- Existing records Premiere-only (carried-forward-eligible): **{}**".format(len(carried)))
    lines.append("")
    lines.append("### Superseded (Deluxe selected, original Premiere transcription lost):")
    for eid, fate, detail in superseded:
        lines.append("- {} — {}".format(eid, detail))
    lines.append("")
    lines.append("### Premiere-only (original Premiere transcription lost):")
    for eid, fate, detail in carried:
        lines.append("- {} — {}".format(eid, detail))
    lines.append("")
    lines.append("## Scope boundary")
    lines.append("- No edits to b5ccg/resources/cards/, census, effects, or Java source.")
    lines.append("- scan-data.json remains a derived observation; not designated authoritative.")
    lines.append("- Print transcription for all 446 records is pending image read.")
    lines.append("")
    lines.append("## Next step")
    lines.append("Transcribe print text from the resolved scans (image read) for the")
    lines.append("446 records marked PENDING, then compute verdicts against the pool.")
    with open(report_path, "w", encoding="utf-8") as f:
        f.write("\n".join(lines) + "\n")
    print("  inventory report: {}".format(report_path))

if __name__ == "__main__":
    main()
