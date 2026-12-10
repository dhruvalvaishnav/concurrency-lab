```java
public class CircuitBreaker {

    public enum State { CLOSED, OPEN, HALF_OPEN }

    private State state;
    private int failureThreshold;
    private long timeout;
    private int failureCount;
    private int successCount;

    public CircuitBreaker(int failureThreshold, long timeout) {
    }

    public boolean allowRequest() {
        return false;
    }

    public void recordSuccess() {
    }

    public void recordFailure() {
    }

    public State getState() {
        return null;
    }

    public void reset() {
    }

    public