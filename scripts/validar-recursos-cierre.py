"""Comprueba las nuevas referencias sin aplicar plantillas antiguas a fuentes humanas."""
import hashlib, json
from pathlib import Path
repo=Path(__file__).resolve().parents[1]
base=repo/'src/main/resources/practice'
scripts=repo/'scripts'
rows=json.loads((scripts/'cierre-recursos.json').read_text(encoding='utf-8'))
paths=[r['path'] for r in rows]
assert len(paths)==len(set(paths))==len(set(p.casefold() for p in paths))
assert set(paths)==set((scripts/'cierre-recursos.tsv').read_text(encoding='utf-8').splitlines())
catalog_lines=[line.replace('\t','/',1) for line in (base/'catalog.tsv').read_text(encoding='utf-8').splitlines() if line and not line.startswith('#')]
catalog=set(catalog_lines)
assert len(catalog)==len(catalog_lines)==len(set(p.casefold() for p in catalog))
assert len(catalog)==2122+len(paths)
assert set(paths)<=catalog
actual={p.relative_to(base).as_posix() for p in base.rglob('*') if p.is_file() and p.name!='catalog.tsv'}
assert actual==catalog,(actual-catalog,catalog-actual)
for r in rows:
    p=base/r['path']
    assert p.resolve().is_relative_to(base.resolve()) and p.is_file(),r
    data=p.read_bytes()
    assert data.strip(),r
    # Git clients may translate line endings. Accept only that reversible
    # checkout transformation, not a modification of source text.
    versions={data,data.replace(b'\r\n',b'\n')}
    if 'sha256' in r: assert any(hashlib.sha256(v).hexdigest()==r['sha256'] for v in versions),r
    if 'git_blob' in r:
        assert any(hashlib.sha1(b'blob '+str(len(v)).encode()+b'\0'+v).hexdigest()==r['git_blob'] for v in versions),r
print(f'OK: {len(rows)} recursos incorporados; {len(catalog)} referencias de catálogo.')
