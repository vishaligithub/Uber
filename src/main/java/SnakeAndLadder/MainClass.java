package SnakeAndLadder;

import java.util.Scanner;

public class MainClass {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("enter the board size");

        int size = scanner.nextInt();

        System.out.println("select game setup");
        System.out.println("1. standard setup");
        System.out.println("2. random setup");

        int setUp = scanner.nextInt();
        Game game = null;
        if (setUp ==1){
            game = SetupFactory.createGameWithStandardSetup(size);
        }else {
            System.out.println("select the difficulty level");
            System.out.println("1 EASY");
            System.out.println("2 MEDIUM");
            System.out.println("3 HARD");
            int diff = scanner.nextInt();
            DifficultyEnum difficultyEnum;
            switch (diff){
                case 1 : difficultyEnum = DifficultyEnum.EASY;
                    break;
                case 2 : difficultyEnum = DifficultyEnum.MEDIUM;
                    break;
                case 3 : difficultyEnum = DifficultyEnum.HARD;
                    break;
                default: difficultyEnum = DifficultyEnum.MEDIUM;
                    break;

            }
            game = SetupFactory.createGameWithRandomSetup(size, difficultyEnum);
        }

        SLPlayer player1 = new SLPlayer("id1", "shubham", 0, 0);
        SLPlayer player2 = new SLPlayer("id2", "vishali", 0, 0);
        game.setRules(new StandardRules());
        game.addPlayer(player1);
        game.addPlayer(player2);
        game.play();
        scanner.close();
    }
}
