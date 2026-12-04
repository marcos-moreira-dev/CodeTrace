package com.mmdev.facturador.sri;

import com.mmdev.facturador.facturacion.HistorialService.Documento;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import javax.xml.XMLConstants;
import javax.xml.stream.XMLStreamWriter;
import javax.xml.stream.XMLOutputFactory;
import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.SchemaFactory;

/** XML local, inequívocamente ficticio. StAX escapa los caracteres de los datos. */
public final class XmlDemo {
    public byte[] generar(Documento d) {
        try {
            var salida=new ByteArrayOutputStream();
            var w=XMLOutputFactory.newFactory().createXMLStreamWriter(salida,"UTF-8");
            w.writeStartDocument("UTF-8","1.0");
            w.writeStartElement("facturaDemo");
            w.writeAttribute("ambiente","SIMULACION");
            w.writeAttribute("validezTributaria","NO");
            campo(w,"numero",d.factura().numero());
            campo(w,"fecha",d.factura().fecha().toString());
            campo(w,"emisor",d.emisor());
            campo(w,"comprador",d.factura().cliente());
            campo(w,"identificacion",d.identificacion());
            w.writeStartElement("detalles");
            for (var l:d.detalles()) {
                w.writeStartElement("detalle");
                campo(w,"descripcion",l.descripcion());
                campo(w,"cantidad",l.cantidad());
                campo(w,"precio",l.precio());
                campo(w,"descuento",l.descuento());
                campo(w,"impuesto",l.impuesto());
                campo(w,"total",l.total());
                w.writeEndElement();
            }
            w.writeEndElement();
            campo(w,"base",d.base());
            campo(w,"impuesto",d.impuesto());
            campo(w,"total",d.factura().total());
            w.writeStartElement("formasPago");
            for (var p:d.formasPago()) {
                w.writeStartElement("formaPago");
                campo(w,"codigo",p.codigo());
                campo(w,"importe",p.importe());
                campo(w,"plazoDias",String.valueOf(p.plazoDias()));
                w.writeEndElement();
            }
            w.writeEndElement();
            w.writeEndElement();
            w.writeEndDocument();
            w.close();
            byte[] xml=salida.toByteArray();
            validar(xml);
            return xml;
        } catch (Exception e) {
            throw new IllegalStateException("No se pudo generar XML de simulación",e);
        }
    }

    private void campo(XMLStreamWriter w,String nombre,String valor) throws Exception {
        w.writeStartElement(nombre);
        w.writeCharacters(valor);
        w.writeEndElement();
    }

    public void validar(byte[] xml) {
        try (var xsd=XmlDemo.class.getResourceAsStream("/sri/factura-demo.xsd")) {
            var fabrica=SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI);
            fabrica.setFeature(XMLConstants.FEATURE_SECURE_PROCESSING,true);
            fabrica.setProperty(XMLConstants.ACCESS_EXTERNAL_DTD,"");
            fabrica.setProperty(XMLConstants.ACCESS_EXTERNAL_SCHEMA,"");
            var validador=fabrica.newSchema(new StreamSource(xsd)).newValidator();
            validador.setProperty(XMLConstants.ACCESS_EXTERNAL_DTD,"");
            validador.setProperty(XMLConstants.ACCESS_EXTERNAL_SCHEMA,"");
            validador.validate(new StreamSource(new ByteArrayInputStream(xml)));
        } catch (Exception e) {
            throw new IllegalArgumentException("XML de simulación no válido",e);
        }
    }
}
