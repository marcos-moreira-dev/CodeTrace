package com.mmdev.facturador.sri;

import java.security.MessageDigest;
import java.util.HexFormat;
import java.util.Optional;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Adaptador local con memoria persistente. Su transacción es independiente
 * de la preparación y confirmación del documento.
 */
@Service
public class SimuladorSri {
    private final JdbcClient jdbc;
    public SimuladorSri(JdbcClient jdbc) { this.jdbc=jdbc; }
    record Respuesta(String resultado,boolean nueva) {}

    @Transactional(readOnly=true)
    public Optional<String> consultar(long id) {
        return jdbc.sql("SELECT resultado FROM recepcion_demo WHERE documento_id=:id")
                .param("id",id).query(String.class).optional();
    }

    @Transactional
    public Respuesta recibir(long id,String identificador,byte[] xml,String escenario) {
        new XmlDemo().validar(xml);
        String huella;
        try { huella=HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(xml)); }
        catch (Exception e) { throw new IllegalStateException(e); }
        int insertadas=jdbc.sql("""
                INSERT INTO recepcion_demo(documento_id,identificador,huella_xml,resultado)
                VALUES(:id,:clave,:huella,:resultado) ON CONFLICT(documento_id) DO NOTHING
                """).param("id",id).param("clave",identificador).param("huella",huella)
                .param("resultado",escenario.equals("RECHAZAR")?"CORRECCION":"AUTORIZADO").update();
        String conservada=jdbc.sql("SELECT huella_xml FROM recepcion_demo WHERE documento_id=:id")
                .param("id",id).query(String.class).single();
        if (!huella.equals(conservada)) throw new IllegalStateException("El documento cambió tras su recepción");
        return new Respuesta(consultar(id).orElseThrow(),insertadas==1);
    }
}
