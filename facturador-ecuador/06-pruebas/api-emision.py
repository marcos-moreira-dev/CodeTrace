"""Emisión exclusivamente local: concurrencia, idempotencia y rollback."""
import json
import uuid
from concurrent.futures import ThreadPoolExecutor
from urllib.request import Request
from sesion_http import urlopen
from urllib.error import HTTPError

BASE = "http://127.0.0.1:8080/api"
def call(path, data=None, method=None):
    req = Request(BASE + path, data=None if data is None else json.dumps(data).encode(),
                  method=method, headers={"Content-Type":"application/json"})
    try:
        with urlopen(req, timeout=15) as r:
            return r.status, json.load(r)
    except HTTPError as e:
        return e.code, None

_, productos = call("/productos")
_, clientes = call("/clientes")
id_producto = next(p["id"] for p in productos if p["codigo"] == "TEC")
def crear():
    status,b = call("/borradores",{"clienteId":clientes[0]["id"],"fecha":"2026-12-04",
        "detalles":[{"productoId":id_producto,"cantidad":"2","descuento":"5"}]})
    assert status == 201
    return b
def emision(b, clave=None):
    return {"version":b["version"],"claveSolicitud":clave or str(uuid.uuid4()),
            "formaPago":"DEMO_TRANSFERENCIA","plazoDias":30}

a,b,c = crear(),crear(),crear()
ruta = lambda x: "/facturas/"+str(x["id"])+"/emitir"
sa,sb = emision(a),emision(b)
assert call(ruta(a),{**sa,"version":99})[0] == 409
with ThreadPoolExecutor(max_workers=3) as pool:
    resultados = list(pool.map(lambda x:call(*x),[(ruta(a),sa),(ruta(a),sa),(ruta(b),sb)]))
assert all(status==200 for status,_ in resultados), resultados
fa,fa2,fb = [x[1] for x in resultados]
assert fa==fa2
assert fa["numero"] != fb["numero"]
assert sorted([fa["numero"],fb["numero"]]) == ["001-001-000000001","001-001-000000002"]
assert fa["total"]=="49.50" and fa["ambiente"]=="SIMULACION" and fa["estadoSri"]=="PENDIENTE"
assert call(ruta(a),emision(a))[0]==409
assert call(ruta(c),emision(c,sa["claveSolicitud"]))[0]==409
assert call("/borradores/"+str(c["id"]))[0]==200
status,fc=call(ruta(c),emision(c))
assert status==200 and fc["numero"]=="001-001-000000003",fc
assert call("/borradores/"+str(a["id"]))[0]==404
assert call("/facturas/"+str(a["id"]))[1]==fa
print("Emisión local: tres secuenciales, doble clic, colisión de clave, rollback y tarea persistente.")
