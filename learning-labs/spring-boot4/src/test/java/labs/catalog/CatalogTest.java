package labs.catalog;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import java.net.*;
import java.net.http.*;
import static org.junit.jupiter.api.Assertions.*;
// Carga el contexto completo; RANDOM_PORT inicia el servidor en un puerto libre.
@SpringBootTest(webEnvironment=SpringBootTest.WebEnvironment.RANDOM_PORT) class CatalogTest {
    // Inyecta el puerto HTTP real asignado durante la prueba.
    @LocalServerPort
    int port;
    // JUnit ejecuta este método como prueba; el contexto Spring se reutiliza cuando corresponde.
    @Test void search()throws Exception {
        var r=HttpClient.newHttpClient().send(HttpRequest.newBuilder(URI.create("http://localhost:"+port+"/products?q=mouse")).GET().build(),HttpResponse.BodyHandlers.ofString());
        assertEquals(200,r.statusCode());
        assertTrue(r.body().contains("Mouse"));
        assertFalse(r.body().contains("Keyboard"));
    }
    @Test void noMatches() {
        assertTrue(new CatalogService(new MemoryCatalogRepository()).search("missing").isEmpty());
    }
}
