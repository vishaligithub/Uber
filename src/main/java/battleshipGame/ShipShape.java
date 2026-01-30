package battleshipGame;


import java.util.List;
import java.util.Set;

public interface ShipShape {

    Set<Coordinates> getCells();
    List<IPlacementRule> getRules();
}
