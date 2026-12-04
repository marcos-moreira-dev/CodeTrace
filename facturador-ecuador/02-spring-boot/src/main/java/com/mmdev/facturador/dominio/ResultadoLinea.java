package com.mmdev.facturador.dominio;

import java.math.BigDecimal;

/** Instantánea del cálculo de un detalle; los importes históricos no se recalculan con precios futuros. */
public record ResultadoLinea(Linea origen, BigDecimal bruto, BigDecimal base,
                            BigDecimal impuesto, BigDecimal total) {}
