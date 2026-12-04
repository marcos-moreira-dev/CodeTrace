package com.mmdev.facturador.facturacion;

import java.time.LocalDate;
import java.util.List;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/monitor")
public class MonitorController {
    private final JdbcClient jdbc;
    public MonitorController(JdbcClient jdbc) { this.jdbc=jdbc; }

    public record Indicadores(long emitidas,long autorizadas,long pendientes,long revision,
                              String totalAutorizado,String recibido,String saldo) {}
    public record Estado(String nombre,long cantidad) {}
    public record Monitor(LocalDate fecha,Indicadores indicadores,List<Estado> estados) {}

    @GetMapping
    @Transactional(readOnly=true)
    public Monitor consultar(@RequestParam LocalDate fecha) {
        // Primero agrupamos pagos por factura. Un JOIN directo duplicaría los totales.
        var datos=jdbc.sql("""
                WITH cobros AS (
                    SELECT factura_id,sum(importe) recibido FROM pago GROUP BY factura_id
                ), documentos AS (
                    SELECT f.estado_sri,f.total,coalesce(c.recibido,0) recibido
                    FROM factura f LEFT JOIN cobros c ON c.factura_id=f.id
                    WHERE f.ambiente='SIMULACION' AND f.estado='EMITIDO' AND f.fecha=:fecha
                )
                SELECT count(*) emitidas,
                    count(*) FILTER (WHERE estado_sri='AUTORIZADO') autorizadas,
                    count(*) FILTER (WHERE estado_sri IN ('PENDIENTE','PROCESANDO','INCIERTO')) pendientes,
                    count(*) FILTER (WHERE estado_sri='CORRECCION') revision,
                    coalesce(sum(total) FILTER (WHERE estado_sri='AUTORIZADO'),0.00) total,
                    coalesce(sum(recibido) FILTER (WHERE estado_sri='AUTORIZADO'),0.00) recibido,
                    coalesce(sum(total-recibido) FILTER (WHERE estado_sri='AUTORIZADO'),0.00) saldo
                FROM documentos
                """).param("fecha",fecha).query((rs,i)->new Indicadores(rs.getLong("emitidas"),
                rs.getLong("autorizadas"),rs.getLong("pendientes"),rs.getLong("revision"),
                rs.getBigDecimal("total").toPlainString(),rs.getBigDecimal("recibido").toPlainString(),
                rs.getBigDecimal("saldo").toPlainString())).single();
        return new Monitor(fecha,datos,List.of(new Estado("Autorizadas",datos.autorizadas()),
                new Estado("Pendientes o inciertas",datos.pendientes()),new Estado("Requieren revisión",datos.revision())));
    }
}
