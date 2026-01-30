package battleshipGame;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class TurnInput {

    private int targetUserId;
    private Coordinates targetShot;

}
