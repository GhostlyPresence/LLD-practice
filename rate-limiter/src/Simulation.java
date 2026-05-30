public class Simulation {

    public static void main(String[] args) throws InterruptedException {
        User apollo = new User("Apollo", UserTier.FREE);
        User artemis = new User("Artemis", UserTier.PREMIUM);

        RateLimiterService rateLimiterService = new RateLimiterService();
        for(int i=0;i<200;++i){
            String allowed = rateLimiterService.isRequestAllowed(apollo) ? "ALLOWED" : "NOT ALLOWED";
            System.out.println("Request: " + i + " For user: " + apollo.getUserId() +" is " + allowed);
            Thread.sleep(100);
        }

        System.out.println("==============================================================");
        for(int i=0;i<100;++i){
            String allowed = rateLimiterService.isRequestAllowed(artemis) ? "ALLOWED" : "NOT ALLOWED";
            System.out.println("Request: " + i + " For user: " + artemis.getUserId() +" is " + allowed);
            Thread.sleep(100);
        }
    }
}
