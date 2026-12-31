```java
public class IdempotencyHandler {

    public boolean isDuplicate(String requestId) {
        return false;
    }

    public void markProcessed(String requestId) {
    }

    public <T> T handle(String requestId, java.util.function.Supplier<T> action) {
        return action.get();
    }
}
```