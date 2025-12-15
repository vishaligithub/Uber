package redis;

public class KeyRouter<K> {

    private final int numOfWorkers;
    private final CacheWorker[] cacheWorkers;

    public KeyRouter(int numOfWorkers){
        this.numOfWorkers = numOfWorkers;
        this.cacheWorkers = new CacheWorker[numOfWorkers];

        for (int i= 0;i< numOfWorkers;i++){
            cacheWorkers[i] = new CacheWorker(i);
            new Thread(cacheWorkers[i],"worker"+i).start();
        }
    }

    private int getWorkerId(K key){
        return key.hashCode() % numOfWorkers;
    }

    public void submit(K key, CacheCommand command){
        cacheWorkers[getWorkerId(key)].submit(command);
    }

}
