from pathlib import Path
import json
import re

ROOT = Path(__file__).resolve().parents[1]
JAVA = ROOT / "src/main/java/com/personal/mizunoblocks/MizunoBlocksAddon.java"
ASSETS = ROOT / "src/main/resources/assets/mizunoblocks"
DATA = ROOT / "src/main/resources/data/mizunoblocks"

ids = re.findall(r'add\("([^"]+)"', JAVA.read_text(encoding="utf-8"))
if len(ids) != 261 or len(set(ids)) != len(ids):
    raise SystemExit(f"unexpected block registry: {len(ids)}")

optional_prefixes = ("pale_oak_", "stripped_pale_oak_", "resin_", "chiseled_resin_")
def recipe_for(block_id):
    recipe = {
        "type": "minecraft:crafting_shapeless",
        "ingredients": [{"item": f"minecraft:{block_id}"}],
        "result": {"id": f"mizunoblocks:{block_id}", "count": 1},
    }
    if block_id.startswith(optional_prefixes):
        recipe["neoforge:conditions"] = [
            {"type": "neoforge:mod_loaded", "modid": "perfectparitypg"}
        ]
    return recipe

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
    recipe_path = DATA / "recipes" / f"{block_id}.json"
    loot_path = DATA / "loot_tables/blocks" / f"{block_id}.json"
    if not blockstate.is_file():
        raise SystemExit(f"missing generated asset: {blockstate}")
    recipe_path.parent.mkdir(parents=True, exist_ok=True)
    loot_path.parent.mkdir(parents=True, exist_ok=True)
    recipe_path.write_text(json.dumps(recipe_for(block_id), indent=2) + "\n", encoding="utf-8")
    loot_path.write_text(json.dumps(loot_for(block_id), indent=2) + "\n", encoding="utf-8")
    recipe = json.loads(recipe_path.read_text(encoding="utf-8"))
    if block_id.startswith(optional_prefixes) and recipe.get("neoforge:conditions") != [{"type": "neoforge:mod_loaded", "modid": "perfectparitypg"}]:
        raise SystemExit(f"optional recipe lost mod_loaded condition: {block_id}")
    loot = json.loads(loot_path.read_text(encoding="utf-8"))
    if block_id.endswith("_door") and not find_condition(loot, "minecraft:block_state_property"):
        raise SystemExit(f"door loot is not lower-half-only: {block_id}")
    if block_id.endswith("_slab") and ('"type": "double"' not in loot_path.read_text() or '"count": 2' not in loot_path.read_text()):
        raise SystemExit(f"slab loot is not double=2: {block_id}")

report = {"blocks": len(ids), "states_expected": 12988, "optional_backport_modid": "perfectparitypg"}
(ROOT / "mizuno_blocks_report.json").write_text(json.dumps(report, indent=2) + "\n", encoding="utf-8")
print(f"validated {len(ids)} registrations, optional recipes and state-aware loot")
