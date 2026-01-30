package battleshipGame;

public class InBoundRule implements IPlacementRule{

    public static final InBoundRule IN_BOUND_RULE = new InBoundRule();
    private InBoundRule(){}

    @Override
    public void validate(Board board, Ship ship) {
        for (Coordinates coordinates : ship.getCoordinates()){
            if (!board.inBound(coordinates))
                throw new IllegalStateException("coordinates out of bound");
        }
    }
}
