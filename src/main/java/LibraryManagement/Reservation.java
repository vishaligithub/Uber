package LibraryManagement;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.ToString;

@Data
@AllArgsConstructor
@ToString
public class Reservation {

    private String id;
    private String isbn;
    private String memberId;

    private ReservationStatus status;
    private long createdAt;


}
