"""Prueba HTTP contra PostgreSQL: persistencia, versiones y conflicto concurrente."""
import json
from decimal import Decimal
from concurrent.futures import ThreadPoolExecutor
from urllib.request import Request
from sesion_http import urlopen
from urllib.error import HTTPError

BASE = "http://127.0.0.1:8080/api"
def call(path, data=None, method=None):
    req = Request(BASE + path, data=None if data is None else json.dumps(data).encode(),
                  method=method, headers={"Content-Type":"application/json"})
    try:
        with urlopen(req, timeout=10) as r:
            return r.status, json.load(r, parse_float=Decimal)
    except HTTPError as e:
        return e.code, None

_, productos = call("/productos")
_, clientes = call("/clientes")
ids = {p["codigo"]:p["id"] for p in productos}
payload = {"clienteId":clientes[0]["id"],"fecha":"2026-12-04","detalles":[
    {"productoId":ids["TEC"],"cantidad":2,"descuento":5},
    {"productoId":ids["MANT"],"cantidad":1,"descuento":0}]}
status, creado = call("/borradores",payload)
assert status == 201 and creado["total"] == "99.50" and creado["version"] == 0
path = "/borradores/" + str(creado["id"])
assert call(path)[1] == creado
payload["version"] = 0
payload["detalles"][0]["cantidad"] = 3
with ThreadPoolExecutor(max_workers=2) as pool:
    resultados = list(pool.map(lambda _:call(path,payload,"PUT"), range(2)))
assert sorted(s for s,_ in resultados) == [200,409], resultados
actual = call(path)[1]
assert actual["version"] == 1 and actual["total"] == "127.00", actual
payload["version"] = 1
payload["detalles"][0]["descuento"] = 999
assert call(path,payload,"PUT")[0] == 400
assert call(path)[1] == actual
assert call("/borradores/999999")[0] == 404
print("Borrador persistente: creación, lectura, actualización, conflicto concurrente y rechazo sin cambios verificados.")
