package labs.monitor;
/** Deterministic simulated load: not actual OS telemetry. */
public final class SampleGenerator {
    public Sample at(long tick) {
        return new Sample(tick,50+35*Math.sin(tick/5.0));
    }
}
