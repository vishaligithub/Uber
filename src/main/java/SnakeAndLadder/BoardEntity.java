package SnakeAndLadder;

import lombok.Data;

@Data
public abstract class BoardEntity {

    private int start;
    private int end;

    public BoardEntity(int start, int end) {

        this.start = start;
        this.end = end;
    }

    public abstract String getName();
    public abstract void display();
}
