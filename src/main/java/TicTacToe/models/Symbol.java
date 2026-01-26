package TicTacToe.models;

import lombok.Data;

@Data
public class Symbol {

    private char mark;

    public Symbol(char mark) {
        this.mark = mark;
    }
}
