package labs.partner;

import java.net.URI;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

/** Outbound adapter. The base URI is configuration, not request input. */
@Component
public class PartnerClient {
    private final RestClient client;

    public PartnerClient(@Value("${partner.base-url:http://localhost:8099}") String baseUrl) {
        URI base = URI.create(baseUrl);
        if (!"http".equals(base.getScheme()) || !"localhost".equals(base.getHost())) {
            throw new IllegalArgumentException("This offline lab expects a localhost HTTP server");
        }
        this.client = RestClient.builder().baseUrl(base.toString()).build();
    }

    public String status() {
        return client.get().uri("/status").retrieve().body(String.class);
    }
}
