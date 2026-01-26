package SnakeAndLadder;

import java.util.ArrayList;
import java.util.List;

public class StandardSetupStrategy implements SetupStrategy{
    @Override
    public void setUpBoard(Board board) {
        if (board.getSize()!=100){
            throw new RuntimeException("size should be 100");
        }
        List<Snake> snakes = new ArrayList<>();
        snakes.add(new Snake(99, 55));
        snakes.add(new Snake(85, 35));
        snakes.add(new Snake(66, 42));
        board.setSnakes(snakes);

        List<Ladder> ladders = new ArrayList<>();
        ladders.add(new Ladder(22, 30));
        ladders.add(new Ladder(35, 45));
        ladders.add(new Ladder(34, 55));

        board.setLadders(ladders);

    }
}
