package labs.partner;

import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.atomic.AtomicBoolean;
import org.junit.jupiter.api.AfterAll;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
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
class PartnerTest {
    private static final AtomicBoolean FAIL = new AtomicBoolean();
    private static final HttpServer stub = startStub();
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

    private static HttpServer startStub() {
        try {
            HttpServer server = HttpServer.create(new InetSocketAddress("localhost", 0), 0);
            server.createContext("/status", exchange -> {
                try {
                    byte[] body = "READY".getBytes(StandardCharsets.UTF_8);
                    exchange.getResponseHeaders().set("Content-Type", "text/plain");
                    exchange.sendResponseHeaders(FAIL.get() ? 503 : 200, body.length);
                    exchange.getResponseBody().write(body);
                } finally {
                    exchange.close();
                }
            });
            server.start();
            return server;
        } catch (Exception ex) {
            throw new IllegalStateException(ex);
        }
    }

    // Registra propiedades dinámicas antes de crear el contexto de pruebas.
    @DynamicPropertySource
    static void properties(DynamicPropertyRegistry registry) {
        // Proporciona el valor de configuración desde un proveedor, no desde una constante fija.
        registry.add("partner.base-url", () -> "http://localhost:" + stub.getAddress().getPort());
    }

    @AfterAll
    static void stopStub() {
        stub.stop(0);
    }

    @Test
    void callsLocalPartner() throws Exception {
        var response = call("GET", "/partner-status", null);
        assertEquals(200, response.statusCode());
        assertTrue(response.body().contains("READY"));
        FAIL.set(true);
        try {
            assertEquals(502, call("GET", "/partner-status", null).statusCode());
        } finally {
            FAIL.set(false);
        }
    }
}
