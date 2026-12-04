package com.mmdev.facturador.facturacion;

import java.time.LocalDate;
import java.util.List;
import com.mmdev.facturador.dominio.ResultadoLinea;
import com.mmdev.facturador.dominio.Totales;

/** Contrato HTTP: los decimales viajan como texto, no como Number de JavaScript. */
public record VistaPrevia(String ambiente, LocalDate fecha, Resumen totales) {
    public static VistaPrevia desde(LocalDate fecha, Totales t) {
        return new VistaPrevia("SIMULACION", fecha, new Resumen(
                t.bruto().toPlainString(), t.descuento().toPlainString(),
                t.base().toPlainString(), t.impuesto().toPlainString(), t.total().toPlainString(),
                t.detalles().stream().map(Detalle::desde).toList()));
    }

    public record Resumen(String bruto, String descuento, String base, String impuesto,
                          String total, List<Detalle> detalles) {}

    public record Detalle(String codigo, String cantidad, String precio, String descuento,
                          String codigoImpuesto, String porcentaje, String bruto,
                          String base, String impuesto, String total) {
        static Detalle desde(ResultadoLinea r) {
            var l = r.origen();
            return new Detalle(l.codigo(), l.cantidad().toPlainString(), l.precio().toPlainString(),
                    l.descuento().toPlainString(), l.codigoImpuesto(), l.porcentaje().toPlainString(),
                    r.bruto().toPlainString(), r.base().toPlainString(), r.impuesto().toPlainString(),
                    r.total().toPlainString());
        }
    }
}
