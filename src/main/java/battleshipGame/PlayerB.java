package battleshipGame;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class PlayerB {
    private int id;
    private String name;
    private Board board;
}
