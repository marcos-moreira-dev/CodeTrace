package com.mmdev.facturador.facturacion;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/** El cliente envía la intención comercial, no el precio ni el impuesto definitivo. */
public record VistaPreviaSolicitud(LocalDate fecha, List<Detalle> detalles) {
    public record Detalle(long productoId, BigDecimal cantidad, BigDecimal descuento) {}
}
