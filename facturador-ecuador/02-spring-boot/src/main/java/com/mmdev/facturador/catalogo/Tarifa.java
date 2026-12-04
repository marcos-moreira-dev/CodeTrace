package com.mmdev.facturador.catalogo;

import java.math.BigDecimal;

public record Tarifa(long id, String codigo, BigDecimal porcentaje) {}
