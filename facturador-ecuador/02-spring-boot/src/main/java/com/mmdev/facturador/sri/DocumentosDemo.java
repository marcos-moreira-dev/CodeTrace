package com.mmdev.facturador.sri;

import com.mmdev.facturador.facturacion.HistorialService;
import java.util.Set;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionTemplate;
import org.springframework.web.server.ResponseStatusException;

/** Orquesta pequeñas transacciones; no mantiene una transacción abierta ante el adaptador. */
@Service
public class DocumentosDemo {
    private final JdbcClient jdbc;
    private final TransactionTemplate tx;
    private final HistorialService historial;
    private final SimuladorSri sri;

    public DocumentosDemo(JdbcClient jdbc,TransactionTemplate tx,HistorialService historial,SimuladorSri sri) {
        this.jdbc=jdbc; this.tx=tx; this.historial=historial; this.sri=sri;
    }

    record Tarea(long id,String escenario,String estado,byte[] xml) {}
    public record Resultado(long facturaId,String identificador,String estado,String ambiente) {}

    public Resultado procesar(long factura,String escenario) {
        if (escenario==null || !Set.of("ACEPTAR","RECHAZAR","RESPUESTA_PERDIDA").contains(escenario))
            throw new IllegalArgumentException("Escenario de simulación inválido");
        Tarea tarea=tx.execute(status->preparar(factura,escenario));
        if ("FINALIZADA".equals(tarea.estado()) || "REVISAR".equals(tarea.estado()))
            return estado(factura,tarea.id());

        // Consultar primero: si una respuesta se perdió, no volver a enviar.
        var anterior=sri.consultar(tarea.id());
        if (anterior.isPresent()) {
            finalizar(factura,tarea.id(),anterior.get(),"CONSULTA");
        } else {
            var respuesta=sri.recibir(tarea.id(),"DEMO-"+tarea.id(),tarea.xml(),escenario);
            if (escenario.equals("RESPUESTA_PERDIDA") && respuesta.nueva()) {
                // La recepción ya se confirmó de forma independiente.
                finalizar(factura,tarea.id(),"INCIERTO","RESPUESTA_PERDIDA");
            } else finalizar(factura,tarea.id(),respuesta.resultado(),"RECEPCION");
        }
        return estado(factura,tarea.id());
    }

    private Tarea preparar(long factura,String escenario) {
        var t=jdbc.sql("""
                SELECT id,escenario_demo,estado_tarea,xml_generado FROM documento_electronico
                WHERE factura_id=:factura AND ambiente='SIMULACION' FOR UPDATE
                """).param("factura",factura).query((rs,i)->new Tarea(rs.getLong("id"),
                rs.getString("escenario_demo"),rs.getString("estado_tarea"),rs.getBytes("xml_generado")))
                .optional().orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Documento no encontrado"));
        if (t.escenario()!=null && !t.escenario().equals(escenario))
            throw new ResponseStatusException(HttpStatus.CONFLICT,"El escenario inicial no puede cambiar");
        if (t.escenario()!=null) return t;
        byte[] xml=new XmlDemo().generar(historial.detalle(factura));
        jdbc.sql("""
                UPDATE documento_electronico SET escenario_demo=:escenario,xml_generado=:xml,
                    estado_tarea='PROCESANDO' WHERE id=:id
                """).param("escenario",escenario).param("xml",xml).param("id",t.id()).update();
        jdbc.sql("UPDATE factura SET estado_sri='PROCESANDO' WHERE id=:id")
                .param("id",factura).update();
        return new Tarea(t.id(),escenario,"PROCESANDO",xml);
    }

    private void finalizar(long factura,long id,String estado,String operacion) {
        tx.executeWithoutResult(status->{
            // No retroceder una tarea que otro operador ya confirmó.
            String actual=jdbc.sql("SELECT estado_tarea FROM documento_electronico WHERE id=:id FOR UPDATE")
                    .param("id",id).query(String.class).single();
            if ("FINALIZADA".equals(actual) || "REVISAR".equals(actual)) return;
            String tarea=switch(estado) {
                case "AUTORIZADO" -> "FINALIZADA";
                case "CORRECCION" -> "REVISAR";
                default -> "PROCESANDO";
            };
            jdbc.sql("UPDATE documento_electronico SET estado_tarea=:estado WHERE id=:id")
                    .param("estado",tarea).param("id",id).update();
            jdbc.sql("UPDATE factura SET estado_sri=:estado WHERE id=:id")
                    .param("estado",estado).param("id",factura).update();
            jdbc.sql("""
                    INSERT INTO evento_sri(documento_id,operacion,resultado,mensaje)
                    VALUES(:id,:operacion,:resultado,'Simulador local; sin validez tributaria')
                    """).param("id",id).param("operacion",operacion).param("resultado",estado).update();
        });
    }

    private Resultado estado(long factura,long id) {
        String estado=jdbc.sql("SELECT estado_sri FROM factura WHERE id=:id")
                .param("id",factura).query(String.class).single();
        return new Resultado(factura,"DEMO-"+id,estado,"SIMULACION");
    }

    public record Situacion(String escenario,String estadoTarea,String estadoSri,boolean xmlDisponible) {}

    public Situacion situacion(long factura) {
        return jdbc.sql("""
                SELECT d.escenario_demo,d.estado_tarea,f.estado_sri,d.xml_generado IS NOT NULL AS disponible
                FROM documento_electronico d JOIN factura f ON f.id=d.factura_id
                WHERE f.id=:id AND d.ambiente='SIMULACION'
                """).param("id",factura).query((rs,i)->new Situacion(rs.getString("escenario_demo"),
                rs.getString("estado_tarea"),rs.getString("estado_sri"),rs.getBoolean("disponible")))
                .optional().orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Tarea no encontrada"));
    }

    public byte[] xml(long factura) {
        return jdbc.sql("""
                SELECT xml_generado FROM documento_electronico
                WHERE factura_id=:id AND ambiente='SIMULACION' AND xml_generado IS NOT NULL
                """).param("id",factura).query((rs,i)->rs.getBytes(1)).optional()
                .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"XML no generado"));
    }
}
