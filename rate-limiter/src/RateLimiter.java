public abstract class RateLimiter {
    RateLimiterConfig rateLimiterConfig;
    RateLimiterType rateLimiterType;

    public RateLimiter(RateLimiterType rateLimiterType,
                       RateLimiterConfig rateLimiterConfig){
        this.rateLimiterType = rateLimiterType;
        this.rateLimiterConfig = rateLimiterConfig;
    }

    abstract boolean isRequestAllowed(String userId);
}
