package labs.booking;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Combina configuración, autoconfiguración y escaneo de componentes desde este paquete.
@SpringBootApplication
public class BookingApp {
    public static void main(String[] args) {
        // Crea el contexto de Spring y arranca el servidor web configurado.
        SpringApplication.run(BookingApp.class, args);
    }
}
