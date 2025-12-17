package RateLimiter.core;

public class RateLimiterFactory {

    public static IRateLimiter getRateLimiter(int maxReqPerSec, long windowSizeInMillis, RateLimiterEnum rateLimiterEnum){

        switch (rateLimiterEnum){

            case FIXED -> {
                return new FixedWindowRateLimiter(maxReqPerSec, windowSizeInMillis);
            }
            case SLIDING_WINDOW -> {
                return new SlidingWindowRateLimiter(maxReqPerSec, windowSizeInMillis);
            }
            case TOKEN_BUCKET -> {
                return  new TokenBucketRateLimiter(maxReqPerSec, windowSizeInMillis);
            }

        }
        return null;
    }
}
