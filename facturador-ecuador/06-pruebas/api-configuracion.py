"""Configuración restringida: los cambios no alteran instantáneas emitidas."""
import json
from urllib.request import Request
from urllib.error import HTTPError
from sesion_http import urlopen, autenticar, BASE

def call(path,data=None,abrir=urlopen):
    req=Request(BASE+path,data=None if data is None else json.dumps(data).encode(),
                method="GET" if data is None else "PUT",headers={"Content-Type":"application/json"})
    try:
        with abrir(req,timeout=10) as r:return r.status,json.load(r)
    except HTTPError as e:return e.code,None

_,config=call("/configuracion")
assert config["emisor"]["identificacion"]=="EMISOR-DEMO"
assert not config["transmisionRealHabilitada"]
assert len(config["series"])==2
operador,_=autenticar("operador-demo","FACTURADOR_OPERADOR_PASSWORD")
assert call("/configuracion",abrir=operador)[0]==403
assert call("/configuracion/emisor",{"razonSocial":"Cambio","direccion":"Prueba"},operador)[0]==403
_,filas=call("/historial")
ruta="/historial/"+str(filas[0]["id"])
_,historica=call(ruta)
status,nueva=call("/configuracion/emisor",{"razonSocial":"Delta Informática de práctica","direccion":"Dirección ficticia revisada"})
assert status==200 and nueva["emisor"]["razonSocial"]=="Delta Informática de práctica"
assert nueva["series"]==config["series"] and nueva["tarifas"]==config["tarifas"]
assert call(ruta)[1]==historica
assert call("/configuracion/emisor",{"razonSocial":"","direccion":"Prueba"})[0]==400
print("Configuración: roles, campos restringidos e instantáneas preservadas.")
