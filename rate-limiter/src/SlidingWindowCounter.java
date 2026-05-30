public class SlidingWindowCounter extends RateLimiter {


    public SlidingWindowCounter(RateLimiterConfig rateLimiterConfig) {
        super(RateLimiterType.SLIDING_WINDOW_COUNTER, rateLimiterConfig);
    }

    @Override
    boolean isRequestAllowed(String userId) {
        return false;
    }
}
