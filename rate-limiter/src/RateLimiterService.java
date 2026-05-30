import java.util.HashMap;
import java.util.Map;

public class RateLimiterService {
    Map<UserTier, RateLimiter> rateLimiters = new HashMap<>();

    public RateLimiterService(){
        rateLimiters.put(UserTier.FREE,
                RateLimiterFactory.createRateLimiter(RateLimiterType.FIXED_WINDOW,
                        new RateLimiterConfig(10,100)));

        rateLimiters.put(UserTier.PREMIUM,
                RateLimiterFactory.createRateLimiter(RateLimiterType.TOKEN_BUCKET,
                        new RateLimiterConfig(100,100)));

    }

    boolean isRequestAllowed(User user){
        return rateLimiters.get(user.getTier()).isRequestAllowed(user.getUserId());
    }
}
