# Hearthwild — stage 0/1 handoff

Новый объём проекта утверждён: только три класса сущностей (один вариантный класс коров, Shiba Inu, Fat Cat), 20 еды/напитков, яйца призыва, creative tab, lang и cherry_grove spawn. Блоки, мебель, декор, верстак и cabinet полностью исключены.

Выбрано название: Hearthwild (`hearthwild`, `com.personal.hearthwild`).

Этап 1 подготовлен в отдельной чистой папке `standalone/hearthwild/`; добавлен отдельный workflow `.github/workflows/hearthwild.yml`. Каркас использует Minecraft 1.21.1, NeoForge 21.1.233 и GeckoLib 4.7.7 из официального Cloudsmith Maven. Stage 1 намеренно не регистрирует блоки, сущности или предметы. Приватный исходный ZIP не копируется в проект и проверяется как отсутствующий в CI.

Этап 0 проанализировал: пять вариантов cow, shiba geo/animation/behavior, fat_cat geo/animation/behavior, 33 fat_cat item entries (11 пород × adult/baby/обычный item form), 20 food/drink candidates, textures, sounds и Bedrock controller/Molang conversion points. Bedrock controllers/properties/events не копируются как Java API; состояния будут реализованы через NeoForge/vanilla entity data и GeckoLib controllers.

Рабочий репозиторий для нового проекта: `Rewombed/addons-to-mod`. В старом MizunoCraft checkout ничего для нового объёма не использовать.

Стоп после этапа 1. Следующий этап — Shiba Inu sample — только после пользовательского ОК.

Этап полной реализации: Actions run 38081292946 прошёл compile, verify, dedicated server smoke и artifact upload. JAR `Hearthwild-0.1.0.jar` скачан в `build/hearthwild-complete/`; `unzip -t` прошёл. В репозитории запушены сущности, GeckoLib resources/renderers, 20 food/drink registrations, models/recipes, creative tab, spawn data и spawn eggs. Требуется дальнейший игровой review поведения и визуала.
