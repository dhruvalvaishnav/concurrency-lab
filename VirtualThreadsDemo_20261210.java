```java
public class VirtualThreadsDemo {

    public static void main(String[] args) {
        runVirtualThreadsDemo();
    }

    private static void runVirtualThreadsDemo() {
        var executor = java.util.concurrent.Executors.newVirtualThreadExecutor();
        for (int i = 0; i < 10; i++) {
            executor.submit(() -> performTask(i));
        }
        executor.shutdown();
    }

    private static void performTask(int taskId) {
        try {
            Thread.sleep(1000);
            System.out.println("Task " + taskId + " completed by " + Thread.currentThread());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
```