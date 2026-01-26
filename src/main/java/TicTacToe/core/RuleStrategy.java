package TicTacToe.core;

import TicTacToe.models.Board;
import TicTacToe.models.Symbol;

public interface RuleStrategy {

    boolean checkWin(int row, int col, Symbol symbol, Board board);
    boolean checkDraw(Board board);
    boolean isValidPosition(int row, int col, Board board);
}
