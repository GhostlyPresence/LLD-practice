import java.util.ArrayDeque;

public class GameRules3X3 implements GameRules{

    @Override
    public boolean isNotDraw(){
        // logic for draw
        return true;
    }

    @Override
    public boolean isNotEnd(){
        // logic for draw
        return isNotDraw() && !isWon();
    }

    @Override
    public boolean isWon(){
        // logic for win
        return false;
    }

    @Override
    public boolean isValidMove(String coordinates){
        //logic for valid move
        return true;
    }
}
