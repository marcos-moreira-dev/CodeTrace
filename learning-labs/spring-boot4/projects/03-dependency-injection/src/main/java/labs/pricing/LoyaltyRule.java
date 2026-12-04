package labs.pricing;

import org.springframework.stereotype.Component;

// Registra un bean con nombre explícito para distinguir implementaciones.
@Component("loyalty")
public class LoyaltyRule implements PriceRule {
    public long total(long cents) {
        // 10% discount, rounded down to a whole cent.
        return cents * 9 / 10;
    }
}
