package redis;



public interface Cache <K, V>{

    void put(K key, V value);
    V get(K key, java.util.function.Consumer<V> callback);
    void remove(K key);
    int size();
    void clear();
    V get(K key);
}
