package com.mmdev.facturador.dominio;

import java.math.BigDecimal;

/** Entrada monetaria ya resuelta por el catálogo del servidor, nunca por el navegador. */
public record Linea(String codigo, BigDecimal cantidad, BigDecimal precio,
                    BigDecimal descuento, String codigoImpuesto, BigDecimal porcentaje) {}
