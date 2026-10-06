#!/usr/bin/env python3
"""Bake imported IDs into Java source so mod loading performs no file reads."""
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
IDS = (ROOT / 'src/main/resources/assets/mizunocraft/imported_ids.txt').read_text().splitlines()
JAVA = ROOT / 'src/main/java/com/personal/mizunocraft/MizunoCraft.java'
START = '            // BEGIN GENERATED IMPORTED IDS\n'
END = '            // END GENERATED IMPORTED IDS\n'
source = JAVA.read_text()
before, rest = source.split(START, 1)
_, after = rest.split(END, 1)
body = ''.join(f'            "{block_id}",\n' for block_id in IDS)
JAVA.write_text(before + START + body + END + after)
print(f'Baked {len(IDS)} imported IDs into Java source')
