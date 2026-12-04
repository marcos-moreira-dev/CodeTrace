package labs.pricing;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import static org.junit.jupiter.api.Assertions.*;

// Carga el contexto completo; RANDOM_PORT inicia el servidor en un puerto libre.
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class PricingTest {
    // Inyecta el puerto HTTP real asignado durante la prueba.
    @LocalServerPort
    int port;
    private final HttpClient client = HttpClient.newHttpClient();

    private HttpResponse<String> call(String method, String path, String json) throws Exception {
        var request = HttpRequest.newBuilder(URI.create("http://localhost:" + port + path));
        if (json != null) {
            request.header("Content-Type", "application/json");
        }
        request.method(method, json == null ? HttpRequest.BodyPublishers.noBody()
                : HttpRequest.BodyPublishers.ofString(json));
        return client.send(request.build(), HttpResponse.BodyHandlers.ofString());
    }

    // JUnit ejecuta este método como prueba; el contexto Spring se reutiliza cuando corresponde.
    @Test
    void springInjectsSelectedRule() throws Exception {
        var response = call("GET", "/quotes?cents=1000", null);
        assertEquals(200, response.statusCode());
        assertTrue(response.body().contains("\"totalCents\":900"));
        assertEquals(400, call("GET", "/quotes?cents=-1", null).statusCode());
    }

    @Test
    void behaviorCanBeInjectedWithoutSpring() {
        assertEquals(1000, new PricingService(new StandardRule()).quote(1000));
        assertEquals(900, new PricingService(new LoyaltyRule()).quote(1000));
        assertThrows(IllegalArgumentException.class, () -> new PricingService(new StandardRule()).quote(-1));
    }
}
