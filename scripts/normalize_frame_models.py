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
    visible = data.get("textures", {}).get("0")
    if visible and data.get("textures", {}).get("particle") != visible:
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
if changed:
    print("normalized tablecloth particles:", ", ".join(changed))
else:
    print("normalized tablecloth particles: 0 changes")
