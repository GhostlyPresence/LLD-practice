public class User {
    private final String userName;
    private int highScore;
    String symbol;

    public User(String userName,String symbol){
        this.userName = userName;
        this.highScore = 0;
        this.symbol = symbol;
    }

    public String getUserName() { return this.userName; }

    public void incrementHighScore() { this.highScore++; }

    public String getSymbol() {
        return this.symbol;
    }
}
