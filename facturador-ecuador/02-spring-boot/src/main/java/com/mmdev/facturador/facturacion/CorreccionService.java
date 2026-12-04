package com.mmdev.facturador.facturacion;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

/**
 * Corrección total LOCAL de estudio. No genera una nota de crédito electrónica
 * oficial, no consulta elegibilidad tributaria y no comunica nada al SRI.
 */
@Service
public class CorreccionService {
    private final JdbcClient jdbc;
    public CorreccionService(JdbcClient jdbc) { this.jdbc=jdbc; }
    public record Solicitud(String motivo,UUID claveSolicitud) {}
    public record Nota(long id,long facturaId,String numero,LocalDate fecha,String motivo,String total,
                       String ambiente) {}
    private record Origen(long emisor,String estado,String estadoSri,LocalDate fecha,BigDecimal total) {}
    private record Serie(long id,long numero) {}
    private record Existente(Nota nota,UUID clave) {}

    @Transactional
    public Nota corregir(long id,Solicitud solicitud) {
        if (solicitud==null || solicitud.claveSolicitud()==null || solicitud.motivo()==null
                || solicitud.motivo().isBlank() || solicitud.motivo().trim().length()>250)
            throw new IllegalArgumentException("Indica un motivo de hasta 250 caracteres y una clave");
        String motivo=solicitud.motivo().trim();

        // Es el mismo bloqueo que utiliza CobrosService. No puede cobrar y rectificar
        // simultáneamente sin que uno vea los cambios del otro.
        var f=jdbc.sql("""
                SELECT emisor_id,estado,estado_sri,fecha,total FROM factura
                WHERE id=:id AND ambiente='SIMULACION' AND estado<>'BORRADOR' FOR UPDATE
                """).param("id",id).query((rs,i)->new Origen(rs.getLong("emisor_id"),
                rs.getString("estado"),rs.getString("estado_sri"),rs.getObject("fecha",LocalDate.class),
                rs.getBigDecimal("total"))).optional().orElseThrow(()->noExiste());
        var anterior=existente(id);
        if (anterior.isPresent()) {
            var n=anterior.get();
            if (n.clave().equals(solicitud.claveSolicitud()) && n.nota().motivo().equals(motivo))
                return n.nota();
            throw conflicto("La factura ya tiene una corrección local");
        }
        if (!f.estado().equals("EMITIDO") || !f.estadoSri().equals("AUTORIZADO"))
            throw conflicto("Se requiere autorización simulada");
        boolean pagos=jdbc.sql("SELECT EXISTS (SELECT 1 FROM pago WHERE factura_id=:id)")
                .param("id",id).query(Boolean.class).single();
        if (pagos) throw conflicto("Este ejercicio no corrige facturas cobradas: requiere modelar devoluciones");
        var serie=jdbc.sql("""
                UPDATE serie_emision SET siguiente=siguiente+1
                WHERE emisor_id=:emisor AND establecimiento='001' AND punto='001'
                  AND tipo='NOTA_CREDITO' AND siguiente<=999999999
                RETURNING id,siguiente-1 numero
                """).param("emisor",f.emisor()).query((rs,i)->new Serie(rs.getLong("id"),
                rs.getLong("numero"))).optional().orElseThrow(()->conflicto("Serie no disponible"));
        long nota=jdbc.sql("""
                INSERT INTO nota_credito(factura_id,serie_id,secuencial,motivo,total,fecha,clave_solicitud)
                VALUES(:id,:serie,:numero,:motivo,:total,:fecha,:clave) RETURNING id
                """).param("id",id).param("serie",serie.id()).param("numero",serie.numero())
                .param("motivo",motivo).param("total",f.total()).param("fecha",f.fecha())
                .param("clave",solicitud.claveSolicitud()).query(Long.class).single();
        jdbc.sql("""
                INSERT INTO nota_credito_detalle(nota_id,detalle_origen,importe)
                SELECT :nota,id,total FROM factura_detalle WHERE factura_id=:id
                """).param("nota",nota).param("id",id).update();
        jdbc.sql("UPDATE factura SET estado='RECTIFICADO',version=version+1 WHERE id=:id")
                .param("id",id).update();
        jdbc.sql("""
                INSERT INTO evento_auditoria(usuario_id,accion,entidad,entidad_id,detalle)
                SELECT id,'CORRECCION_LOCAL','nota_credito',:nota,jsonb_build_object('factura',CAST(:factura AS bigint))
                FROM usuario WHERE login=:login
                """).param("nota",nota).param("factura",id).param("login",
                org.springframework.security.core.context.SecurityContextHolder.getContext()
                        .getAuthentication().getName()).update();
        // No tocar importes, recepción simulada ni XML de la factura original.
        return existente(id).orElseThrow().nota();
    }

    @Transactional(readOnly=true)
    public Nota consultar(long id) {
        return existente(id).orElseThrow(()->noExiste()).nota();
    }

    private Optional<Existente> existente(long id) {
        return jdbc.sql("""
                SELECT n.id,n.factura_id,s.establecimiento||'-'||s.punto||'-'||lpad(n.secuencial::text,9,'0') numero,
                       n.fecha,n.motivo,n.total,n.clave_solicitud
                FROM nota_credito n JOIN serie_emision s ON s.id=n.serie_id
                JOIN factura f ON f.id=n.factura_id AND f.ambiente='SIMULACION'
                WHERE n.factura_id=:id
                """).param("id",id).query((rs,i)->new Existente(new Nota(rs.getLong("id"),
                rs.getLong("factura_id"),rs.getString("numero"),rs.getObject("fecha",LocalDate.class),
                rs.getString("motivo"),rs.getBigDecimal("total").toPlainString(),"SIMULACION"),
                rs.getObject("clave_solicitud",UUID.class))).optional();
    }
    private ResponseStatusException noExiste() {
        return new ResponseStatusException(HttpStatus.NOT_FOUND,"Factura o corrección no encontrada");
    }
    private ResponseStatusException conflicto(String mensaje) {
        return new ResponseStatusException(HttpStatus.CONFLICT,mensaje);
    }
}
