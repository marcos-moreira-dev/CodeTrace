package labs.shop;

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
class ShopTest {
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
    void orderUsesInventoryModule() throws Exception {
        assertTrue(call("GET", "/inventory/CABLE", null).body().contains("\"quantity\":5"));
        assertEquals(201, call("POST", "/orders", "{\"sku\":\"CABLE\",\"quantity\":3}").statusCode());
        assertTrue(call("GET", "/inventory/CABLE", null).body().contains("\"quantity\":2"));
        assertEquals(409, call("POST", "/orders", "{\"sku\":\"CABLE\",\"quantity\":3}").statusCode());
        assertTrue(call("GET", "/inventory/CABLE", null).body().contains("\"quantity\":2"));
    }
}
