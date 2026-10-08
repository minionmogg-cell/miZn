# Kaydicraft 1.4.5 shutter source inventory

| Group | JSON models | Examples | Bounds (min..max) |
|---|---:|---|---|
| `narrowshutters` | 33 | `narrowshutterbot_oak`, `narrowshuttersmall_oak`, `narrowshutter_oak` | `(-7,0,-1)..(23,32,1)` |
| `shutters/left` | 11 | `oak_l_shutters`, `birch_l_shutters` | `(1,0,0)..(16,32,1)` |
| `shutters/right` | 11 | `oak_r_shutters`, `birch_r_shutters` | `(1,0,0)..(16,32,1)` |

Total source models: **55**. The pack has `heartshutters` textures (11 PNGs) but no corresponding JSON model or CIT entry, so there is no heart geometry to preview or register. The current 147-block addon therefore contains all 55 shutter models that actually exist, plus 32 window frames and 60 rails.

The preview uses one oak representative for each available kind. `small` and ordinary shutters are translated by Y=-16 only for preview placement; source geometry and registered models are unchanged.
