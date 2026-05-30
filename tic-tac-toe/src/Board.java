import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Board {
    private List<List<String>> board;

    public Board(){
    }

    public void init(int boardSize){
        for(int i=0;i<boardSize;++i){
            List<String> row = new ArrayList<>(Collections.nCopies(boardSize,"#"));
            board.add(row);
        }
    }

    public void set(String coordinates, String val){
        List<String> xy = List.of(coordinates.split(","));
        board.get(Integer.parseInt(xy.get(0))).set(Integer.parseInt(xy.get(1)),val);
    }
}
