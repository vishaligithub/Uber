package parkingLot;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Ticket {

    private String ticketId;
    private TicketStatus status;
    private String spotId;
    private ParkingSpotType spotType;
    private int floorNo;
    private String vehicleNum;
    private long startTime;
    private long endTime;
}
