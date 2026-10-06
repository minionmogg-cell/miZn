#!/usr/bin/env python3
"""Inspect and convert OptiFine CIT resource packs into private NeoForge input.

The converter is deliberately two phase: `--report` never changes the mod, while
`--apply` writes one namespaced resource directory per archive. Door/trapdoor
models are excluded by default because NeoForge 1.21.1 has no useful CIT item
placement equivalent for them. Textures are resolved case insensitively and
models retain their Blockbench elements, parent and texture references.
"""
from __future__ import annotations
import argparse, json, re, shutil, zipfile
from collections import Counter
from pathlib import Path
from resize_textures import resize_png

ROOT = Path(__file__).resolve().parents[1]
OUT = ROOT / "build" / "converted_packs"
SKIP_RE = re.compile(r"(?:^|[_ .-])(door|trapdoor)(?:[_ .-]|$)", re.I)
SEAT_RE = re.compile(r"(?:chair|seat|sofa|stool|bench|sitting)", re.I)
PACKS = {
    "ghoulcraft_furniture": "[Furniture] Ghoulcraft 10-20-20.zip",
    "ghoulcraft_garden": "[Garden] Ghoulcraft 10-20-20.zip",
    "garden_breeze": "GARDEN BREEZE 1.1.zip",
    "hananacraft": "hananacraft-v1-3-4.zip",
}

def safe_id(value: str) -> str:
    value = re.sub(r"[^a-zA-Z0-9_]+", "_", value).strip("_").lower()
    return value[:80] or "unnamed"

def is_model(name: str) -> bool:
    return name.lower().endswith(".json") and "/optifine/cit/" in name.lower()

def read_json(z: zipfile.ZipFile, name: str):
    try: return json.loads(z.read(name))
    except (ValueError, KeyError, UnicodeDecodeError): return None

def texture_candidates(z: zipfile.ZipFile, ref: str):
    ref = ref.removeprefix("minecraft:").removeprefix("block/").removeprefix("item/")
    ref = ref.removesuffix(".png")
    names = [n for n in z.namelist() if n.lower().endswith(".png")]
    wanted = {ref.lower(), ("assets/minecraft/textures/" + ref + ".png").lower()}
    return [n for n in names if n.lower() in wanted or Path(n).stem.lower() == Path(ref).name.lower()]

def properties_for(z: zipfile.ZipFile, model_name: str) -> str:
    stem = Path(model_name).stem
    candidates = [n for n in z.namelist() if n.lower().endswith('.properties') and Path(n).stem.lower() == stem.lower()]
    return z.read(candidates[0]).decode('utf8', 'ignore') if candidates else ''

def inspect(pack_id: str, archive: Path, apply: bool):
    with zipfile.ZipFile(archive) as z:
        models = [(n, read_json(z, n)) for n in z.namelist() if is_model(n)]
        models = [(n, m) for n, m in models if isinstance(m, dict)]
        skipped = [n for n, _ in models if SKIP_RE.search(Path(n).stem) or
                   re.search(r'(?:matchItems|items)=[^\n\r]*(?:door|trapdoor)', properties_for(z, n), re.I)]
        usable = [(n, m) for n, m in models if n not in skipped]
        texture_refs = Counter()
        for _, model in usable:
            for ref in model.get("textures", {}).values():
                if isinstance(ref, str) and not ref.startswith("#"): texture_refs[ref] += 1
        missing = [ref for ref in texture_refs if not texture_candidates(z, ref)]
        result = {"archive": archive.name, "models": len(models), "usable": len(usable),
                  "skipped_doors_trapdoors": len(skipped), "missing_texture_refs": len(missing),
                  "missing_examples": missing[:20],
                  "entity_candidates": [Path(n).stem for n, _ in usable if SEAT_RE.search(Path(n).stem)]}
        if apply:
            target = OUT / pack_id
            if target.exists(): shutil.rmtree(target)
            (target / "models").mkdir(parents=True)
            (target / "textures").mkdir(parents=True)
            manifest = []
            for source, model in usable:
                stem = safe_id(Path(source).stem)
                # Preserve every model as a block model. Registration generation
                # consumes this manifest in a later step.
                (target / "models" / f"{stem}.json").write_text(json.dumps(model, ensure_ascii=False, separators=(",", ":")))
                refs = [r for r in model.get("textures", {}).values() if isinstance(r, str) and not r.startswith("#")]
                for ref in refs:
                    candidates = texture_candidates(z, ref)
                    if candidates:
                        destination = target / "textures" / (safe_id(Path(ref).name) + ".png")
                        destination.write_bytes(z.read(candidates[0]))
                        resize_png(destination)
                manifest.append({"id": stem, "source": source, "model": f"models/{stem}.json", "textures": refs})
            (target / "manifest.json").write_text(json.dumps({"pack": pack_id, "blocks": manifest}, ensure_ascii=False, indent=2) + "\n")
        return result

def main():
    parser = argparse.ArgumentParser()
    parser.add_argument("--report", action="store_true", help="inspect archives without converting (default)")
    parser.add_argument("--apply", action="store_true", help="write build/converted_packs")
    args = parser.parse_args()
    reports = []
    for pack_id, filename in PACKS.items():
        archive = ROOT / filename
        if archive.is_file(): reports.append(inspect(pack_id, archive, args.apply))
    report = ROOT / "converted_packs_report.json"
    report.write_text(json.dumps(reports, ensure_ascii=False, indent=2) + "\n")
    for row in reports:
        print(f"{row['archive']}: {row['usable']} models, skipped {row['skipped_doors_trapdoors']}, missing textures {row['missing_texture_refs']}")
    print(f"Report: {report}")
    if args.apply: print(f"Converted resources: {OUT}")

if __name__ == "__main__": main()
