"""Prepare a reviewable deletion proposal; never remove assets."""
import hashlib
import json
import re
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
ASSETS = ROOT / 'src/main/resources/assets/mizunocraft'
SOURCE = (ROOT / 'src/main/java/com/personal/mizunocraft/MizunoCraft.java').read_text()
IDS = set(re.findall(r'BLOCKS\.register\("([^"]+)"', SOURCE))
MODELS = {p.stem: json.loads(p.read_text()) for p in (ASSETS / 'models/block').glob('*.json')}
FLORA = re.compile(r'leaves|leaf|vine|fern|grass|flower|bush|sapling|allium|bluet|orchid|dandelion|tulip|daisy|lilac|lily_of_the_valley|peony|poppy|rose|bamboo|cactus|nether_wart|glow_berries|sweet_berries')
EXPLICIT = [
    ('egg', 'egg_1'),
    ('enchanted_golden_apple', 'enchanted_golden_apple_0'),
    ('golden_apple', 'golden_apple_0'),
    ('apple', 'apple_0'),
    ('carrot', 'carrot_0'),
    ('beetroot', 'beetroot_0'),
    ('potato', 'potato_0'),
]


def resolved(name):
    textures = {}
    elements = None
    seen = set()
    while name in MODELS and name not in seen:
        seen.add(name)
        model = MODELS[name]
        textures = model.get('textures', {}) | textures
        if elements is None and 'elements' in model:
            elements = model['elements']
        parent = model.get('parent', '')
        name = parent.split('/', 1)[1] if parent.startswith('mizunocraft:block/') else ''
    return textures, elements or []


def texture_fingerprints(name):
    textures, _ = resolved(name)
    result = set()
    for value in textures.values():
        if not isinstance(value, str) or value.startswith('#'):
            continue
        if value.startswith('mizunocraft:'):
            path = ASSETS / 'textures' / (value.split(':', 1)[1] + '.png')
            result.add(hashlib.sha256(path.read_bytes()).hexdigest() if path.is_file() else value)
        else:
            result.add(value)
    return result


def translated_only(base, alternate):
    _, a = resolved(base)
    _, b = resolved(alternate)
    if len(a) != len(b) or not a:
        return False
    delta = None
    for first, second in zip(a, b):
        if first.get('rotation') != second.get('rotation'):
            return False
        for key in ('from', 'to'):
            current = tuple(round(second[key][i] - first[key][i], 4) for i in range(3))
            if delta is None:
                delta = current
            elif current != delta:
                return False
    return True


def difference(base, alternate, placement=False):
    if texture_fingerprints(base) != texture_fingerprints(alternate):
        return 'ДА — есть другие текстуры или дополнительные детали'
    if translated_only(base, alternate):
        return 'НЕТ — та же модель с переносом по координатам'
    if resolved(base)[1] == resolved(alternate)[1]:
        return 'НЕТ — геометрия и текстуры совпадают'
    if placement:
        return 'ТОЛЬКО ПОЛОЖЕНИЕ — те же текстуры, иной угол/способ установки'
    return 'ДА — геометрия/раскладка отличается при тех же текстурах'


lines = [
    'ПРЕДЛОЖЕНИЕ К УДАЛЕНИЮ — ничего из этого файла пока не удалено.',
    'Внешний вид оценён по JSON-геометрии и содержимому PNG; окончательная проверка — в игре.',
    'Слова ДА/НЕТ относятся к визуальному отличию от оставляемого блока.',
    '',
    '1. Названные пользователем предметы: один обычный блок на предмет',
]
proposed = set()
for family, keep in EXPLICIT:
    members = sorted(x for x in IDS if re.fullmatch(re.escape(family) + r'_[0-9]+[a-z]?(?:_(?:top|wall))?', x))
    if keep not in members:
        raise ValueError(f'No selected keeper: {keep}')
    lines.append(f'[{family}] оставить {keep}')
    for alternate in members:
        if alternate == keep:
            continue
        proposed.add(alternate)
        lines.append(f'  удалить {alternate} — {difference(keep, alternate, alternate.endswith(("_top", "_wall")))}')

lines += ['', '2. Дополнительные варианты Top/Wall с тем же набором PNG']
for alternate in sorted(IDS):
    if not alternate.endswith(('_top', '_wall')) or alternate in proposed or FLORA.search(alternate):
        continue
    base = alternate.rsplit('_', 1)[0]
    if base not in IDS or base in proposed or texture_fingerprints(base) != texture_fingerprints(alternate):
        continue
    proposed.add(alternate)
    lines.append(f'[{base}] оставить {base}; удалить {alternate} — {difference(base, alternate, True)}')

lines += ['', '3. Суффиксы a/b с тем же набором PNG (изменение геометрии отмечено)']
visually_distinct = []
for alternate in sorted(IDS):
    match = re.fullmatch(r'(.*_[0-9]+)[a-z]', alternate)
    if not match or alternate in proposed or FLORA.search(alternate):
        continue
    base = match.group(1)
    if base not in IDS or base in proposed or texture_fingerprints(base) != texture_fingerprints(alternate):
        continue
    if not difference(base, alternate).startswith('НЕТ'):
        visually_distinct.append((base, alternate))
        continue
    proposed.add(alternate)
    lines.append(f'[{base}] оставить {base}; удалить {alternate} — {difference(base, alternate)}')

lines += ['', 'Похожие имена, но разная геометрия — в удаление НЕ включены']
for base, alternate in visually_distinct:
    lines.append(f'  сохранить {base} и {alternate} — {difference(base, alternate)}')

# Both files refer to the same cake model and texture, though cake_0 differs.
if 'cake_0a' in IDS and 'cake_0b' in IDS and 'cake_0b' not in proposed:
    proposed.add('cake_0b')
    lines += ['', '4. Одинаковые модели без пары base/a', f'[cake_0a] оставить cake_0a; удалить cake_0b — {difference("cake_0a", "cake_0b")}']

trapdoors = sorted(x for x in IDS if 'trapdoor' in x)
lines += ['', '5. ЛЮКИ — удалить все, оставляемого блока нет']
for block_id in trapdoors:
    proposed.add(block_id)
    lines.append(f'  удалить {block_id} — варианты пород/конструкции могут визуально отличаться')

lines += [
    '',
    f'ИТОГО предложено к удалению: {len(proposed)} зарегистрированных блоков, в том числе {len(trapdoors)} люков.',
    'Не включены: листва и растения; bed_* до согласования задачи о кроватях; явно разные картины, мебель и прочие самостоятельные дизайны.',
    'Варианты Top/Wall с другой текстурой вне названных семейств тоже сохранены — они могут содержать дополнительные детали.',
]
(ROOT / 'duplicates_list.txt').write_text('\n'.join(lines) + '\n')
print(f'Proposed removals: {len(proposed)}; trapdoors: {len(trapdoors)}')
