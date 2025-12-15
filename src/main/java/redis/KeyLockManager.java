package redis;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;

public class KeyLockManager<K> {

    private final Map<K, ReentrantLock> keyLockMap = new ConcurrentHashMap<>();

    public ReentrantLock getLock(K key){
        return keyLockMap.computeIfAbsent(key, k -> new ReentrantLock());
    }
}
