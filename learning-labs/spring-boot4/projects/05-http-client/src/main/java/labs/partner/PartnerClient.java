package labs.partner;

import java.net.URI;
import java.time.Duration;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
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
        var requests = new SimpleClientHttpRequestFactory();
        requests.setConnectTimeout(Duration.ofSeconds(3));
        requests.setReadTimeout(Duration.ofSeconds(3));
        this.client = RestClient.builder()
                .baseUrl(base.toString())
                .requestFactory(requests)
                .build();
    }

    public String status() {
        return client.get().uri("/status").retrieve().body(String.class);
    }
}
