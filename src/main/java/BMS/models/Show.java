package BMS.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashMap;
import java.util.Map;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Show {

    private String id;
    private Movie movie;
    private String screenId;
    private Map<String, Seat> seatMap = new HashMap<>();
    private long startTime;
    private long endTime;
    private ShowEnum showStatus;

    @Override
    public String toString() {
        return "Show{" +
                "id='" + id + '\'' +
                ", movie=" + movie +
                ", screenId='" + screenId + '\'' +
                ", startTime=" + startTime +
                ", endTime=" + endTime +
                ", showStatus=" + showStatus +
                '}';
    }
}
