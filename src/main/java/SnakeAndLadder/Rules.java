package SnakeAndLadder;

public interface Rules {

    boolean isValidMove(Board board, int rollValue, int initialPos);

    boolean checkWinCondition(Board board, int pos);
}
