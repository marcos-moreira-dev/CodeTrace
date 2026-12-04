package com.mmdev.facturador.seguridad;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.HttpStatusEntryPoint;

@Configuration
public class SeguridadConfig {
    @Bean
    PasswordEncoder codificador() { return new BCryptPasswordEncoder(); }

    @Bean
    UserDetailsService usuarios(JdbcClient jdbc) {
        // Las contraseñas permanecen como hash en PostgreSQL.
        return login -> jdbc.sql("""
                SELECT login,clave_hash,rol,activo FROM usuario WHERE login=:login
                """).param("login",login).query((rs,i) -> User.withUsername(rs.getString("login"))
                .password(rs.getString("clave_hash")).roles(rs.getString("rol"))
                .disabled(!rs.getBoolean("activo")).build()).optional()
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no disponible"));
    }

    @Bean
    SecurityFilterChain filtros(HttpSecurity http) throws Exception {
        // Se conserva CSRF por defecto: token de sesión y cabecera X-CSRF-TOKEN.
        // La autenticación por formulario utiliza la sesión HTTP de Spring Security.
        http.authorizeHttpRequests(auth -> auth
                .dispatcherTypeMatchers(jakarta.servlet.DispatcherType.ERROR).permitAll()
                .requestMatchers(org.springframework.http.HttpMethod.POST,"/api/correcciones/**").hasRole("ADMIN")
                .requestMatchers("/api/simulador/**").hasRole("ADMIN")
                .requestMatchers("/api/sesion/csrf","/api/sesion/entrar").permitAll()
                .requestMatchers("/api/configuracion/**").hasRole("ADMIN")
                .requestMatchers("/api/catalogos/**").hasRole("ADMIN")
                .requestMatchers("/api/**").hasAnyRole("ADMIN","FACTURADOR")
                .anyRequest().denyAll())
            .requestCache(cache -> cache.disable())
            .exceptionHandling(errors -> errors.authenticationEntryPoint(
                    new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED)))
            .formLogin(login -> login.loginProcessingUrl("/api/sesion/entrar")
                    .successHandler((req,res,auth) -> res.setStatus(204))
                    .failureHandler((req,res,error) -> res.setStatus(401)))
            .logout(logout -> logout.logoutUrl("/api/sesion/salir")
                    .logoutSuccessHandler((req,res,auth) -> res.setStatus(204)));
        return http.build();
    }
}
