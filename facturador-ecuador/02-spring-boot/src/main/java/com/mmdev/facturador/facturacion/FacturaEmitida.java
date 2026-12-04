package com.mmdev.facturador.facturacion;

import java.time.LocalDate;

public record FacturaEmitida(long id, String numero, LocalDate fecha, String ambiente,
                             String estado, String estadoSri, String total, int version) {}
