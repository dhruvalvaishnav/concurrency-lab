```java
public interface Event {
    String getType();
}

public interface EventHandler {
    void handle(Event event);
}

public class EventBus {
    public void register(String eventType, EventHandler handler) {}
    public void unregister(String eventType, EventHandler handler) {}
    public void publish(Event event) {}
}

public class Publisher {
    private final EventBus eventBus;
    public Publisher(EventBus eventBus) { this.eventBus = eventBus; }
    public void publishEvent(Event event) { eventBus.publish(event); }
}

public class Subscriber implements EventHandler {
    private final String eventType;
    public Subscriber(String eventType, EventBus eventBus) {
        this.eventType = eventType;
        eventBus.register(eventType, this);
    }
    @Override
    public void handle(Event event) {}
    public void unsubscribe(EventBus eventBus) {
        eventBus.unregister(eventType, this);
    }
}
```