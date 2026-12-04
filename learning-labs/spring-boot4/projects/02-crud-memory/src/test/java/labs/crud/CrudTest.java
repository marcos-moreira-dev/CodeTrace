package labs.crud;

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
class CrudTest {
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
    void fullLifecycle() throws Exception {
        var created = call("POST", "/items", "{\"name\":\"Cable\",\"quantity\":3}");
        assertEquals(201, created.statusCode());
        String path = URI.create(created.headers().firstValue("Location").orElseThrow()).getPath();
        assertTrue(call("GET", path, null).body().contains("Cable"));
        assertEquals(200, call("PUT", path, "{\"name\":\"Cable\",\"quantity\":7}").statusCode());
        assertTrue(call("GET", path, null).body().contains("\"quantity\":7"));
        assertEquals(204, call("DELETE", path, null).statusCode());
        assertEquals(404, call("GET", path, null).statusCode());
        assertEquals(400, call("POST", "/items", "{\"name\":\"\",\"quantity\":-1}").statusCode());
    }
}
