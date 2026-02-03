package elevator;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class HallCallRequest {
    private int floorNo;
    private Direction direction;
}
