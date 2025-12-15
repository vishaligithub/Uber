package redis;

import java.util.concurrent.BlockingDeque;
import java.util.concurrent.LinkedBlockingDeque;

public class CacheWorker implements Runnable{

    private final BlockingDeque<CacheCommand> queue = new LinkedBlockingDeque<>();
    private final int id;

    public CacheWorker(int id){
        this.id = id;
    }

    public void submit(CacheCommand cacheCommand){
        queue.offer(cacheCommand);
    }

    @Override
    public void run() {

        while (true){
            CacheCommand cacheCommand = queue.poll();
            if (cacheCommand!=null){
                System.out.println("worker "+id+" is executing "+cacheCommand.description());
                cacheCommand.execute();
            }
        }
    }
}
