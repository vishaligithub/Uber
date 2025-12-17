package BMS.core;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;
import java.util.concurrent.*;

public class InMemoryLockHandler implements ILockHandler{

    private final Map<String, SeatLock> seatLockMap = new ConcurrentHashMap<>();

    private final ScheduledExecutorService executor = Executors.newSingleThreadScheduledExecutor();

    public InMemoryLockHandler(){
        executor.scheduleAtFixedRate(this::sweep,1,1, TimeUnit.SECONDS);
    }

    private void sweep(){
        seatLockMap.entrySet().removeIf( e -> e.getValue().getTtl()<=System.currentTimeMillis());
    }

    @Override
    public boolean tryLock(String key, String userId, long ttlMs) {
        if (!seatLockMap.containsKey(key) || seatLockMap.get(key).getTtl() <= System.currentTimeMillis()){
            seatLockMap.put(key, new SeatLock(System.currentTimeMillis() + ttlMs, userId));
            return true;
        }
        return false;
    }

    @Override
    public boolean unlock(String key) {
        return seatLockMap.remove(key)!=null;
    }

    @Override
    public boolean isLockExpired(String key) {
        if (seatLockMap.containsKey(key) && seatLockMap.get(key).ttl>System.currentTimeMillis()){
            return false;
        }
        return true;
    }

    @Override
    public boolean isLockedBy(String key, String userId) {
        return seatLockMap.containsKey(key) && seatLockMap.get(key).getTtl() > System.currentTimeMillis()
                && seatLockMap.get(key).getUserId().equalsIgnoreCase(userId);
    }


    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class SeatLock {
        private long ttl;
        private String userId;
    }
}
