package TicTacToe.models;

import lombok.Data;

@Data
public class Board {

    private Symbol[][] grid;
    private int size;
    private Symbol emptySymbol;

    public Board(int size, Symbol emptySymbol){
        grid = new Symbol[size][size];
        for(int i =0;i< size; i++){
            for (int j= 0; j< size; j++){
                grid[i][j] = emptySymbol;
            }
        }
        this.size = size;
        this.emptySymbol = emptySymbol;
    }


    public Symbol getCell(int row, int col){
        if (row <0 || row >= size || col <0 || col >=size){
            return null;
        }
        return grid[row][col];
    }


    public boolean isCellEmpty(int row, int col){
        if (row <0 || row >= size || col <0 || col >=size){
            return false;
        }

        return grid[row][col].getMark() == emptySymbol.getMark();
    }

    public void placeMark(int row, int col, Symbol symbol){
        if (isCellEmpty(row, col)){
            grid[row][col] = symbol;
        }
    }

    public void display(){
        for (int i =0; i< size; i++){
            for (int j=0; j< size; j++){
                System.out.print(grid[i][j].getMark() +" ");
            }
            System.out.println();
        }
    }
}
