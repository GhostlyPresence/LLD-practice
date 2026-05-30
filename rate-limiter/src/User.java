public class User {
    private final String userId;
    private final UserTier tier;

    public User(String userId, UserTier tier){
        this.userId = userId;
        this.tier = tier;
    }

    String getUserId(){ return this.userId; }

    UserTier getTier(){ return this.tier; }
}
