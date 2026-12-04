"""Cobros reales en PostgreSQL: idempotencia y sobrepago concurrente."""
import json
import uuid
from concurrent.futures import ThreadPoolExecutor
from urllib.request import Request
from urllib.error import HTTPError
from sesion_http import urlopen, BASE

def call(path, data=None):
    req=Request(BASE+path,data=None if data is None else json.dumps(data).encode(),
                headers={"Content-Type":"application/json"})
    try:
        with urlopen(req,timeout=10) as r: return r.status,json.load(r)
    except HTTPError as e: return e.code,None

_, filas=call("/historial")
f=next(x for x in filas if x["numero"].endswith("000000005"))
assert f["estadoSri"]=="AUTORIZADO" and f["total"]=="27.50"
ruta="/cobros/"+str(f["id"])
assert call(ruta)[1]["estado"]=="PENDIENTE"
def solicitud(importe):
    return {"importe":importe,"medio":"DEMO_TRANSFERENCIA","claveSolicitud":str(uuid.uuid4())}
p=solicitud("10.00")
status,s=call(ruta,p)
assert status==200 and s["saldo"]=="17.50" and s["estado"]=="PARCIAL"
assert call(ruta,p)[1]==s
assert call(ruta,{**p,"importe":"11"})[0]==409
assert call(ruta,solicitud("0.001"))[0]==400
with ThreadPoolExecutor(max_workers=2) as pool:
    resultados=list(pool.map(lambda x:call(ruta,x),[solicitud("17.50"),solicitud("17.50")]))
assert sorted(x[0] for x in resultados)==[200,409],resultados
status,s=call(ruta)
assert s["estado"]=="PAGADO" and s["saldo"]=="0.00" and len(s["pagos"])==2
rechazada=next(x for x in filas if x["estadoSri"]=="CORRECCION")
assert call("/cobros/"+str(rechazada["id"]),solicitud("1"))[0]==409
print("Cobros: parcial, total, duplicado, importe inválido, sobrepago concurrente y rechazo tributario verificados.")
