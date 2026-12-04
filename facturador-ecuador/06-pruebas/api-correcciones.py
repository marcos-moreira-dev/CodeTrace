"""Corrección TOTAL local: conserva historia, rechaza pagos y duplicados."""
import json
import uuid
from concurrent.futures import ThreadPoolExecutor
from urllib.request import Request
from urllib.error import HTTPError
from sesion_http import urlopen, autenticar, BASE
def call(path,data=None,abrir=urlopen):
    req=Request(BASE+path,data=None if data is None else json.dumps(data).encode(),
                headers={"Content-Type":"application/json"})
    try:
        with abrir(req,timeout=10) as r: return r.status,json.load(r)
    except HTTPError as e: return e.code,None
_,filas=call("/historial")
f=next(x for x in filas if x["numero"].endswith("000000003"))
pagada=next(x for x in filas if x["numero"].endswith("000000005"))
assert f["estadoSri"]=="AUTORIZADO"
ruta="/correcciones/"+str(f["id"])
s={"motivo":"Corrección total del ejercicio","claveSolicitud":str(uuid.uuid4())}
assert call("/correcciones/"+str(pagada["id"]),s)[0]==409
operador,_=autenticar("operador-demo","FACTURADOR_OPERADOR_PASSWORD")
assert call(ruta,s,operador)[0]==403
with ThreadPoolExecutor(max_workers=2) as pool:
    resultados=list(pool.map(lambda _:call(ruta,s),range(2)))
assert all(x[0]==200 for x in resultados),resultados
n=resultados[0][1]
assert n==resultados[1][1] and n["numero"]=="001-001-000000001"
assert n["total"]==f["total"] and n["ambiente"]=="SIMULACION"
assert call(ruta,{**s,"claveSolicitud":str(uuid.uuid4())})[0]==409
assert call(ruta)[1]==n
_,historica=call("/historial/"+str(f["id"]))
assert historica["factura"]["estado"]=="RECTIFICADO" and historica["factura"]["total"]==f["total"]
_,saldo=call("/cobros/"+str(f["id"]))
assert saldo["saldo"]=="0.00" and saldo["estado"]=="RECTIFICADO"
assert call("/cobros/"+str(f["id"]),{"importe":"1","medio":"DEMO_EFECTIVO","claveSolicitud":str(uuid.uuid4())})[0]==409
print("Corrección total local: serie propia, idempotencia, roles, saldo cero y preservación del original.")
