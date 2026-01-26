package SnakeAndLadder;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;

public class RandomSetupStrategy implements SetupStrategy{

    private DifficultyEnum difficultyLevel;
    private int boardSize = 100;
    public RandomSetupStrategy(DifficultyEnum difficultyLevel){
        this.difficultyLevel = difficultyLevel;
    }


    public void setUpBoardWithDifficulty(Board board, double snakesPercentage){

        int totalJumps = getTotalJumps(difficultyLevel);
        int snakes = Math.toIntExact(Math.round(totalJumps * snakesPercentage));
        int ladders = totalJumps - snakes;

        Set<Integer> usedIndexes = new HashSet<>();

        for (int i = 0; i< snakes; i++){
            Snake snake = generateSnakes(difficultyLevel, usedIndexes);
            board.addSnake(snake);
        }

        for (int i = 0; i< ladders; i++){
            Ladder ladder = generateLadder(difficultyLevel, usedIndexes);
            board.addLadder(ladder);
        }
    }

    public int getTotalJumps(DifficultyEnum difficultyEnum){

        int base = 8;

        switch (difficultyEnum){
            case EASY:
                return base;
            case MEDIUM:
                return Math.toIntExact(Math.round(base * 1.5));
            case HARD:
                return base*2;
            default:
                return base;
        }
    }

    @Override
    public void setUpBoard(Board board) {
        this.boardSize = board.getSize();
        switch (difficultyLevel){
            case EASY:
                setUpBoardWithDifficulty(board, 0.3);
                break;
            case MEDIUM:
                setUpBoardWithDifficulty(board, 0.5);
                break;
            case HARD:
                setUpBoardWithDifficulty(board, 0.6);
                break;
        }
    }

    public Snake generateSnakes(DifficultyEnum difficultyLevel, Set<Integer> used){
        int minDrop = (difficultyLevel == DifficultyEnum.EASY) ? 8 :
                (difficultyLevel == DifficultyEnum.MEDIUM) ? 10 : 15;
        int maxDrop = (difficultyLevel == DifficultyEnum.EASY) ? 25 :
                (difficultyLevel == DifficultyEnum.MEDIUM) ? 30 : 35;

        int attempt = 0;
        while (attempt++ < 10000){
            int head = randBetween(2, boardSize-2);
            if (used.contains(head))
                continue;

            int drop = randBetween(minDrop, maxDrop);
            int tail = head-drop;
            if (used.contains(tail))
                continue;
            if (tail<=1)
                continue;
            used.add(head);
            used.add(tail);
            return new Snake(head, tail);
        }
        throw new IllegalStateException("Unable to place snake with constraints. Reduce counts or relax rules.");
    }

    public Ladder generateLadder(DifficultyEnum difficultyLevel, Set<Integer> used){
        int minClimb = (difficultyLevel == DifficultyEnum.EASY) ? 8 :
                (difficultyLevel == DifficultyEnum.MEDIUM) ? 10 : 15;
        int maxClimb = (difficultyLevel == DifficultyEnum.EASY) ? 25 :
                (difficultyLevel == DifficultyEnum.MEDIUM) ? 30 : 35;

        int attempt = 0;
        while (attempt++ < 10000){
            int start = randBetween(2, boardSize-2);

            if (used.contains(start))
                continue;

            int climb = randBetween(minClimb, maxClimb);
            int end = start+climb;
            if (used.contains(end) || end > boardSize-2)
                continue;
            used.add(start);
            used.add(end);
            return new Ladder(start, end);
        }
        throw new IllegalStateException("Unable to place snake with constraints. Reduce counts or relax rules.");
    }

    private int randBetween(int lowInclusive, int highInclusive) {
        return ThreadLocalRandom.current()
                .nextInt(lowInclusive, highInclusive + 1);
    }
}
