package labs.pricing;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class PricingService {
    private final PriceRule rule;

    public PricingService(@Qualifier("loyalty") PriceRule rule) {
        this.rule = rule;
    }

    public long quote(long cents) {
        if (cents < 0 || cents > 100_000_000) {
            throw new IllegalArgumentException("Amount outside demonstration range");
        }
        return rule.total(cents);
    }
}
