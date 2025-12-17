package BMS.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Booking {

    private String id;
    private String userId;
    private Show show;
    private List<Seat> seats= new ArrayList<>();
    private BookingStatus bookingStatus;
    private double price;
    private PaymentStatus paymentStatus;
    private PaymentType paymentType;
    private long createdAt;
    private long updatedAt;

}
