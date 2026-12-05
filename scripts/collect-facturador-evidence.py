"""Collect approved, synthetic study outputs, never keys or downloaded official schemas."""
from pathlib import Path
import hashlib
import json
import struct
import sys
import shutil

root=Path("facturador-ecuador")
ui=Path(sys.argv[1])
sri=Path(sys.argv[2])
source="34f8350f9a319b71cdacb960cff7fecb402e7d51"
desktop=set("acceso-escritorio borrador-guardado clientes-escritorio cobros-escritorio configuracion-escritorio emision-escritorio escritorio historial-escritorio monitor-escritorio productos-escritorio simulacion-incierta".split())
mobile=set("acceso-movil clientes-movil cobros-movil configuracion-movil historial-movil monitor-movil movil productos-movil simulacion-movil".split())
expected={n+".png" for n in desktop|mobile}
assert {p.name for p in (ui/"capturas").glob("*.png")}==expected
paths=set((root/"catalog.txt").read_text(encoding="utf-8").splitlines())
sums=[]
def copy(src,relative):
    assert src.is_file() and not src.is_symlink(),src
    data=src.read_bytes()
    assert data and len(data)<10_000_000,src
    dst=root/relative
    dst.parent.mkdir(parents=True,exist_ok=True)
    dst.write_bytes(data)
    paths.add(relative)
    sums.append(hashlib.sha256(data).hexdigest()+"  "+relative)

pkg=json.loads((root/"03-angular/package.json").read_text(encoding="utf-8"))
lock=json.loads((ui/"package-lock.json").read_text(encoding="utf-8"))
for k in ("dependencies","devDependencies"):
    assert lock["packages"][""].get(k,{})==pkg.get(k,{}),k
copy(ui/"package-lock.json","03-angular/package-lock.json")
for name in sorted(expected):
    png=ui/"capturas"/name
    data=png.read_bytes()
    assert data[:8]==b"\x89PNG\r\n\x1a\n",name
    w,h=struct.unpack(">II",data[16:24])
    assert (w==1440 and h>=900) if png.stem in desktop else (w==390 and h>=844),name
    copy(png,"03-angular/capturas/"+name)
assert (ui/"capturas/factura-practica.pdf").read_bytes().startswith(b"%PDF-")
assert b"validezTributaria=\"NO\"" in (ui/"capturas/factura-demo.xml").read_bytes()
for name in ["factura-demo.xml","factura-practica.pdf"]:
    copy(ui/"capturas"/name,"03-angular/capturas/"+name)
report=json.loads((sri/"VALIDACION.json").read_text(encoding="utf-8"))
assert len(report["resultados"])==2
for r in report["resultados"]:
    assert r["muestra_firmada_valida_xsd"] and r["muestra_estructural_valida"] and r["alteracion_rechazada"]
copy(sri/"VALIDACION.json","04-normativa-sri/evidencias/VALIDACION.json")
for name in ["factura-firmada-laboratorio.xml","factura-estructural-no-valida.xml",
             "nota-estructural-no-valida.xml","nota-firmada-laboratorio.xml",
             "soap-autorizacion-respuesta-ficticia.xml","soap-autorizacion-solicitud.xml",
             "soap-recepcion-solicitud.xml"]:
    copy(sri/"muestras"/name,"04-normativa-sri/evidencias/"+name)
def guide(relative,content):
    dst=root/relative
    dst.write_text(content+"\n",encoding="utf-8")
    paths.add(relative)

guide("03-angular/capturas/README.md",
      "# Capturas auténticas de página completa\n\nEjecución 47450615310, commit "+source+
      ". Aplicación real contra PostgreSQL y Spring Boot, datos ficticios.\n\n"+
      "\n\n".join("!["+n[:-4]+"]("+n+")" for n in sorted(expected))+
      "\n\nEl PDF y XML de esta carpeta son de práctica, sin validez tributaria.")
guide("04-normativa-sri/evidencias/README.md",
      "# Evidencia del laboratorio XML y SOAP\n\nEjecución 47450615301, commit "+source+
      ". Los XML son generados por el código original de estudio y el informe confirma validación XSD. No se incluyen claves privadas, ni XSD de terceros, ni se afirma certificación SRI. El certificado público incluido en las muestras fue temporal y puede estar caducado.")
guide("EVIDENCIAS-SHA256.txt","\n".join(sorted(sums)))
(root/"catalog.txt").write_text("GUIA.md\n"+"\n".join(sorted(paths-{"GUIA.md",""}))+"\n",encoding="utf-8")
print(f"Imported {len(expected)} full page captures, {len(sums)} hashed artifacts and {len(paths)} references.")
