package BMS.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashMap;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Screen {

    private String id;
    private Map<String, Seat> seatMap = new HashMap<>();
    private Theatre theatre;



}
