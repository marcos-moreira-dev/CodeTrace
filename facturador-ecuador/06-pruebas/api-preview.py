"""Prueba de caja negra sobre HTTP real y PostgreSQL real, solo datos demo."""
import json
from decimal import Decimal
from urllib.request import Request
from sesion_http import urlopen
from urllib.error import HTTPError

base = "http://127.0.0.1:8080/api"
def call(path, data=None):
    req = Request(base + path, data=None if data is None else json.dumps(data).encode(),
                  headers={"Content-Type": "application/json"})
    with urlopen(req, timeout=5) as r:
        return json.load(r, parse_float=Decimal)

productos = {p["codigo"]: p for p in call("/productos")}
assert set(productos) == {"TEC", "MANT"}
solicitud = {"fecha": "2026-12-04", "detalles": [
    {"productoId": productos["TEC"]["id"], "cantidad": 2, "descuento": 5},
    {"productoId": productos["MANT"]["id"], "cantidad": 1, "descuento": 0},
]}
resultado = call("/facturas/vista-previa", solicitud)
assert resultado["ambiente"] == "SIMULACION"
assert resultado["totales"]["total"] == "99.50"
assert resultado["totales"]["impuesto"] == "4.50"
assert resultado["totales"]["base"] == "95.00"
# Campos ajenos al contrato no deben alterar el cálculo autoritativo.
solicitud["detalles"][0]["precio"] = 0
solicitud["detalles"][0]["porcentaje"] = 0
try:
    manipulado = call("/facturas/vista-previa", solicitud)
    assert manipulado["totales"]["total"] == "99.50"
except HTTPError as error:
    assert error.code == 400
solicitud["detalles"][0].pop("precio")
solicitud["detalles"][0].pop("porcentaje")
for invalida in [
    {"fecha":"2026-12-04", "detalles":[]},
    {"fecha":"2025-01-01", "detalles":solicitud["detalles"]},
    {"fecha":"2026-12-04", "detalles":[{"productoId":999999,"cantidad":1,"descuento":0}]},
    {"fecha":"2026-12-04", "detalles":[{"productoId":productos["TEC"]["id"],"cantidad":1,"descuento":30}]},
]:
    try:
        call("/facturas/vista-previa", invalida)
        raise AssertionError("Solicitud inválida aceptada")
    except HTTPError as error:
        assert error.code == 400
# Un importe por encima de la precisión entera de JavaScript en centavos.
grande = call("/facturas/vista-previa", {"fecha":"2026-12-04","detalles":[
    {"productoId":productos["TEC"]["id"],"cantidad":"999999999999.99","descuento":"0.01"}
    for _ in range(10)]})
assert grande["totales"]["total"] == "274999999999997.10", grande
assert isinstance(productos["TEC"]["precio"], str)
print("Vista previa real: catálogo, total, tarifa vigente, entradas inválidas y manipulación verificados.")
