package com.mmdev.facturador.clientes;

import java.util.List;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

@Repository
public class ClienteRepository {
    private final JdbcClient jdbc;
    public ClienteRepository(JdbcClient jdbc) { this.jdbc = jdbc; }

    public List<Cliente> listar() {
        return jdbc.sql("""
                SELECT id, identificacion, nombre FROM cliente
                WHERE activo ORDER BY nombre
                """).query((rs, i) -> new Cliente(rs.getLong("id"),
                rs.getString("identificacion"), rs.getString("nombre"))).list();
    }

    public boolean existe(long id) {
        return jdbc.sql("SELECT EXISTS (SELECT 1 FROM cliente WHERE id=:id AND activo)")
                .param("id", id).query(Boolean.class).single();
    }
}
