package BMS.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Seat {

    private String id;
    private double price;
    private SeatEnum seatType;

    @Override
    public String toString() {
        return "Seat{" +
                "id='" + id + '\'' +
                '}';
    }
}
