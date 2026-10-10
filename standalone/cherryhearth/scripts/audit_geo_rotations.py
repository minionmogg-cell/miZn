#!/usr/bin/env python3
"""Audit source Bedrock geo rotations; CI validates the committed report."""
import json
import sys
import zipfile
from pathlib import Path

HERE = Path(__file__).resolve().parent
ROOT = HERE.parents[3]
DEFAULT = ROOT / "source-packs" / "Slice of Life Add-On BY MARKETPLACE TRADER.zip"
REPORT = HERE / "geo_rotation_audit.json"


def analyze(archive):
    rows = []
    with zipfile.ZipFile(archive) as zf:
        for name in sorted(zf.namelist()):
            if not name.startswith("Slice of Life Add-On RP/models/blocks/") or not name.endswith(".geo.json"):
                continue
            data = json.loads(zf.read(name))
            rotations = []
            outside = False
            for geometry in data.get("minecraft:geometry", []):
                for bone in geometry.get("bones", []):
                    if bone.get("rotation"):
                        rotations.append({"part": bone.get("name", "<unnamed>"), "kind": "bone", "rotation": bone["rotation"]})
                    for index, cube in enumerate(bone.get("cubes", [])):
                        origin = cube.get("origin", [0, 0, 0])
                        size = cube.get("size", [0, 0, 0])
                        outside |= any(origin[i] < -16 or origin[i] + size[i] > 32 for i in range(3))
                        if cube.get("rotation"):
                            rotations.append({"part": f"{bone.get('name', '<unnamed>')}[{index}]", "kind": "cube", "rotation": cube["rotation"]})
            if rotations:
                def invalid(rotation):
                    return (sum(abs(float(v)) > 1e-7 for v in rotation) > 1
                            or any(abs(float(v)) > 45 or abs(float(v) / 22.5 - round(float(v) / 22.5)) > 1e-6 for v in rotation))
                rows.append({"id": Path(name).stem.removesuffix(".geo"), "file": name,
                             "format_version": data.get("format_version"), "outside_bounds": outside,
                             "unsupported_static_rotation": outside or any(invalid(r["rotation"]) for r in rotations),
                             "rotations": rotations})
    return {"rotation_file_count": len(rows), "rows": rows}


def main():
    if len(sys.argv) > 1:
        report = analyze(Path(sys.argv[1]))
        REPORT.write_text(json.dumps(report, indent=2, ensure_ascii=False) + "\n")
        print(f"GEO_ROTATION_AUDIT: files={report['rotation_file_count']} unsupported={sum(r['unsupported_static_rotation'] for r in report['rows'])}")
    elif DEFAULT.exists():
        report = analyze(DEFAULT)
        if report != json.loads(REPORT.read_text()):
            raise SystemExit("geo_rotation_audit.json is stale; regenerate locally from private ZIP")
        print("GEO_ROTATION_AUDIT_OK: committed report matches private source")
    else:
        report = json.loads(REPORT.read_text())
        print(f"GEO_ROTATION_REPORT_OK: files={report['rotation_file_count']} unsupported={sum(r['unsupported_static_rotation'] for r in report['rows'])}")


if __name__ == "__main__":
    main()
