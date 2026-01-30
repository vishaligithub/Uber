package battleshipGame;

import java.util.List;

public class ShipPlacementRuleEngine {

    public static ShipPlacementRuleEngine engine = new ShipPlacementRuleEngine();
    private ShipPlacementRuleEngine(){}

    public void validate(List<IPlacementRule> rules , Board board, Ship ship){
        for (IPlacementRule rule: rules){
            rule.validate(board,ship);
        }
    }

}
