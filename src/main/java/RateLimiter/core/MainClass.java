package RateLimiter.core;

public class MainClass {

    public static void main(String[] args) throws InterruptedException {
        IRateLimiter rateLimiter = RateLimiterFactory.getRateLimiter(2, 60000, RateLimiterEnum.TOKEN_BUCKET);

        String userId = "user1";

        for (int i =0; i<10; i++){
            boolean allowedRequest = rateLimiter.allowRequest(userId);
            System.out.println( "Rquest "+ i + " is allowed "+allowedRequest);
            Thread.sleep(200);
        }

    }
}
