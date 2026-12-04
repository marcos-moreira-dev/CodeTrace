package labs.pricing;

/** The service depends on behavior, not on one implementation. */
public interface PriceRule {
    long total(long cents);
}
