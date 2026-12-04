package com.mmdev.facturador.catalogo;

import java.math.BigDecimal;
import java.util.List;
import java.util.Set;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

/** Administración local de datos ficticios. Las bajas no borran referencias históricas. */
@Service
public class AdministracionCatalogos {
    private final JdbcClient jdbc;
    public AdministracionCatalogos(JdbcClient jdbc) { this.jdbc = jdbc; }

    public record ClienteDatos(String identificacion, String nombre, boolean activo) {}
    public record ClienteFila(long id, String identificacion, String nombre, boolean activo) {}
    public record ProductoDatos(String codigo, String descripcion, String tipo, BigDecimal precio,
                                String categoriaTributaria, boolean activo) {}
    public record ProductoFila(long id, String codigo, String descripcion, String tipo, String precio,
                               String categoriaTributaria, boolean activo) {}

    public List<ClienteFila> clientes() {
        return jdbc.sql("SELECT id,identificacion,nombre,activo FROM cliente WHERE tipo_identificacion='DEMO' ORDER BY id")
                .query((rs,i) -> new ClienteFila(rs.getLong("id"),rs.getString("identificacion"),
                        rs.getString("nombre"),rs.getBoolean("activo"))).list();
    }

    public List<ProductoFila> productos() {
        return jdbc.sql("""
                SELECT id,codigo,descripcion,tipo,precio,categoria_tributaria,activo FROM producto ORDER BY id
                """).query((rs,i) -> new ProductoFila(rs.getLong("id"),rs.getString("codigo"),
                rs.getString("descripcion"),rs.getString("tipo"),rs.getBigDecimal("precio").toPlainString(),
                rs.getString("categoria_tributaria"),rs.getBoolean("activo"))).list();
    }

    @Transactional
    public ClienteFila guardarCliente(Long id, ClienteDatos datos) {
        if (datos == null) throw new IllegalArgumentException("Cliente requerido");
        String identificacion = texto(datos.identificacion(), 40, "identificación");
        String nombre = texto(datos.nombre(), 120, "nombre");
        // Solo identificadores de ejercicio, no se validan ni solicitan cédulas/RUC reales.
        if (!identificacion.matches("CLIENTE-[A-Z0-9-]+"))
            throw new IllegalArgumentException("Usa una identificación ficticia CLIENTE-...");
        long guardado;
        if (id == null) {
            guardado = jdbc.sql("""
                    INSERT INTO cliente(tipo_identificacion,identificacion,nombre,activo)
                    VALUES('DEMO',:identificacion,:nombre,:activo) RETURNING id
                    """).param("identificacion",identificacion).param("nombre",nombre)
                    .param("activo",datos.activo()).query(Long.class).single();
        } else {
            // Conservamos la identificación original de un comprador.
            if (jdbc.sql("""
                    UPDATE cliente SET nombre=:nombre,activo=:activo
                    WHERE id=:id AND tipo_identificacion='DEMO' AND identificacion=:identificacion
                    """).param("nombre",nombre).param("activo",datos.activo()).param("id",id)
                    .param("identificacion",identificacion).update()!=1)
                throw new ResponseStatusException(HttpStatus.CONFLICT,"Cliente inexistente o identificación modificada");
            guardado=id;
        }
        return new ClienteFila(guardado,identificacion,nombre,datos.activo());
    }

    @Transactional
    public ProductoFila guardarProducto(Long id, ProductoDatos datos) {
        if (datos == null) throw new IllegalArgumentException("Producto requerido");
        String codigo=texto(datos.codigo(),40,"código");
        String descripcion=texto(datos.descripcion(),120,"descripción");
        if (datos.tipo()==null || !Set.of("BIEN","SERVICIO").contains(datos.tipo())
                || datos.categoriaTributaria()==null
                || !Set.of("DEMO_GRAVADO","DEMO_CERO").contains(datos.categoriaTributaria())
                || datos.precio()==null || datos.precio().signum()<0
                || datos.precio().stripTrailingZeros().scale()>6
                || datos.precio().compareTo(new BigDecimal("100000000"))>=0)
            throw new IllegalArgumentException("Tipo, tarifa ficticia o precio inválido");
        long guardado;
        if (id==null) {
            guardado=jdbc.sql("""
                    INSERT INTO producto(codigo,descripcion,tipo,precio,categoria_tributaria,activo)
                    VALUES(:codigo,:descripcion,:tipo,:precio,:categoria,:activo) RETURNING id
                    """).param("codigo",codigo).param("descripcion",descripcion).param("tipo",datos.tipo())
                    .param("precio",datos.precio()).param("categoria",datos.categoriaTributaria())
                    .param("activo",datos.activo()).query(Long.class).single();
        } else {
            // No se actualiza factura_detalle: el catálogo no es una factura histórica.
            if(jdbc.sql("""
                    UPDATE producto SET descripcion=:descripcion,tipo=:tipo,precio=:precio,
                        categoria_tributaria=:categoria,activo=:activo
                    WHERE id=:id AND codigo=:codigo
                    """).param("descripcion",descripcion).param("tipo",datos.tipo())
                    .param("precio",datos.precio()).param("categoria",datos.categoriaTributaria())
                    .param("activo",datos.activo()).param("id",id).param("codigo",codigo).update()!=1)
                throw new ResponseStatusException(HttpStatus.CONFLICT,"Producto inexistente o código modificado");
            guardado=id;
        }
        return new ProductoFila(guardado,codigo,descripcion,datos.tipo(),datos.precio().toPlainString(),
                datos.categoriaTributaria(),datos.activo());
    }

    private String texto(String valor,int limite,String campo) {
        if (valor==null || valor.isBlank() || valor.trim().length()>limite)
            throw new IllegalArgumentException("Campo inválido: "+campo);
        return valor.trim();
    }
}
