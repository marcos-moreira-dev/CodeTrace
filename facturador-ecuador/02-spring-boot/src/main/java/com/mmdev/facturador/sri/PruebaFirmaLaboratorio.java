package com.mmdev.facturador.sri;

import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.Arrays;

/** Ejecutable de pruebas sin Spring ni dependencias externas. */
public final class PruebaFirmaLaboratorio {
    public static void main(String[] args) throws Exception {
        if(args.length!=2) throw new IllegalArgumentException("PKCS12 temporal y carpeta de salida");
        char[] clave=System.getenv("FIRMA_LAB_PASSWORD").toCharArray();
        FirmaLaboratorio.Credencial credencial;
        try { credencial=FirmaLaboratorio.cargar(Path.of(args[0]),clave); }
        finally { Arrays.fill(clave,'\0'); }
        var firma=new FirmaLaboratorio();
        var salida=Path.of(args[1]);
        Files.createDirectories(salida);
        for(boolean nota:new boolean[]{false,true}) {
            byte[] xml=firma.firmar(nota,credencial);
            comprobar(firma.verificar(xml,credencial.certificado()),"firma original");
            String texto=new String(xml,StandardCharsets.UTF_8);
            comprobar(!firma.verificar(texto.replace("CONCEPTO FICTICIO","CONCEPTO ALTERADO")
                    .getBytes(StandardCharsets.UTF_8),credencial.certificado()),"contenido modificado");
            var doc=FirmaLaboratorio.leer(xml);
            doc.getElementsByTagNameNS(FirmaLaboratorio.XADES,"SigningTime").item(0)
                    .setTextContent("2020-01-01T00:00:00Z");
            comprobar(!firma.verificar(FirmaLaboratorio.escribir(doc),credencial.certificado()),"propiedades modificadas");
            doc=FirmaLaboratorio.leer(xml);
            var ki=(org.w3c.dom.Element)doc.getElementsByTagNameNS(FirmaLaboratorio.DS,"KeyInfo").item(0);
            ki.appendChild(doc.createComment("cambio"));
            // Los comentarios quedan fuera de la canonicalización; se modifica un nodo real.
            var x=doc.createElementNS(FirmaLaboratorio.DS,"ds:KeyName");
            x.setTextContent("alterado");
            ki.appendChild(x);
            comprobar(!firma.verificar(FirmaLaboratorio.escribir(doc),credencial.certificado()),"KeyInfo modificado");
            doc=FirmaLaboratorio.leer(xml);
            var duplicado=doc.createElement("duplicado");
            duplicado.setAttribute("Id","comprobante");
            doc.getDocumentElement().appendChild(duplicado);
            comprobar(!firma.verificar(FirmaLaboratorio.escribir(doc),credencial.certificado()),"ID duplicado");
            Files.write(salida.resolve((nota?"nota":"factura")+"-firmada-laboratorio.xml"),xml);
        }
        try {
            FirmaLaboratorio.leer("<!DOCTYPE x [<!ENTITY e SYSTEM 'file:///etc/passwd'>]><x>&e;</x>"
                    .getBytes(StandardCharsets.UTF_8));
            throw new AssertionError("DOCTYPE no rechazado");
        } catch(org.xml.sax.SAXException esperado) { /* parser cerrado a DTD */ }
        System.out.println("Firma laboratorio: factura y nota, integridad de 3 referencias, ID duplicado y DTD rechazados.");
    }

    private static void comprobar(boolean resultado,String caso) {
        if(!resultado) throw new AssertionError(caso);
        System.out.println("OK: "+caso);
    }
}
