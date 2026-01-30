package battleshipGame;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Line implements ShipShape{

    private  Coordinates start;
    private  Coordinates end;

    public Line(Coordinates start, Coordinates end){
        this.start = start;
        this.end = end;
    }

    @Override
    public Set<Coordinates> getCells() {

        int dx = Integer.compare(end.getX(), start.getX());
        int dy = Integer.compare(end.getY(), start.getY());

        Set<Coordinates> cells = new HashSet<>();
        cells.add(start);
        int x = start.getX(); int y = start.getY();
        while (true){
            if (x==end.getX() && y == end.getY())
                break;
            x+=dx; y+=dy;
            cells.add(new Coordinates(x, y));
        }

        return cells;
    }

    @Override
    public List<IPlacementRule> getRules() {
        return List.of(NoOverlapRule.NO_OVERLAP_RULE, NonEmptyRule.NON_EMPTY_RULE, InBoundRule.IN_BOUND_RULE);
    }
}
