package RateLimiter.core;

public interface IRateLimiter {

    boolean allowRequest(String key);
}
