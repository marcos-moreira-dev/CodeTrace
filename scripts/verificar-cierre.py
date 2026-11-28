#!/usr/bin/env python3
"""Verifica las 498 unidades de cierre, sin modificar las fuentes del repositorio."""
import argparse
import hashlib
import json
import os
import re
import shutil
import subprocess
import sys
import tempfile
from collections import Counter
from concurrent.futures import ThreadPoolExecutor, as_completed
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
MANIFEST = ROOT / "scripts/cierre-unidades.json"
LANGUAGES = ("c", "cpp", "csharp", "python", "typescript")
ENV = {**os.environ, "PYTHONUTF8": "1", "PYTHONDONTWRITEBYTECODE": "1",
       "DOTNET_SYSTEM_GLOBALIZATION_INVARIANT": "1",
       "DOTNET_CLI_TELEMETRY_OPTOUT": "1", "DOTNET_NOLOGO": "1"}
UTF8_BOOTSTRAP = """using System;
using System.IO;
using System.Text;
using System.Runtime.CompilerServices;
internal static class AuditUtf8 {
    [ModuleInitializer]
    internal static void Initialize() {
        var utf8 = new UTF8Encoding(false);
        Console.SetOut(new StreamWriter(Console.OpenStandardOutput(), utf8) { AutoFlush = true });
        Console.SetError(new StreamWriter(Console.OpenStandardError(), utf8) { AutoFlush = true });
        Console.SetIn(new StreamReader(Console.OpenStandardInput(), utf8));
    }
}
"""

def normalize(value):
    return value.replace("\r\n", "\n").rstrip("\n")

def invoke(command, directory, stdin="", timeout=180):
    result = subprocess.run([str(x) for x in command], cwd=directory,
                            input=stdin.encode("utf-8"), capture_output=True,
                            timeout=timeout, env=ENV)
    return {"codigo": result.returncode,
            "stdout": result.stdout.decode("utf-8", "replace"),
            "stderr": result.stderr.decode("utf-8", "replace")}

def version(exe):
    if not exe:
        return None
    try:
        result = invoke([exe, "--version"], ROOT, timeout=15)
        return (result["stdout"] or result["stderr"]).splitlines()[0]
    except Exception:
        return None

def sdk10(dotnet):
    if not dotnet:
        return None
    try:
        result = invoke([dotnet, "--list-sdks"], ROOT, timeout=30)
        versions = re.findall(r"(?m)^(10\.0\.\d+)\s", result["stdout"])
        return max(versions, key=lambda x: tuple(map(int, x.split(".")))) if versions else None
    except Exception:
        return None

def read_source(base, name, expected):
    source = (base / name).resolve()
    if not source.is_relative_to(base) or not source.is_file():
        raise ValueError("Ruta de fuente no válida: " + name)
    data = source.read_bytes()
    for candidate in (data, data.replace(b"\r\n", b"\n")):
        if hashlib.sha256(candidate).hexdigest() == expected:
            return candidate
    raise ValueError("Huella SHA-256 diferente: " + name)

def audit(unit, tools, sdk):
    language = unit["lenguaje"]
    main = unit["principal"]
    row = {"unidad": unit["carpeta"] + "/" + main, "lenguaje": language,
           "estado": "PENDIENTE", "esperado": unit["salida"], "obtenido": ""}
    try:
        base = (ROOT / unit["carpeta"]).resolve()
        practice = (ROOT / "src/main/resources/practice").resolve()
        if not base.is_relative_to(practice):
            raise ValueError("Carpeta fuera de la biblioteca")
        files = {name: read_source(base, name, unit["sha256"][name])
                 for name in unit["archivos"]}
        required = {"c": ("gcc",), "cpp": ("g++",), "csharp": ("dotnet",),
                    "python": (), "typescript": ("node", "tsc")}[language]
        absent = [name for name in required if not tools[name]]
        if language == "csharp" and not sdk:
            absent.append("SDK .NET 10")
        if absent:
            row.update(estado="HERRAMIENTA_AUSENTE", detalle=", ".join(absent))
            return row
        with tempfile.TemporaryDirectory(prefix="ct-") as temp:
            directory = Path(temp)
            for name, data in files.items():
                target = (directory / name).resolve()
                if not target.is_relative_to(directory.resolve()):
                    raise ValueError("Ruta de destino insegura")
                target.parent.mkdir(parents=True, exist_ok=True)
                target.write_bytes(data)
            build = None
            if language in ("c", "cpp"):
                ext, standard, compiler = (".c", "c23", "gcc") if language == "c" else (".cpp", "c++23", "g++")
                build = [tools[compiler], "-std=" + standard, "-Wall", "-Wextra",
                         "-Wpedantic", "-Werror", "-finput-charset=UTF-8", "-fexec-charset=UTF-8",
                         *[name for name in files if name.endswith(ext)], "-o", "audit.exe"]
                if language == "c":
                    build.append("-lm")
                execute = [directory / "audit.exe"]
            elif language == "typescript":
                tsc = Path(tools["tsc"])
                # npm's Windows shim lives alongside the actual compiler.
                js = tsc.parent / "node_modules/typescript/bin/tsc"
                prefix = [tools["node"], js] if js.is_file() else [tools["tsc"]]
                build = [*prefix, "--strict", "--target", "ES2022", "--module", "commonjs", main]
                execute = [tools["node"], Path(main).with_suffix(".js")]
            elif language == "python":
                for name, data in files.items():
                    if name.endswith(".py"):
                        compile(data, name, "exec")
                row["sintaxis"] = "OK"
                execute = [sys.executable, main]
            else:
                project = next(name for name in files if name.endswith(".csproj"))
                (directory / "global.json").write_text(
                    json.dumps({"sdk": {"version": sdk, "rollForward": "disable"}}), encoding="utf-8")
                (directory / "NuGet.Config").write_text(
                    "<configuration><packageSources><clear /></packageSources></configuration>",
                    encoding="utf-8")
                # Only the temporary audit copy receives this UTF-8 adapter.
                (directory / "AuditUtf8.cs").write_text(UTF8_BOOTSTRAP, encoding="utf-8")
                build = [tools["dotnet"], "build", project, "-c", "Release",
                         "--nologo", "-v", "quiet", "-p:NuGetAudit=false", "-o", "audit-bin"]
                execute = [tools["dotnet"], Path("audit-bin") / (Path(project).stem + ".dll")]
            if build:
                row["compilacion"] = invoke(build, directory)
                if row["compilacion"]["codigo"]:
                    row["estado"] = "ERROR_COMPILACION"
                    return row
            row["ejecucion"] = invoke(execute, directory, unit.get("entrada", ""), timeout=30)
            row["obtenido"] = normalize(row["ejecucion"]["stdout"])
            if row["ejecucion"]["codigo"]:
                row["estado"] = "ERROR_EJECUCION"
            elif row["ejecucion"]["stderr"]:
                row["estado"] = "STDERR_INESPERADO"
            elif row["obtenido"] != normalize(unit["salida"]):
                row["estado"] = "SALIDA_DISTINTA"
            else:
                row["estado"] = "OK"
    except SyntaxError as exc:
        row.update(estado="ERROR_COMPILACION", detalle=str(exc))
    except subprocess.TimeoutExpired as exc:
        row.update(estado="TIMEOUT", detalle=str(exc))
    except Exception as exc:
        row.update(estado="ERROR_VERIFICADOR", detalle=str(exc))
    return row

def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--lenguaje", action="append", choices=LANGUAGES)
    parser.add_argument("--jobs", type=int, default=2)
    parser.add_argument("--pendientes", action="store_true",
                        help="Solo unidades C# sin evidencia V7/V8.")
    parser.add_argument("--output", type=Path, default=ROOT / "resultados-cierre.json")
    args = parser.parse_args()
    units = json.loads(MANIFEST.read_text(encoding="utf-8"))
    assert len(units) == 498
    units = [u for u in units if not args.lenguaje or u["lenguaje"] in args.lenguaje]
    if args.pendientes:
        units = [u for u in units if u["lenguaje"] == "csharp" and "V7/V8" not in u["estado"]]
    if not units:
        parser.error("La selección no contiene unidades.")
    tools = {name: shutil.which(name) for name in ("gcc", "g++", "dotnet", "tsc", "node")}
    for name, key in (("gcc", "CT_GCC"), ("g++", "CT_GXX")):
        if os.environ.get(key):
            tools[name] = shutil.which(os.environ[key])
    sdk = sdk10(tools["dotnet"])
    report = {"total": len(units), "versiones": {name: version(exe) for name, exe in tools.items()},
              "sdk_dotnet": sdk, "python": sys.version.split()[0], "resultados": []}
    args.output.parent.mkdir(parents=True, exist_ok=True)
    def save():
        report["resumen"] = dict(Counter(r["estado"] for r in report["resultados"]))
        report["completo"] = len(report["resultados"]) == report["total"]
        tmp = args.output.with_suffix(args.output.suffix + ".tmp")
        tmp.write_text(json.dumps(report, ensure_ascii=False, indent=2) + "\n", encoding="utf-8")
        tmp.replace(args.output)
    save()
    with ThreadPoolExecutor(max_workers=max(1, min(8, args.jobs))) as pool:
        futures = {pool.submit(audit, unit, tools, sdk): i for i, unit in enumerate(units)}
        for future in as_completed(futures):
            row = future.result()
            row["numero"] = futures[future] + 1
            report["resultados"].append(row)
            print(f"[{len(report['resultados'])}/{len(units)}] {row['estado']} {row['unidad']}", flush=True)
            save()
    report["resultados"].sort(key=lambda r: r["numero"])
    save()
    print(report["resumen"], flush=True)
    return 0 if report["resumen"] == {"OK": len(units)} else 1

if __name__ == "__main__":
    sys.exit(main())
