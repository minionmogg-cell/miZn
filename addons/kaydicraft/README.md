# Kaydicraft 0.2.0

This release contains only the Kaydicraft shutters, window frames and stair/banister railings:

- 55 shutter variants and 32 window-frame pieces are placeable on a horizontal wall face;
- 60 banister and stair-railing pieces retain eight yaw states for floor placement;
- collision and selection shapes are built from every visible model element;
- a wall piece checks that its back support face remains sturdy and drops normally when broken.

`mizunoblocks` is an optional dependency. Kaydicraft keeps its own recovered textures so the addon works by itself; when Mizuno Blocks is installed, models may refer to its material names/textures through the normal resource namespace. If it is absent, vanilla-compatible local textures are used.

The old furniture, bath, rugs, paintings, cupboards and other Kaydicraft content was removed from the 0.2.0 jar.
