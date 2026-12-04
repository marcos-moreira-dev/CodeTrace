"""Verificación aislada. No hay conexión con servicios de facturación.
Requiere lxml. La dependencia XMLDSig se obtiene una vez del W3C.
Los originales del SRI se comprueban por SHA-256 antes de validar.
"""
from pathlib import Path
from hashlib import sha256
import json
from urllib.request import Request, urlopen
from urllib.parse import urlparse
from lxml import etree

BASE=Path(__file__).resolve().parent
ORIGINALES=BASE/"originales"
HUELLAS=json.loads((BASE/"HUELLAS_SRI.json").read_text(encoding="utf-8"))
URL="https://www.w3.org/TR/xmldsig-core/xmldsig-core-schema.xsd"
DEPENDENCIA=ORIGINALES/"xmldsig-core-schema.xsd"

def comprobar(ruta,esperado):
    if sha256(ruta.read_bytes()).hexdigest()!=esperado:
        raise ValueError("El original cambió: "+str(ruta))

def obtener_dependencia():
    if not DEPENDENCIA.exists():
        with urlopen(Request(URL,headers={"User-Agent":"CodeTrace-schema-lab/1.0"}),timeout=30) as r:
            final=urlparse(r.geturl())
            if final.scheme!="https" or final.hostname!="www.w3.org":
                raise ValueError("Redirección fuera de W3C")
            datos=r.read(1024*1024+1)
        if len(datos)>1024*1024:
            raise ValueError("XSD de firma demasiado grande")
        # No se modifica ningún esquema del SRI.
        DEPENDENCIA.write_bytes(datos)
    return DEPENDENCIA.read_bytes()

class SoloFirma(etree.Resolver):
    def __init__(self,datos):
        self.datos=datos
    def resolve(self,url,pubid,context):
        if url=="xmldsig-core-schema.xsd" or url.endswith("/xmldsig-core-schema.xsd"):
            return self.resolve_string(self.datos,context)
        raise IOError("Resolución externa bloqueada: "+str(url))

def parser(firma):
    p=etree.XMLParser(resolve_entities=False,load_dtd=False,no_network=True)
    p.resolvers.add(SoloFirma(firma))
    return p

def main():
    firma=obtener_dependencia()
    if sha256(firma).hexdigest()!="d102ad3df7664c307e0c2c776ba4a90513b1969974d8a940bae1a77f9f21e15d":
        raise ValueError("Dependencia XMLDSig distinta de la huella congelada")
    informe={"dependencia":{"url":URL,"sha256":sha256(firma).hexdigest()},"resultados":[]}
    for tipo,zipnombre,muestra in [
        ("factura","factura.zip","factura-estructural-no-valida.xml"),
        ("nota_credito","nota-credito.zip","nota-estructural-no-valida.xml"),
    ]:
        h=HUELLAS[tipo]
        comprobar(ORIGINALES/zipnombre,h["zip"])
        xsd=ORIGINALES/h["ruta"]
        comprobar(xsd,h["xsd"])
        esquema=etree.XMLSchema(etree.fromstring(xsd.read_bytes(),parser(firma)))
        documento=etree.fromstring((ORIGINALES/"muestras"/muestra).read_bytes(),parser(firma))
        esquema.assertValid(documento)
        firmado=ORIGINALES/"muestras"/("factura-firmada-laboratorio.xml" if tipo=="factura" else "nota-firmada-laboratorio.xml")
        if firmado.exists():
            esquema.assertValid(etree.fromstring(firmado.read_bytes(),parser(firma)))
        # Una alteración estructural debe rechazarse.
        documento.find("infoTributaria/claveAcceso").text="0"
        assert not esquema.validate(documento)
        oficial=xsd.with_suffix(".xml")
        ejemplo=etree.fromstring(oficial.read_bytes(),parser(firma))
        # Los XML publicados son ilustrativos; no asumimos que los valores sean válidos.
        ejemplo_valido=esquema.validate(ejemplo)
        informe["resultados"].append({"tipo":tipo,"muestra_estructural_valida":True,
            "alteracion_rechazada":True,"muestra_firmada_valida_xsd":firmado.exists(),"ejemplo_oficial_valida_xsd":ejemplo_valido})
    (ORIGINALES/"VALIDACION.json").write_text(json.dumps(informe,indent=2)+"\n",encoding="utf-8")
    print(json.dumps(informe,indent=2))

if __name__=="__main__":
    main()
