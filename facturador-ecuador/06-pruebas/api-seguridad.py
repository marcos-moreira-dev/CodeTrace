"""Verifica acceso anónimo, permisos reales y CSRF."""
import json
from urllib.request import Request, urlopen
from urllib.error import HTTPError
from sesion_http import autenticar,BASE

def status(abrir,req):
    try:
        with abrir(req,timeout=5) as r: return r.status
    except HTTPError as e: return e.code

assert status(urlopen,BASE+"/productos")==401
operador,raw=autenticar("operador-demo","FACTURADOR_OPERADOR_PASSWORD")
assert status(operador,BASE+"/productos")==200
assert status(operador,BASE+"/catalogos/clientes")==403
req=Request(BASE+"/catalogos/clientes",data=b'{}',headers={"Content-Type":"application/json"})
assert status(operador,req)==403
admin,raw_admin=autenticar()
assert status(admin,BASE+"/catalogos/clientes")==200
# La sesión autenticada no basta para escribir sin el token.
req=Request(BASE+"/facturas/vista-previa",data=b'{}',headers={"Content-Type":"application/json"})
assert status(raw_admin.open,req)==403
assert status(admin,Request(BASE+"/sesion/salir",data=b''))==204
assert status(raw_admin.open,BASE+"/productos")==401
print("Seguridad: anónimo, roles, CSRF y cierre de sesión verificados.")
