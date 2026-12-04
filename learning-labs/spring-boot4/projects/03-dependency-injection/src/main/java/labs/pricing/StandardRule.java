package labs.pricing;

import org.springframework.stereotype.Component;

// Registra un bean con nombre explícito para distinguir implementaciones.
@Component("standard")
public class StandardRule implements PriceRule {
    public long total(long cents) {
        return cents;
    }
}
