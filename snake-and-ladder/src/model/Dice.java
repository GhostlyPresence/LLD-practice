package model;

import lombok.AllArgsConstructor;

import java.util.Random;

@AllArgsConstructor
public class Dice {
    private final int numOfDie;
    private final Random random = new Random();

    public int roll() {
        int total = 0;
        for(int i=0;i<numOfDie;++i){
            total += random.nextInt(6)+1;
        }
        return total;
    }
}
