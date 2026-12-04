package com.mmdev.facturador.catalogo;

import java.math.BigDecimal;

public record Producto(long id, String codigo, String descripcion, String tipo,
                       BigDecimal precio, String categoriaTributaria) {}
