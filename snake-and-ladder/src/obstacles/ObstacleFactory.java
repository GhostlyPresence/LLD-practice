package obstacles;

import enums.ObstacleType;

public class ObstacleFactory {
    public Obstacle createObstacle(ObstacleType type,int top, int bottom){
        switch (type){
            case SNAKE -> {
                return new Snake(top,bottom);

            }
            case LADDER -> {
                return new Ladder(bottom,top);
            }
        }
        return new Snake(top,bottom);
    }
}
