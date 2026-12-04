package com.mmdev.facturador.facturacion;

import java.time.LocalDate;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.web.server.ResponseStatusException;

/** Consulta documental: usa las instantáneas de emisión, no el catálogo vigente. */
@Service
public class HistorialService {
    private final JdbcClient jdbc;
    public HistorialService(JdbcClient jdbc) { this.jdbc = jdbc; }

    public record Fila(long id, String numero, LocalDate fecha, String cliente,
                       String estado, String estadoSri, String total) {}
    public record Linea(String descripcion, String cantidad, String precio,
                        String descuento, String impuesto, String total) {}
    public record FormaPago(String codigo, String importe, int plazoDias) {}
    public record Documento(Fila factura, String identificacion, String emisor,
                            String bruto, String descuento, String base, String impuesto,
                            List<Linea> detalles, List<FormaPago> formasPago) {}

    private static final String FILAS = """
            SELECT f.id,s.establecimiento||'-'||s.punto||'-'||lpad(f.secuencial::text,9,'0') numero,
                   f.fecha,f.comprador_snapshot->>'nombre' cliente,f.estado,f.estado_sri,f.total,
                   f.comprador_snapshot->>'identificacion' identificacion,
                   f.emisor_snapshot->>'razonSocial' emisor,
                   f.bruto,f.descuento,f.base,f.impuesto
            FROM factura f JOIN serie_emision s ON s.id=f.serie_id
            WHERE f.ambiente='SIMULACION' AND f.estado<>'BORRADOR'
            """;

    @Transactional(readOnly = true)
    public List<Fila> listar() {
        // Este primer historial limita la consulta a los 100 documentos más recientes.
        return jdbc.sql(FILAS + " ORDER BY f.id DESC LIMIT 100")
                .query((rs,i) -> fila(rs)).list();
    }

    @Transactional(readOnly = true, isolation = Isolation.REPEATABLE_READ)
    public Documento detalle(long id) {
        var lineas = jdbc.sql("""
                SELECT descripcion,cantidad,precio,descuento,impuesto,total
                FROM factura_detalle WHERE factura_id=:id ORDER BY id
                """).param("id",id).query((rs,i) -> new Linea(rs.getString("descripcion"),
                decimal(rs,"cantidad"),decimal(rs,"precio"),decimal(rs,"descuento"),
                decimal(rs,"impuesto"),decimal(rs,"total"))).list();
        var formas = jdbc.sql("""
                SELECT codigo,importe,plazo_dias FROM factura_forma_pago
                WHERE factura_id=:id ORDER BY id
                """).param("id",id).query((rs,i) -> new FormaPago(rs.getString("codigo"),
                decimal(rs,"importe"),rs.getInt("plazo_dias"))).list();
        return jdbc.sql(FILAS + " AND f.id=:id").param("id",id)
                .query((rs,i) -> new Documento(fila(rs),rs.getString("identificacion"),
                        rs.getString("emisor"),decimal(rs,"bruto"),decimal(rs,"descuento"),
                        decimal(rs,"base"),decimal(rs,"impuesto"),lineas,formas))
                .optional().orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Comprobante emitido no encontrado"));
    }

    private static Fila fila(java.sql.ResultSet rs) throws java.sql.SQLException {
        return new Fila(rs.getLong("id"),rs.getString("numero"),rs.getObject("fecha",LocalDate.class),
                rs.getString("cliente"),rs.getString("estado"),rs.getString("estado_sri"),decimal(rs,"total"));
    }

    private static String decimal(java.sql.ResultSet rs,String columna) throws java.sql.SQLException {
        return rs.getBigDecimal(columna).toPlainString();
    }
}
