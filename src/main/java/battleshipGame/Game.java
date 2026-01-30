package battleshipGame;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

public class Game {

    private Deque<PlayerB> deque;
    private Map<Integer, PlayerB> playerBMap;
    private InputProvider inputProvider;

    public Game(InputProvider inputProvider){
        this.deque = new ArrayDeque<>();
        this.playerBMap = new HashMap<>();
        this.inputProvider = inputProvider;
    }

    public void addPlayers(PlayerB player){
        deque.add(player);
        playerBMap.put(player.getId(), player);
    }

    public void startGame(){

        while (true){
            PlayerB currentUser = deque.peekFirst();

            TurnInput turnInput = inputProvider.readTurnInput(currentUser);
            if (turnInput!=null && !playerBMap.containsKey(turnInput.getTargetUserId())){
                System.out.println("invalid target user id, try again");
                continue;
            }

            PlayerB targetUser = playerBMap.get(turnInput.getTargetUserId());
            Coordinates shot = turnInput.getTargetShot();

            ShotResult shotResult = targetUser.getBoard().fireAt(shot);
            System.out.print(shotResult);
            System.out.println("printing target users board");
            targetUser.getBoard().printBoard(false);

            if (shotResult.getShotStatus().equals(ShotStatus.SUNK)){
                boolean allShipsSunk = targetUser.getBoard().allShipsSunk();
                if (allShipsSunk){
                    System.out.print(currentUser.getName() + "won");
                    break;
                }
            }

            deque.removeFirst();
            deque.addLast(currentUser);

        }
    }

}
