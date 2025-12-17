package BMS.repository;

import BMS.models.Booking;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BookingRepository {

    private Map<String, Booking> bookingMap = new HashMap<>();

    public void save(Booking booking){
        bookingMap.put(booking.getId(), booking);
    }

    public Booking getBooking(String bId){
        return bookingMap.get(bId);
    }

    public Booking updateBooking(Booking booking){
        return bookingMap.replace(booking.getId(), booking);
    }

    public List<Booking> getAllBookings(){
        return  bookingMap.values().stream().toList();
    }
}
