package com.mmdev.facturador.cobros;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.web.server.ResponseStatusException;

/** Cobrar es registrar dinero recibido, no modificar la factura ni su XML. */
@Service
public class CobrosService {
    private final JdbcClient jdbc;
    public CobrosService(JdbcClient jdbc) { this.jdbc = jdbc; }

    public record Solicitud(BigDecimal importe, String medio, UUID claveSolicitud) {}
    public record Pago(long id, String importe, String medio, OffsetDateTime fecha) {}
    public record Saldo(long facturaId, String total, String recibido, String saldo,
                        String estado, boolean admiteCobros, List<Pago> pagos) {}
    private record Factura(BigDecimal total, String estado, String estadoSri) {}
    private record Anterior(long factura, BigDecimal importe, String medio) {}

    @Transactional
    public Saldo registrar(long id, Solicitud s) {
        if (s == null || s.importe() == null || s.importe().signum() <= 0
                || s.importe().stripTrailingZeros().scale() > 2
                || s.claveSolicitud() == null || s.medio() == null
                || !Set.of("DEMO_EFECTIVO", "DEMO_TRANSFERENCIA").contains(s.medio()))
            throw new IllegalArgumentException("Importe, medio o clave de cobro inválidos");

        // Todos los cobros y futuras correcciones bloquean la misma cabecera.
        // READ COMMITTED permite observar el pago de quien obtuvo primero el bloqueo.
        Factura f = factura(id, true);
        var anterior = jdbc.sql("""
                SELECT factura_id, importe, medio FROM pago WHERE clave_solicitud=:clave
                """).param("clave",s.claveSolicitud()).query((rs,i) -> new Anterior(
                rs.getLong("factura_id"),rs.getBigDecimal("importe"),rs.getString("medio"))).optional();
        if (anterior.isPresent()) {
            var p = anterior.get();
            if (p.factura()!=id || p.importe().compareTo(s.importe())!=0 || !p.medio().equals(s.medio()))
                throw conflicto("La clave pertenece a otro cobro");
            return saldoInterno(id,f);
        }
        if (!admite(f)) throw conflicto("Solo se registran cobros de facturas autorizadas en simulación y no rectificadas");
        BigDecimal recibido = recibido(id);
        if (s.importe().compareTo(f.total().subtract(recibido)) > 0)
            throw conflicto("El importe supera el saldo pendiente");
        jdbc.sql("""
                INSERT INTO pago(factura_id,importe,medio,clave_solicitud)
                VALUES(:id,:importe,:medio,:clave)
                """).param("id",id).param("importe",s.importe()).param("medio",s.medio())
                .param("clave",s.claveSolicitud()).update();
        jdbc.sql("""
                INSERT INTO evento_auditoria(usuario_id,accion,entidad,entidad_id,detalle)
                SELECT id,'COBRO_SIMULADO','factura',:factura,jsonb_build_object('importe',CAST(:importe AS numeric))
                FROM usuario WHERE login=:login
                """).param("factura",id).param("importe",s.importe())
                .param("login",org.springframework.security.core.context.SecurityContextHolder
                        .getContext().getAuthentication().getName()).update();
        return saldoInterno(id,f);
    }

    @Transactional(readOnly=true,isolation=Isolation.REPEATABLE_READ)
    public Saldo consultar(long id) { return saldoInterno(id,factura(id,false)); }

    private Factura factura(long id, boolean bloqueo) {
        return jdbc.sql("""
                SELECT total,estado,estado_sri FROM factura
                WHERE id=:id AND ambiente='SIMULACION' AND estado<>'BORRADOR'
                """+(bloqueo?" FOR UPDATE":"")).param("id",id)
                .query((rs,i)->new Factura(rs.getBigDecimal("total"),rs.getString("estado"),
                        rs.getString("estado_sri"))).optional()
                .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Factura emitida no encontrada"));
    }

    private BigDecimal recibido(long id) {
        return jdbc.sql("SELECT coalesce(sum(importe),0.00) FROM pago WHERE factura_id=:id")
                .param("id",id).query(BigDecimal.class).single();
    }

    private boolean admite(Factura f) {
        return f.estado().equals("EMITIDO") && f.estadoSri().equals("AUTORIZADO");
    }

    private Saldo saldoInterno(long id,Factura f) {
        BigDecimal recibido=recibido(id);
        BigDecimal saldo=f.estado().equals("RECTIFICADO")?new BigDecimal("0.00"):f.total().subtract(recibido);
        String estado=f.estado().equals("RECTIFICADO")?"RECTIFICADO":
                saldo.signum()==0?"PAGADO":recibido.signum()==0?"PENDIENTE":"PARCIAL";
        var pagos=jdbc.sql("""
                SELECT id,importe,medio,fecha FROM pago WHERE factura_id=:id ORDER BY id
                """).param("id",id).query((rs,i)->new Pago(rs.getLong("id"),
                rs.getBigDecimal("importe").toPlainString(),rs.getString("medio"),
                rs.getObject("fecha",OffsetDateTime.class))).list();
        return new Saldo(id,f.total().toPlainString(),recibido.toPlainString(),
                saldo.toPlainString(),estado,admite(f)&&saldo.signum()>0,pagos);
    }

    private ResponseStatusException conflicto(String m) {
        return new ResponseStatusException(HttpStatus.CONFLICT,m);
    }
}
