public class GameRulesGeneratorFactory {

    public GameRules getGameRules(int boardSize){
        return new GameRules3X3();
    }
}
