import enums.ObstacleType;
import model.Board;
import model.Cell;
import model.Dice;
import model.Player;
import obstacles.Ladder;
import obstacles.ObstacleFactory;
import obstacles.Snake;

import java.util.*;

public class Game {
    private final Queue<Player> players = new ArrayDeque<>();
    private final Board board;
    private final int boardSize;
    private final ObstacleFactory obstacleFactory = new ObstacleFactory();
    private final Map<ObstacleType,Integer> obstacles = new HashMap<>();
    private final Dice dice;
    public Game(int boardSize,int numOfDie,Map<ObstacleType,Integer> obstacles) {
        this.board = new Board(boardSize);
        this.boardSize = boardSize;
        this.dice = new Dice(numOfDie);
        this.obstacles.putAll(obstacles);

        initGame();
    }

    public void addPlayer(Player player){
        players.add(player);
    }

    private void initGame(){
        Random random = new Random();
        for(Map.Entry<ObstacleType,Integer> entry : obstacles.entrySet()){
            ObstacleType type = entry.getKey();
            int numOfObstacles = entry.getValue();

            while(numOfObstacles > 0){
                int up = random.nextInt(boardSize);
                int down = random.nextInt(up);
                if(board.addObstacle(obstacleFactory.createObstacle(type,up,down))){
                    numOfObstacles--;
                }
            }
        }
    }

    public void startGame() throws InterruptedException {

        while(players.size() > 1){
            printBoard();
            //Thread.sleep(1000);
            Player currentPlayer = players.poll();

            if(currentPlayer == null){
                System.out.println("Game Over");
                break;
            }

            System.out.println("\n========================================");
            System.out.println("TURN : " + currentPlayer.getId());

            int oldPosition = currentPlayer.getPosition();

            int roll = dice.roll();

            System.out.println(currentPlayer.getId()
                    + " rolled : " + roll);

            int tentativePosition = oldPosition + roll;

            if(tentativePosition > boardSize){

                System.out.println(
                        "Move exceeds board size. Staying at "
                                + oldPosition
                );

                //printBoard();

                players.offer(currentPlayer);
                continue;
            }

            int finalPosition =
                    board.getNewPosition(currentPlayer, roll);

            currentPlayer.setPosition(finalPosition);

            if(finalPosition > tentativePosition){

                System.out.println(
                        "🪜 Ladder! "
                                + currentPlayer.getId()
                                + " climbed from "
                                + tentativePosition
                                + " -> "
                                + finalPosition
                );

            } else if(finalPosition < tentativePosition){

                System.out.println(
                        "🐍 Snake! "
                                + currentPlayer.getId()
                                + " dropped from "
                                + tentativePosition
                                + " -> "
                                + finalPosition
                );

            } else {

                System.out.println(
                        currentPlayer.getId()
                                + " moved from "
                                + oldPosition
                                + " -> "
                                + finalPosition
                );
            }



            if(finalPosition == boardSize){

                System.out.println(
                        "\n🏆 GAME OVER : "
                                + currentPlayer.getId()
                                + " WON!"
                );

            } else {
                players.offer(currentPlayer);
            }


        }
    }
    private void printBoard(){

        System.out.println();

        for(int row = 0; row < board.getSideLength(); row++){

            for(int col = 0; col < board.getSideLength(); col++){

                Cell cell = board.getBoard()[row][col];

                String value = String.valueOf(cell.getPosition());

                // Check player
                for(Player player : players){

                    if(player.getPosition() == cell.getPosition()){
                        value = player.getId();
                    }
                }

                // Snake / Ladder
                if(cell.hasObstacle()){

                    if(cell.getObstacle() instanceof Snake){
                        value += "🐍";
                    }
                    else if(cell.getObstacle() instanceof Ladder){
                        value += "🪜";
                    }
                }

                System.out.printf("%-5s", value);
            }

            System.out.println("\n");
        }
    }


}
