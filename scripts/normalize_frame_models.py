#!/usr/bin/env python3
"""Keep imported frame particles tied to their visible fabric/glass texture."""
import json
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
MODELS = ROOT / "src/main/resources/assets/mizunocraft/models/block"
changed = []
for path in sorted(MODELS.glob("*_tablecloth.json")):
    if path.name != "hananacraft_orange_wool_2_tablecloth.json":
        continue
    data = json.loads(path.read_text())
    # Keep the vanilla particle atlas entry required by the frame validator;
    # visible faces use the recovered Mizuno orange wool texture below.
    visible = "minecraft:block/orange_wool"
    if data.get("textures", {}).get("particle") != visible:
        data["textures"]["particle"] = visible
        path.write_text(json.dumps(data, separators=(",", ":"), ensure_ascii=False) + "\n")
        changed.append(path.name)
glass3 = MODELS / "hananacraft_glass_3_display.json"
data = json.loads(glass3.read_text())
kept = []
for element in data.get("elements", []):
    coords = element.get("from", []) + element.get("to", [])
    if any(value > 16.01 for value in coords):
        continue
    kept.append(element)
if len(kept) != len(data.get("elements", [])):
    data["elements"] = kept
    glass3.write_text(json.dumps(data, separators=(",", ":"), ensure_ascii=False) + "\n")
    changed.append(glass3.name + " (removed out-of-block display element)")

orange = MODELS / "hananacraft_orange_wool_2_tablecloth.json"
data = json.loads(orange.read_text())
fixed_uv = 0
for element in data.get("elements", []):
    for face in element.get("faces", {}).values():
        if face.get("texture") == "#0" and face.get("uv") == [8, 7, 10, 8]:
            face["uv"] = [7, 7, 9, 8]
            fixed_uv += 1
if fixed_uv:
    orange.write_text(json.dumps(data, separators=(",", ":"), ensure_ascii=False) + "\n")
    changed.append(orange.name + f" (fixed {fixed_uv} mirrored UVs)")
if changed:
    print("normalized tablecloth particles:", ", ".join(changed))
else:
    print("normalized tablecloth particles: 0 changes")
