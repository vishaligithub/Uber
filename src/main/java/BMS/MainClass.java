package BMS;

import BMS.core.ILockHandler;
import BMS.core.InMemoryLockHandler;
import BMS.exceptions.SeatNotAvailableException;
import BMS.models.*;
import BMS.repository.*;
import BMS.service.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.stream.Collectors;

public class MainClass {

    public static void main(String[] args) throws InterruptedException {
        MovieService movieService = new MovieService(new MovieRepository());
        Movie movie = new Movie("1", "durandar");
        movieService.addMovie(movie);

        List<Screen> screens = new ArrayList<>();
        Screen screen = new Screen();
        screen.setId("screen1");

        Map<String, Seat> seatMap = new HashMap<>();
        for (int i = 0; i < 20; i++){
            Seat seat = new Seat("S"+i, 25, SeatEnum.REGULAR);
            seatMap.put(seat.getId(), seat);
        }
        screen.setSeatMap(seatMap);



        TheatreService theatreService = new TheatreService(new TheatreRepository());
        Theatre theatre = new Theatre("theatre1", "AMB", screens, "HYD");
        theatreService.addTheatre(theatre);

        ScreenRepository screenRepository = new ScreenRepository();
        ScreenService screenService = new ScreenService(screenRepository);
        screen.setTheatre(theatre);
        screenService.addScreen(screen);

        Show show = new Show("show1",movie, "screen1", seatMap, System.currentTimeMillis(),
                System.currentTimeMillis()+(10*60*1000),ShowEnum.SCHEDULED);

        ShowService showService = new ShowService(new ShowRepository(), screenRepository);
        showService.addShow(show);

        BookingRepository bookingRepository = new BookingRepository();

        SeatAvailabilityService seatAvailabilityService = new SeatAvailabilityService(bookingRepository);
        List<Show> showsByTitle = showService.getShowsByTitle("durandar", "HYD");
        if (!showsByTitle.isEmpty()){
            List<Seat> availableSeats = seatAvailabilityService.getAvailableSeats(showsByTitle.get(0));
            System.out.println(
                    availableSeats.stream()
                            .map(Object::toString)
                            .collect(Collectors.joining("\n"))
            );
//            List<String> sub = availableSeats.subList(2, 5).stream()
//                    .map(Seat::getId)
//                    .toList();
//            System.out.println("tickets "+sub);
            ILockHandler lockHandler = new InMemoryLockHandler();
            BookingService bookingService = new BookingService(bookingRepository, lockHandler, new PaymentService());
//            Booking booking1 = bookingService.createBooking("user1",showsByTitle.get(0),sub);
//            System.out.println("booking created "+booking1);
//
//
//            availableSeats = seatAvailabilityService.getAvailableSeats(showsByTitle.get(0));
//            System.out.println(
//                    availableSeats.stream()
//                            .map(Object::toString)
//                            .collect(Collectors.joining("\n"))
//            );

//            List<String> seat = new ArrayList<>();
//            seat.add(availableSeats.get(3).getId());
//            System.out.println("seat "+seat);
//
//            try {
//                Booking booking2 = bookingService.createBooking("user2",showsByTitle.get(0),seat);
//                System.out.println(booking2);
//            }catch (SeatNotAvailableException e){
//                System.out.println(e);
//            }

//            booking1 = bookingService.confirmBooking(booking1, PaymentType.UPI);
//            System.out.println(booking1);
//
//            //simulating concurrent bookings
//
//            availableSeats = seatAvailabilityService.getAvailableSeats(showsByTitle.get(0));
//            System.out.println(
//                    availableSeats.stream()
//                            .map(Object::toString)
//                            .collect(Collectors.joining("\n"))
//            );
//
//            List<String> sub3 = availableSeats.subList(0, 3).stream()
//                    .map(Seat::getId)
//                    .toList();

//            List<String> sub4 = availableSeats.subList(2, 5).stream()
//                    .map(Seat::getId)
//                    .toList();
//            Thread t1 = new Thread(() -> {
//                try {
//                    Booking booking3 = bookingService.createBooking("user3",showsByTitle.get(0),sub3);
//                    System.out.println("booking3 created "+booking3);
//                }catch (SeatNotAvailableException e){
//                    System.out.println(e);
//                }
//
//            });
//
//            Thread t2 = new Thread(() -> {
//                try {
//                    Booking booking4 = bookingService.createBooking("user4",showsByTitle.get(0),sub4);
//                    System.out.println("booking4 created "+booking4);
//                } catch (SeatNotAvailableException e){
//                    System.out.println(e);
//                }
//            });
//
//            t1.start();
//            t2.start();
//            t1.join();
//            t2.join();

//            availableSeats = seatAvailabilityService.getAvailableSeats(showsByTitle.get(0));
//            System.out.println(
//                    availableSeats.stream()
//                            .map(Object::toString)
//                            .collect(Collectors.joining("\n"))
//            );

            List<String> sub5 = availableSeats.subList(0, 2).stream()
                    .map(Seat::getId)
                    .toList();

            List<String> sub6 = availableSeats.subList(1, 2).stream()
                    .map(Seat::getId)
                    .toList();

            ExecutorService executors = Executors.newFixedThreadPool(2);
            executors.submit(() -> {
                try {
                    Booking booking5 = bookingService.createBooking("user5",showsByTitle.get(0),sub5);
                    System.out.println("booking5 created "+booking5);
                    Thread.sleep(10000);
                    bookingService.confirmBooking(booking5, PaymentType.UPI);
                } catch (SeatNotAvailableException e){
                    System.out.println("user5 "+e);
                } catch (InterruptedException ignored) {
                }
            });

            executors.submit(() -> {
                try {
                    Booking booking6 = bookingService.createBooking("user6",showsByTitle.get(0),sub6);
                    System.out.println("booking6 created "+booking6);
                } catch (SeatNotAvailableException e){
                    System.out.println("user6 "+e);

                }
            });


        }


    }
}
