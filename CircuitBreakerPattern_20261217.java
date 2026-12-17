```java
public class CircuitBreaker {

    public CircuitBreaker(int failureThreshold, long timeout) {}

    public <T> T call(Callable<T> callable) throws Exception {}

    public void open() {}

    public void close() {}

    public void halfOpen() {}

    public boolean isOpen() {}

    public boolean isClosed() {}

    public boolean isHalfOpen() {}

    public void recordSuccess() {}

    public void recordFailure() {}

    public void reset() {}
}
```