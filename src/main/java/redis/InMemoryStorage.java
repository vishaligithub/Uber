package redis;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryStorage<K,V> implements Storage<K,V>{

    private final Map<K, V> map = new ConcurrentHashMap<>();

    @Override
    public void put(K key, V value) {
        map.put(key, value);
    }

    @Override
    public V get(K key) {
        return map.get(key);
    }

    @Override
    public void remove(K key) {
        map.remove(key);
    }

    @Override
    public int size() {
        return map.size();
    }
}
