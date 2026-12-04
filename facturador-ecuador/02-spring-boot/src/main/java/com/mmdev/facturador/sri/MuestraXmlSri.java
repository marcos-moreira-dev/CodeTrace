package com.mmdev.facturador.sri;

import java.io.ByteArrayOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import javax.xml.stream.XMLOutputFactory;
import javax.xml.stream.XMLStreamWriter;

/**
 * Muestras estructurales AISLADAS para comparar con XSD oficiales.
 * No son comprobantes del negocio. Identificaciones deliberadamente ficticias.
 * No contienen firma, no usan credenciales y no se envían a ningún servicio.
 */
public final class MuestraXmlSri {
    private static final LocalDate FECHA=LocalDate.of(2026,12,4);
    private static final String RUC_FICTICIO="0000000000001";

    public static byte[] generar(boolean nota) throws Exception {
        var salida=new ByteArrayOutputStream();
        var w=XMLOutputFactory.newFactory().createXMLStreamWriter(salida,"UTF-8");
        w.writeStartDocument("UTF-8","1.0");
        w.writeStartElement(nota?"notaCredito":"factura");
        w.writeAttribute("id","comprobante");
        w.writeAttribute("version",nota?"1.1.0":"2.1.0");
        w.writeStartElement("infoTributaria");
        campo(w,"ambiente","1"); // Estructura de certificación, no producción.
        campo(w,"tipoEmision","1");
        campo(w,"razonSocial","EMISOR FICTICIO - EJERCICIO ESTRUCTURAL");
        campo(w,"ruc",RUC_FICTICIO);
        campo(w,"claveAcceso",ClaveAcceso.certificacion(FECHA,nota?"04":"01",
                RUC_FICTICIO,"001001",1,nota?"12345679":"12345678"));
        campo(w,"codDoc",nota?"04":"01");
        campo(w,"estab","001");
        campo(w,"ptoEmi","001");
        campo(w,"secuencial","000000001");
        campo(w,"dirMatriz","DIRECCION FICTICIA");
        w.writeEndElement();

        w.writeStartElement(nota?"infoNotaCredito":"infoFactura");
        campo(w,"fechaEmision","04/12/2026");
        campo(w,"tipoIdentificacionComprador","05");
        campo(w,"razonSocialComprador","COMPRADOR FICTICIO");
        campo(w,"identificacionComprador","0000000000");
        if(nota) {
            campo(w,"codDocModificado","01");
            campo(w,"numDocModificado","001-001-000000001");
            campo(w,"fechaEmisionDocSustento","04/12/2026");
        }
        campo(w,"totalSinImpuestos","10.00");
        if(nota) {
            campo(w,"valorModificacion","10.00");
            campo(w,"moneda","DOLAR");
        } else campo(w,"totalDescuento","0.00");
        w.writeStartElement("totalConImpuestos");
        w.writeStartElement("totalImpuesto");
        campo(w,"codigo","2"); // Ejemplo estructural de IVA, no clasificación legal del bien.
        campo(w,"codigoPorcentaje","0");
        campo(w,"baseImponible","10.00");
        campo(w,"valor","0.00");
        w.writeEndElement();
        w.writeEndElement();
        if(nota) campo(w,"motivo","CORRECCION FICTICIA - NO VALIDA");
        else {
            campo(w,"propina","0.00");
            campo(w,"importeTotal","10.00");
            campo(w,"moneda","DOLAR");
            w.writeStartElement("pagos");
            w.writeStartElement("pago");
            campo(w,"formaPago","01");
            campo(w,"total","10.00");
            w.writeEndElement();
            w.writeEndElement();
        }
        w.writeEndElement();

        w.writeStartElement("detalles");
        w.writeStartElement("detalle");
        campo(w,"descripcion","CONCEPTO FICTICIO");
        campo(w,"cantidad","1");
        campo(w,"precioUnitario","10.00");
        campo(w,"descuento","0.00");
        campo(w,"precioTotalSinImpuesto","10.00");
        w.writeStartElement("impuestos");
        w.writeStartElement("impuesto");
        campo(w,"codigo","2");
        campo(w,"codigoPorcentaje","0");
        campo(w,"tarifa","0.00");
        campo(w,"baseImponible","10.00");
        campo(w,"valor","0.00");
        w.writeEndElement();
        w.writeEndElement();
        w.writeEndElement();
        w.writeEndElement();

        w.writeStartElement("infoAdicional");
        w.writeStartElement("campoAdicional");
        w.writeAttribute("nombre","Advertencia");
        w.writeCharacters("MUESTRA ESTRUCTURAL SIN VALIDEZ TRIBUTARIA. NO TRANSMITIR.");
        w.writeEndElement();
        w.writeEndElement();
        w.writeEndElement();
        w.writeEndDocument();
        w.close();
        return salida.toByteArray();
    }

    private static void campo(XMLStreamWriter w,String nombre,String valor) throws Exception {
        w.writeStartElement(nombre);
        w.writeCharacters(valor);
        w.writeEndElement();
    }

    public static void main(String[] args) throws Exception {
        if(args.length!=1) throw new IllegalArgumentException("Indica carpeta de salida de pruebas");
        Path salida=Path.of(args[0]);
        Files.createDirectories(salida);
        Files.write(salida.resolve("factura-estructural-no-valida.xml"),generar(false));
        Files.write(salida.resolve("nota-estructural-no-valida.xml"),generar(true));
    }
}
