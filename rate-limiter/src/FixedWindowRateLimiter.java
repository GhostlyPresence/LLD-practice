import java.util.HashMap;
import java.util.Map;

public class FixedWindowRateLimiter extends RateLimiter{

    Map<String,Long> windowStartTime = new HashMap<>();
    Map<String, Integer> requestsInCurrentWindow = new HashMap<>();
    public FixedWindowRateLimiter(RateLimiterConfig config){
        super(RateLimiterType.FIXED_WINDOW, config);
    }
    @Override
    boolean isRequestAllowed(String userId) {
        long now = System.currentTimeMillis();
        long currWindowStart = windowStartTime.getOrDefault(userId,now);
        long windowLength = rateLimiterConfig.getWindowLengthInSeconds() * 1000L;
        if(now - windowLength >= currWindowStart){
            windowStartTime.put(userId, currWindowStart + windowLength);
            requestsInCurrentWindow.put(userId,1);
            return true;
        }
        requestsInCurrentWindow.computeIfAbsent(userId, k -> 0);
        int count = requestsInCurrentWindow.get(userId);

        if(count < rateLimiterConfig.getMaxRequestsAllowed()){
            requestsInCurrentWindow.put(userId, count + 1);
            return true;
        }
        return false;
    }
}
