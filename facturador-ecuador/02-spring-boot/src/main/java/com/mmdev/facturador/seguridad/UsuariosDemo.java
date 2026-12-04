package com.mmdev.facturador.seguridad;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class UsuariosDemo {
    @Bean
    ApplicationRunner prepararUsuarios(JdbcClient jdbc,PasswordEncoder encoder,
            @Value("${FACTURADOR_ADMIN_PASSWORD:}") String admin,
            @Value("${FACTURADOR_OPERADOR_PASSWORD:}") String operador) {
        // No hay contraseña universal incorporada. Solo se crean cuentas si se proporcionan claves.
        return args -> {
            crear(jdbc,encoder,"admin-demo","ADMIN",admin);
            crear(jdbc,encoder,"operador-demo","FACTURADOR",operador);
        };
    }
    private void crear(JdbcClient jdbc,PasswordEncoder encoder,String login,String rol,String clave) {
        if (clave.isBlank()) return;
        if (clave.length()<12 || clave.getBytes(java.nio.charset.StandardCharsets.UTF_8).length>72)
            throw new IllegalArgumentException("La clave demo debe tener 12 caracteres como mínimo y 72 bytes como máximo");
        // ON CONFLICT no restablece una contraseña previamente creada.
        jdbc.sql("""
                INSERT INTO usuario(nombre,login,clave_hash,rol)
                VALUES(:login,:login,:hash,:rol) ON CONFLICT(login) DO NOTHING
                """).param("login",login).param("hash",encoder.encode(clave)).param("rol",rol).update();
    }
}
