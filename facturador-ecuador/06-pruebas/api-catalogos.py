"""CRUD local, baja lógica, precios históricos y revisión obligatoria."""
import json
import uuid
from urllib.request import Request
from sesion_http import urlopen
from urllib.error import HTTPError
BASE="http://127.0.0.1:8080/api"
def call(path,data=None,method=None):
    req=Request(BASE+path,data=None if data is None else json.dumps(data).encode(),
                method=method,headers={"Content-Type":"application/json"})
    try:
        with urlopen(req,timeout=10) as r: return r.status,json.load(r)
    except HTTPError as e: return e.code,None

cliente={"identificacion":"CLIENTE-B","nombre":"Cliente ficticio B","activo":True}
status,c=call("/catalogos/clientes",cliente)
assert status==201
assert call("/catalogos/clientes",cliente)[0]==409
cp="/catalogos/clientes/"+str(c["id"])
assert call(cp,{**cliente,"activo":False},"PUT")[0]==200
assert not any(x["id"]==c["id"] for x in call("/clientes")[1])
assert call(cp,cliente,"PUT")[0]==200
producto={"codigo":"DEMO-NUEVO","descripcion":"Cable de ejemplo","tipo":"BIEN",
          "precio":"3.000001","categoriaTributaria":"DEMO_GRAVADO","activo":True}
status,p=call("/catalogos/productos",producto)
assert status==201 and p["precio"]=="3.000001"
assert call("/catalogos/productos",producto)[0]==409
pp="/catalogos/productos/"+str(p["id"])
assert call(pp,{**producto,"precio":"4.1234567"},"PUT")[0]==400
sol={"clienteId":c["id"],"fecha":"2026-12-04",
     "detalles":[{"productoId":p["id"],"cantidad":"1","descuento":"0"}]}
status,b=call("/borradores",sol)
assert status==201 and b["total"]=="3.30"
assert call(pp,{**producto,"precio":"4"},"PUT")[0]==200
emit="/facturas/"+str(b["id"])+"/emitir"
clave=str(uuid.uuid4())
s={"version":b["version"],"claveSolicitud":clave,"formaPago":"DEMO_EFECTIVO","plazoDias":0}
assert call(emit,s)[0]==409
status,nuevo=call("/borradores/"+str(b["id"]),{**sol,"version":b["version"]},"PUT")
assert status==200 and nuevo["total"]=="4.40"
status,f=call(emit,{**s,"version":nuevo["version"]})
assert status==200 and f["total"]=="4.40" and f["numero"]=="001-001-000000004"
assert call(pp,{**producto,"precio":"99","activo":False},"PUT")[0]==200
assert call(cp,{**cliente,"nombre":"Nombre cambiado","activo":False},"PUT")[0]==200
assert call("/facturas/"+str(b["id"]))[1]==f
assert not any(x["id"]==p["id"] for x in call("/productos")[1])
assert any(x["id"]==p["id"] and not x["activo"] for x in call("/catalogos/productos")[1])
print("Catálogos: altas, edición, duplicados, bajas lógicas, revisión por precio y conservación histórica.")
