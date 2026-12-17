```java
public class ProducerConsumerBlockingQueue<E> {

    public ProducerConsumerBlockingQueue(int capacity) { }

    public void put(E item) throws InterruptedException { }

    public E take() throws InterruptedException { }

    public int size() { return 0; }

    public boolean isEmpty() { return true; }
}
```