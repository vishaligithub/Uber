package redis;


import java.util.concurrent.locks.ReentrantLock;

public class RedisCache<K, V> implements Cache<K, V> {

    private final Storage<K, V> storage;
    private final EvictionPolicy<K> evictionPolicy;
    private final KeyLockManager<K> keyLockManager;
    private final int capacity;

    public RedisCache(Storage<K, V> storage, EvictionPolicy<K> evictionPolicy,  int capacity){
        this.storage = storage;
        this.evictionPolicy = evictionPolicy;
        this.keyLockManager = new KeyLockManager<K>();
        this.capacity = capacity;
    }

    @Override
    public void put(K key, V value) {
        ReentrantLock lock = keyLockManager.getLock(key);
        try {
             lock.lock();
             ensureCapacity();
             storage.put(key, value);
             evictionPolicy.keyAdded(key);
        }finally {
            lock.unlock();
        }

    }

    @Override
    public V get(K key, java.util.function.Consumer<V> callback) {
        return null;
    }

    @Override
    public void remove(K key) {
        ReentrantLock lock = keyLockManager.getLock(key);
        try {
            lock.lock();
            evictionPolicy.keyRemoved(key);
            storage.remove(key);
        }finally {
            lock.unlock();
        }
    }

    @Override
    public int size() {
        return storage.size();
    }

    @Override
    public void clear() {

    }

    @Override
    public V get(K key) {
        ReentrantLock lock = keyLockManager.getLock(key);
        try {
            lock.lock();
            evictionPolicy.keyAccessed(key);
            return storage.get(key);
        }finally {
            lock.unlock();
        }
    }

    private void ensureCapacity(){
        if (storage.size()>=capacity){
            K key = evictionPolicy.evictKey();
            if (key !=null){
                ReentrantLock lock = keyLockManager.getLock(key);
                try {
                    lock.lock();
                    storage.remove(key);
                }finally {
                    lock.unlock();
                }
            }
        }
    }
}
