#!/usr/bin/env python3
"""Copy animation metadata from a supplied private Ghoulcraft archive.

The archive is never committed. This is used by the local converter when the
licensed ZIP is present; CI validates the generated metadata already shipped.
"""
from pathlib import Path
import zipfile

ROOT = Path(__file__).resolve().parents[1]
ZIP = ROOT / '[Furniture] Ghoulcraft 10-20-20.zip'
OUT = ROOT / 'src/main/resources/assets/mizunocraft/textures/block'
PREFIX = 'ghoulcraft_furniture_'

def main():
    if not ZIP.is_file():
        print('Private source ZIP not present; shipped metadata was already generated.')
        return
    copied = 0
    with zipfile.ZipFile(ZIP) as archive:
        for name in archive.namelist():
            if not name.endswith('.png.mcmeta'):
                continue
            base = Path(name).name[:-11].removesuffix('.png')
            target = OUT / f'{PREFIX}{base}.png.mcmeta'
            if target.with_name(target.name.removesuffix('.mcmeta')).is_file():
                target.write_bytes(archive.read(name))
                copied += 1
    print(f'Copied {copied} animation metadata files')

if __name__ == '__main__':
    main()
