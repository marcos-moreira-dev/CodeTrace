#!/usr/bin/env python3
"""Static, read-only inventory of QA resource producers; not a deletion plan."""
import argparse
import json
import re
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
PATTERNS = {
    "temporary_creation": r"\b(?:Files\s*\.\s*createTemp(?:File|Directory)|File\s*\.\s*createTempFile)\s*\(",
    "junit_tempdir": r"@(?:org\.junit\.jupiter\.api\.io\.)?TempDir\b",
    "preferences": r"\b(?:Preferences\s*\.\s*(?:userRoot|systemRoot|userNodeForPackage|systemNodeForPackage)|AppSettings\s*\.\s*load)\s*\(",
    "default_store": r"\bnew\s+(?:BuiltInLibrary|ProjectCommandStore)\s*\(\s*\)",
    "system_paths": r'"(?:user\.home|java\.io\.tmpdir|java\.util\.prefs\.userRoot)"',
    "deferred_cleanup": r"\.deleteOnExit\s*\(",
    "explicit_export": r'codetrace\.[A-Za-z]+Export',
    "property_mutation": r"\bSystem\s*\.\s*(?:setProperty|clearProperty)\s*\(",
}
def main():
    parser = argparse.ArgumentParser()
    parser.add_argument("--output", required=True, type=Path)
    args = parser.parse_args()
    tests = sorted((ROOT / "src/test/java").rglob("*.java"))
    rows = []
    counts = {key: 0 for key in PATTERNS}
    for file in tests:
        content = file.read_text(encoding="utf-8")
        hits = []
        for category, pattern in PATTERNS.items():
            for match in re.finditer(pattern, content):
                hits.append({"category": category, "line": content.count("\n", 0, match.start()) + 1})
                counts[category] += 1
        if hits:
            rows.append({"file": file.relative_to(ROOT).as_posix(), "hits": sorted(hits, key=lambda x: x["line"])})
    report = {
        "scope": "Java test sources only; lexical indicators, including possible comments; no runtime ownership or deletion inference",
        "files_scanned": len(tests), "files_with_indicators": len(rows),
        "counts": counts, "files": rows,
    }
    output = args.output
    if not output.is_absolute():
        output = ROOT / output
    output.parent.mkdir(parents=True, exist_ok=True)
    output.write_text(json.dumps(report, indent=2, ensure_ascii=False) + "\n", encoding="utf-8")
    print(f"Scanned {len(tests)} Java QA sources, {len(rows)} with resource indicators.")
if __name__ == "__main__":
    main()
