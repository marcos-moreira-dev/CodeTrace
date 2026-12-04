package com.mmdev.facturador.facturacion;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public record Borrador(long id, long clienteId, LocalDate fecha, int version,
                       BigDecimal bruto, BigDecimal descuento, BigDecimal base,
                       BigDecimal impuesto, BigDecimal total, List<Detalle> detalles) {
    public record Detalle(long productoId, String descripcion, BigDecimal cantidad,
                          BigDecimal precio, BigDecimal descuento, BigDecimal impuesto,
                          BigDecimal total) {}
}
