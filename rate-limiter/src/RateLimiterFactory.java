public class RateLimiterFactory {

    public static RateLimiter createRateLimiter(RateLimiterType type,
                                                RateLimiterConfig config){
        switch (type){
            case TOKEN_BUCKET -> {
                return new TokenBucket(config);
            }
            case SLIDING_WINDOW_LOG -> {
                return new SlidingWindowLog(config);
            }
            case SLIDING_WINDOW_COUNTER -> {
                return new SlidingWindowCounter(config);
            }
            default -> {
                return new FixedWindowRateLimiter(config);
            }
        }
    }
}
