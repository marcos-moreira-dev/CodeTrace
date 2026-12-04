package com.mmdev.facturador.dominio;

import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculadoraFacturaTest {
    private final CalculadoraFactura calculadora = new CalculadoraFactura();
    private BigDecimal d(String n) { return new BigDecimal(n); }
    private Linea linea(String cantidad, String precio, String descuento, String tasa) {
        return new Linea("DEMO", d(cantidad), d(precio), d(descuento), "DEMO_" + tasa, d(tasa));
    }

    @Test
    void bienesYServiciosConDescuento() {
        Totales t = calculadora.calcular(List.of(
                linea("2","25","5","10"), linea("1","50","0","0")));
        assertEquals(d("100.00"), t.bruto());
        assertEquals(d("5.00"), t.descuento());
        assertEquals(d("95.00"), t.base());
        assertEquals(d("4.50"), t.impuesto());
        assertEquals(d("99.50"), t.total());
        assertEquals(2, t.detalles().size());
    }

    @Test
    void redondeaPorLinea() {
        Totales t = calculadora.calcular(List.of(linea("3","0.335","0","10")));
        assertEquals(d("1.01"), t.bruto());
        assertEquals(d("0.10"), t.impuesto());
        assertEquals(d("1.11"), t.total());
    }

    @Test
    void rechazaFacturaVacia() {
        assertThrows(IllegalArgumentException.class, () -> calculadora.calcular(List.of()));
    }

    @Test
    void rechazaCantidadYDescuentoInvalidos() {
        assertThrows(IllegalArgumentException.class, () -> calculadora.calcular(List.of(linea("0","25","0","10"))));
        assertThrows(IllegalArgumentException.class, () -> calculadora.calcular(List.of(linea("1","25","26","10"))));
        assertThrows(IllegalArgumentException.class, () -> calculadora.calcular(List.of(linea("1","25","0.001","10"))));
    }

    @Test
    void rechazaPrecioNegativoYExcesoDeEscala() {
        assertThrows(IllegalArgumentException.class, () -> calculadora.calcular(List.of(linea("1","-1","0","10"))));
        assertThrows(IllegalArgumentException.class, () -> calculadora.calcular(List.of(linea("0.0000001","25","0","10"))));
    }

    @Test
    void rechazaImporteQueNoCabeEnPostgresql() {
        assertThrows(IllegalArgumentException.class, () ->
                calculadora.calcular(List.of(linea("999999999999","999999999999","0","10"))));
    }

    @Test
    void compruebaBrutoAgregadoAunqueElTotalSeaCero() {
        Linea grande = linea("90000000", "100000000", "9000000000000000", "0");
        assertThrows(IllegalArgumentException.class, () ->
                calculadora.calcular(List.of(grande, grande)));
    }

    @Test
    void permiteDescuentoCompleto() {
        assertEquals(d("0.00"), calculadora.calcular(List.of(linea("1","25","25","10"))).total());
    }
}
