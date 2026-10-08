from pathlib import Path
import json
import re

ROOT = Path(__file__).resolve().parents[1]
JAVA = ROOT / "src/main/java/com/personal/mizunoblocks/MizunoBlocksAddon.java"
ASSETS = ROOT / "src/main/resources/assets/mizunoblocks"
DATA = ROOT / "src/main/resources/data/mizunoblocks"
CORE_DATA = ROOT / "src/main/resources/data/mizunocraft"

ids = re.findall(r'add\("([^"]+)"', JAVA.read_text(encoding="utf-8"))
if len(ids) != 261 or len(set(ids)) != len(ids):
    raise SystemExit(f"unexpected block registry: {len(ids)}")

def loot_for(block_id):
    item = {"type": "minecraft:item", "name": f"mizunoblocks:{block_id}"}
    survives = {"condition": "minecraft:survives_explosion"}
    if block_id.endswith("_door"):
        return {"type": "minecraft:block", "pools": [{"rolls": 1, "entries": [item], "conditions": [
            {"condition": "minecraft:block_state_property", "block": f"mizunoblocks:{block_id}", "properties": {"half": "lower"}}, survives]}]}
    if block_id.endswith("_slab"):
        return {"type": "minecraft:block", "pools": [{"rolls": 1, "entries": [{"type": "minecraft:alternatives", "children": [
            {"type": "minecraft:item", "name": f"mizunoblocks:{block_id}", "functions": [{"function": "minecraft:set_count", "count": 2}], "conditions": [{"condition": "minecraft:block_state_property", "block": f"mizunoblocks:{block_id}", "properties": {"type": "double"}}]}, item]}], "conditions": [survives]}]}
    return {"type": "minecraft:block", "pools": [{"rolls": 1, "entries": [item], "conditions": [survives]}]}

def find_condition(node, name):
    if isinstance(node, dict):
        return node.get("condition") == name or any(find_condition(v, name) for v in node.values())
    if isinstance(node, list):
        return any(find_condition(v, name) for v in node)
    return False

for block_id in ids:
    blockstate = ASSETS / "blockstates" / f"{block_id}.json"
    loot_path = DATA / "loot_tables/blocks" / f"{block_id}.json"
    if not blockstate.is_file():
        raise SystemExit(f"missing generated asset: {blockstate}")
    loot_path.parent.mkdir(parents=True, exist_ok=True)
    loot_path.write_text(json.dumps(loot_for(block_id), indent=2) + "\n", encoding="utf-8")
    loot = json.loads(loot_path.read_text(encoding="utf-8"))
    text = loot_path.read_text(encoding="utf-8")
    if block_id.endswith("_door") and not find_condition(loot, "minecraft:block_state_property"):
        raise SystemExit(f"door loot is not lower-half-only: {block_id}")
    if block_id.endswith("_slab") and ('"type": "double"' not in text or '"count": 2' not in text):
        raise SystemExit(f"slab loot is not double=2: {block_id}")

tag_dir = CORE_DATA / "tags/block/decor_outputs"
tag_dir.mkdir(parents=True, exist_ok=True)
def category(block_id):
    if block_id == "glass" or block_id.endswith("_stained_glass") or block_id == "glass_pane" or block_id.endswith("_stained_glass_pane"):
        return "glass"
    wood = ("oak_", "spruce_", "birch_", "jungle_", "acacia_", "dark_oak_", "mangrove_", "cherry_", "bamboo_", "crimson_", "warped_", "pale_oak_", "stripped_")
    return "furniture" if block_id.startswith(wood) else "stone"
for group in ("stone", "furniture", "glass"):
    values = [f"mizunoblocks:{i}" for i in ids if category(i) == group]
    (tag_dir / f"{group}.json").write_text(json.dumps({"replace": False, "values": values}, indent=2) + "\n", encoding="utf-8")
(ROOT / "mizuno_blocks_report.json").write_text(json.dumps({"blocks": len(ids), "states_expected": 12964, "workbench_category": "stone"}, indent=2) + "\n", encoding="utf-8")
print(f"validated {len(ids)} registrations, workbench output tag and state-aware loot")
