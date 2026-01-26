package TicTacToe.models;

import TicTacToe.core.RuleStrategy;
import TicTacToe.core.StandardRuleStrategy;
import lombok.Data;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

@Data
public class Game {

    private Board board;
    private Deque<Player> players;
    private RuleStrategy rules;
    private boolean isGameOver;




    public Game(int size){
        board = new Board(size, new Symbol('_'));
        players = new ArrayDeque<>();
        rules = new StandardRuleStrategy();
        isGameOver = false;
    }

    public void addPlayer(Player player){
        players.addLast(player);
    }

    public void play(){
        Scanner scanner = new Scanner(System.in);
        if (players.size()<2){
            return;
        }
        board.display();
        while (!isGameOver){
            board.display();
            Player player = players.peekFirst();
            System.out.println(player.getName()+" ("+player.getSymbol()+" ) turn now enter row and column : ");

            int row = scanner.nextInt();
            int col = scanner.nextInt();
            if (board.isCellEmpty(row,col)){
                board.placeMark(row,col, player.getSymbol());
                if (rules.checkWin(row,col,player.getSymbol(),board)){
                    System.out.println(player.getName()+" ("+player.getSymbol()+" ) wins ");
                    player.setScore(player.getScore()+1);
                    isGameOver = true;
                }else if (rules.checkDraw(board)){
                    System.out.println("game is draw");
                    isGameOver = true;
                }else {
                    players.removeFirst();
                    players.addLast(player);
                }
            }else {
                System.out.println("invalid move try again");
            }

        }
    }
}
