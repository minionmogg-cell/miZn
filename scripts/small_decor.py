"""Stable build-time classification of tabletop props eligible for three face positions."""
import re

# Restrict to object names, not signs, shelves or furniture named after an object.
OBJECT = re.compile(r'(?:^|_)(?:apple|bread|carrot|potato|beetroot|cookie|cake|egg|bottle|bucket|book|hide|leather|sword|pickaxe|axe|hoe|shovel|spear|bow|shield|fish|meat|soup|stew|potion|jar|cup|mug|bowl|plate|seed|pepper|berry|grape|pear|orange|banana|cherry|lemon|lime|peach|plum|coconut|candy|chocolate|teapot|spoon|fork|knife|scroll|map|paper|quill|ink|coin|gem|crystal)(?:_|[0-9]|$)')
EXCLUDE = re.compile(r'(?:^|_)(?:sign|shelf|cabinet|table|chair|bench|display|rack|crate|barrel|basket|plant|flower|leaf|leaves)(?:_|[0-9]|$)')

def is_small(block_id):
    # Color words (orange/lime) are not fruit when naming a frame or cloth.
    # These use ModelShapeBlock's yaw only, with no SmallModelShapeBlock.FACE.
    if block_id.endswith('_tablecloth') or block_id.startswith((
            'ghoulcraft_furniture_canopy_', 'ghoulcraft_furniture_bed_iron',
            'ghoulcraft_furniture_bunkbed_', 'ghoulcraft_furniture_logbed_')):
        return False
    raw = re.sub(r'^(?:ghoulcraft_furniture|ghoulcraft_garden|garden_breeze|hananacraft)_', '', block_id)
    return bool(OBJECT.search(raw)) and not EXCLUDE.search(raw)
