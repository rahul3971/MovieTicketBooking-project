package com.example;

public class BookingService {

    public Booking createBooking(User user, Show show, String seatNumber) {
        Seat seat = show.getSeat(seatNumber);

        if (seat == null) {
            System.out.println("Invalid seat");
            return null;
        }

        if (seat.isBooked()) {
            System.out.println("Seat already booked!");
            return null;
        }

        seat.bookSeat();

        Booking booking = new Booking("B1", user, show, seat);
        return booking;
    }
}