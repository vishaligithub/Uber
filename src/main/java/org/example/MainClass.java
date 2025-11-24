package org.example;

import org.example.model.*;

public class MainClass {

    static TripAPI api = new TripAPI();
    public static void main(String[] args) {
        bookARide(1, new Location(10, 12), new Location(4, 5), VehicleType.SEDAN, TripType.INTERCITY);
//        bookARide(2, new Location(10, 12), new Location(31, 21), VehicleType.SEDAN, TripType.INTRACITY);
    }

    public  static void bookARide(int riderId, Location pickUp, Location drop, VehicleType vehicleType, TripType tripType){
        TripRequest request = new TripRequest(pickUp, drop, vehicleType, tripType, riderId);
        Trip trip = api.book(request);
        System.out.println(trip);
    }

}
