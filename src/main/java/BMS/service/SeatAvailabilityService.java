package BMS.service;

import BMS.models.Booking;
import BMS.models.BookingStatus;
import BMS.models.Seat;
import BMS.models.Show;
import BMS.repository.BookingRepository;


import java.util.ArrayList;
import java.util.List;

public class SeatAvailabilityService {

    private final BookingRepository bookingRepository;

    public SeatAvailabilityService(BookingRepository bookingRepository){
        this.bookingRepository = bookingRepository;

    }

    public List<Seat> getAvailableSeats(Show show){
        //fetch all seats of this show
        List<Seat> seats = show.getSeatMap().values().stream().toList();

        //fetch booked seats and locked seats for this show
        List<Booking> allBookings = bookingRepository.getAllBookings();
        List<Seat> unavailableSeats = allBookings.stream()
                .filter(booking -> booking.getShow().getId().equals(show.getId()))
                .filter(booking -> booking.getBookingStatus().equals(BookingStatus.CONFIRMED) ||
                        booking.getBookingStatus().equals(BookingStatus.CREATED))
                .flatMap(booking -> booking.getSeats().stream())
                .toList();
        List<Seat> availableSeats = new ArrayList<>(seats);
        availableSeats.removeAll(unavailableSeats);

        return availableSeats;
    }
}
