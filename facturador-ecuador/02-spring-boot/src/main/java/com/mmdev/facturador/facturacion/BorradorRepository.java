package com.mmdev.facturador.facturacion;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import com.mmdev.facturador.dominio.Totales;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

@Repository
public class BorradorRepository {
    private final JdbcClient jdbc;
    public BorradorRepository(JdbcClient jdbc) { this.jdbc = jdbc; }

    public long crear(long cliente, LocalDate fecha, Totales t) {
        // RETURNING recupera el id generado por PostgreSQL sin otra consulta.
        return jdbc.sql("""
                INSERT INTO factura(cliente_id, emisor_id, fecha, ambiente,
                    bruto, descuento, base, impuesto, total)
                VALUES (:cliente, (SELECT id FROM emisor WHERE ambiente='SIMULACION'),
                    :fecha, 'SIMULACION', :bruto, :descuento, :base, :impuesto, :total)
                RETURNING id
                """).param("cliente", cliente).param("fecha", fecha)
                .param("bruto", t.bruto()).param("descuento", t.descuento())
                .param("base", t.base()).param("impuesto", t.impuesto())
                .param("total", t.total()).query(Long.class).single();
    }

    public boolean actualizar(long id, int version, long cliente, LocalDate fecha, Totales t) {
        // UPDATE condicional: una edición con versión antigua no sobrescribe otra.
        return jdbc.sql("""
                UPDATE factura SET cliente_id=:cliente, fecha=:fecha, bruto=:bruto,
                    descuento=:descuento, base=:base, impuesto=:impuesto, total=:total,
                    version=version+1
                WHERE id=:id AND version=:version AND estado='BORRADOR' AND ambiente='SIMULACION'
                """).param("id", id).param("version", version).param("cliente", cliente)
                .param("fecha", fecha).param("bruto", t.bruto()).param("descuento", t.descuento())
                .param("base", t.base()).param("impuesto", t.impuesto()).param("total", t.total())
                .update() == 1;
    }

    public void reemplazarDetalles(long id, List<LineaResuelta> lineas, Totales totales) {
        // El servicio llama este método dentro de la misma transacción que la cabecera.
        jdbc.sql("DELETE FROM factura_impuesto WHERE factura_id=:id").param("id", id).update();
        jdbc.sql("DELETE FROM factura_detalle WHERE factura_id=:id").param("id", id).update();
        for (int i = 0; i < lineas.size(); i++) {
            var l = lineas.get(i);
            var r = totales.detalles().get(i);
            jdbc.sql("""
                    INSERT INTO factura_detalle(factura_id,producto_id,descripcion,cantidad,precio,
                        tarifa_id,codigo_impuesto,porcentaje,bruto,descuento,base,impuesto,total)
                    VALUES (:id,:producto,:descripcion,:cantidad,:precio,:tarifa,:codigo,:porcentaje,
                        :bruto,:descuento,:base,:impuesto,:total)
                    """).param("id", id).param("producto", l.producto().id())
                    .param("descripcion", l.producto().descripcion()).param("cantidad", l.linea().cantidad())
                    .param("precio", l.linea().precio()).param("tarifa", l.tarifa().id())
                    .param("codigo", l.tarifa().codigo()).param("porcentaje", l.tarifa().porcentaje())
                    .param("bruto", r.bruto()).param("descuento", l.linea().descuento())
                    .param("base", r.base()).param("impuesto", r.impuesto()).param("total", r.total()).update();
        }
        // GROUP BY construye el resumen tributario a partir de las líneas persistidas.
        jdbc.sql("""
                INSERT INTO factura_impuesto(factura_id,codigo,porcentaje,base,importe)
                SELECT factura_id,codigo_impuesto,porcentaje,SUM(base),SUM(impuesto)
                FROM factura_detalle WHERE factura_id=:id
                GROUP BY factura_id,codigo_impuesto,porcentaje
                """).param("id", id).update();
    }

    public Optional<Borrador> buscar(long id) {
        var detalles = jdbc.sql("""
                SELECT producto_id,descripcion,cantidad,precio,descuento,impuesto,total
                FROM factura_detalle WHERE factura_id=:id ORDER BY id
                """).param("id", id).query((rs, i) -> new Borrador.Detalle(
                rs.getLong("producto_id"), rs.getString("descripcion"), rs.getBigDecimal("cantidad").toPlainString(),
                rs.getBigDecimal("precio").toPlainString(), rs.getBigDecimal("descuento").toPlainString(), rs.getBigDecimal("impuesto").toPlainString(),
                rs.getBigDecimal("total").toPlainString())).list();
        return jdbc.sql("""
                SELECT id,cliente_id,fecha,version,bruto,descuento,base,impuesto,total
                FROM factura WHERE id=:id AND estado='BORRADOR' AND ambiente='SIMULACION'
                """).param("id", id).query((rs, i) -> new Borrador(
                rs.getLong("id"), rs.getLong("cliente_id"), rs.getObject("fecha", LocalDate.class),
                rs.getInt("version"), rs.getBigDecimal("bruto").toPlainString(), rs.getBigDecimal("descuento").toPlainString(),
                rs.getBigDecimal("base").toPlainString(), rs.getBigDecimal("impuesto").toPlainString(), rs.getBigDecimal("total").toPlainString(),
                detalles)).optional();
    }
}
