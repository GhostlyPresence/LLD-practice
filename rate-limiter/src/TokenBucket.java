import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class TokenBucket extends RateLimiter{
    Map<String,Integer> bucket = new HashMap<>();
    Map<String,Long> lastBucketFilledTimeStamp = new HashMap<>();
    public TokenBucket(RateLimiterConfig config){
        super(RateLimiterType.FIXED_WINDOW, config);
    }
    @Override
    boolean isRequestAllowed(String userId) {
        long now = System.currentTimeMillis();
        boolean allowed = false;
        int currentTokens = refillTokens(userId,now);
        if(currentTokens > 0){
            currentTokens -= 1;
            allowed = true;
        }
        bucket.put(userId,currentTokens);
        return allowed;
    }

    private int refillTokens(String userId, long now){
        long lastBucketFilled = lastBucketFilledTimeStamp.getOrDefault(userId,now);
        int currentTokens = bucket.getOrDefault(userId,rateLimiterConfig.getMaxRequestsAllowed());
        double rate = (double) rateLimiterConfig.getWindowLengthInSeconds() / rateLimiterConfig.getMaxRequestsAllowed();

        int intervalInSeconds = (int) (now  - lastBucketFilled)/1000;
        int refillTokens = (int) (intervalInSeconds / rate);
        currentTokens = Math.max(rateLimiterConfig.getMaxRequestsAllowed(), currentTokens + refillTokens);
        if(refillTokens > 0) lastBucketFilledTimeStamp.put(userId,now);
        return currentTokens;

    }
}
