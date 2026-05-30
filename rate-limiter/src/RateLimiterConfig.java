public class RateLimiterConfig {
    private final int maxRequestsAllowed;
    private final int windowLengthInSeconds;

    public RateLimiterConfig(int maxRequestsAllowed, int windowLengthInSeconds){
        this.maxRequestsAllowed = maxRequestsAllowed;
        this.windowLengthInSeconds = windowLengthInSeconds;
    }

    public int getMaxRequestsAllowed(){ return this.maxRequestsAllowed; }
    public int getWindowLengthInSeconds(){ return this.windowLengthInSeconds; }

}
