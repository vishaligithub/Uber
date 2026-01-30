package battleshipGame;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.ToString;

@AllArgsConstructor
@Data
@ToString
public class ShotResult {

    private ShotStatus shotStatus;
    private Coordinates target;
    private Ship sunkShip;

}
