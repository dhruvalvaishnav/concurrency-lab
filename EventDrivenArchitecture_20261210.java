```java
package eventdriven;

public interface EventListener<T extends Event> {
    void onEvent(T event);
}

public abstract class Event {
    private final long timestamp = System.currentTimeMillis();
    public long getTimestamp() { return timestamp; }
}

public class EventBus {
    public <T extends Event> void subscribe(Class<T> eventType, EventListener<T> listener) {}
    public <T extends Event> void unsubscribe(Class<T> eventType, EventListener<T> listener) {}
    public void publish(Event event) {}
}

public abstract class Publisher {
    protected final EventBus bus;
    public Publisher(EventBus bus) { this.bus = bus; }
    protected void publish(Event event) { bus.publish(event); }
}

public abstract class Subscriber {
    protected final EventBus bus;
    public Subscriber(EventBus bus) { this.bus = bus; }
    protected <T extends Event> void subscribe(Class<T> eventType, EventListener<T> listener) {
        bus.subscribe(eventType, listener);
    }
    protected <T extends Event> void unsubscribe(Class<T> eventType, EventListener<T> listener) {
        bus.unsubscribe(eventType, listener);
    }
}
```