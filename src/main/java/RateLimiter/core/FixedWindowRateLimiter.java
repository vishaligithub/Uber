package RateLimiter.core;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class FixedWindowRateLimiter implements IRateLimiter{

    private final int maxReq;
    private final long windowSizeInMillis;

    private final Map<String, Window> windowMap = new ConcurrentHashMap<>();

    public FixedWindowRateLimiter(int maxReq, long windowSizeInMillis){
        this.maxReq = maxReq;
        this.windowSizeInMillis = windowSizeInMillis;
    }

    @Override
    public boolean allowRequest(String key) {

        long now = System.currentTimeMillis();
        if (!windowMap.containsKey(key)){
            windowMap.put(key, new Window(now, 0));
        }

        Window window = windowMap.get(key);
        long elapsedTimeInMillis = now - window.getWindowStartTime();
        if (elapsedTimeInMillis < windowSizeInMillis){
            int count = window.getCount();
            if (count < maxReq){
                window.setCount(window.getCount()+1);
                return true;
            }
        }else {
            window.setCount(maxReq-1);
            window.setWindowStartTime(now);
            return true;
        }

        return false;
    }

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class Window{
        private long windowStartTime;
        private int count;
    }
}
