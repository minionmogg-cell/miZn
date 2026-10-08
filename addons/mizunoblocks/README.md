# Mizuno Blocks

Building-block addon for MizunoCraft 1.4.2. Source ZIPs are private inputs under `source-packs/` and are ignored; no ZIP is packaged in the JAR.

Registered content: 267 blocks, 13,133 vanilla block states (the state total is emitted from the runtime registry).

| Group | Blocks | States |
|---|---:|---:|
| Logs, stripped logs, planks | 36 | 84 |
| Slabs | 47 | 282 |
| Stairs | 41 | 3,280 |
| Doors | 13 | 832 |
| Trapdoors | 13 | 832 |
| Fences | 12 | 384 |
| Fence gates | 11 | 352 |
| Walls | 20 | 6,480 |
| Full stone/building blocks | 40 | 46 |
| Glass | 17 | 17 |
| Glass panes | 17 | 544 |

Outputs are registered in the core `stone`, `furniture`, and `glass` decor-workbench output tags and have no ordinary crafting recipes. Pale Oak and resin remain registered and creative-only when `perfectparitypg` is absent; the decor workbench can produce them when that backport is loaded. Functional blocks, biome-tinted blocks, ores, bedrock, and Nether/End terrain outside selected building variants are skipped. Basalt variants, nether-brick fence, and iron door/trapdoor are included.
