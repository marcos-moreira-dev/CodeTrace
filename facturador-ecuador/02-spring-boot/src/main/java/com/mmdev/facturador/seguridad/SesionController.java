package com.mmdev.facturador.seguridad;

import java.util.Map;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/sesion")
public class SesionController {
    // El token no se guarda en localStorage. El cliente lo solicita de nuevo al iniciar sesión.
    @GetMapping("/csrf")
    public Map<String,String> csrf(CsrfToken token) {
        return Map.of("token",token.getToken(),"header",token.getHeaderName());
    }

    @GetMapping
    public Map<String,String> actual(Authentication auth) {
        boolean admin = auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
        return Map.of("login",auth.getName(),"rol",admin?"ADMIN":"FACTURADOR");
    }
}
