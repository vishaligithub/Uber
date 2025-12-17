package RateLimiter.core;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class SlidingWindowRateLimiter implements IRateLimiter{

    private final int maxReq;
    private final long windowSizeInMillis;

    public SlidingWindowRateLimiter(int maxReq, long windowSizeInMillis){
        this.maxReq = maxReq;
        this.windowSizeInMillis = windowSizeInMillis;
    }

    private final Map<String, Deque<Long>> dequeMap = new ConcurrentHashMap<>();

    @Override
    public boolean allowRequest(String key) {

        long now = System.currentTimeMillis();
        if (!dequeMap.containsKey(key)){
            dequeMap.put(key, new ArrayDeque<>());
        }

        Deque<Long> deque = dequeMap.get(key);
        while (!deque.isEmpty() && ((now - deque.peekFirst())>windowSizeInMillis)){
            deque.pollFirst();
        }
        if (deque.size()<maxReq){
            deque.addLast(now);
            return true;
        }

        return false;
    }
}
