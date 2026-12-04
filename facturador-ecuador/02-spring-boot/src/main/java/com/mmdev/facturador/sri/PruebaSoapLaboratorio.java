package com.mmdev.facturador.sri;

import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.Base64;
import static com.mmdev.facturador.sri.SoapSriLaboratorio.Estado.*;

/** Pruebas de contrato sin socket, sin certificados reales y sin acceso a Internet. */
public final class PruebaSoapLaboratorio {
    private static byte[] bytes(String s){return s.getBytes(StandardCharsets.UTF_8);}
    private static String sobre(String ns,String operacion,String contenido) {
        return "<soap:Envelope xmlns:soap='http://schemas.xmlsoap.org/soap/envelope/'>"
                +"<soap:Body><sri:"+operacion+" xmlns:sri='"+ns+"'>"+contenido
                +"</sri:"+operacion+"></soap:Body></soap:Envelope>";
    }
    public static void main(String[] args) throws Exception {
        if(args.length!=1)throw new IllegalArgumentException("Carpeta de muestras firmadas");
        var dir=Path.of(args[0]);
        byte[] firmado=Files.readAllBytes(dir.resolve("factura-firmada-laboratorio.xml"));
        var doc=FirmaLaboratorio.leer(firmado);
        String clave=doc.getElementsByTagName("claveAcceso").item(0).getTextContent();
        var soap=new SoapSriLaboratorio();
        var rec=soap.recepcion(firmado);
        var aut=soap.autorizacion(clave);
        var recDoc=FirmaLaboratorio.leer(rec);
        comprobar(java.util.Arrays.equals(firmado,Base64.getDecoder().decode(
                recDoc.getElementsByTagName("xml").item(0).getTextContent())),"Base64 conserva bytes");
        comprobar(FirmaLaboratorio.leer(aut).getElementsByTagName("claveAccesoComprobante")
                .item(0).getTextContent().equals(clave),"consulta por clave");
        String recibido=sobre(SoapSriLaboratorio.REC,"validarComprobanteResponse",
                "<RespuestaRecepcionComprobante><estado>RECIBIDA</estado><comprobantes/></RespuestaRecepcionComprobante>");
        comprobar(soap.leerRecepcion(bytes(recibido)).estado()==RECIBIDA,"recepción no equivale a autorización");
        String devuelto=sobre(SoapSriLaboratorio.REC,"validarComprobanteResponse",
                "<RespuestaRecepcionComprobante><estado>DEVUELTA</estado><comprobantes><comprobante><mensajes>"
                +"<mensaje><identificador>DEMO</identificador><mensaje>Error ficticio</mensaje><tipo>ERROR</tipo></mensaje>"
                +"</mensajes></comprobante></comprobantes></RespuestaRecepcionComprobante>");
        var d=soap.leerRecepcion(bytes(devuelto));
        comprobar(d.estado()==DEVUELTA && d.mensajes().size()==1,"rechazo y mensaje");
        String prefijo="<RespuestaAutorizacionComprobante><claveAccesoConsultada>"+clave+"</claveAccesoConsultada>";
        String sufijo="</RespuestaAutorizacionComprobante>";
        String pendiente=sobre(SoapSriLaboratorio.AUT,"autorizacionComprobanteResponse",
                prefijo+"<numeroComprobantes>0</numeroComprobantes><autorizaciones/>"+sufijo);
        comprobar(soap.leerAutorizacion(bytes(pendiente),clave).estado()==PENDIENTE,"sin autorización todavía");
        String autorizado=sobre(SoapSriLaboratorio.AUT,"autorizacionComprobanteResponse",prefijo
                +"<numeroComprobantes>1</numeroComprobantes><autorizaciones><autorizacion>"
                +"<estado>AUTORIZADO</estado><numeroAutorizacion>"+clave+"</numeroAutorizacion>"
                +"<ambiente>PRUEBAS</ambiente><comprobante><![CDATA["+new String(firmado,StandardCharsets.UTF_8)
                +"]]></comprobante></autorizacion></autorizaciones>"+sufijo);
        var resultado=soap.leerAutorizacion(bytes(autorizado),clave);
        comprobar(resultado.estado()==AUTORIZADA_DEMO && resultado.comprobante().equals(new String(firmado,StandardCharsets.UTF_8)),
                "autorización ficticia y XML recuperado");
        String rechazado=sobre(SoapSriLaboratorio.AUT,"autorizacionComprobanteResponse",prefijo
                +"<numeroComprobantes>1</numeroComprobantes><autorizaciones><autorizacion>"
                +"<estado>RECHAZADO</estado><ambiente>PRUEBAS</ambiente></autorizacion></autorizaciones>"+sufijo);
        comprobar(soap.leerAutorizacion(bytes(rechazado),clave).estado()==NO_AUTORIZADA,"no autorizado");
        rechazar(()->soap.leerAutorizacion(bytes(autorizado.replace("<ambiente>PRUEBAS","<ambiente>PRODUCCION")),clave));
        rechazar(()->soap.leerAutorizacion(bytes(autorizado.replace("<claveAccesoConsultada>"+clave,
                "<claveAccesoConsultada>0")),clave));
        rechazar(()->soap.leerRecepcion(bytes(recibido.replace("<estado>RECIBIDA</estado>",
                "<estado>RECIBIDA</estado><estado>DEVUELTA</estado>"))));
        rechazar(()->soap.leerRecepcion(bytes("<soap:Envelope xmlns:soap='"+SoapSriLaboratorio.SOAP
                +"'><soap:Body><soap:Fault/></soap:Body></soap:Envelope>")));
        Files.write(dir.resolve("soap-recepcion-solicitud.xml"),rec);
        Files.write(dir.resolve("soap-autorizacion-solicitud.xml"),aut);
        Files.write(dir.resolve("soap-autorizacion-respuesta-ficticia.xml"),bytes(autorizado));
        System.out.println("Contratos SOAP locales aprobados; ninguna comunicación externa.");
    }
    private interface Operacion {void ejecutar() throws Exception;}
    private static void rechazar(Operacion o) throws Exception {
        try{o.ejecutar();throw new AssertionError("Respuesta inválida aceptada");}
        catch(IllegalArgumentException esperado){System.out.println("OK: respuesta inválida rechazada");}
    }
    private static void comprobar(boolean b,String mensaje){
        if(!b)throw new AssertionError(mensaje);
        System.out.println("OK: "+mensaje);
    }
}
