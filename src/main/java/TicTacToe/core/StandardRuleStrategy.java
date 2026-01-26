package TicTacToe.core;

import TicTacToe.models.Board;
import TicTacToe.models.Symbol;

public class StandardRuleStrategy implements RuleStrategy{
    @Override
    public boolean checkWin(int row, int col, Symbol symbol, Board board) {
        //check for row
        for (int i =0; i < board.getSize() ; i++){
            boolean wins = true;
            for (int j =0; j< board.getSize(); j++){
                if (board.getCell(i,j).getMark() != symbol.getMark()){
                    wins = false;
                }
            }
            if (wins)
                return true;
        }

        //check for cols
        for (int j =0; j < board.getSize() ; j++){
            boolean wins = true;
            for (int i =0; i< board.getSize(); i++){
                if (board.getCell(i,j).getMark() != symbol.getMark()){
                    wins = false;
                }
            }
            if (wins)
                return true;
        }

        //check for diagonals
        boolean wins = true;
        for (int i=0; i< board.getSize(); i++){
            if (board.getCell(i,i).getMark() != symbol.getMark()){
                wins = false;
            }
        }
        if (wins)
            return true;

        //check for anti-diagonals
        wins = true;
        for (int i=0; i< board.getSize(); i++){
            if (board.getCell(i, board.getSize()-1-i).getMark() != symbol.getMark()){
                wins = false;
            }
        }
        return wins;
    }

    @Override
    public boolean checkDraw(Board board) {
        for (int i =0; i< board.getSize() ; i++){
            for (int j= 0; j< board.getSize() ; j++){
                if (board.getCell(i,j).getMark() == board.getEmptySymbol().getMark())
                    return false;
            }
        }
        return true;
    }

    @Override
    public boolean isValidPosition(int row, int col, Board board) {
        return false;
    }
}
