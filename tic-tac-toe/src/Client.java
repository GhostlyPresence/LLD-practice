import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class Client {

    public static void main(String[] args){
        User player1 = new User("John","X");
        User player2 = new User("Ben","O");

        Deque<User> players = new ArrayDeque<>();
        players.offer(player1);
        players.offer(player2);


        List<String> moves = new ArrayList<>();
        moves.add("0,0");
        moves.add("0,1");
        moves.add("1,1");
        moves.add("0,2");
        moves.add("2,2");

        Game game = new Game(3);

        int i = 0;
        while(game.getGameRules().isNotEnd()){
            if(!game.getGameRules().isValidMove(moves.get(i))){
                System.out.println("Please make a valid move");
                continue;
            }
            User currPlayer = players.pop();
            players.push(currPlayer);

            game.set(moves.get(i),currPlayer.getSymbol());
            i++;
        }
        if(game.getGameRules().isNotDraw()){
            User lastPlayer = players.peekLast();
            assert lastPlayer != null;
            lastPlayer.incrementHighScore();
            System.out.println(lastPlayer.getUserName() + " WON!!!");

        }
    }
}
