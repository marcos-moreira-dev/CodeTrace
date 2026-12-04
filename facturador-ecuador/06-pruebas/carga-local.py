"""Carga mínima y acotada: 40 vistas previas, cinco trabajadores, solo loopback.

No mide Render ni certificación SRI. No modifica datos. No exige un SLA arbitrario.
"""
import json
import time
from concurrent.futures import ThreadPoolExecutor
from urllib.request import Request
from sesion_http import urlopen

BASE = "http://127.0.0.1:8080/api"
with urlopen(BASE + "/productos", timeout=5) as r:
    productos = {p["codigo"]: p for p in json.load(r)}
payload = json.dumps({"fecha":"2026-12-04","detalles":[
    {"productoId":productos["TEC"]["id"],"cantidad":"2","descuento":"5"},
    {"productoId":productos["MANT"]["id"],"cantidad":"1","descuento":"0"}]}).encode()

def medir(_):
    inicio = time.perf_counter()
    req = Request(BASE + "/facturas/vista-previa", data=payload,
                  headers={"Content-Type":"application/json"})
    with urlopen(req, timeout=10) as r:
        assert json.load(r)["totales"]["total"] == "99.50"
    return (time.perf_counter() - inicio) * 1000

inicio = time.perf_counter()
with ThreadPoolExecutor(max_workers=5) as pool:
    tiempos = sorted(pool.map(medir, range(40)))
duracion = time.perf_counter() - inicio
print(json.dumps({"peticiones":40,"concurrencia_maxima":5,"errores":0,
                  "p95_ms":round(tiempos[37],2),"max_ms":round(max(tiempos),2),
                  "peticiones_por_segundo":round(40/duracion,2)}))
