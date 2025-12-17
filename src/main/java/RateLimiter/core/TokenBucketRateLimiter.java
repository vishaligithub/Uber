package RateLimiter.core;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class TokenBucketRateLimiter implements IRateLimiter{

    private final int maxReq;
    private final long windowSizeInMillis;

    public TokenBucketRateLimiter(int maxReq, long windowSizeInMillis){
        this.maxReq = maxReq;
        this.windowSizeInMillis  = windowSizeInMillis;
    }

    private final Map<String, Bucket> bucketMap = new ConcurrentHashMap<>();

    @Override
    public boolean allowRequest(String key) {

        long now = System.currentTimeMillis();
        if (!bucketMap.containsKey(key)){
            bucketMap.put(key, new Bucket(now, maxReq));
        }

        Bucket bucket = bucketMap.get(key);

        refill(bucket, now);

        if (bucket.getCount()>=1){
            bucket.setCount(bucket.getCount() -1);
            return true;
        }


        return false;
    }

    private void refill(Bucket bucket, long now){
        long elapsedTimeInMillis = now - bucket.getLastRefillTime();
        if (elapsedTimeInMillis<=0)
            return;

        double tokenToAdd = (double) (elapsedTimeInMillis * (maxReq/windowSizeInMillis));
        int tokens = (int) Math.min(maxReq, bucket.getCount()+tokenToAdd);
        if (tokens>0){
            bucket.setCount(tokens);
            bucket.setLastRefillTime(now);
        }
    }


    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Bucket {
        private long lastRefillTime;
        private int count;
    }
}
