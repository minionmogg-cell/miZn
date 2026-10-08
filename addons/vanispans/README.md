# Vanis' Pans Addon 0.1.0

Independent Java 21 / NeoForge 21.1.233 / Minecraft 1.21.1 mod, requiring
MizunoCraft 1.4.2 (AFTER, both sides). Install both JARs; core is never embedded.
30 blocks and BlockItems, 240 saved yaw states, own creative tab,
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
