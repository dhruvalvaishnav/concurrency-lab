```java
public class ProducerConsumerBlockingQueue {
    private final java.util.concurrent.BlockingQueue<Integer> queue = new java.util.concurrent.ArrayBlockingQueue<>(10);

    public void produce(int value) throws InterruptedException {
        queue.put(value);
    }

    public int consume() throws InterruptedException {
        return queue.take();
    }

    public void startProducer() {
        new Thread(() -> {
            try {
                for (int i = 0; i < 100; i++) {
                    produce(i);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }).start();
    }

    public void startConsumer() {
        new Thread(() -> {
            try {
                while (true) {
