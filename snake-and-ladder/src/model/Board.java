package model;

import lombok.Getter;
import obstacles.Obstacle;

@Getter
public class Board {
    private final int size;
    private final int sideLength;
    private final Cell[][] board;

    public Board(int size){
        this.size = size;
        this.sideLength = (int) Math.sqrt(size);
        board = new Cell[sideLength][sideLength];

        initBoard();
    }

    private void initBoard(){

        int value = 1;

        for(int row = sideLength - 1; row >= 0; row--) {

            int actualRow = sideLength - 1 - row;

            // left -> right
            if(actualRow % 2 == 0) {

                for(int col = 0; col < sideLength; col++) {
                    board[row][col] = new Cell(value++);
                }

            } else {

                // right -> left
                for(int col = sideLength - 1; col >= 0; col--) {
                    board[row][col] = new Cell(value++);
                }
            }
        }
    }

    public boolean addObstacle(Obstacle obstacle){
        Cell cell = getCell(obstacle.getSrc());
        if(!cell.hasObstacle()){
            cell.setObstacle(obstacle);
            return true;
        }
        return false;
    }

    public int getNewPosition(Player player, int diceRoll){
        int newPosition = player.getPosition() + diceRoll;
        if(newPosition > size){
            System.out.println("Going outside board, Try next time!");
        }
        Cell cell = getCell(newPosition);

        return cell.getFinalPosition();
    }

    private Cell getCell(int newPosition){
        return board[getRow(newPosition)][getCol(newPosition)];
    }

    private int getRow(int position) {
        return sideLength - 1 - (position - 1) / sideLength;
    }

    private int getCol(int position) {

        int rowFromBottom = (position - 1) / sideLength;

        int col = (position - 1) % sideLength;

        // Even row from bottom -> left to right
        if(rowFromBottom % 2 == 0) {
            return col;
        }

        // Odd row from bottom -> right to left
        return sideLength - 1 - col;
    }

}
