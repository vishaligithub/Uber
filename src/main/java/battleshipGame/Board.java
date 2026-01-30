package battleshipGame;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class Board {

    private CellState[][] cellStates;
    private int size;
    private Map<Coordinates,Ship> coordinatesShipMap;
    private List<Ship> ships;
    private List<Coordinates> triedShots;

    public Board(int size){
        this.size = size;
        cellStates = new CellState[size][size];
        for (int i =0; i< size; i++){
            for (int j =0; j< size; j++){
                cellStates[i][j] = CellState.EMPTY;
            }
        }

        ships = new ArrayList<>();
        coordinatesShipMap = new HashMap<>();
        triedShots = new ArrayList<>();
    }

    public void placeShip(Ship ship){

        System.out.println("placing ship "+ship);
        ShipPlacementRuleEngine.engine.validate(ship.getShipShape().getRules(), this, ship);

        ships.add(ship);
        for (Coordinates coordinates : ship.getCoordinates()){
            coordinatesShipMap.put(coordinates, ship);
            cellStates[coordinates.getX()][coordinates.getY()] = CellState.SHIP;
        }
    }

    public boolean isOccupiedByShip(Coordinates coordinates){
        return coordinatesShipMap.containsKey(coordinates);
    }

    public boolean inBound(Coordinates coordinates){
        return coordinates.getX() >= 0 && coordinates.getX() < size &&
                coordinates.getY() >= 0 && coordinates.getY() < size;
    }

    public ShotResult fireAt(Coordinates shot){

        if (!inBound(shot)){
            return new ShotResult(ShotStatus.INVALID, shot, null);
        }

        if (!triedShots.add(shot)){
            return new ShotResult(ShotStatus.ALREADY_TRIED, shot, null);
        }

        boolean shipFound = coordinatesShipMap.containsKey(shot);
        if (!shipFound){
            cellStates[shot.getX()][shot.getY()] = CellState.MISS;
            return new ShotResult(ShotStatus.MISS, shot, null);
        }

        cellStates[shot.getX()][shot.getY()] = CellState.HIT;
        coordinatesShipMap.get(shot).registerHit(shot);

        if (coordinatesShipMap.get(shot).isShipSunk()){
            return new ShotResult(ShotStatus.SUNK, shot, coordinatesShipMap.get(shot));
        }

        return new ShotResult(ShotStatus.HIT, shot, null);

    }

    public boolean allShipsSunk(){
        for (Ship ship : ships){
            if (!ship.isShipSunk()){
                return false;
            }
        }
        return true;
    }


    public void printBoard(boolean showShips){

        for (int i = 0; i< size; i++){
            for (int j = 0; j< size; j++){
                CellState s = cellStates[i][j];
                if ( !showShips  &&  s == CellState.SHIP)
                    s = CellState.EMPTY;

                char ch = s == CellState.EMPTY ? '.'
                        : s == CellState.HIT ? 'X'
                        : s == CellState.SHIP ? 'S'
                        : '0';
                System.out.print(ch + " ");
            }
            System.out.println();
        }

    }
}
