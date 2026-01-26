package SnakeAndLadder;

import lombok.Data;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Data
public class Board {

    private int size;
    private List<Ladder> ladders;
    private List<Snake> snakes;
    private Map<Integer, Snake> snakeMap = new HashMap<>();
    private Map<Integer, Ladder> ladderMap = new HashMap<>();

    public Board(int size) {
        this.size = size;
        this.snakes = new ArrayList<>();
        this.ladders = new ArrayList<>();
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public List<Ladder> getLadders() {
        return ladders;
    }

    public void setLadders(List<Ladder> ladders) {
        this.ladders = ladders;
    }

    public List<Snake> getSnakes() {
        return snakes;
    }

    public void setSnakes(List<Snake> snakes) {
        this.snakes = snakes;
    }

    public void addLadder(Ladder ladder){
        getLadders().add(ladder);
        ladderMap.put(ladder.getStart(), ladder);
    }

    public void addSnake(Snake snake){
        getSnakes().add(snake);
        snakeMap.put(snake.getHead(), snake);
    }
}
