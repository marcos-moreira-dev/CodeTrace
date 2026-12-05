"""Report compact CSS in tracked teaching references, without rewriting any source."""
from pathlib import Path
import re
import subprocess

# Remove comment/string contents but preserve their line boundaries.
# This is a formatting heuristic, not a CSS validator.
LITERAL = re.compile(r"/\*[\s\S]*?\*/|\"(?:\\.|[^\"\\])*\"|'(?:\\.|[^'\\])*'")
INLINE_RULE = re.compile(r"^[^{}]*\{[^{}]+\}")
MULTIPLE_DECLARATIONS = re.compile(r"^\s*[^;{}]+;[^;{}]+;")

def mask(match):
    return "".join("\n" if ch == "\n" else " " for ch in match.group())

def audit(path):
    original = path.read_text(encoding="utf-8-sig")
    visible = LITERAL.sub(mask, original)
    for number, line in enumerate(visible.splitlines(), 1):
        reasons = []
        if line.startswith("\t"):
            reasons.append("leading tab")
        if INLINE_RULE.search(line):
            reasons.append("compact rule")
        if MULTIPLE_DECLARATIONS.search(line):
            reasons.append("multiple declarations")
        if reasons:
            yield number, ", ".join(reasons)

paths = subprocess.check_output(
    ["git", "ls-files", "-z", "--", "*.css"]).decode("utf-8").split("\0")
paths = [Path(p) for p in paths if p and not p.startswith("src/main/resources/css/")]
total = 0
for path in paths:
    findings = list(audit(path))
    for line, reason in findings:
        print(f"{path}:{line}: {reason}")
    total += len(findings)
print(f"CSS audit: {len(paths)} tracked files; {total} formatting candidates.")
print("Review findings manually before changing CSS; no source files modified.")
