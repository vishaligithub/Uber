package BMS.service;

import BMS.core.ILockHandler;
import BMS.exceptions.SeatNotAvailableException;
import BMS.models.*;
import BMS.repository.BookingRepository;

import java.util.*;

public class BookingService {

    private final BookingRepository bookingRepository;
    private final ILockHandler memoryLockHandler;
    private final long ttlInMs = 5 * 1000;
    private final PaymentService paymentService;

    public BookingService(BookingRepository bookingRepository, ILockHandler memoryLockHandler,
                          PaymentService paymentService){
        this.bookingRepository = bookingRepository;
        this.memoryLockHandler = memoryLockHandler;
        this.paymentService = paymentService;
    }

    public Booking createBooking(String userId, Show show, List<String> seatIds){

        //check if seat is already booked
        if (checkIfAnySeatAlreadyBooked(seatIds,show))
            throw new SeatNotAvailableException("one of the seats is booked");


        //check if seat is available, and lock
        for (String seat : seatIds){
            if (!memoryLockHandler.tryLock(show.getId()+seat, userId, ttlInMs)){
                throw new SeatNotAvailableException("seat " +seat+ "of show " +show+ "is temporarily not available");
            }
        }
        //create the booking

        List<Seat> seats = show.getSeatMap().entrySet().stream()
                .filter(entry -> seatIds.contains(entry.getKey()))
                .map(Map.Entry::getValue)
                .toList();

        double price = seats.stream().mapToDouble(Seat::getPrice).sum();


        Booking booking = new Booking(UUID.randomUUID().toString(),userId, show,seats, BookingStatus.CREATED,price,
                null,null, System.currentTimeMillis(), System.currentTimeMillis());
        bookingRepository.save(booking);

        return booking;
    }

    public Booking confirmBooking(Booking booking, PaymentType paymentType){
        // check if lock is valid and is acquired by same user
        List<String> redisLockKeys = new ArrayList<>();
        for (Seat seat : booking.getSeats()){
            String key = booking.getShow().getId() + seat.getId();
            redisLockKeys.add(key);
            if (!memoryLockHandler.isLockedBy(key, booking.getUserId())){
                throw new SeatNotAvailableException("seat is not available , pls try later "+ key);
            }
        }
        booking.setPaymentType(paymentType);
        // call payments service
        PaymentStatus paymentStatus = paymentService.pay(booking.getPrice(), paymentType);
        booking.setPaymentStatus(paymentStatus);
        //confirm booking on payment completion and remove lock
        if (paymentStatus.equals(PaymentStatus.COMPLETED)){
            booking.setBookingStatus(BookingStatus.CONFIRMED);

        }else if (paymentStatus.equals(PaymentStatus.FAILED) || paymentStatus.equals(PaymentStatus.CANCELLED)){
            booking.setBookingStatus(BookingStatus.CANCELLED);
        }
        booking.setUpdatedAt(System.currentTimeMillis());
        bookingRepository.updateBooking(booking);
        redisLockKeys.forEach(memoryLockHandler::unlock);

        return booking;
    }

    private boolean checkIfAnySeatAlreadyBooked(List<String> seatIds, Show show){
        List<Seat> allBookedSeats = getAllBookedSeats(show);
        return allBookedSeats.stream().anyMatch( seat -> seatIds.contains(seat.getId()));
    }

    private List<Seat> getAllBookedSeats(Show show){
        return bookingRepository.getAllBookings().stream()
                .filter(booking -> booking.getShow().getId().equalsIgnoreCase(show.getId()))
                .flatMap(booking -> booking.getSeats().stream()).toList();
    }
}
