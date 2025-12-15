package redis;

import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class MainClass {
    public static void main(String[] args) throws InterruptedException {

//        runRedisCache();
        runRoutedCache();

    }

    public static void runRoutedCache() throws InterruptedException {
        // RoutedCache with 4 worker threads
        RoutedCache<String, String> cache = new RoutedCache<>(new InMemoryStorage<String, String>(),
                new LRUEvictionPolicy<String>(),50, 4);

        ExecutorService executor = Executors.newFixedThreadPool(20);
        Random random = new Random();

        int taskCount = 1000;

        for (int i = 0; i < taskCount; i++) {
            executor.submit(() -> {

                String key = "key-" + random.nextInt(10); // only 10 keys
                int op = random.nextInt(2);

                if (op == 0) {
                    // PUT operation
                    String val = "val-" + random.nextInt(1000);
                    cache.put(key, val);
                    System.out.println(Thread.currentThread().getName()
                            + " submitted PUT(" + key + ", " + val + ")");
                } else {
                    // GET operation
                    cache.get(key, result -> {
                        System.out.println(Thread.currentThread().getName()
                                + " submitted GET(" + key + ") → " + result);
                    });
                }

                try { Thread.sleep(2); } catch (Exception ignored) {}

            });
        }

        // Shutdown client thread pool
        executor.shutdown();
        executor.awaitTermination(10, TimeUnit.SECONDS);

        System.out.println("\n================ FINAL CACHE ================");
        for (int i = 0; i < 10; i++) {
            String key = "key-" + i;
            cache.get(key, result -> {
                System.out.println(key + " = " + result);
            });
        }

        // Just to let final routed tasks finish
        Thread.sleep(2000);

        System.out.println("\n================ COMPLETE ================");
    }

    public static void runRedisCache(){
        Cache<String, String> cache = new RedisCache<>(new InMemoryStorage<String, String>(),
                new LRUEvictionPolicy<String>(), 10 );

        cache.put("a","vishali");
        cache.put("b","vineetha");
        cache.put("c","shubham");
        cache.put("d","praveen");
        cache.put("e","mummy");

        System.out.println(cache.size());

        System.out.println(cache.get("c"));
        System.out.println(cache.get("e"));

        cache.put("f", "rajesh");
        System.out.println(cache.size());
        System.out.println(cache.get("d"));

        cache.remove("a");
        cache.remove("a");

        System.out.println(cache.size());
        System.out.println(cache.get("a"));
    }
}

