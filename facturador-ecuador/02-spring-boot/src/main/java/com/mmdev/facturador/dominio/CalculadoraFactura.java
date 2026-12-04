package com.mmdev.facturador.dominio;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

/** Política monetaria local v1. No afirma cumplimiento de las reglas de redondeo del SRI. */
public final class CalculadoraFactura {
    private static final BigDecimal CERO = new BigDecimal("0.00");
    private static final BigDecimal CIEN = new BigDecimal("100");
    private static final BigDecimal LIMITE_IMPORTE = new BigDecimal("10000000000000000");

    public Totales calcular(List<Linea> lineas) {
        if (lineas == null || lineas.isEmpty()) {
            throw new IllegalArgumentException("La factura requiere al menos una línea");
        }
        var detalles = new ArrayList<ResultadoLinea>();
        BigDecimal bruto = CERO, descuento = CERO, base = CERO, impuesto = CERO, total = CERO;
        for (Linea linea : lineas) {
            ResultadoLinea resultado = calcularLinea(linea);
            detalles.add(resultado);
            bruto = bruto.add(resultado.bruto());
            descuento = descuento.add(linea.descuento());
            base = base.add(resultado.base());
            impuesto = impuesto.add(resultado.impuesto());
            total = total.add(resultado.total());
        }
        // NUMERIC(18,2) admite como máximo dieciséis dígitos enteros.
        comprobarImporte(bruto);
        comprobarImporte(descuento);
        comprobarImporte(base);
        comprobarImporte(impuesto);
        comprobarImporte(total);
        return new Totales(detalles, bruto, dinero(descuento), base, impuesto, total);
    }

    private ResultadoLinea calcularLinea(Linea linea) {
        if (linea == null || linea.codigo() == null || linea.codigo().isBlank()
                || linea.codigoImpuesto() == null || linea.codigoImpuesto().isBlank()) {
            throw new IllegalArgumentException("Línea o código inválido");
        }
        validarDecimal(linea.cantidad(), 6, 12, "cantidad");
        validarDecimal(linea.precio(), 6, 12, "precio");
        validarDecimal(linea.descuento(), 2, 16, "descuento");
        validarDecimal(linea.porcentaje(), 4, 3, "porcentaje");
        if (linea.cantidad().signum() <= 0 || linea.porcentaje().compareTo(CIEN) > 0) {
            throw new IllegalArgumentException("Cantidad o porcentaje fuera de rango");
        }
        // BigDecimal conserva decimales exactos. Nunca se construye a partir de double.
        BigDecimal bruto = dinero(linea.cantidad().multiply(linea.precio()));
        comprobarImporte(bruto);
        if (linea.descuento().compareTo(bruto) > 0) {
            throw new IllegalArgumentException("Descuento supera el importe bruto");
        }
        BigDecimal base = bruto.subtract(dinero(linea.descuento()));
        BigDecimal impuesto = dinero(base.multiply(linea.porcentaje()).movePointLeft(2));
        BigDecimal total = base.add(impuesto);
        comprobarImporte(total);
        return new ResultadoLinea(linea, bruto, base, impuesto, total);
    }

    private static void validarDecimal(BigDecimal valor, int escala, int enteros, String campo) {
        if (valor == null || valor.signum() < 0 || valor.stripTrailingZeros().scale() > escala
                || valor.compareTo(BigDecimal.TEN.pow(enteros)) >= 0) {
            throw new IllegalArgumentException("Valor inválido: " + campo);
        }
    }

    private static BigDecimal dinero(BigDecimal valor) {
        return valor.setScale(2, RoundingMode.HALF_UP);
    }

    private static void comprobarImporte(BigDecimal valor) {
        if (valor.compareTo(LIMITE_IMPORTE) >= 0) {
            throw new IllegalArgumentException("Importe excede precisión de almacenamiento");
        }
    }
}
