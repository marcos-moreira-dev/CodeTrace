"""Descarga PDF auténtico del backend; conserva evidencia de práctica."""
import json
from pathlib import Path
from sesion_http import urlopen, BASE
with urlopen(BASE+"/historial",timeout=5) as r:
    factura=json.load(r)[0]
with urlopen(BASE+"/documentos/"+str(factura["id"])+"/pdf",timeout=10) as r:
    assert r.headers.get_content_type()=="application/pdf"
    datos=r.read()
assert datos.startswith(b"%PDF-") and b"%%EOF" in datos[-1024:]
destino=Path("03-angular/capturas/factura-practica.pdf")
destino.parent.mkdir(parents=True,exist_ok=True)
destino.write_bytes(datos)
print("PDF descargado desde la API: "+str(destino))
