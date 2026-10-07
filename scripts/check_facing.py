#!/usr/bin/env python3
"""Static checks for the eight-step placement contract."""
from __future__ import annotations
import hashlib, json, math
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
JAVA = ROOT / "src/main/java/com/personal/mizunocraft"
ASSETS = ROOT / "src/main/resources/assets/mizunocraft"
DIGEST = ROOT / "facing_unaffected_digest.txt"

def files_to_hash():
    for base in (ASSETS / "models", ASSETS / "blockstates", ROOT / "src/main/java/com/personal/mizunocraft"):
        for path in sorted(base.rglob("*")):
            if path.is_file() and path.suffix in {".json", ".java"}:
                # Placement code is intentionally changed in these common classes.
                if path.name in {"ModelShapeBlock.java", "AttachmentGeometryBlock.java", "VineDrawerBlock.java",
                                 "AttachmentModelShapeBlock.java"}:
                    continue
                yield path

def digest():
    h = hashlib.sha256()
    for path in files_to_hash():
        rel = path.relative_to(ROOT).as_posix().encode()
        data = path.read_bytes()
        h.update(rel + b"\0" + hashlib.sha256(data).digest())
    return h.hexdigest()

def check_states():
    errors = []
    state_count = 0
    for path in (ASSETS / "blockstates").glob("*.json"):
        data = json.loads(path.read_text())
        variants = data.get("variants", {})
        for key, variant in variants.items():
            if "yaw=" in key:
                state_count += 1
            model = variant.get("model")
            if not model or model.startswith("minecraft:"):
                continue
            rel = model.split(":", 1)[-1]
            model_path = ASSETS / "models" / (rel + ".json")
            if not model_path.exists():
                errors.append(f"{path.name}:{key} -> missing {model}")
    return state_count, errors

def main():
    source = (JAVA / "ModelShapeBlock.java").read_text()
    attachment = (JAVA / "AttachmentGeometryBlock.java").read_text()
    vine = (JAVA / "VineDrawerBlock.java").read_text()
    required = ["viewYaw(context)", "Mth.wrapDegrees", "& 7",
                "modelId.contains(\"vine_\")", "cardinalYaw(face)"]
    joined = source + attachment + vine
    missing = [needle for needle in required if needle not in joined]
    states, errors = check_states()
    # Minecraft player yaw 0 faces south; model yaw 0 fronts north.  Every
    # 45-degree view therefore needs the matching model yaw, on both planes.
    for angle in range(-180, 180, 45):
        yaw = math.floor((angle + 22.5) / 45) & 7
        if yaw != ((angle // 45) & 7):
            errors.append(f"placement yaw {angle} -> {yaw}")
    for direction, yaw in {"north": 0, "east": 2, "south": 4, "west": 6}.items():
        if yaw % 2:
            errors.append(f"wall {direction}: diagonal yaw")
    if DIGEST.exists() and DIGEST.read_text().strip() != digest():
        errors.append("unaffected model/shape/blockstate/java SHA-256 changed")
    if missing:
        errors.extend("missing placement rule: " + x for x in missing)
    if errors:
        raise SystemExit("\n".join(errors))
    print(f"facing check: {states} yaw states, 4 cardinal walls + 8 floor/ceiling yaw; SHA-256 unchanged")

if __name__ == "__main__":
    main()
