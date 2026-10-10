# MizunoCraft / CITmods — session handoff

## 1.1.0 release work (in progress)

Step 1: only `garden_breeze_{brown,green,pink,red}_vine_8` ceiling
models rotate their source Z axis downward with X=90. The other 28
Garden Breeze vines retain byte-identical generated ceiling models and
shape data. All 96 states of the four changed vines passed
`verify_attachment_geometry.py` with zero model/selection discrepancy.
No build was requested for this commit. Ceiling sinking is deferred.

Step 2: `scripts/audit_yaw_bounds.py` examined all eight yaw references of
2,163 yaw-enabled blocks (17,304 yaw states). Exactly 139 IDs had JSON
`from`/`to` outside -16..32 at yaw 1/3/5/7 only. The full ID list is
`yaw_overflow_ids.json`: 97 canopy frames, 17 iron beds, 9 rugs,
7 greenhouses, 9 others. 107 have inclined X/Z elements; none has
`rescale`. The old per-element 45-degree rewrite expands large or sloped
models outside Minecraft's JSON coordinate range. These 139 now use a
root matrix around the original model, preserving source dimensions and UVs.
The audit now finds zero invalid JSON coordinates. A SHA-256 digest in
`yaw_unaffected_digest.txt` covers every model and blockstate outside the
139 IDs; the audit checks it on every run. Exactly 139 `_y45.json` files
changed and no blockstate files changed. The corrected models are generated
from `scripts/generate_rotation_blockstates.py`; the ID list is the captured
baseline group, so CI regeneration does not forget the group after repair.

Step 3a (glass displays): `hananacraft_glass_{1,2,3}_display` now register
as `ContentFrameBlock`. A single server-owned `ItemStack` is saved in
`ContentFrameBlockEntity` and sent through the normal block-entity update
packet. Right-click inserts one item; empty-hand right-click extracts it.
The client block-entity renderer uses a size specific to each glass model
(`glass_2` is half-height). Breaking the block drops its content. No tick,
display entity, or extra blockstate was added. Dedicated-server and visual
verification await the one final Actions build and game check.

Step 3b (tablecloths): all 42 imported `*_tablecloth` blocks now use the
same saved block entity. Shift+right-click with a block inserts one underlay;
Shift+empty-hand removes it. The normal top-face placement path is left for
world blocks/decor above the cloth. Collision uses the underlay's shape plus
a top surface. The client draws a matching wool-colored cover over up to 16
underlay shape boxes and the original fabric model remains visible. No entity
or ticker is created. Complex non-cuboid underlays use their vanilla voxel
boxes, so the visual cover is a box approximation of their exact mesh.

Step 3c (bed frames): six `bed_0..5`, 97 Ghoulcraft canopy variants and
29 other Ghoulcraft bed/bunkbed/logbed variants now share the saved item slot.
Vanilla bed item color is retained in the stack and its item renderer places
the bed low inside the frame; other items are rendered smaller. The old
`BedFrameItem` BlockDisplay placement was replaced with a placeable BlockItem,
so new frames create no persistent display entities. Breaking a frame drops
its inserted item. The six item IDs and all existing model IDs are preserved.
Client visuals and dedicated-server behavior require the final Actions build
and in-game inspection; no local Gradle build was run.

The first 1.1.0 Actions run reached tests but failed during Minecraft bootstrap
because `ContentFrameBlock` was not included in the shape generator's explicit
registration regex, leaving `bed_4` without a generated shape. The generator
now includes `ContentFrameBlock`; all 1,860 legacy shapes are regenerated.
The second Actions run then exposed the same omission in `check_assets.py`;
its registration regex now includes `ContentFrameBlock` as well.

Final Actions run `37609675906` succeeded: generated checks, Gradle build,
JUnit Minecraft bootstrap and dedicated server smoke test all passed. The
verified artifact is `build/v1.1.0/MizunoCraft-1.1.0.jar`; `unzip -t` reports
no errors. This NOTES update is intentionally committed locally after the
successful build so changing documentation does not trigger a fourth build.

Private personal NeoForge 1.21.1 mod. Build ONLY in private GitHub Actions;
there is no local JDK. Workflow: `.github/workflows/build.yml`, repository
`gantefermeow/MizunoCraft-private`, branch `main`. Code is under
`src/main/java/com/personal/mizunocraft`, assets under
`src/main/resources/assets/mizunocraft`, generators under `scripts/`.
Private original ZIPs are in the project root and must not be committed.

## Versions and authorized scope

1.0.20 is the reference artifact. 1.0.21 crashfix is the previous version.
1.0.22 repairs plants, vines, drawers/cabinets, fireplaces, three upright pianos,
remaining Garden Breeze outdoor pillow chairs/tables, and the wrench icon.
1.0.23 adds sitting on geometry-qualified existing furniture and server
synchronization. Do not restore removed ordinary `outdoor_chair_*` IDs.
The 11 retained `outdoor_chair_pillow_*` variants ARE included.
JARs must be downloaded to `build/v<version>/MizunoCraft-<version>.jar`.

## States, transforms and shapes

Repaired attachments: `AttachmentGeometryBlock`, `yaw=0..7` (45-degree steps)
× `attachment=floor/wall/ceiling`: exactly 24 states, no extra facing property.
Placement uses clicked face: UP=floor, DOWN=ceiling, side=wall. Wall yaw faces
outwards from the clicked support; floor/ceiling yaw faces the player.
`RotationKeyItem` changes yaw by one step with right-click, and only attachment
with Shift+right-click. The server calls `setBlock(..., 3)`; clients receive
standard saved blockstate updates. Existing other decorative classes retain
legacy key behavior. Small decor's `face=normal/side/upside_down` is separate.

Working 1.0.20 geometry is preserved in `scripts/attachment_sources/`.
`generate_attachment_geometry.py` generates six NeoForge root-transform models
per ID (three attachments × two yaw parities). Blockstate `y` supplies cardinal
quarter turns; root matrices supply alignment, translation and the 45-degree
turn AFTER attachment. Canonical source models are in `models/block/attachment_source/`;
wall/ceiling wrappers are in `models/block/attachment_state/<id>/` to avoid
collisions with actual registered IDs ending in `_wall` or `_top`.
Vanilla blockstates have no translation field: the actual translations are the
last matrix column ×16, also recorded as `translation_px` in
`attachment_transform_report.json`.

Plants have empty collision. Selection shapes use every visible model element.
Cabinets stay upright on wall and ceiling. Cardinal wall placements touch the
support with the back plane; diagonal yaw touches it at the rearmost edge,
since an oblique rectangular rear plane cannot be coplanar with a cardinal
support face. Ceiling placements put the top at Y=16; floor puts bottom at Y=0.
Hananacraft CIT front panels need a -90-degree X transform to become upright;
source sizes and proportions are preserved, with uniform scaling only when
needed. Tall cabinets can extend to two block heights.

`AttachmentShapes.java` loads per-model data from `attachment_shapes/<id>.json`
on demand and caches by model ID + position×8+yaw. It transforms actual element
vertices BEFORE computing their axis-aligned envelopes: no double AABB rotation,
no dropping all but the first twelve elements. Complex plants are grouped
spatially into at most 24 bounding boxes per state to bound voxel-grid memory.
Every source element remains inside the selectable envelope and external bounds
are unchanged; small internal gaps may be bridged. Zero/thin selection surfaces
get a 0.125px thickness; maximum bound padding is 0.0625px. Vanilla VoxelShape
uses axis-aligned boxes; a slanted element's envelope is an approximation of its
surface, not an oriented physical box. No block entity or scheduled tick is
introduced. Attachment blocks have individual property builders so dynamic
shapes do not leak into the shared properties of unrelated blocks.

Legacy shapes for unrelated blocks remain in `ModelShapeBlock.ShapeSpec`,
`shapes.json`, `ShapeCatalog` and generated `ShapeBucket*.java`.
Repaired IDs are excluded from that legacy catalog. Leaves/saplings are untouched.

## Texture repairs

Fireplaces used sixteen copies of geometry and a moving 4×4 UV atlas. Recovered
one 31-element model per fireplace and 16 compact 256×256 frames; flame UV cells
are copied into a fixed location per frame, otherwise animation would be static.
No interpolation/downscaling of source pixels. `resize_textures.py` preserves
these strips and counts animation sprite area once, rather than all frames.
`check_texture_repairs.py` checks source pixel hashes and changing frames.

Piano source `#missing` case faces were previously deleted: restored with slot
`#2`, the case material. Outdoor missing side faces restored with adjacent wood
material; all PNGs verified/restored from their private source archives.
Piano/outdoor/frame diagonal models now use root transforms preserving all X/Z
slopes and UVs (`texture_repair_ids.json`), instead of the lossy single-axis
JSON cuboid rewrite. The wrench is now a 32px steel spanner with a wooden grip.

## Verification and build

`verify_attachment_geometry.py`: compare shipped referenced models with shape
data for EVERY state, including anchor gaps and texture paths. Detailed output:
`attachment_bounds_report.json`, `attachment_transform_report.json`.
`AttachmentShapesTest` in private Actions executes ACTUAL Minecraft VoxelShapes,
checks cached identities, all state bounds, and prototype block collisions.
Source PNG availability alone and a passing compiler do not prove a repair.
Python checks found zero failures in the repaired group; all game visuals have
not been manually observed in a running graphical client during this session.

303 repaired attachments: 170 plants (38 vine IDs), 133 drawer/cabinet IDs
(115 Hananacraft, 18 Ghoulcraft). Runtime states: 26,349; actual 1.0.21 baseline:
24,923. The increase is 62 formerly single-state flower/grass/fern blocks gaining
required placement/yaw states. No existing attachment state count is increased.
`count_states.py` replaces the old inaccurate counter that omitted VineDrawerBlock.
28 texture-repaired models: three fireplaces, three pianos, 11 pillow chairs,
11 outdoor tables. Detailed face counts: `texture_repair_report.json`.

Before pushing, run the workflow's generators in their listed order and check
idempotence. `repair_listed_textures.py` and `import_attachment_sources.py` are
private-source recovery tools; DO NOT run them in CI without the private ZIP/JAR.
CI uses committed recovered assets. Commit and push `main`, inspect `gh run list`,
read failed logs with `gh run view <id> --log-failed`, fix failures and push again.
Download with `gh run download <id> --repo gantefermeow/MizunoCraft-private
--name mizunocraft-neoforge-1.21.1 --dir build/v<version>` and check JAR integrity.

Build/artifact results will be appended after Actions completes.

## 1.1.1 frame fixes (prepared)

Facing work was paused before this stage. Its unmerged WIP is isolated in
branch `wip/facing-1.3.0`, commit `24809ea` (eight-step view yaw changes and
`check_facing.py`); `main` does not contain it.

The 1.1.1 frame pass keeps the existing block entity and packet path. Display
contents now accept only the editable `#mizunocraft:display_content` item tag,
which includes optional common food, ingot, nugget, gem, dust, ore and raw
material tags. The orange wool 2 tablecloth particle now uses orange wool;
`normalize_frame_models.py` applies that repair deterministically. The same
generator removes one out-of-block diagonal element from glass 3, so its model
and generated shape are a true half-height frame. Tablecloth collision has a
thin top surface at Y=16, keeping wool 3 and its analogues flush and allowing
normal placement above. `check_frame_fixes.py` checks 25 tablecloth models,
the display tag, glass bounds and an SHA-256 digest for untouched models,
blockstates, forms and Java sources. Actions and the 1.1.1 artifact are still
Actions run `37648584753` succeeded: generated checks, Gradle build and
dedicated server smoke test passed. The verified artifact is
`build/v1.1.1/MizunoCraft-1.1.1.jar`; `unzip -t` reports no errors.

The yaw audit digest explicitly excludes the two intentional 1.1.1 model
repairs (`hananacraft_glass_3_display` and
`hananacraft_orange_wool_2_tablecloth`) through `yaw_intentional_ids.json`;
all other yaw models and blockstates remain SHA-256 protected.

Follow-up fix before Facing: tablecloth BE rendering now renders the stored
underlay block itself, so oak, stone, slabs and other blocks no longer appear
as wool. The orange wool 2 generator also repairs its two mirrored UV faces.
The rotation generator now emits a whole-model root matrix for every model
with an X/Z inclined element, preserving UVs during 45-degree yaw; 1,030
affected IDs are recorded in `yaw_intentional_ids.json`. The audit still
reports zero invalid coordinates and the texture repair validator reports no
missing faces.

## 1.3.0 facing (in progress)

The common placement code now quantizes player view to all eight yaw values for
floor and ceiling attachments. Walls use the clicked support direction, so the
back remains against the wall and the model stays upright. Generic model
blocks, attachment blocks, wall mounts, beds, frames and seats use this path.
The 38 vine IDs, including every `vine_8`, retain their previous cardinal yaw
logic; foliage/leaf blocks remain special no-state blocks. The current static
check covers 25,800 yaw variants, model references and the protected SHA-256
set. Full Actions verification and the final exception report are pending.

Actions run `37662055247` succeeded: generated checks, Gradle build and
dedicated server smoke test passed. The verified artifact is
`build/v1.3.0/MizunoCraft-1.3.0.jar`; `unzip -t` reports no errors.

## 1.0.25 seat registration and startup check

The 1.0.24 client crash was caused by the seat `ENTITY_TYPE` DeferredRegister
never being attached to the mod event bus. `SeatEvents.register(bus)` now runs
from the `MizunoCraft` constructor on both client and dedicated server, and the
client renderer obtains `SeatRegistration.SEAT.get()` inside
`EntityRenderersEvent.RegisterRenderers`. Seat gameplay obtains the same holder
only when handling a server interaction. The renderer remains in the client
only `@EventBusSubscriber` class, so dedicated servers do not load client code.

Actions now starts a dedicated server after the build, waits for `Done`, fails
on startup or mod loading errors, and uploads `run/latest.log`. The mod logs one
startup summary with version, registered block count, total block state count,
and registration time.


## 1.0.23 seating

`generate_seats.py` selected 130 existing chair/bench/stool/sofa/seat blocks and
143 places (1,144 transformed yaw locations). `seats.json` stores model-derived
seat points for the eight floor yaw states; block attachments are excluded from
seating. `SeatEntity` is a server-tracked invisible passenger vehicle.
`SeatEvents` accepts an empty-hand right-click, checks distance/permissions and
occupied seats on the server, then starts riding; vanilla entity packets sync it
to clients. Breaking furniture, logging out or changing its block removes the
seat. Dismount uses the recorded approach position then `DismountHelper`.
Outdoor pillow chairs (11) are included; removed ordinary outdoor chairs are not.
`check_seats.py` validates all 1,040 yaw states and 1,144 locations.

1.0.22 artifact: `build/v1.0.22/MizunoCraft-1.0.22.jar`. 1.0.23 artifact: `build/v1.0.23/MizunoCraft-1.0.23.jar`;

1.0.24 is the dimension/ceiling correction described below; its artifact path is `build/v1.0.24/MizunoCraft-1.0.24.jar`. Actions build green and
JAR archive verified.


## 1.0.24 dimension/ceiling correction

The 1.0.22/1.0.23 attachment generator had a uniform scale step that forced
oversized source models into one block. 1.0.24 removes that scale completely:
root transforms translate and orient the original source vertices without
changing their linear dimensions. `verify_attachment_dimensions.py` compares
all 303 source models and all 7,272 generated states independently; it also
checks floor anchors and that the source low-Y attachment end maps to the
ceiling while the free end maps downward. Ceiling plants use a 180-degree X turn when their source grows upward; source
models already authored as hanging use their native orientation. Furniture uses
its normal orientation on the ceiling and only translates its top support face;
source dimensions are preserved; selection and cached shape data use the same
matrices.

## 1.4.0 workbench implementation (Actions verification pending)

The first 1.4.0 commits were incomplete scaffolding, not a working release.
This continuation replaces them with a real menu, client screen, server-only
selection payload, registered recipe type/codec and optional JEI/EMI plugins.
There are 30 recipes (10 materials x 3 size tiers) for 2,226 decorative outputs.
Category output tags deliberately include every size; the runtime size filter
uses synchronized SERVER config thresholds, so changing thresholds does not
require regenerating tags. Generated model metadata stores actual rendered
bounding dimensions, including element rotations and inherited root matrices.
Current tertiles are 16px and 21px on the longest axis. Plant recipes consume
#minecraft:leaves; consumption is tier x foliageMultiplier (default 1).
The SERVER TOML config in world/serverconfig also enables/disables categories.

The pack source filenames/folders are preserved in scripts/decor_pack_sources.json;
CI does not read private ZIPs. Semantic category rules, overrides for the
mushroom stool/stew and the 33 review candidates are recorded in the generator
and decor_category_review.json. 31 unclassified objects use the configurable
misc category (planks); this is an explicit provisional classification.
All 2,227 block registrations have generated self-drop loot tables. 1.21 data
paths are singular: recipe, loot_table, tags/item and tags/block.

The menu has one raw material slot and one real, paid output slot. A request
contains only the selected block ID. The server validates the active menu,
life/spectator state, workbench/distance, build permissions, category, recipe,
output block tag, input item tag, count and output capacity. It preflights both
slots before consuming input/adding output, limits crafting to one request per
tick, and returns both slots through vanilla clearContainer on close. Vanilla
slot transactions handle normal/shift-click/drag. JUnit exercises output-full,
mismatched output, invalid costs and 10,000 repeat requests without excess output.

The touch screen fits a 270x232 GUI: 24px result cells and category tabs, search,
wheel scrolling and separate 24x26 touch scroll buttons. Optional JEI/EMI API
classes appear only in annotated plugins; the base runtime has no viewer
dependency. Each viewer indexes grouped alternative outputs, never thousands of
recipe instances; EMI recipe-tree/auto-crafting is disabled for alternatives.

Bed frames use the 1.0.9 shift-use-on-existing-bed BlockDisplay behavior for all
132 IDs. The NBT display-state setter from the subsequent 1.0.9 fix is retained
(the direct setter is inaccessible). They extend BlockItem only for registry
item mapping/self-drops; useOn never places a content-holder block. Survival
frames consume one item, saved display metadata refunds that item once on
removal, and a once-per-second check removes orphan frames after bed destruction.
Frames placed as blocks by 1.1.x retain their legacy block entity for recovery:
on chunk load, stored content is cleared and returned as item drops once. Bed
IDs are excluded from holder interactions, so the vitrine behavior cannot recur.

The yaw audit was restored to its 1.3.0 scope, removing broad orange exceptions.
Every protected file was compared with commit 69f26e1 before the digest update:
only orange_wool_0 and orange_wool_0_y45 differed, solely by the intended texture
reference replacement. The aggregate was recomputed after that verification.
Orange tablecloth and mushroom stew model chains/PNG CRCs and decompression are
validated by check_target_textures.py. No missing/pixel-corrupt source PNG was
found. No graphical client or Zalith visual verification has been performed yet.

CI server smoke opts into -Dmizunocraft.verifyWorkbench=true. After actual
server datapack loading it checks all 30 material tags, network recipe codec
roundtrips, craftability of every output, payment and rejected unpaid repeats.
The normal installed mod skips this verification unless explicitly enabled.

A root cause of the orange tablecloth's missing model was found after the PNG
check: the generator treated color names "orange"/"lime" as fruit and emitted
FACE variants for yaw-only ContentFrameBlock registrations. Exactly 16 blockstates
(two tablecloths and fourteen canopy/iron frames) had this mismatch. small_decor.py
now excludes those classes from the fruit classifier. A JUnit test compares every
shipped variant name/value/count with the actual registered StateDefinition.

Final 1.4.0 Actions run `37688081171` succeeded after the targeted mushroom-stew
classifier fix in commit `d88a391`. Generated checks, resource validators,
Gradle compilation/tests, dedicated server smoke and `WORKBENCH_VERIFIED` all
passed. The verified artifact is `build/v1.4.0/MizunoCraft-1.4.0.jar`; `unzip -t`
reports no errors. The last build compiled 8 tests, including the registered
state-property test and workbench accounting tests.

Facing Stage 3 is complete in commit `69f26e1` (`1.3.0` facing). Its Actions
run `37662055247` passed; this 1.4.0 run also rechecked the facing validator.

## 1.4.1 fix pass (prepared for Actions)

Barrel rotation now covers 19 blocks across the base Mizuno series (11), Ghoulcraft Garden grape barrels (3), and Hananacraft baskets/picnic barrels (5). The old blocks had only the generic yaw property: the key rotated the mesh around the floor and there were no floor/wall/ceiling variants. All barrels now use the existing `AttachmentGeometryBlock` state schema (`yaw=0..7` × `attachment=floor/wall/ceiling`, 24 states, no new properties); wall and ceiling geometry is generated from the original model by the attachment generator. Generated attachment shapes pass the -16..32 bounds check.

The decorative workbench now uses a 15-element custom model and `workbench.png` (64×64), with legs, top, shelf, rails, vise, drawer and small tools. The atlas and GUI palette are generated by `scripts/generate_workbench_assets.py` and `scripts/generate_workbench_gui_preview.py`; palette source files are recorded by those scripts. Crafting is a 3×3 recipe: three planks, three amethyst shards, three planks.

Creative content is split into ten localized category tabs: furniture, plants, textiles, frames, kitchen/food, lighting, decor, workbench/tools, stone/metal and misc. The GUI background is custom wood and dark-panel art with large touch targets; the screen preview is generated without changing menu logic or hit areas.

Previews: `preview/workbench_model_4view.png`, `preview/workbench_atlas_8x.png`, `preview/decor_workbench_screen.png`. Local static checks passed; the 1.4.1 JAR is pending the private Actions run.

## 1.4.1 final Actions result

The final workbench is the accepted v3 stretched model: 27 exact cuboid elements, visual X range -9..24, and generated collision/selection shape clipped to X=0..16. Its custom atlas and GUI textures remain generated assets. The workbench accepts floor placement only, keeps all eight yaw states within -16..32, retains right-click menu opening, and uses a block-core collision shape so visual overhangs do not block neighboring placement.

All 19 barrel IDs use the existing 24-state yaw/attachment schema. Recipe, ten creative categories, custom GUI, generated shapes, and protected SHA-256 checks passed. Final Actions run `37698935722` succeeded; dedicated server smoke test and workbench verification passed. Artifact: `build/v1.4.1/MizunoCraft-1.4.1.jar`; `unzip -t` reports no errors.

## Известные ошибки аддонов

Для Kaydicraft и следующих аддонов зафиксированы обязательные проверки:

1. Регистрацию нельзя помещать в один большой Java-метод: использовать `KaydiReg0..N` или регистрацию из данных, максимум около 30 блоков на класс.
2. Каждый класс регистрации должен иметь все нужные импорты, включая `com.personal.mizunocraft.*` для `ModelShapeBlock` и `DecorWorkbenchCatalog`.
3. `ModelShapeBlock.registerExternalShape` вызывается внутри `add()` до `BLOCKS.register`; регистрация формы в `FMLCommonSetup` приводит к `No generated shape` на сервере.
4. У ставней `SEGMENT` добавляется отдельным классом блока в `createBlockStateDefinition` и в default state.
5. Настенные blockstate используют ключи `facing=north/east/south/west` с сегментом ставней, без `yaw`.
6. Для каждого блока обязательны форма, blockstate, модель, loot table, запись в каталоге верстака и обе lang-записи.

## Kaydicraft: состояние

Основой текущей новой версии является локальный коммит `38e88d5`. Он проходит
`KAYDICRAFT_CHECK_OK`, `KAYDICRAFT_STATIC_OK` и `KAYDICRAFT_GEOMETRY_OK`, а
регистрация разбита на восемь классов. Старую версию и тег `kaydicraft-v1-bad`
использовать нельзя.

Решение пользователя по составу аддона: убрать перила (`stair_railings`,
`banister_railings`, 60 блоков) и оставить только ставни и оконные рамы.
Ставни включают `narrowshutters` (bot, small и полная форма), `heartshutters`,
обычные `shutters` и модели пака 1.4.5 из `source-packs/`; оконных рам — 32.
Превью пользователь одобрил. Push ещё не выполнен: ожидается сборка.

Текстуры Mizuno копируются в сам аддон; ссылок на `mizunoblocks` нет. Запись
в каталог выполняется только для декоративного верстака. Шесть обязательных
известных ошибок аддонов описаны в разделе выше и уже учтены в проверках.

## Kaydicraft: коллизии ставней и финальная сборка 0.2.0

Пользовательские проблемы со скриншотов: ставни криво ставились на стену,
невидимая коллизия выходила за пределы блока, а гаечный ключ не крутил их.
Причины и исправления:

1. `getCollisionShape` возвращал `Shapes.empty()` — сквозь ставни можно было
   проходить. Теперь возвращается кэшированная форма по направлению.
2. Боксы форм не ограничивались ячейкой: координаты моделей вида -7..23
   давали невидимую коллизию за пределами блока. Шаблон в `generate.py`
   теперь клампит каждый бокс в 0..16 и отбрасывает вырожденные части.
3. Вращение ключом уже работало (`rotateForKey` циклит 6 направлений);
   кривизна на стене была следствием тех же неограниченных боксов выделения.
4. Оконные и дверные рамы удалены предыдущими коммитами; остались 55 ставней.

Сломанная сборкаActions падала на smoke-тесте с `Uncraftable entry:
kaydicraft:narrowshutters_spruce_narrowshutterbot_spruce`: при удалении рам
тег результатов переименовали в `decor_outputs/shutters.json`, а 30 рецептов
верстака ссылаются на `decor_outputs/furniture.json`. Тег переименован назад,
и `generate.py` снова пишет правильное имя файла.

Важно: `generate.py` перегенерирует `KaydiWallBlock.java` в CI, поэтому фикс
коллизий внесён в Java-шаблон внутри скрипта, иначе генерация его откатывает.

Финальный прогон: build, все пять аддонов и combined-addons зелёные. JAR
аддона скачан в `build/v0.2.1-kaydicraft/Kaydicraft-Addon-0.2.0.jar`,
`unzip -t` без ошибок. В логе сервера: `KAYDICRAFT_VERIFIED: blocks=55
wall_blocks=55` и `WORKBENCH_VERIFIED: 2281 outputs, 30 recipes`.

## Kaydicraft: совместимость со старым ядром (финал)

Пользовательский краш `NoClassDefFoundError: RotatableBlock`: установленный
 MizunoCraft-1.4.2.jar старее, чем этот класс в исходниках ядра. Ядро
осталось без изменений (по решению пользователя), из аддона убрана сама
зависимость: KaydiWallBlock больше не реализует RotatableBlock. Поворот
гаечным ключом сохранён через хук блока useItemOn (vanilla 1.21.1
ItemInteractionResult): ключ ядра PASSает незнакомые блоки, блок
распознаёт RotationKeyItem и циклит шесть направлений, прочие предметы
обрабатываются super.useItemOn. Генератор generate.py содержит шаблон
Java, поэтому фикс живёт в нём и переживает регенерацию в CI.

Итоговые сборки: `37971871772` полностью зелёная (build, пять аддонов,
combined-addons). JAR: `build/v0.2.1-kaydicraft/Kaydicraft-Addon-0.2.0.jar`,
unzip -t без ошибок, ссылок на RotatableBlock нет. Лог сервера:
KAYDICRAFT_VERIFIED: blocks=55, WORKBENCH_VERIFIED: 2281 outputs, 30 recipes.


## Cherry Hearth stage 1 (prepared)

Stage 0 уточнён: пересчёт даёт 29 block IDs с GeckoLib, но 28 уникальных animation mappings (cabinet, counter_cabinet и glass_cabinet используют cabinet.rp_anim.json). Исходная формулировка 28 относилась к mappings, а не IDs.

Создан независимый проект standalone/cherryhearth для Minecraft 1.21.1 / NeoForge 21.1.233. GeckoLib 4.7.7 подтверждён через официальный Cloudsmith Maven: https://dl.cloudsmith.io/public/geckolib3/geckolib/maven/.

Добавлен cabinet sample: server-side Open state, BlockEntity update packet, GeckoLib GeoBlockEntity/model/renderer и client-only renderer registration. Добавлены cabinet geo и open/close animation timeline.

Скрипт standalone/cherryhearth/scripts/audit_geo_rotations.py проверяет исходный архив без его копирования. Фактический аудит обнаружил 60 geo-файлов с rotation (первичная оценка 58 была неполной), 51 кандидат требует ручного решения из-за многокоординатных/неразрешённых углов или выхода за -16..32. Полный отчёт: standalone/cherryhearth/scripts/geo_rotation_audit.json. Замены не придумывались.

Molang-анимации ceiling_fan, fairy_lights_line, gachapon, plate, rice_cooker, teapot и washing_machine требуют адаптации query/variable к серверным BlockEntity state и GeckoLib controllers. Торты оставлены в очереди этапа 2в; кусты, рис и вишни отложены.

Отдельный workflow .github/workflows/cherryhearth.yml: compileJava первым, затем ресурсный аудит, dedicated smoke и JAR artifact. build.yml, ядро и существующие аддоны не изменялись.

Этап 1 остановлен до Actions/JAR и пользовательского теста cabinet. Этап 2 не начинать без отдельного ОК.
