package SnakeAndLadder;

import lombok.Data;

@Data
public class Ladder {

    private int start;
    private int end;
    public Ladder(int start, int end) {
        this.start = start;
        this.end = end;
        if(start>=end){
            System.out.println("start should be less than end");
        }
    }
}
