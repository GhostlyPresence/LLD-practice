import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;

public class SlidingWindowLog extends RateLimiter {

    Map<String, Queue<Long>> requestLog = new HashMap<>();

    public SlidingWindowLog(RateLimiterConfig rateLimiterConfig) {
        super(RateLimiterType.SLIDING_WINDOW_LOG, rateLimiterConfig);
    }

    @Override
    boolean isRequestAllowed(String userId) {
        requestLog.computeIfAbsent(userId, k -> new ArrayDeque<>());

        Queue<Long> requestQueue = requestLog.get(userId);
        long now = System.currentTimeMillis();
        long endBoundary = now - rateLimiterConfig.getWindowLengthInSeconds() * 1000L;
        while(!requestQueue.isEmpty() && requestQueue.peek() < endBoundary) requestQueue.poll();
        if(requestQueue.size() < rateLimiterConfig.getMaxRequestsAllowed()){
            requestQueue.offer(now);
            return true;
        }
        return false;
    }
}
