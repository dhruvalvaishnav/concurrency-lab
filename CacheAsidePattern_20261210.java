```java
public class CacheAsidePattern<K, V> {

    private final Map<K, V> cache = new ConcurrentHashMap<>();
    private final DataSource<K, V> dataSource;

    public CacheAsidePattern(DataSource<K, V> dataSource) {
        this.dataSource = dataSource;
    }

    public V get(K key) {
        V value = cache.get(key);
        if (value == null) {
            value = loadFromDataSource(key);
            if (value != null) {
                cache.put(key, value);
            }
        }
        return value;
    }

    public void put(K key, V value) {
        cache.put(key, value);
        writeToDataSource(key, value);
    }

    public void delete(K key) {
        cache.remove(key);
        deleteFromDataSource(key);
    }

    private V loadFromDataSource(K key) {
        return dataSource.read(key);
    }

    private void writeToDataSource(K key, V value) {
        dataSource.write(key, value);
    }

    private void deleteFromDataSource(K key) {
        dataSource.delete(key);
    }

    public interface DataSource<K, V> {
        V read(K key);
        void write(K key, V value);
        void delete(K key);
    }
}
```