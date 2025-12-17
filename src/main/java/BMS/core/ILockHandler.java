package BMS.core;

public interface ILockHandler {

    boolean tryLock(String key, String userId, long ttlMs);
    boolean unlock(String key);
    boolean isLockExpired(String key);
    boolean isLockedBy(String key, String userId);
}
