```java
public class CacheAsidePattern<K, V> {

    public V get(K key) {
        // TODO: implement cache lookup and fallback to database
        return null;
    }

    public void put(K key, V value) {
        // TODO: implement cache update and database write
    }

    public void delete(K key) {
        // TODO: implement cache eviction and database delete
    }

    protected V loadFromDatabase(K key) {
        // TODO: implement database read
        return null;
    }

    protected void writeToDatabase(K key, V value) {
        // TODO: implement database write
    }

    protected void deleteFromDatabase(K key) {
        // TODO: implement database delete
    }
}
```