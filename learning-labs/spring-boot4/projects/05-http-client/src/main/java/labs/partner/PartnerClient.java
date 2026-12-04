package labs.partner;

import java.net.URI;
import java.time.Duration;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

/** Outbound adapter. The base URI is configuration, not request input. */
// Permite detectar esta clase como bean en el escaneo de componentes.
@Component
public class PartnerClient {
    private final RestClient client;

    // Value inyecta una propiedad de configuración; tras ':' se indica su valor por defecto.
    public PartnerClient(@Value("${partner.base-url:http://localhost:8099}") String baseUrl) {
        URI base = URI.create(baseUrl);
        if (!"http".equals(base.getScheme()) || !"localhost".equals(base.getHost())) {
            throw new IllegalArgumentException("This offline lab expects a localhost HTTP server");
        }
        // La fábrica configura la creación de las peticiones HTTP salientes.
        var requests = new SimpleClientHttpRequestFactory();
        // Limita cuánto se espera para establecer la conexión.
        requests.setConnectTimeout(Duration.ofSeconds(3));
        // Limita la espera de lectura de la respuesta.
        requests.setReadTimeout(Duration.ofSeconds(3));
        // RestClient es un cliente HTTP síncrono; builder configura la instancia.
        this.client = RestClient.builder()
                .baseUrl(base.toString())
                // Aplica la fábrica y sus límites a las peticiones del cliente.
                .requestFactory(requests)
                .build();
    }

    public String status() {
        // get y uri construyen la petición; retrieve procesa la respuesta y body la convierte al tipo solicitado.
        return client.get().uri("/status").retrieve().body(String.class);
    }
}
