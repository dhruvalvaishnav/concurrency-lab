```java
public class VirtualThreadsDemo {
    public static void main(String[] args) {
        runDemo();
    }

    private static void runDemo() {
        Thread thread = Thread.ofVirtual().start(() -> {
            // task logic
        });
        try {
            thread.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
```