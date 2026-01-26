package SnakeAndLadder;

public class StandardRules implements Rules
{
    @Override
    public boolean isValidMove(Board board, int rollValue, int initialPos) {
        int des = initialPos + rollValue;
        return des<=board.getSize()-1;
    }

    @Override
    public boolean checkWinCondition(Board board, int pos) {
        return board.getSize()-1 == pos;
    }
}
