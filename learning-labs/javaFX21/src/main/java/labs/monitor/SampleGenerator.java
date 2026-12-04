package labs.monitor;

/** A predictable synthetic signal, not real operating-system telemetry. */
public final class SampleGenerator {
    public Sample at(long tick) {
        double utilization = 50 + 35 * Math.sin(tick / 5.0);
        return new Sample(tick, utilization);
    }
}
