"""Import only successful browser-matrix outputs; no screenshots are synthesized."""
import hashlib
import json
import pathlib
import shutil
import struct
import sys

root = pathlib.Path("angular-labs")
source = pathlib.Path(sys.argv[1])
commit = sys.argv[2]
run = sys.argv[3]
projects = sorted(p for p in root.iterdir() if p.is_dir() and (p / "package.json").is_file())
if len(projects) != 16:
    raise SystemExit("Expected exactly sixteen independent projects")

manifest = (root / "catalog.txt").read_text(encoding="utf-8").splitlines()
paths = set(manifest)
hashes = []
for project in projects:
    artifact = source / f"angular-{project.name}-evidence"
    lock = artifact / "package-lock.json"
    if not lock.is_file():
        raise SystemExit(f"Missing lockfile for {project.name}")
    pkg = json.loads((project / "package.json").read_text(encoding="utf-8"))
    pinned = json.loads(lock.read_text(encoding="utf-8"))
    for key in ("dependencies", "devDependencies"):
        if pinned["packages"][""].get(key, {}) != pkg.get(key, {}):
            raise SystemExit(f"Lockfile does not match declared dependencies: {project.name}")
    shutil.copyfile(lock, project / "package-lock.json")
    paths.add(f"{project.name}/package-lock.json")

    images = sorted((artifact / "capturas").glob("*.png"))
    if not {"escritorio.png", "movil.png"}.issubset(p.name for p in images):
        raise SystemExit(f"Missing real responsive captures: {project.name}")
    for image in images:
        data = image.read_bytes()
        if len(data) < 100 or data[:8] != b"\x89PNG\r\n\x1a\n":
            raise SystemExit(f"Not a PNG: {image}")
        width, height = struct.unpack(">II", data[16:24])
        if image.name == "escritorio.png" and (width != 1440 or height < 900):
            raise SystemExit(f"Unexpected desktop dimensions: {image}")
        if image.name == "movil.png" and (width != 390 or height < 844):
            raise SystemExit(f"Unexpected mobile dimensions: {image}")
        relative = f"{project.name}/capturas/{image.name}"
        shutil.copyfile(image, root / relative)
        paths.add(relative)
        hashes.append(f"{hashlib.sha256(data).hexdigest()}  {relative}")
    readme = project / "capturas" / "README.md"
    readme.write_text(
        "# Capturas auténticas\n\n"
        f"Chromium, ejecución GitHub Actions {run}, commit {commit}. "
        "Capturas de una aplicación ejecutada; no son maquetas.\n\n"
        + "\n\n".join(f"![{p.stem}]({p.name})" for p in images) + "\n",
        encoding="utf-8",
    )
(root / "CAPTURAS-SHA256.txt").write_text("\n".join(hashes) + "\n", encoding="utf-8")
paths.add("CAPTURAS-SHA256.txt")
(root / "catalog.txt").write_text("GUIA.md\n" + "\n".join(sorted(paths - {"GUIA.md"})) + "\n", encoding="utf-8")
guide = root / "GUIA.md"
guide.write_text(
    guide.read_text(encoding="utf-8").replace(
        "Pendientes las verificaciones finales y la incorporación de lockfiles y capturas a la distribución.",
        f"Los 16 proyectos aprobaron en la ejecución {run}; esta colección incorpora {len(hashes)} capturas originales y 16 lockfiles. Abre capturas/README.md dentro de cada proyecto para consultarlas."
    ).replace("npm install", "npm ci"), encoding="utf-8")
print(f"Imported {len(hashes)} original PNGs and {len(projects)} lockfiles")
