public class Game {
    private final Board board;
    private final GameRules gameRules;

    public Game(int boardSize){
        board = new Board();
        board.init(boardSize);

        GameRulesGeneratorFactory gameRulesGeneratorFactory = new GameRulesGeneratorFactory();
        gameRules = gameRulesGeneratorFactory.getGameRules(boardSize);
    }

    public void set(String coordinates, String val){
        board.set(coordinates,val);
    }

    public GameRules getGameRules() { return gameRules; }



}
