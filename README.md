# MizunoCraft (private NeoForge conversion)

This project converts the supplied **Mizuno's 16 Craft CIT Pack** into a NeoForge 1.21.1 mod. The source pack is licensed; this repository and its build artifacts are intended for the owner's personal use only. Do not publish or redistribute the textures or resulting jar.

## Build

The supported build is the private GitHub Actions workflow in `.github/workflows/build.yml`. It uses Java 21, NeoForge `21.1.233`, and uploads the jar as a short lived private workflow artifact. The original ZIP is deliberately not included in the repository.

CIT entries are registered as namespaced blocks/items. Entries containing leaves use `LeavesBlock` with cutout compatible models and are only placeable from the top face; wall and ceiling placement is rejected. Vine and other foliage entries use cross models and the extracted CIT PNGs.

All registered items are available in the `MizunoCraft Blocks` creative inventory tab. Decorative models use cutout rendering and do not occlude the surface beneath them.
