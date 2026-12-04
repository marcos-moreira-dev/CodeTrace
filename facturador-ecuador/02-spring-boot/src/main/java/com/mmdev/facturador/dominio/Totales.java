package com.mmdev.facturador.dominio;

import java.math.BigDecimal;
import java.util.List;

/** Resultado inmutable del núcleo, independiente de Spring MVC y JDBC. */
public record Totales(List<ResultadoLinea> detalles, BigDecimal bruto,
                      BigDecimal descuento, BigDecimal base,
                      BigDecimal impuesto, BigDecimal total) {
    public Totales {
        detalles = List.copyOf(detalles);
    }
}
