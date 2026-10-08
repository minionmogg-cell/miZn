# FreshCIT Addon

Independent Java 21 / NeoForge 21.1.233 / Minecraft 1.21.1 project.
Requires MizunoCraft 1.4.2 on both client and server (AFTER ordering).
Install both JARs; the core is not embedded in the addon.

302 decorative blocks and matching BlockItems, 2,416 yaw states, one creative tab,
en_us/ru_ru names, self-drop loot, and registrations in the core workbench catalog.
Existing 30 recipes are used via additive core result tags. Server config controls
size prices and categories. JEI/EMI uses the core catalog automatically.
Decorative lamps emit 15; plant blocks have empty collision. Rotation key remains
compatible with the inherited ModelShapeBlock yaw property.

Build: place the core JAR at libs/MizunoCraft-1.4.2.jar, then run `gradle build`
with Java 21 and Gradle 8.10. GitHub Actions builds the core with every existing
strict check, downloads the resulting JAR, builds this project independently and
boots a dedicated server with both mods. ZIPs are never needed in CI.

Private source ZIP goes in ignored source-packs/. Initial recovery:
`python3 scripts/import_freshcit.py source-packs/FreshCIT.zip`.
Then `python3 scripts/generate.py` and `python3 scripts/check.py`.
Only recovered source models/textures and generated outputs are committed.
The shared geometry math was copied from core scripts/attachment_geometry.py;
it contains the same element rotation/rescale calculation. Generation is local
and does not write any core assets or Java registration lists.

See import_report.json for the complete source inventory. 12 untextured parent
models are used through their textured variants. clock_1 cannot be reconstructed:
its referenced item/clock_1 parent is absent in the supplied archive. OptiFine
name matching, random entity textures and dynamic vanilla clock overrides are
not reproduced; decorations are separately registered blocks and items.

Source dimensions/UVs are preserved. Selection/collision uses up to 12 spatial
envelopes per block to limit VoxelShape memory; rotated envelopes can bridge gaps
and overestimate sloping surfaces. Placement uses eight floor yaw directions;
this port does not introduce functional rails, fans, couches, entities or ticks.
Keep addon namespace and IDs stable after worlds start using them. Removing the
addon removes its registered blocks from the world; back up worlds first.
