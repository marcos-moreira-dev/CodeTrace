"""Verify the committed offline references without downloading old CI artifacts."""
from pathlib import Path
import hashlib
import json
import re
import struct

def verify(root,manifest,expected_count,expected_entries):
    catalog=(root/"catalog.txt").read_text(encoding="utf-8").splitlines()
    assert catalog[0]=="GUIA.md"
    assert len(catalog)>=expected_entries and len(catalog)==len(set(catalog))
    for name in catalog:
        p=(root/name).resolve()
        assert p.is_relative_to(root.resolve()) and p.is_file(),name
    sums=(root/manifest).read_text(encoding="utf-8").splitlines()
    assert len(sums)==expected_count
    seen=set()
    for line in sums:
        sha,name=line.split("  ",1)
        assert re.fullmatch(r"[a-f0-9]{64}",sha) and name in catalog and name not in seen,name
        seen.add(name)
        data=(root/name).read_bytes()
        assert hashlib.sha256(data).hexdigest()==sha,name
        if name.endswith(".png"):
            assert data[:8]==b"\x89PNG\r\n\x1a\n",name
            w,h=struct.unpack(">II",data[16:24])
            assert w in (390,768,1440) and h>=844,name
    print(root,len(catalog),"references;",len(sums),"hashes verified")

def lock(folder):
    pkg=json.loads((folder/"package.json").read_text(encoding="utf-8"))
    pinned=json.loads((folder/"package-lock.json").read_text(encoding="utf-8"))
    for key in ("dependencies","devDependencies"):
        assert pkg.get(key,{})==pinned["packages"][""].get(key,{}),folder

f=Path("facturador-ecuador")
a=Path("angular-labs")
verify(f,"EVIDENCIAS-SHA256.txt",31,183)
verify(a,"CAPTURAS-SHA256.txt",48,384)
lock(f/"03-angular")
projects=[p for p in a.iterdir() if (p/"package.json").is_file()]
assert len(projects)==16
for p in projects:
    lock(p)
print("17 dependency locks verified against declared dependencies")
