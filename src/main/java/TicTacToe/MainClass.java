package TicTacToe;

import TicTacToe.models.Game;
import TicTacToe.models.Player;
import TicTacToe.models.Symbol;

import java.util.Scanner;

public class MainClass {

    public static void main(String[] args) {
        System.out.println("========TicTacToeGame============");
        Scanner scanner = new Scanner(System.in);

        System.out.println("enter board size ");
        int size = scanner.nextInt();
        Game game = new Game(size);

        Player player1 = new Player("id1","vishali", new Symbol('X'), 0);
        Player player2 = new Player("id2","vineetha", new Symbol('Y'), 0);

        game.addPlayer(player1);
        game.addPlayer(player2);

        game.play();
    }
}
