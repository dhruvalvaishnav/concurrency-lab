```java
package eventdriven;

public interface Event {
    String getType();
}

public interface EventHandler<T extends Event> {
    void handle(T event);
}

public class EventBus {
    public void subscribe(String eventType, EventHandler<? extends Event> handler) {}
    public void unsubscribe(String eventType, EventHandler<? extends Event> handler) {}
    public void publish(Event event) {}
}

public class Publisher {
    private final EventBus bus;
    public Publisher(EventBus bus) { this.bus = bus; }
    public void publish(Event event) { bus.publish(event); }
}

public class Subscriber {
    private final EventBus bus;
    public Subscriber(EventBus bus) { this.bus = bus; }
    public void subscribe(String eventType, EventHandler<? extends Event> handler) {
        bus.subscribe(eventType, handler);
    }
    public void unsubscribe(String eventType, EventHandler<? extends Event> handler) {
        bus.unsubscribe(eventType, handler);
    }
}
```