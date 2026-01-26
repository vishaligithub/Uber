package TicTacToe.models;

import lombok.Data;

@Data
public class Player {

    private String id;
    private String name;
    private Symbol symbol;
    private int score;

    public Player(String id, String name, Symbol symbol, int score) {
        this.id = id;
        this.name = name;
        this.symbol = symbol;
        this.score = score;
    }
}
