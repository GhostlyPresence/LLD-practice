import enums.ObstacleType;
import model.Player;

import java.util.HashMap;
import java.util.Map;

public class Simulation {
    public static void main(String[] args) throws InterruptedException {
        Map<ObstacleType,Integer> obstacles = new HashMap<>();
        obstacles.put(ObstacleType.SNAKE,9);
        obstacles.put(ObstacleType.LADDER,9);
        Game game = new Game(100,2,obstacles);
        Player gon = new Player("Gon");
        Player kill = new Player("Killua");

        game.addPlayer(gon);
        game.addPlayer(kill);

        game.startGame();

    }
}
