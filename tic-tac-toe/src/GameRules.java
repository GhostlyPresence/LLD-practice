public interface GameRules {

    public boolean isNotDraw();

    public boolean isNotEnd();

    public boolean isWon();

    public boolean isValidMove(String coordinates);
}
