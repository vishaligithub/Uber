package SnakeAndLadder;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class SLPlayer {

    private String id;
    private String name;
    private int pos;
    private int score;
}
