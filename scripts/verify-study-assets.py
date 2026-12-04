#!/usr/bin/env python3
"""Check the offline study-resource contract without Maven or a database."""
from collections import Counter, defaultdict
from hashlib import sha256
from pathlib import Path
import re
import xml.etree.ElementTree as ET

ROOT = Path(__file__).resolve().parents[1]
PRACTICE = ROOT / "src/main/resources/practice"
GUIDES = ROOT / "src/main/resources/practice-guides"
LABS = ROOT / "learning-labs"


def manifest(path):
    rows = [line for line in path.read_text(encoding="utf-8-sig").splitlines()
            if line and not line.startswith("#")]
    assert len(rows) == len(set(rows)), f"Duplicate path in {path}"
    return rows


def resource(root, name):
    path = (root / name).resolve()
    assert path.is_relative_to(root.resolve()), f"Path outside root: {name}"
    assert path.is_file() and path.stat().st_size > 0, f"Missing or empty: {path}"
    return path


def check_images(path, root):
    if path.suffix == ".svg":
        assert ET.parse(path).getroot().tag == "{http://www.w3.org/2000/svg}svg", path
    elif path.suffix == ".md":
        text = path.read_text(encoding="utf-8-sig")
        for image in re.findall(r"!\[[^\]]*\]\(([^)]+)\)", text):
            target = (path.parent / image).resolve()
            assert target.is_relative_to(root.resolve()) and target.is_file(), (path, image)


sources = defaultdict(list)
for row in manifest(PRACTICE / "catalog.tsv"):
    language, name = row.split("\t")
    sources[language].append(name)
    resource(PRACTICE / language, name)
assert len(sources) == 14
assert sum(map(len, sources.values())) == 1037

for language, count, guide_count, diagram_count in [
        ("java21", 244, 86, 27), ("typescript", 125, 69, 4)]:
    assert len(sources[language]) == count
    pack = GUIDES / language
    assets = manifest(pack / "catalog.txt")
    counts = Counter(Path(name).suffix for name in assets)
    assert counts == {".md": guide_count, ".svg": diagram_count}, counts
    for name in assets:
        check_images(resource(pack, name), pack)
    for name in sources[language]:
        source = Path(name)
        guide = (source.parent / "BUILD_ORDER.md").as_posix()
        assert guide in assets, (language, name)
        assert source.name in resource(pack, guide).read_text(encoding="utf-8"), (language, name)
    print(f"{language}: {count} sources, {guide_count} guides, {diagram_count} diagrams")

labs = manifest(LABS / "catalog.txt")
for name in labs:
    check_images(resource(LABS, name), LABS)
for unit in sorted((LABS / "postgresql18/units").iterdir()):
    if unit.is_dir():
        assert f"postgresql18/units/{unit.name}/exercise.sql" in labs
assert len(list((LABS / "postgresql18/units").glob("*/exercise.sql"))) == 9
assert len(list((LABS / "spring-boot4/projects").glob("*/pom.xml"))) == 5
assert "spring-boot4/pom.xml" in labs
shots = LABS / "javaFX21/screenshots"
sums = manifest(shots / "SHA256SUMS.txt")
assert len(sums) == 8
for line in sums:
    digest, name = line.split(None, 1)
    path = resource(shots, name)
    assert path.read_bytes().startswith(b"\x89PNG\r\n\x1a\n"), name
    assert sha256(path.read_bytes()).hexdigest() == digest, name
    assert f"javaFX21/screenshots/{name}" in labs
print(f"Learning labs: {len(labs)} resources, 10 SQL units, 6 Spring projects, 8 original PNGs")
print("Offline asset manifest checks passed")
