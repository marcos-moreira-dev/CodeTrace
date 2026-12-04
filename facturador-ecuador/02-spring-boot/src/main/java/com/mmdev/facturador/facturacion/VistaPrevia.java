package com.mmdev.facturador.facturacion;

import java.time.LocalDate;
import com.mmdev.facturador.dominio.Totales;

public record VistaPrevia(String ambiente, LocalDate fecha, Totales totales) {}
