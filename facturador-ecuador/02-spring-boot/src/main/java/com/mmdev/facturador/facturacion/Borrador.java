package com.mmdev.facturador.facturacion;

import java.time.LocalDate;
import java.util.List;

public record Borrador(long id, long clienteId, LocalDate fecha, int version,
                       String bruto, String descuento, String base,
                       String impuesto, String total, List<Detalle> detalles) {
    public record Detalle(long productoId, String descripcion, String cantidad,
                          String precio, String descuento, String impuesto,
                          String total) {}
}
