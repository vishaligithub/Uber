package redis;



public class RoutedCache<K, V> implements Cache<K, V> {


    private final Storage<K, V> storage;
    private final EvictionPolicy<K> evictionPolicy;
    private final int capacity;
    private final KeyRouter<K> keyRouter;

    public RoutedCache(Storage<K, V> storage, EvictionPolicy<K> evictionPolicy,  int capacity, int numOfWorkers){
        this.storage = storage;
        this.evictionPolicy = evictionPolicy;
        this.capacity = capacity;
        keyRouter = new KeyRouter<>(numOfWorkers);
    }


    @Override
    public void put(K key, V value) {
        keyRouter.submit(key,  new CacheCommand(){
            @Override
            public void execute() {
                ensureCapacity();
                storage.put(key, value);
                evictionPolicy.keyAdded(key);
            }

            @Override
            public String description() {
                return "Key "+key+ " PUT";
            }

        });
    }

    @Override
    public V get(K key, java.util.function.Consumer<V> callback) {
        final Holder<V> result = new Holder<>();
        keyRouter.submit(key, new CacheCommand() {
            @Override
            public void execute() {
                result.value = storage.get(key);
                System.out.println(" key "+key +" "+result.value);
                evictionPolicy.keyAccessed(key);
                callback.accept(result.value);
            }

            @Override
            public String description() {
                return "Key "+key+ " GET";
            }
        });
        return result.value;
    }

    @Override
    public void remove(K key) {
        keyRouter.submit(key, new CacheCommand() {
            @Override
            public void execute() {
                storage.remove(key);
                evictionPolicy.keyRemoved(key);
            }

            @Override
            public String description() {
                return  "Key "+key+ " REMOVE";

            }
        });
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
        return null;
    }

    private void ensureCapacity(){
        if (storage.size()>=capacity){
            K key = evictionPolicy.evictKey();
            if (key !=null){
                storage.remove(key);
            }
        }
    }
}
