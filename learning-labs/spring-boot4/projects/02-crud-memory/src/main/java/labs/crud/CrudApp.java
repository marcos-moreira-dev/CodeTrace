package labs.crud;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Combina configuración, autoconfiguración y escaneo de componentes desde este paquete.
@SpringBootApplication
public class CrudApp {
    public static void main(String[] args) {
        // Crea el contexto Spring, configura los beans y arranca el servidor web.
        SpringApplication.run(CrudApp.class, args);
    }
}
