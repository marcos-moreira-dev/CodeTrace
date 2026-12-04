package com.mmdev.facturador.sri;

import java.io.ByteArrayOutputStream;
import java.util.*;
import javax.xml.stream.*;
import org.w3c.dom.*;

/** Contratos SOAP 1.1 de estudio. No contiene endpoint ni cliente de producción. */
public final class SoapSriLaboratorio {
    static final String SOAP="http://schemas.xmlsoap.org/soap/envelope/";
    static final String REC="http://ec.gob.sri.ws.recepcion";
    static final String AUT="http://ec.gob.sri.ws.autorizacion";
    public enum Estado { RECIBIDA, DEVUELTA, PENDIENTE, AUTORIZADA_DEMO, NO_AUTORIZADA, INCIERTA }
    public record Mensaje(String identificador,String texto,String adicional,String tipo) {}
    public record Resultado(Estado estado,List<Mensaje> mensajes,String comprobante) {}

    public byte[] recepcion(byte[] xmlFirmado) throws Exception {
        // Límite conservador de 320 000 bytes para el envío individual.
        if(xmlFirmado.length==0 || xmlFirmado.length>320_000)
            throw new IllegalArgumentException("Tamaño de comprobante fuera del laboratorio");
        return solicitud(REC,"validarComprobante","xml",Base64.getEncoder().encodeToString(xmlFirmado));
    }

    public byte[] autorizacion(String clave) throws Exception {
        if(!ClaveAcceso.verifica(clave)) throw new IllegalArgumentException("Clave inválida");
        return solicitud(AUT,"autorizacionComprobante","claveAccesoComprobante",clave);
    }

    private byte[] solicitud(String ns,String operacion,String campo,String valor) throws Exception {
        var out=new ByteArrayOutputStream();
        var w=XMLOutputFactory.newFactory().createXMLStreamWriter(out,"UTF-8");
        w.writeStartDocument("UTF-8","1.0");
        w.writeStartElement("soap","Envelope",SOAP);
        w.writeNamespace("soap",SOAP);
        w.writeStartElement("soap","Body",SOAP);
        w.writeStartElement("sri",operacion,ns);
        w.writeNamespace("sri",ns);
        w.writeStartElement(campo);
        w.writeCharacters(valor);
        w.writeEndElement();
        w.writeEndElement();
        w.writeEndElement();
        w.writeEndElement();
        w.writeEndDocument();
        w.close();
        return out.toByteArray();
    }

    public Resultado leerRecepcion(byte[] respuesta) throws Exception {
        Element r=respuesta(respuesta,REC,"validarComprobanteResponse","RespuestaRecepcionComprobante");
        var estado=switch(texto(r,"estado")) {
            case "RECIBIDA" -> Estado.RECIBIDA;
            case "DEVUELTA" -> Estado.DEVUELTA;
            default -> Estado.INCIERTA;
        };
        return new Resultado(estado,mensajes(r),null);
    }

    public Resultado leerAutorizacion(byte[] respuesta,String clave) throws Exception {
        Element r=respuesta(respuesta,AUT,"autorizacionComprobanteResponse","RespuestaAutorizacionComprobante");
        if(!ClaveAcceso.verifica(clave)||!clave.equals(texto(r,"claveAccesoConsultada")))
            throw new IllegalArgumentException("Respuesta no corresponde a la consulta");
        Element lista=hijo(r,"","autorizaciones");
        List<Element> autorizaciones=hijos(lista,"","autorizacion");
        if(!String.valueOf(autorizaciones.size()).equals(texto(r,"numeroComprobantes")))
            throw new IllegalArgumentException("Cantidad de autorizaciones inconsistente");
        if(autorizaciones.isEmpty()) return new Resultado(Estado.PENDIENTE,List.of(),null);
        if(autorizaciones.size()!=1) throw new IllegalArgumentException("Respuesta ambigua; revisar");
        Element x=autorizaciones.getFirst();
        String estado=texto(x,"estado");
        if(!"PRUEBAS".equals(texto(x,"ambiente")))
            throw new IllegalArgumentException("Solo ambiente de pruebas en este contrato");
        if(List.of("NO AUTORIZADO","RECHAZADO","NAT").contains(estado))
            return new Resultado(Estado.NO_AUTORIZADA,mensajes(x),null);
        if(List.of("EN PROCESAMIENTO","PPR").contains(estado))
            return new Resultado(Estado.PENDIENTE,mensajes(x),null);
        if(!"AUTORIZADO".equals(estado))
            return new Resultado(Estado.INCIERTA,mensajes(x),null);
        if(!clave.equals(texto(x,"numeroAutorizacion")))
            throw new IllegalArgumentException("Número de autorización inesperado");
        String comprobante=texto(x,"comprobante");
        Element documento=FirmaLaboratorio.leer(comprobante.getBytes(java.nio.charset.StandardCharsets.UTF_8))
                .getDocumentElement();
        if(!clave.equals(texto(hijo(documento,"","infoTributaria"),"claveAcceso")))
            throw new IllegalArgumentException("XML devuelto no corresponde a la consulta");
        // Este resultado NO acredita autenticidad de un servidor ni validez tributaria.
        return new Resultado(Estado.AUTORIZADA_DEMO,mensajes(x),comprobante);
    }

    private Element respuesta(byte[] xml,String ns,String operacion,String nombre) throws Exception {
        Element raiz=FirmaLaboratorio.leer(xml).getDocumentElement();
        if(!SOAP.equals(raiz.getNamespaceURI())||!"Envelope".equals(raiz.getLocalName()))
            throw new IllegalArgumentException("Sobre SOAP inválido");
        Element body=hijo(raiz,SOAP,"Body");
        if(!hijos(body,SOAP,"Fault").isEmpty())
            throw new IllegalArgumentException("SOAP Fault: resultado no confirmado");
        return hijo(hijo(body,ns,operacion),"",nombre);
    }

    private List<Mensaje> mensajes(Element raiz) {
        var resultado=new ArrayList<Mensaje>();
        // Los mensajes de recepción están anidados por comprobante; los de autorización son directos.
        var nodos=raiz.getElementsByTagNameNS(null,"mensaje");
        for(int i=0;i<nodos.getLength();i++) {
            Element n=(Element)nodos.item(i);
            if(hijos(n,"","identificador").size()==1)
                resultado.add(new Mensaje(texto(n,"identificador"),texto(n,"mensaje"),
                        opcional(n,"informacionAdicional"),texto(n,"tipo")));
        }
        return List.copyOf(resultado);
    }

    private static String opcional(Element e,String nombre) {
        var lista=hijos(e,"",nombre);
        if(lista.isEmpty())return "";
        if(lista.size()!=1)throw new IllegalArgumentException("Campo duplicado: "+nombre);
        return lista.getFirst().getTextContent();
    }
    static String texto(Element e,String nombre){return hijo(e,"",nombre).getTextContent();}
    static Element hijo(Element e,String ns,String nombre) {
        var lista=hijos(e,ns,nombre);
        if(lista.size()!=1)throw new IllegalArgumentException("Campo ausente o duplicado: "+nombre);
        return lista.getFirst();
    }
    private static List<Element> hijos(Element e,String ns,String nombre) {
        var lista=new ArrayList<Element>();
        for(Node n=e.getFirstChild();n!=null;n=n.getNextSibling()) {
            if(n instanceof Element x && Objects.equals(ns,Objects.toString(x.getNamespaceURI(),""))
                    && nombre.equals(x.getLocalName())) lista.add(x);
        }
        return lista;
    }
}
