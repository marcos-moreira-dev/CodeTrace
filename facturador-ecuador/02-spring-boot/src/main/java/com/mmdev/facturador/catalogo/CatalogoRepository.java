package com.mmdev.facturador.catalogo;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

@Repository
public class CatalogoRepository {
    private final JdbcClient jdbc;

    public CatalogoRepository(JdbcClient jdbc) {
        this.jdbc = jdbc;
    }

    public List<Producto> listar() {
        return jdbc.sql("""
                SELECT id, codigo, descripcion, tipo, precio, categoria_tributaria
                FROM producto WHERE activo ORDER BY codigo
                """).query((rs, i) -> new Producto(
                rs.getLong("id"), rs.getString("codigo"), rs.getString("descripcion"),
                rs.getString("tipo"), rs.getBigDecimal("precio"),
                rs.getString("categoria_tributaria"))).list();
    }

    public Optional<Producto> buscar(long id) {
        // Los parámetros se enlazan; no se concatena el identificador en SQL.
        return jdbc.sql("""
                SELECT id, codigo, descripcion, tipo, precio, categoria_tributaria
                FROM producto WHERE id = :id AND activo
                """).param("id", id).query((rs, i) -> new Producto(
                rs.getLong("id"), rs.getString("codigo"), rs.getString("descripcion"),
                rs.getString("tipo"), rs.getBigDecimal("precio"),
                rs.getString("categoria_tributaria"))).optional();
    }

    public Optional<Tarifa> tarifaSimulada(String categoria, LocalDate fecha) {
        // El rango [desde,hasta) y la exclusión del esquema garantizan a lo sumo una fila.
        return jdbc.sql("""
                SELECT id, codigo, porcentaje FROM tarifa_tributaria
                WHERE categoria = :categoria AND ambiente = 'SIMULACION'
                  AND daterange(desde, hasta, '[)') @> CAST(:fecha AS date)
                """).param("categoria", categoria).param("fecha", fecha)
                .query((rs, i) -> new Tarifa(rs.getLong("id"), rs.getString("codigo"),
                        rs.getBigDecimal("porcentaje"))).optional();
    }
}
