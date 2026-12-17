```java
public class LRUCache {
    private final int capacity;
    private final java.util.HashMap<Integer, Node> map;
    private final Node head;
    private final Node tail;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        this.map = new java.util.HashMap<>();
        this.head = new Node(0, 0);
        this.tail = new Node(0, 0);
        head.next = tail;
        tail.prev = head;
    }

    public int get(int key) {
        return 0;
    }

    public void put(int key, int value) {
    }

    private static class Node {
        int key;
        int value;
        Node prev;
        Node next;
        Node(int k, int v) {
            key = k;
            value = v;
        }
    }
}
```