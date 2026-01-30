package battleshipGame;

import java.util.Scanner;

public class ConsoleInputProvider implements InputProvider{

    private final Scanner reader = new Scanner(System.in);

    @Override
    public TurnInput readTurnInput(PlayerB currentUser) {

        System.out.printf(currentUser.getName() + "'s turn now");

        System.out.printf("enter target userId , x,y coordinates");
        int targetUserId = reader.nextInt();
        int x = reader.nextInt();
        int y = reader.nextInt();

        return new TurnInput(targetUserId, new Coordinates(x, y));
    }
}
