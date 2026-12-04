package com.mmdev.facturador.sri;

import com.mmdev.facturador.facturacion.HistorialService.*;
import java.time.LocalDate;
import java.util.List;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class XmlDemoTest {
    @Test void validaYEscape() {
        var d=new Documento(new Fila(1,"001-001-000000001",LocalDate.of(2026,12,4),
                "A & B","EMITIDO","PENDIENTE","11.00"),"CLIENTE-A","Delta",
                "10.00","0.00","10.00","1.00",
                List.of(new Linea("Cable <demo>","1","10","0","1","11")),
                List.of(new FormaPago("DEMO_EFECTIVO","11.00",0)));
        var generador=new XmlDemo();
        String xml=new String(generador.generar(d),StandardCharsets.UTF_8);
        assertTrue(xml.contains("A &amp; B"));
        assertTrue(xml.contains("Cable &lt;demo&gt;"));
        assertThrows(IllegalArgumentException.class,()->generador.validar(
                xml.replace("validezTributaria=\"NO\"","validezTributaria=\"SI\"").getBytes(StandardCharsets.UTF_8)));
    }
    @Test void rechazaDocumentoIncompleto() {
        assertThrows(IllegalArgumentException.class,()->new XmlDemo().validar(
                "<facturaDemo/>".getBytes(StandardCharsets.UTF_8)));
    }
}
