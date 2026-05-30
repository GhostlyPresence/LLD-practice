package obstacles;

import enums.ObstacleType;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
public abstract class Obstacle {
    protected final int src;
    protected final int dest;

    public Obstacle(int src, int dest) {
        this.src = src;
        this.dest = dest;
    }

    abstract ObstacleType getObstacleType();

    public int movePlayer(){
        return dest;
    }
}
