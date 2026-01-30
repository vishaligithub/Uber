package battleshipGame;

public interface IPlacementRule {

    void validate(Board board, Ship ship);
}
