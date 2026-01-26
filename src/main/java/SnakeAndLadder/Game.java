package SnakeAndLadder;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

@Data
@AllArgsConstructor
public class Game {

    private Board board;
    private Dice dice;
    private Deque<SLPlayer> players= new ArrayDeque<>();
    private boolean isGameOver;
    private Rules rules;

    public Game(Board board, Dice dice) {
        this.board = board;
        this.dice = dice;
    }

    public void addPlayer(SLPlayer player){
        getPlayers().addLast(player);
    }

    public void play(){
        if (players.size()<2){
            throw new RuntimeException("min 2 players are required");
        }
        Scanner scanner = new Scanner(System.in);
        while (!isGameOver){

            SLPlayer slPlayer = players.peekFirst();
            System.out.println(slPlayer.getName() +"'s turn now, press enter to roll");
            scanner.nextLine();
            int diceValue = dice.roll();
            System.out.println(slPlayer.getName() +" dice value "+diceValue);
            int currPos = slPlayer.getPos();
            int nextPos = currPos + diceValue;
            System.out.println(slPlayer.getName() + " next pos "+nextPos);
            if (rules.isValidMove(board, diceValue, currPos)){
                if (board.getSnakeMap().containsKey(nextPos)){
                    Snake snake = board.getSnakeMap().get(nextPos);
                    System.out.println(slPlayer.getName() + " player dropped from "+ nextPos + "to "+ snake.getTail());
                    nextPos = snake.getTail();
                    System.out.println(slPlayer.getName() + " new pos now "+nextPos);
                }else if (board.getLadderMap().containsKey(nextPos)){
                    Ladder ladder = board.getLadderMap().get(nextPos);
                    System.out.println(slPlayer.getName() + " player climbed from "+ nextPos + "to "+ ladder.getEnd());
                    nextPos = ladder.getEnd();
                    System.out.println(slPlayer.getName() + " new pos now "+nextPos);
                }
                slPlayer.setPos(nextPos);

                if (rules.checkWinCondition(board, nextPos)){
                    System.out.println(slPlayer.getName() + " won");
                    slPlayer.setScore(slPlayer.getScore()+1);
                    isGameOver = true;
                }else {
                    players.removeFirst();
                    players.addLast(slPlayer);
                }
            }else {
                System.out.println( slPlayer.getName() + " Need exact roll to reach " + board.getSize() + "!");
                // Move player to back of queue
                players.removeFirst();
                players.addLast(slPlayer);
            }

        }
    }
}
