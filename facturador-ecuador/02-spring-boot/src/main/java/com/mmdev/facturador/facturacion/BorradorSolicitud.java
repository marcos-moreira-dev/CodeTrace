package com.mmdev.facturador.facturacion;

import java.time.LocalDate;
import java.util.List;

public record BorradorSolicitud(long clienteId, LocalDate fecha,
                                List<VistaPreviaSolicitud.Detalle> detalles, Integer version) {
    VistaPreviaSolicitud vistaPrevia() {
        return new VistaPreviaSolicitud(fecha, detalles);
    }
}
