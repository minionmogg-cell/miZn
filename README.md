# MizunoCraft (private NeoForge conversion)

This project converts the supplied **Mizuno's 16 Craft CIT Pack** into a NeoForge 1.21.1 mod. The source pack is licensed; this repository and its build artifacts are intended for the owner's personal use only. Do not publish or redistribute the textures or resulting jar.

## Build

The supported build is the private GitHub Actions workflow in `.github/workflows/build.yml`. It uses Java 21, NeoForge `21.1.233`, and uploads the jar as a short lived private workflow artifact. The original ZIP is deliberately not included in the repository.

CIT entries are registered as namespaced blocks/items. Entries containing leaves use `LeavesBlock` and the Minecraft leaves block tag. Decorative foliage can be placed against floors, walls, and ceilings. Original CIT models and PNGs are retained for furniture and greenery.

All registered items are available in the `MizunoCraft Blocks` creative inventory tab. Decorative models use cutout rendering and do not occlude the surface beneath them.

Weapon and tool CIT variants are omitted from the registry. The chest variants are decorative blocks; a working inventory would require a block entity and separate behavior.

Non-foliage block selection and collision shapes are generated from model elements by `scripts/generate_shapes.py`. See `shape_report.txt` for simplified and fallback shapes. The build checks the generated data and all model references.

Textures are stored under `textures/block`, where the Minecraft block atlas discovers them. The original CIT ZIP is only an input to this private project and is not included in the jar.
