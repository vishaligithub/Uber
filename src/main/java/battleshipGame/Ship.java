package battleshipGame;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.HashSet;
import java.util.Set;

@AllArgsConstructor
@NoArgsConstructor
@Data
@ToString
public class Ship {

    private String name;
    private ShipShape shipShape;
    private Set<Coordinates> coordinates = new HashSet<>();
    private Set<Coordinates> hits = new HashSet<>();

    public Ship(String name, ShipShape shipShape){
        this.name = name;
        this.shipShape = shipShape;
        this.coordinates = shipShape.getCells();
    }

    public boolean isShipSunk(){
        return coordinates.size() == hits.size();
    }

    public void registerHit(Coordinates shot){
        if (coordinates.contains(shot)){
            hits.add(shot);
        }
    }

}
