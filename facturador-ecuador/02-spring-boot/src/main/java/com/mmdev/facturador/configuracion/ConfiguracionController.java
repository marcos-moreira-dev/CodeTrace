package com.mmdev.facturador.configuracion;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.http.HttpStatus;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/configuracion")
public class ConfiguracionController {
    private final JdbcClient jdbc;
    public ConfiguracionController(JdbcClient jdbc) { this.jdbc=jdbc; }
    public record Emisor(String identificacion,String razonSocial,String direccion,String ambiente) {}
    public record Serie(String establecimiento,String punto,String tipo,long siguiente) {}
    public record Tarifa(String categoria,String codigo,String porcentaje,LocalDate desde,LocalDate hasta) {}
    public record Configuracion(Emisor emisor,List<Serie> series,List<Tarifa> tarifas,
                                String fichaReferencia,boolean transmisionRealHabilitada) {}
    public record Edicion(String razonSocial,String direccion) {}

    @GetMapping
    @Transactional(readOnly=true,isolation=Isolation.REPEATABLE_READ)
    public Configuracion consultar() {
        // La identidad y las series son fijas para el escenario de una sola empresa.
        var emisor=jdbc.sql("""
                SELECT identificacion,razon_social,direccion,ambiente
                FROM emisor WHERE identificacion='EMISOR-DEMO' AND ambiente='SIMULACION'
                """).query((rs,i)->new Emisor(rs.getString("identificacion"),rs.getString("razon_social"),
                rs.getString("direccion"),rs.getString("ambiente"))).single();
        var series=jdbc.sql("""
                SELECT s.establecimiento,s.punto,s.tipo,s.siguiente
                FROM serie_emision s JOIN emisor e ON e.id=s.emisor_id
                WHERE e.identificacion='EMISOR-DEMO' AND e.ambiente='SIMULACION'
                ORDER BY s.tipo
                """).query((rs,i)->new Serie(rs.getString("establecimiento"),rs.getString("punto"),
                rs.getString("tipo"),rs.getLong("siguiente"))).list();
        var tarifas=jdbc.sql("""
                SELECT categoria,codigo,porcentaje,desde,hasta FROM tarifa_tributaria
                WHERE ambiente='SIMULACION' ORDER BY categoria,desde
                """).query((rs,i)->new Tarifa(rs.getString("categoria"),rs.getString("codigo"),
                rs.getBigDecimal("porcentaje").toPlainString(),rs.getObject("desde",LocalDate.class),
                rs.getObject("hasta",LocalDate.class))).list();
        return new Configuracion(emisor,series,tarifas,"2.34 (julio 2026)",false);
    }

    @PutMapping("/emisor")
    @Transactional(isolation=Isolation.REPEATABLE_READ)
    public Configuracion editar(@RequestBody Edicion e) {
        if(e==null || e.razonSocial()==null || e.razonSocial().isBlank()
                || e.razonSocial().trim().length()>120 || e.direccion()==null
                || e.direccion().isBlank() || e.direccion().trim().length()>200)
            throw new IllegalArgumentException("Revisa razón social y dirección ficticias");
        // No se reciben ni modifican RUC, secuenciales, tarifas o ambiente mediante este DTO.
        jdbc.sql("""
                UPDATE emisor SET razon_social=:nombre,direccion=:direccion
                WHERE identificacion='EMISOR-DEMO' AND ambiente='SIMULACION'
                """).param("nombre",e.razonSocial().trim()).param("direccion",e.direccion().trim()).update();
        jdbc.sql("""
                INSERT INTO evento_auditoria(usuario_id,accion,entidad,entidad_id)
                SELECT u.id,'CONFIGURACION_DEMO','emisor',e.id FROM usuario u CROSS JOIN emisor e
                WHERE u.login=:login AND e.identificacion='EMISOR-DEMO'
                """).param("login",org.springframework.security.core.context.SecurityContextHolder
                .getContext().getAuthentication().getName()).update();
        return consultar();
    }

    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String,String> invalido(IllegalArgumentException e) {
        return Map.of("mensaje",e.getMessage());
    }
}
