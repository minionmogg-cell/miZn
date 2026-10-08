# Marcraft Addon 0.2.0

Independent Java 21 / NeoForge 21.1.233 / Minecraft 1.21.1 mod, requiring
MizunoCraft 1.4.2 (AFTER, both sides). Install both JARs; core is never embedded.
59 blocks and BlockItems, 472 saved yaw states, own creative tab,
en_us/ru_ru names and self-drop loot. Core workbench prices use original model
size metadata and additive category tags, so the existing 30 recipes apply.

Put libs/MizunoCraft-1.4.2.jar in place, then build with `gradle build`.
CI validates regeneration, compilation, dedicated server shapes/catalog/recipes
and client texture/model loading. All three addons also boot together in CI.

Private ZIPs belong in ignored source-packs/; recover with
`python3 scripts/import_pack.py source-packs/source.zip`.
Then `python3 scripts/generate.py` and `python3 scripts/check.py`.
CI only reads committed recovered models/textures, never original archives.

See import_report.json for the complete source inventory. Untextured parent
models are included through their textured child variants. OptiFine example
properties, emissive suffix rules and vanilla resource-pack color overrides are
not new decorative blocks. Cuboid elements retain source dimensions and UVs;
shapes use up to 12 spatial envelopes. All items are decorative BlockItems,
including foods. They are crafted on the core workbench, not edible recipes.

## Functional furniture (0.2.0)

Tray Rack has four inclined shelves, one item per shelf (4 total). Both Dual
variants have three places per shelf (12 total). Right-click a place holding any
item to insert one; empty-hand right-click that place returns it to inventory.
Occupied places reject insertion. Breaking the rack drops its stored items.
Names, damage and other item components persist in NBT and synchronize normally.
Items lie on the original source shelf planes and rotate with the rack. A bounded
use-time ray test includes upper/overhanging geometry; the server independently
checks reach, line of sight, permissions and ordinary protection events.

All six Daybed variants have two independent seats. Empty-hand right-click
selects the nearest free seat; Shift dismounts. A third player cannot sit while
both seats are occupied. Rotation, destruction and disconnect free the seats.
Only occupied seats create ephemeral entities, using vanilla passenger packets.

Core 1.4.2, block/item IDs, models, recipes and all 472 blockstates are unchanged.
No new blocks, menu, hopper automation or additional saved state properties.
