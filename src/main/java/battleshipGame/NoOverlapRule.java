package battleshipGame;

public class NoOverlapRule implements IPlacementRule{

    public static final NoOverlapRule NO_OVERLAP_RULE = new NoOverlapRule();
    private NoOverlapRule(){}

    @Override
    public void validate(Board board, Ship ship) {
        for (Coordinates coordinates : ship.getCoordinates()){
            if (board.isOccupiedByShip(coordinates)){
                throw new IllegalStateException("already occupied by some other ship" + coordinates);
            }
        }
    }
}
