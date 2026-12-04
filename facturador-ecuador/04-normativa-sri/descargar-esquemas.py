"""Obtención explícita de archivos públicos del SRI. No transmite comprobantes.

Conserva ZIP original, inventario SHA-256 y copias de XSD/XML para inspección.
No interpreta XML descargado ni resuelve sus referencias externas.
"""
import hashlib
import json
from pathlib import Path, PurePosixPath
from urllib.request import Request, urlopen
from urllib.parse import urlparse
from datetime import datetime, timezone
from zipfile import ZipFile
from io import BytesIO

FUENTES = {
    "factura": "https://www.sri.gob.ec/o/sri-portlet-biblioteca-alfresco-internet/descargar/05546998-6f29-4870-be3b-62650f312a6c/XML%20y%20XSD%20Factura.zip",
    "nota-credito": "https://www.sri.gob.ec/o/sri-portlet-biblioteca-alfresco-internet/descargar/dfc944cd-5f18-4433-a626-3cc64cfc4549/XML%20y%20XSD%20Nota%20de%20Cr%C3%A9dito.zip",
}
MAXIMO = 20 * 1024 * 1024
DESTINO = Path(__file__).resolve().parent / "originales"

def sha(datos):
    return hashlib.sha256(datos).hexdigest()

def descargar(url):
    req = Request(url, headers={"User-Agent": "CodeTrace-study-schema-retrieval/1.0"})
    with urlopen(req, timeout=30) as respuesta:
        final = urlparse(respuesta.geturl())
        if final.scheme != "https" or final.hostname != "www.sri.gob.ec":
            raise ValueError("Destino final fuera del portal oficial")
        datos = respuesta.read(MAXIMO + 1)
    if len(datos) > MAXIMO:
        raise ValueError("Archivo demasiado grande")
    return datos

def inspeccionar(datos):
    archivos = {}
    with ZipFile(BytesIO(datos)) as z:
        if len(z.infolist()) > 500 or sum(i.file_size for i in z.infolist()) > MAXIMO:
            raise ValueError("Archivo expandido demasiado grande")
        for info in z.infolist():
            ruta = PurePosixPath(info.filename.replace("\\", "/"))
            if info.is_dir():
                continue
            if ruta.is_absolute() or ".." in ruta.parts or ":" in str(ruta):
                raise ValueError("Ruta de archivo no segura")
            if ruta.suffix.lower() not in (".xsd", ".xml"):
                continue
            nombre = str(ruta)
            if nombre in archivos:
                raise ValueError("Entrada repetida")
            archivos[nombre] = z.read(info)
    if not any(p.lower().endswith(".xsd") for p in archivos):
        raise ValueError("No se encontró ningún XSD")
    return archivos

def main():
    # Descargar e inspeccionar ambos antes de escribir cualquier evidencia.
    obtenidos = []
    for tipo, url in FUENTES.items():
        datos = descargar(url)
        archivos = inspeccionar(datos)
        obtenidos.append((tipo, url, datos, archivos))
    DESTINO.mkdir(exist_ok=False)
    manifiesto = {"fecha_utc": datetime.now(timezone.utc).isoformat(), "archivos": []}
    for tipo, url, datos, archivos in obtenidos:
        (DESTINO / (tipo + ".zip")).write_bytes(datos)
        registro = {"tipo": tipo, "url": url, "sha256_zip": sha(datos), "contenido": []}
        for nombre, contenido in sorted(archivos.items()):
            destino = DESTINO / tipo / nombre
            destino.parent.mkdir(parents=True, exist_ok=True)
            destino.write_bytes(contenido)
            registro["contenido"].append({"ruta": tipo + "/" + nombre, "sha256": sha(contenido)})
        manifiesto["archivos"].append(registro)
    (DESTINO / "MANIFIESTO.json").write_text(json.dumps(manifiesto, indent=2, ensure_ascii=False)+"\n", encoding="utf-8")
    print(json.dumps(manifiesto, indent=2, ensure_ascii=False))

if __name__ == "__main__":
    main()
