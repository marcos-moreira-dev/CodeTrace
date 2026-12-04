package com.mmdev.facturador.facturacion;

import com.mmdev.facturador.catalogo.Producto;
import com.mmdev.facturador.catalogo.Tarifa;
import com.mmdev.facturador.dominio.Linea;

// Conserva las referencias del catálogo junto a la entrada monetaria.
record LineaResuelta(Producto producto, Tarifa tarifa, Linea linea) {}
