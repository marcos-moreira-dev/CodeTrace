"""Cliente HTTP de pruebas: login de sesión, cookie y token CSRF. Solo localhost."""
import json
import os
from urllib.parse import urlencode
from urllib.request import Request, build_opener, HTTPCookieProcessor
from http.cookiejar import CookieJar

BASE = "http://127.0.0.1:8080/api"

def autenticar(login="admin-demo", variable="FACTURADOR_ADMIN_PASSWORD"):
    opener=build_opener(HTTPCookieProcessor(CookieJar()))
    with opener.open(BASE+"/sesion/csrf",timeout=5) as r: token=json.load(r)
    datos=urlencode({"username":login,"password":os.environ[variable]}).encode()
    req=Request(BASE+"/sesion/entrar",data=datos,headers={token["header"]:token["token"]})
    with opener.open(req,timeout=5) as r: assert r.status==204
    with opener.open(BASE+"/sesion/csrf",timeout=5) as r: token=json.load(r)
    def abrir(req,timeout=10):
        if isinstance(req,str): req=Request(req)
        if not req.full_url.startswith(BASE+"/"): raise ValueError("Solo API local")
        if req.get_method() not in ("GET","HEAD","OPTIONS"):
            req.add_header(token["header"],token["token"])
        return opener.open(req,timeout=timeout)
    return abrir,opener

# Cada script de negocio obtiene su propia sesión, sin credenciales incrustadas.
urlopen, _ = autenticar()
