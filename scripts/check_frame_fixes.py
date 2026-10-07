#!/usr/bin/env python3
"""Checks for the 1.1.1 frame repairs and an unchanged asset digest."""
import hashlib, json
from pathlib import Path
ROOT = Path(__file__).resolve().parents[1]
ASSETS = ROOT / "src/main/resources/assets/mizunocraft"
EXCLUDE = {"hananacraft_glass_3_display.json", "hananacraft_glass_3_display_y45.json",
           "hananacraft_orange_wool_2_tablecloth.json", "hananacraft_orange_wool_2_tablecloth_y45.json",
           "ContentFrameEvents.java", "ContentFrameBlock.java", "MizunoTags.java", "ShapeBucket213.java", "shapes.json"}
DIGEST = ROOT / "frame_unaffected_digest.txt"

def digest():
    h = hashlib.sha256()
    for base in (ASSETS / "models", ASSETS / "blockstates", ROOT / "src/main/java/com/personal/mizunocraft"):
        for p in sorted(base.rglob("*")):
            if (not p.is_file() or p.suffix not in {".json", ".java"}
                    or p.name in EXCLUDE or p.name.endswith("_y45.json")):
                continue
            rel = p.relative_to(ROOT).as_posix().encode()
            h.update(rel + b"\0" + hashlib.sha256(p.read_bytes()).digest())
    return h.hexdigest()

def main():
    errors = []
    orange = json.loads((ASSETS / "models/block/hananacraft_orange_wool_2_tablecloth.json").read_text())
    if orange.get("textures", {}).get("particle") != "minecraft:block/orange_wool":
        errors.append("orange wool 2 particle is not orange_wool")
    glass = json.loads((ASSETS / "models/block/hananacraft_glass_3_display.json").read_text())
    if any(v > 16.01 for e in glass.get("elements", []) for v in e.get("from", []) + e.get("to", [])):
        errors.append("glass_3 display has geometry outside the half-block")
    cloth_count = 0
    for p in sorted((ASSETS / "models/block").glob("*_tablecloth.json")):
        data = json.loads(p.read_text())
        cloth_count += 1
        if not any(max(e.get("from", [0, 0])[1], e.get("to", [0, 0])[1]) >= 15.9 for e in data.get("elements", [])):
            errors.append(f"{p.name}: no top surface at block level")
    tag = ROOT / "src/main/resources/data/mizunocraft/tags/item/display_content.json"
    if not tag.exists(): errors.append("display content tag missing")
    if DIGEST.exists() and DIGEST.read_text().strip() != digest(): errors.append("unaffected SHA-256 changed")
    if errors: raise SystemExit("\n".join(errors))
    print(f"frame check: {cloth_count} tablecloth models, orange particle, glass_3 bounds and display tag pass")
if __name__ == "__main__": main()
