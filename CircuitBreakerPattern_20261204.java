```java
public class CircuitBreaker {

    private enum State { CLOSED, OPEN, HALF_OPEN }

    private State state = State.CLOSED;
    private int failureCount = 0;
    private final int failureThreshold;
    private final long openTimeoutMillis;
    private long lastStateChangeTimestamp = System.currentTimeMillis();

    public CircuitBreaker(int failureThreshold, long openTimeoutMillis) {
        this.failureThreshold = failureThreshold;
        this.openTimeoutMillis = openTimeoutMillis;
    }

    public boolean allowRequest() {
        if (state == State.OPEN) {
            if (System.currentTimeMillis() - lastStateChangeTimestamp >= openTimeoutMillis) {
                state = State.HALF_OPEN;
                return true;
            }
            return false;
        }
        return true;
    }

    public void recordSuccess() {
        if (state == State.HALF_OPEN) {
            reset();
        } else {
            failureCount = 0;
        }
    }

    public void recordFailure() {
        failureCount++;
        if (failureCount >= failureThreshold) {
            open();
        }
    }

    private void open() {
        state = State.OPEN;
        lastStateChangeTimestamp = System.currentTimeMillis();
    }

    private void reset() {
        state = State.CLOSED;
        failureCount = 0;
        last