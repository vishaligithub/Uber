package SnakeAndLadder;

public class SetupFactory {


    public static Game createGameWithStandardSetup(int size){
        Board board = new Board(size);
        SetupStrategy setupStrategy = new StandardSetupStrategy();
        setupStrategy.setUpBoard(board);
        Game game = new Game(board, new Dice(6));
        return game;
    }

    public static Game createGameWithRandomSetup(int size, DifficultyEnum difficultyEnum){
        Board board = new Board(size);
        SetupStrategy setupStrategy = new RandomSetupStrategy(difficultyEnum);
        setupStrategy.setUpBoard(board);
        Game game = new Game(board, new Dice(6));
        return game;
    }
}
