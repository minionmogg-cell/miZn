# MizunoCraft (private NeoForge conversion)

This project converts the supplied **Mizuno's 16 Craft CIT Pack** into a NeoForge 1.21.1 mod. The source pack is licensed; this repository and its build artifacts are intended for the owner's personal use only. Do not publish or redistribute the textures or resulting jar.

## Build

The supported build is the private GitHub Actions workflow in `.github/workflows/build.yml`. It uses Java 21, NeoForge `21.1.233`, and uploads the jar as a short lived private workflow artifact. The original ZIP is deliberately not included in the repository.

CIT entries are registered as namespaced blocks/items. Entries containing leaves use `LeavesBlock` and the Minecraft leaves block tag. Decorative foliage can be placed against floors, walls, and ceilings. Original CIT models and PNGs are retained for furniture and greenery.

All registered items are available in the `MizunoCraft Blocks` creative inventory tab. Decorative models use cutout rendering and do not occlude the surface beneath them.

Weapon and tool CIT variants are omitted from the registry. The chest variants are decorative blocks; a working inventory would require a block entity and separate behavior.

Non-foliage block selection and collision shapes are generated from model elements by `scripts/generate_shapes.py`. See `shape_report.txt` for simplified and fallback shapes. The build checks the generated data and all model references.

Textures are stored under `textures/block`, where the Minecraft block atlas discovers them. The original CIT ZIP is only an input to this private project and is not included in the jar.
# Ключ поворота (1.0.9)

Ключ находится во вкладке мода. Рецепт: три железных слитка и две палки в обычном верстаке.

## Импорт дополнительных паков

Новые ZIP остаются локальными и не попадают в Git. Для анализа и конвертации используется:

```text
python3 scripts/convert_resource_packs.py --report
python3 scripts/convert_resource_packs.py --apply
python3 scripts/integrate_converted_packs.py
```

Результат `--apply` находится в `build/converted_packs/`, отдельно для Ghoulcraft Furniture, Ghoulcraft Garden, Garden Breeze и Hananacraft. Скрипт читает OptiFine CIT JSON, копирует модели и текстуры, разрешает регистр путей и исключает модели, привязанные к дверям и люкам. В отчёте отдельно отмечены модели сидений, которые можно перевести в сущности с посадкой.

`integrate_converted_packs.py` переносит результат в ресурсы мода и создаёт список ID для четырёх вкладок: Ghoulcraft Furniture, Ghoulcraft Garden, Garden Breeze и Hananacraft. Конструктор мода регистрирует блоки, предметы и вкладки через `DeferredRegister` до подключения к `modEventBus`. Все импортированные декоративные блоки используют общий ключ поворота и сгенерированные voxel shapes.

Импорт и Actions приводят каждый PNG к квадрату 16×16, 32×32, 64×64 или 128×128. Для длинных лент анимации берётся первый кадр. Проверка сборки ограничивает собственные спрайты мода половиной площади атласа 4096×4096. Обычные JSON-модели Minecraft читают общий `blocks.png`; отдельный JSON-атлас не перенаправит их автоматически.

- ПКМ по боковой грани декоративного блока: повернуть по вертикали на 90°.
- Shift+ПКМ: наклонить на 90°.
- ПКМ по верхней или нижней грани: завалить набок на 90°.
- ПКМ ключом в воздух: переключить обычный режим и режим 45°. В режиме 45° ПКМ по боковой грани меняет угол по вертикали на 45°.

Положение сохраняется в состоянии блока. Листва и растения ключом не поворачиваются. Каркасы, добавленные поверх ванильной кровати, следуют её направлению; ключ действует на отдельные декоративные блоки.
