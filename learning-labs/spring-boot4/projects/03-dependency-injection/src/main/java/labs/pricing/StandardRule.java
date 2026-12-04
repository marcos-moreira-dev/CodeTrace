package labs.pricing;

import org.springframework.stereotype.Component;

@Component("standard")
public class StandardRule implements PriceRule {
    public long total(long cents) {
        return cents;
    }
}
