"""Persist only validated teaching assets, not an old checkout or private keys."""
from pathlib import Path, PurePosixPath
import hashlib
import re
import json
import sys

def digest(path):
    return hashlib.sha256(path.read_bytes()).hexdigest()

def safe(root, name):
    p=PurePosixPath(name)
    assert not p.is_absolute() and ".." not in p.parts and "\\" not in name and ":" not in name
    target=root / p
    assert target.resolve().is_relative_to(root.resolve()), name
    return target

def merge(root, source, manifest, count, permitted, generated):
    paths=set((root/"catalog.txt").read_text(encoding="utf-8").splitlines())
    sums=(source/manifest).read_text(encoding="utf-8").splitlines()
    assert len(sums)==count
    copied=set()
    for line in sums:
        sha,name=line.split("  ",1)
        assert re.fullmatch(r"[a-f0-9]{64}",sha) and permitted(name),name
        assert name not in copied,name
        src=safe(source,name)
        assert src.is_file() and digest(src)==sha,name
        dst=safe(root,name)
        dst.parent.mkdir(parents=True,exist_ok=True)
        dst.write_bytes(src.read_bytes())
        copied.add(name)
    for name in generated:
        src=safe(source,name)
        dst=safe(root,name)
        assert src.is_file(),name
        dst.parent.mkdir(parents=True,exist_ok=True)
        dst.write_bytes(src.read_bytes())
        copied.add(name)
    (root/manifest).write_bytes((source/manifest).read_bytes())
    copied.add(manifest)
    paths.update(copied)
    (root/"catalog.txt").write_text("GUIA.md\n"+"\n".join(sorted(paths-{"GUIA.md",""}))+"\n",encoding="utf-8")
    print(root, len(copied), "approved assets;",len(paths),"catalog entries")

def factura(name):
    return bool(re.fullmatch(r"03-angular/(package-lock\.json|capturas/[a-z-]+\.(png|pdf|xml))",name)
        or re.fullmatch(r"04-normativa-sri/evidencias/([a-z-]+\.xml|VALIDACION\.json)",name))

def angular(name):
    return bool(re.fullmatch(r"\d{2}-[a-z-]+/capturas/[a-zA-Z0-9_-]+\.png",name))

def check_lock(root, src, relative):
    pkg=json.loads((root/relative/"package.json").read_text(encoding="utf-8"))
    lock=json.loads((src/relative/"package-lock.json").read_text(encoding="utf-8"))
    for key in ("dependencies","devDependencies"):
        assert pkg.get(key,{})==lock["packages"][""].get(key,{}),relative

f=Path("facturador-ecuador")
fs=Path(sys.argv[1])
a=Path("angular-labs")
ags=Path(sys.argv[2])
check_lock(f,fs,"03-angular")
projects=sorted(p.name for p in a.iterdir() if (p/"package.json").is_file())
assert len(projects)==16
generated=[]
for p in projects:
    check_lock(a,ags,p)
    generated.extend([p+"/package-lock.json",p+"/capturas/README.md"])
merge(f,fs,"EVIDENCIAS-SHA256.txt",31,factura,["03-angular/capturas/README.md","04-normativa-sri/evidencias/README.md"])
merge(a,ags,"CAPTURAS-SHA256.txt",48,angular,generated+["GUIA.md"])
