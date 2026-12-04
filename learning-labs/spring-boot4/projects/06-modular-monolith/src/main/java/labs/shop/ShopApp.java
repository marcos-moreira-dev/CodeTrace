package labs.shop;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Combina configuración, autoconfiguración y escaneo de componentes desde este paquete.
@SpringBootApplication
public class ShopApp {
    public static void main(String[] args) {
        // Crea el contexto de Spring y arranca el servidor web configurado.
        SpringApplication.run(ShopApp.class, args);
    }
}
