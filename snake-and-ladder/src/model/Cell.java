package model;


import lombok.Getter;
import lombok.Setter;
import obstacles.Obstacle;

@Getter
@Setter
public class Cell {
    private final int position;
    private Obstacle obstacle;

    public Cell(int position){
        this.position = position;
    }

    public boolean hasObstacle(){
        return obstacle != null;
    }

    public int getFinalPosition(){
        if(hasObstacle()){
            return obstacle.movePlayer();
        }
        return position;
    }


}
