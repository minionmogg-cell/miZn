# FreshCIT Addon

Independent Java 21 / NeoForge 21.1.233 / Minecraft 1.21.1 project.
Requires MizunoCraft 1.4.2 on both client and server (AFTER ordering).
Install both JARs; the core is not embedded in the addon.

176 decorative blocks and matching BlockItems, 1,408 yaw states, one creative tab,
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
this port does not introduce functional rails or fans. Crop frames use a saved
block entity and random crop growth; other decorations remain static.
Keep addon namespace and IDs stable after worlds start using them. Removing the
addon removes its registered blocks from the world; back up worlds first.

## 0.2.0

Firewood uses complete bark/end textures with no support-face culling. Both
tripod variants visibly render the suspended pot. Leaf pile series 1 has a tilted
GUI transform and a rendered-icon visibility check. 126 couch IDs were removed
at the user's request; already placed couches from 0.1.0 become missing blocks.
All other IDs and eight-state yaw schemas remain unchanged. Core stays at 1.4.2.

Crop frame: place over dirt, right-click its centre with a hoe, then plant wheat,
beetroot seeds, carrots or potatoes. Keep water/light available as for vanilla
crops. Bone meal speeds growth; empty-hand right-click harvests a mature crop,
Shift + empty-hand removes an immature one. The frame remains after harvest.
Crop and age are saved and synchronized by block-entity packets, without new
blockstate properties. Pumpkin/melon stems and double-height crops are excluded.
