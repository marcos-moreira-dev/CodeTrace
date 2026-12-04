"""Prueba independiente del adaptador local. No hay acceso a Internet."""
import json
from urllib.request import Request
from urllib.error import HTTPError
from xml.etree import ElementTree
from sesion_http import urlopen,BASE

def call(path,data=None):
    req=Request(BASE+path,data=None if data is None else json.dumps(data).encode(),
                headers={"Content-Type":"application/json"})
    try:
        with urlopen(req,timeout=10) as r:
            return r.status,json.load(r)
    except HTTPError as e: return e.code,None

_,filas=call("/historial")
assert len(filas)==5
ids=[f["id"] for f in filas[:3]]
def procesar(id,escenario):
    return call("/simulador/"+str(id)+"/procesar",{"escenario":escenario})
assert procesar(ids[0],"ACEPTAR")[1]["estado"]=="AUTORIZADO"
assert procesar(ids[0],"ACEPTAR")[1]["estado"]=="AUTORIZADO"
assert procesar(ids[0],"RECHAZAR")[0]==409
assert procesar(ids[1],"RECHAZAR")[1]["estado"]=="CORRECCION"
assert procesar(ids[2],"RESPUESTA_PERDIDA")[1]["estado"]=="INCIERTO"
assert procesar(ids[2],"RESPUESTA_PERDIDA")[1]["estado"]=="AUTORIZADO"
with urlopen(BASE+"/simulador/"+str(ids[0])+"/xml",timeout=5) as r:
    xml=r.read()
root=ElementTree.fromstring(xml)
assert root.tag=="facturaDemo" and root.attrib=={"ambiente":"SIMULACION","validezTributaria":"NO"}
assert root.find("total").text==filas[0]["total"]
print("Simulador: recepción, rechazo, pérdida de respuesta, consulta y XML local verificados.")
