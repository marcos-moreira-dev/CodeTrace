package com.mmdev.facturador.facturacion;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

@Repository
public class EmisionRepository {
    private final JdbcClient jdbc;
    public EmisionRepository(JdbcClient jdbc) { this.jdbc = jdbc; }

    record Estado(long id, long emisorId, String estado, int version, UUID clave, BigDecimal total) {}
    record Serie(long id, long secuencial) {}

    Optional<Estado> bloquear(long id) {
        // FOR UPDATE serializa emisión y edición de la misma factura.
        return jdbc.sql("""
                SELECT id,emisor_id,estado,version,clave_solicitud,total FROM factura
                WHERE id=:id AND ambiente='SIMULACION' FOR UPDATE
                """).param("id", id).query((rs, i) -> new Estado(rs.getLong("id"),
                rs.getLong("emisor_id"), rs.getString("estado"), rs.getInt("version"),
                rs.getObject("clave_solicitud", UUID.class), rs.getBigDecimal("total"))).optional();
    }

    boolean consistente(long id) {
        // La cabecera debe coincidir con sus líneas e impuestos antes de reservar un número.
        return jdbc.sql("""
                SELECT EXISTS (
                    SELECT 1 FROM factura f
                    JOIN cliente c ON c.id=f.cliente_id AND c.activo
                    JOIN emisor e ON e.id=f.emisor_id AND e.ambiente='SIMULACION'
                    JOIN LATERAL (
                        SELECT count(*) n,sum(bruto) bruto,sum(descuento) descuento,
                            sum(base) base,sum(impuesto) impuesto,sum(total) total
                        FROM factura_detalle WHERE factura_id=f.id
                    ) d ON true
                    WHERE f.id=:id AND d.n>0
                      AND (f.bruto,f.descuento,f.base,f.impuesto,f.total)=
                          (d.bruto,d.descuento,d.base,d.impuesto,d.total)
                      AND NOT EXISTS (
                        SELECT 1 FROM factura_detalle l
                        LEFT JOIN producto p ON p.id=l.producto_id
                        LEFT JOIN tarifa_tributaria t ON t.id=l.tarifa_id
                        WHERE l.factura_id=f.id AND (
                            p.activo IS DISTINCT FROM true OR p.precio<>l.precio
                            OR p.descripcion<>l.descripcion OR t.categoria<>p.categoria_tributaria
                            OR t.ambiente<>'SIMULACION' OR t.codigo<>l.codigo_impuesto
                            OR t.porcentaje<>l.porcentaje
                            OR NOT (daterange(t.desde,t.hasta,'[)') @> f.fecha)
                        )
                      )
                      AND NOT EXISTS (
                        (SELECT codigo,porcentaje,base,importe FROM factura_impuesto WHERE factura_id=f.id
                         EXCEPT SELECT codigo_impuesto,porcentaje,sum(base),sum(impuesto)
                         FROM factura_detalle WHERE factura_id=f.id GROUP BY codigo_impuesto,porcentaje)
                        UNION ALL
                        (SELECT codigo_impuesto,porcentaje,sum(base),sum(impuesto)
                         FROM factura_detalle WHERE factura_id=f.id GROUP BY codigo_impuesto,porcentaje
                         EXCEPT SELECT codigo,porcentaje,base,importe FROM factura_impuesto WHERE factura_id=f.id)
                      )
                )
                """).param("id", id).query(Boolean.class).single();
    }

    Optional<Serie> reservar(long emisorId) {
        // UPDATE bloquea la fila de la serie; RETURNING entrega el número reservado.
        // Si una operación posterior falla, el incremento también se revierte.
        return jdbc.sql("""
                UPDATE serie_emision SET siguiente=siguiente+1
                WHERE emisor_id=:emisor AND establecimiento='001' AND punto='001'
                  AND tipo='FACTURA' AND siguiente<=999999999
                RETURNING id,siguiente-1 AS reservado
                """).param("emisor", emisorId).query((rs, i) ->
                new Serie(rs.getLong("id"), rs.getLong("reservado"))).optional();
    }

    void emitir(long id, Serie serie, EmisionSolicitud solicitud, BigDecimal total) {
        // jsonb_build_object congela datos de emisor y comprador sin copiar campos futuros.
        int filas = jdbc.sql("""
                UPDATE factura f SET serie_id=:serie,secuencial=:numero,clave_solicitud=:clave,
                    estado='EMITIDO',estado_sri='PENDIENTE',version=f.version+1,
                    comprador_snapshot=jsonb_build_object('tipo',c.tipo_identificacion,
                        'identificacion',c.identificacion,'nombre',c.nombre,'direccion',c.direccion,'correo',c.correo),
                    emisor_snapshot=jsonb_build_object('identificacion',e.identificacion,
                        'razonSocial',e.razon_social,'direccion',e.direccion,'rucProveedor',e.ruc_proveedor,
                        'establecimiento','001','punto','001')
                FROM cliente c,emisor e
                WHERE f.id=:id AND f.cliente_id=c.id AND c.activo
                  AND f.emisor_id=e.id AND e.ambiente='SIMULACION' AND f.estado='BORRADOR'
                """).param("serie", serie.id()).param("numero", serie.secuencial())
                .param("clave", solicitud.claveSolicitud()).param("id", id).update();
        if (filas != 1) throw new IllegalStateException("El borrador dejó de estar disponible");
        jdbc.sql("""
                INSERT INTO factura_forma_pago(factura_id,codigo,importe,plazo_dias)
                VALUES(:id,:codigo,:total,:plazo)
                """).param("id", id).param("codigo", solicitud.formaPago())
                .param("total", total).param("plazo", solicitud.plazoDias()).update();
        // El registro de trabajo queda confirmado junto con la factura (outbox local).
        jdbc.sql("""
                INSERT INTO documento_electronico(factura_id,ambiente,estado_tarea)
                VALUES(:id,'SIMULACION','PENDIENTE')
                """).param("id", id).update();
        jdbc.sql("""
                INSERT INTO evento_auditoria(accion,entidad,entidad_id,detalle)
                VALUES('EMISION_SIMULADA','factura',:id,jsonb_build_object('ambiente','SIMULACION'))
                """).param("id", id).update();
    }

    Optional<FacturaEmitida> buscar(long id) {
        return jdbc.sql("""
                SELECT f.id,s.establecimiento||'-'||s.punto||'-'||lpad(f.secuencial::text,9,'0') numero,
                    f.fecha,f.ambiente,f.estado,f.estado_sri,f.total,f.version
                FROM factura f JOIN serie_emision s ON s.id=f.serie_id
                WHERE f.id=:id AND f.ambiente='SIMULACION' AND f.estado<>'BORRADOR'
                """).param("id", id).query((rs, i) -> new FacturaEmitida(
                rs.getLong("id"), rs.getString("numero"), rs.getObject("fecha", LocalDate.class),
                rs.getString("ambiente"), rs.getString("estado"), rs.getString("estado_sri"),
                rs.getBigDecimal("total").toPlainString(), rs.getInt("version"))).optional();
    }
}
