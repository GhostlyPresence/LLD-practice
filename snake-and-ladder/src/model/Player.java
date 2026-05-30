package model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;


@Getter
public class Player {
    private final String id;
    @Setter
    private int position = 1;

    public Player(String id) {
        this.id = id;
    }

}
