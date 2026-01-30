package battleshipGame;

public class NonEmptyRule implements IPlacementRule{

    public static final NonEmptyRule NON_EMPTY_RULE = new NonEmptyRule();
    private NonEmptyRule(){}

    @Override
    public void validate(Board board, Ship ship) {
        if (ship.getCoordinates()==null || ship.getCoordinates().isEmpty()){
            throw new IllegalStateException("coordinates should not be empty");
        }
    }
}
