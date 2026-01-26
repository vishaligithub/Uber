package SnakeAndLadder;

import lombok.Data;

@Data
public class Snake {

    private int head;
    private int tail;

    public Snake(int head, int tail) {
        this.head = head;
        this.tail = tail;
        if (head<=tail){
            System.out.println("head should be greater than tail");
        }
    }

}
