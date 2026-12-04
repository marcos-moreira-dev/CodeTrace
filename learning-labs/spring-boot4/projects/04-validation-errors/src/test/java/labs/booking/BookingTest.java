package labs.booking;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import static org.junit.jupiter.api.Assertions.*;

// Carga el contexto completo e inicia un servidor real con RANDOM_PORT.
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class BookingTest {
    // Inyecta el puerto asignado al servidor durante la prueba.
    @LocalServerPort int port;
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

    @Test
    void acceptsAndRejectsExpectedInputs() throws Exception {
        assertEquals(201, call("POST", "/bookings", "{\"customer\":\"Ada\",\"seats\":2}").statusCode());
        var invalid = call("POST", "/bookings", "{\"customer\":\"Ada\",\"seats\":9}");
        assertEquals(400, invalid.statusCode());
        assertTrue(invalid.body().contains("INVALID_BOOKING"));
        assertTrue(invalid.body().contains("seats"));
        var malformed = call("POST", "/bookings", "{");
        assertEquals(400, malformed.statusCode());
        assertTrue(malformed.body().contains("INVALID_JSON"));
    }
}
