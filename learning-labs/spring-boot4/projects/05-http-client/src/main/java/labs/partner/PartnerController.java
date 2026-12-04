package labs.partner;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClientException;
import org.springframework.web.server.ResponseStatusException;

@RestController
public class PartnerController {
    public record Status(String upstream) {}
    private final PartnerClient client;

    public PartnerController(PartnerClient client) {
        this.client = client;
    }

    @GetMapping("/partner-status")
    public Status status() {
        try {
            return new Status(client.status());
        } catch (RestClientException ex) {
            throw new ResponseStatusException(HttpStatus.BAD_GATEWAY, "Upstream unavailable");
        }
    }
}
