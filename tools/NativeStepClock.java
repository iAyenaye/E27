/** Offline prototype: exact fixed-step deadlines from a monotonic elapsed clock. */
public final class NativeStepClock {
    private static final long SECOND = 1_000_000_000L;
    private final int hz;
    private long completed, lastElapsed;

    public NativeStepClock(int hz) {
        if (hz < 1 || hz > 60) throw new IllegalArgumentException("rate must be 1..60 Hz");
        this.hz = hz;
    }

    public long completed() { return completed; }

    /** Number of steps due; bounded per pump, with excess debt retained. */
    public int due(long elapsedNanos, int maxSteps) {
        if (elapsedNanos < lastElapsed || maxSteps < 1) throw new IllegalArgumentException();
        lastElapsed = elapsedNanos;
        long target = elapsedNanos / SECOND * hz + elapsedNanos % SECOND * hz / SECOND;
        return (int) Math.min(maxSteps, target - completed);
    }

    /** Record an actual integration, not a repaint. A failed step must not be committed. */
    public long completeStep() {
        if (due(lastElapsed, 1) == 0) throw new IllegalStateException("no step due");
        return ++completed;
    }

    /** Absolute elapsed deadline of the next step, rounded up to a nanosecond. */
    public long nextDeadline() {
        long next = completed + 1;
        long seconds = next / hz;
        long part = (next % hz * SECOND + hz - 1) / hz;
        if (seconds > (Long.MAX_VALUE - part) / SECOND) return Long.MAX_VALUE;
        return seconds * SECOND + part;
    }
}
